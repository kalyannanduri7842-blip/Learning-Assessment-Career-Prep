package com.skillforge;

import com.skillforge.entity.PracticeInterviewResumeEntities.CodingProblemEntity;
import com.skillforge.entity.PracticeInterviewResumeEntities.TestCaseEntity;
import com.skillforge.enums.ProgrammingLanguage;
import com.skillforge.exception.SkillForgeExceptions.TooManyRequestsException;
import com.skillforge.service.impl.CodeExecutionAdapter;
import com.skillforge.validation.AuthRateLimiter;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

class SkillForgeUnitTest {

    @Test
    void isolatedCodeSandboxValidatesWithoutHostExecution() {
        CodeExecutionAdapter adapter = new CodeExecutionAdapter();
        CodingProblemEntity problem = CodingProblemEntity.builder().id(1L).problemCode("CP-1").build();
        TestCaseEntity tc = TestCaseEntity.builder().inputData("[2,7]").expectedOutput("[0,1]").build();

        var err = adapter.evaluate(problem, ProgrammingLanguage.JAVA, "bad", List.of(tc));
        assertThat(err.verdict()).isEqualTo("COMPILATION_ERROR");

        var ok = adapter.evaluate(problem, ProgrammingLanguage.JAVA, "public int[] solve(){ return new int[]{0,1}; }", List.of(tc));
        assertThat(ok.verdict()).isEqualTo("ACCEPTED");
    }

    @Test
    void enforcesAuthRateLimiterAfterThreshold() {
        AuthRateLimiter limiter = new AuthRateLimiter();
        for (int i = 0; i < 60; i++) {
            limiter.checkLimit("LOGIN:10.0.0.1");
        }
        assertThrows(TooManyRequestsException.class, () -> limiter.checkLimit("LOGIN:10.0.0.1"));
    }
}
