package com.skillforge.controller;

import com.skillforge.dto.SkillForgeDtos.*;
import com.skillforge.service.AssessmentAndCodingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class AssessmentController {
    private final AssessmentAndCodingService service;

    @GetMapping("/exams/categories")
    public ApiResponse<List<QuestionCategoryDto>> categories() {
        return ApiResponse.ok(service.listCategories());
    }

    @PostMapping("/questions")
    @PreAuthorize("hasAnyRole('ADMIN','INSTRUCTOR')")
    public ResponseEntity<ApiResponse<Long>> createQuestion(@Valid @RequestBody CreateQuestionRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok("Question created", service.createQuestion(req)));
    }

    @GetMapping("/exams")
    public ApiResponse<List<ExamSummaryDto>> listExams() {
        return ApiResponse.ok(service.listExaminations());
    }

    @PostMapping("/exams")
    @PreAuthorize("hasAnyRole('ADMIN','INSTRUCTOR')")
    public ResponseEntity<ApiResponse<ExamSummaryDto>> createExam(@Valid @RequestBody CreateExamRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok("Examination published", service.createExamination(req)));
    }

    @PostMapping("/exams/{examId}/start")
    public ResponseEntity<ApiResponse<ExamAttemptViewDto>> startAttempt(@PathVariable Long examId) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok("Timed exam started", service.startAttempt(examId)));
    }

    @PostMapping("/exams/attempts/{attemptId}/answer")
    public ApiResponse<Void> saveAnswer(@PathVariable Long attemptId, @Valid @RequestBody SaveAnswerRequest req) {
        service.saveAnswer(attemptId, req);
        return ApiResponse.ok("Answer saved", null);
    }

    @PostMapping("/exams/attempts/{attemptId}/submit")
    public ApiResponse<ExamResultDto> submitAttempt(@PathVariable Long attemptId, @RequestParam(defaultValue = "false") boolean autoSubmitted) {
        return ApiResponse.ok("Exam evaluated", service.submitAttempt(attemptId, autoSubmitted));
    }

    @GetMapping("/exams/attempts/{attemptId}/result")
    public ApiResponse<ExamResultDto> getResult(@PathVariable Long attemptId) {
        return ApiResponse.ok(service.getAttemptResult(attemptId));
    }

    @GetMapping("/exams/results/me")
    public ApiResponse<List<ExamResultDto>> myResults() {
        return ApiResponse.ok(service.listMyExamResults());
    }

    @GetMapping("/coding/problems")
    public ApiResponse<Page<CodingProblemDto>> listProblems(
            @RequestParam(required = false) String topic,
            @RequestParam(required = false) String difficulty,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return ApiResponse.ok(service.listCodingProblems(topic, difficulty, PageRequest.of(page, size)));
    }

    @PostMapping("/coding/problems")
    @PreAuthorize("hasAnyRole('ADMIN','INSTRUCTOR')")
    public ResponseEntity<ApiResponse<CodingProblemDto>> createProblem(@Valid @RequestBody CreateCodingProblemRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok("Coding challenge published", service.createCodingProblem(req)));
    }

    @PostMapping("/coding/submit")
    public ResponseEntity<ApiResponse<CodingSubmissionDto>> submitCode(@Valid @RequestBody CodeSubmitRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok("Evaluated in isolated runner", service.submitCode(req)));
    }

    @GetMapping("/coding/submissions/me")
    public ApiResponse<List<CodingSubmissionDto>> mySubmissions() {
        return ApiResponse.ok(service.listMySubmissions());
    }
}
