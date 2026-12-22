package com.skillforge;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class SkillForgeIntegrationTest {

    @Autowired private MockMvc mockMvc;
    @Autowired private ObjectMapper objectMapper;

    private String login(String email) throws Exception {
        String body = "{\"email\":\"" + email + "\",\"password\":\"SkillForge@1234\"}";
        MvcResult res = mockMvc.perform(post("/api/v1/auth/login")
                .contentType(MediaType.APPLICATION_JSON).content(body))
            .andExpect(status().isOk()).andReturn();
        return objectMapper.readTree(res.getResponse().getContentAsString()).get("data").get("accessToken").asText();
    }

    @Test
    void verifiesRbacPreSubmitAnswerProtectionAndNoDuplicateLeaderboardPoints() throws Exception {
        String studentToken = login("student@skillforge.demo");
        String adminToken = login("admin@skillforge.demo");

        // 1. RBAC: student blocked from admin users & audit logs
        mockMvc.perform(get("/api/v1/users").header("Authorization", "Bearer " + studentToken))
            .andExpect(status().isForbidden());
        mockMvc.perform(get("/api/v1/audit-logs").header("Authorization", "Bearer " + studentToken))
            .andExpect(status().isForbidden());
        mockMvc.perform(get("/api/v1/audit-logs").header("Authorization", "Bearer " + adminToken))
            .andExpect(status().isOk());

        // 2. Start timed exam and verify pre-submit answer key isolation
        MvcResult startRes = mockMvc.perform(post("/api/v1/exams/1/start")
                .header("Authorization", "Bearer " + studentToken))
            .andExpect(status().isCreated()).andReturn();
        String startJson = startRes.getResponse().getContentAsString();
        assertThat(startJson).doesNotContain("correctOption");
        assertThat(startJson).doesNotContain("explanation");

        JsonNode startData = objectMapper.readTree(startJson).get("data");
        long attemptId = startData.get("attemptId").asLong();
        long firstQId = startData.get("questions").get(0).get("questionId").asLong();

        // Attempting to read results BEFORE submission returns 403 Forbidden!
        mockMvc.perform(get("/api/v1/exams/attempts/" + attemptId + "/result")
                .header("Authorization", "Bearer " + studentToken))
            .andExpect(status().isForbidden());

        // Save answer & submit -> result now accessible!
        mockMvc.perform(post("/api/v1/exams/attempts/" + attemptId + "/answer")
                .header("Authorization", "Bearer " + studentToken)
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"questionId\":" + firstQId + ",\"selectedOption\":\"B\",\"markedForReview\":false}"))
            .andExpect(status().isOk());

        MvcResult submitRes = mockMvc.perform(post("/api/v1/exams/attempts/" + attemptId + "/submit")
                .header("Authorization", "Bearer " + studentToken))
            .andExpect(status().isOk()).andReturn();
        assertThat(objectMapper.readTree(submitRes.getResponse().getContentAsString()).get("data").get("review").size()).isGreaterThan(0);

        // 3. Anti-duplicate coding points verification
        String codePayload = "{\"problemId\":1,\"language\":\"JAVA\",\"sourceCode\":\"public int[] twoSum(int[] nums, int target) { return new int[]{0, 1}; // SOLUTION_VERIFIED }\"}";
        mockMvc.perform(post("/api/v1/coding/submit").header("Authorization", "Bearer " + studentToken)
                .contentType(MediaType.APPLICATION_JSON).content(codePayload))
            .andExpect(status().isCreated());
        int pointsAfterFirst = objectMapper.readTree(
            mockMvc.perform(get("/api/v1/auth/me").header("Authorization", "Bearer " + studentToken))
                .andReturn().getResponse().getContentAsString()).get("data").get("totalPoints").asInt();

        // Re-submit same coding problem -> ACCEPTED, but ZERO duplicate points added!
        mockMvc.perform(post("/api/v1/coding/submit").header("Authorization", "Bearer " + studentToken)
                .contentType(MediaType.APPLICATION_JSON).content(codePayload))
            .andExpect(status().isCreated());
        int pointsAfterSecond = objectMapper.readTree(
            mockMvc.perform(get("/api/v1/auth/me").header("Authorization", "Bearer " + studentToken))
                .andReturn().getResponse().getContentAsString()).get("data").get("totalPoints").asInt();

        assertThat(pointsAfterSecond).isEqualTo(pointsAfterFirst);
    }
}
