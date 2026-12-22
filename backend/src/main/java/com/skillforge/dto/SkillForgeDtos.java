package com.skillforge.dto;

import com.skillforge.enums.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class SkillForgeDtos {
    public record ApiResponse<T>(boolean success, String message, T data) {
        public static <T> ApiResponse<T> ok(T data) { return new ApiResponse<>(true, "OK", data); }
        public static <T> ApiResponse<T> ok(String msg, T data) { return new ApiResponse<>(true, msg, data); }
    }

    public record LoginRequest(@NotBlank @Email String email, @NotBlank String password) {}
    public record RegisterStudentRequest(@NotBlank String fullName, @NotBlank @Email String email, @NotBlank @Size(min = 6) String password, @NotBlank String collegeName, String degree, Integer graduationYear, String targetRole) {}
    public record AuthUserDto(Long id, String fullName, String email, List<String> roles, Boolean active, Boolean emailVerified, String collegeName, Integer totalPoints, Integer dailyStreak) {}
    public record AuthResponse(String accessToken, AuthUserDto user) {}
    public record PasswordResetRequest(@NotBlank @Email String email, @NotBlank String token, @NotBlank @Size(min = 6) String newPassword) {}
    public record ChangePasswordRequest(@NotBlank String currentPassword, @NotBlank @Size(min = 6) String newPassword) {}

    public record QuestionCategoryDto(Long id, String code, String name, String domainType) {}
    public record CreateQuestionRequest(@NotNull Long categoryId, @NotBlank String prompt, @NotBlank String optionA, @NotBlank String optionB, @NotBlank String optionC, @NotBlank String optionD, @NotBlank String correctOption, String explanation, @NotNull DifficultyLevel difficulty) {}
    public record CreateExamRequest(@NotBlank String examCode, @NotBlank String title, @NotNull Long categoryId, @NotNull @Min(5) Integer durationMinutes, @NotNull @DecimalMin("0.5") BigDecimal marksPerQuestion, @NotNull @DecimalMin("0.0") BigDecimal negativeMarkPerWrong, @NotEmpty List<Long> questionIds) {}
    public record ExamSummaryDto(Long id, String examCode, String title, String categoryName, Integer durationMinutes, BigDecimal marksPerQuestion, BigDecimal negativeMarkPerWrong, Integer questionCount, Boolean published) {}

    // Active attempt DTO strictly omits correctOption & explanation!
    public record AttemptQuestionDto(Long questionId, String prompt, String optionA, String optionB, String optionC, String optionD, DifficultyLevel difficulty, String selectedOption, Boolean markedForReview) {}
    public record ExamAttemptViewDto(Long attemptId, Long examId, String examTitle, AttemptStatus status, LocalDateTime startedAt, LocalDateTime expiresAt, List<AttemptQuestionDto> questions) {}
    public record SaveAnswerRequest(@NotNull Long questionId, String selectedOption, Boolean markedForReview) {}
    public record ReviewQuestionDto(Long questionId, String prompt, String selectedOption, String correctOption, String explanation, boolean correct) {}
    public record ExamResultDto(Long attemptId, String examTitle, AttemptStatus status, Integer totalQuestions, Integer correctCount, Integer wrongCount, BigDecimal score, BigDecimal maxScore, BigDecimal accuracyPercent, LocalDateTime evaluatedAt, List<ReviewQuestionDto> review) {}

    public record CreateCodingProblemRequest(@NotBlank String problemCode, @NotBlank String title, @NotNull ProgrammingLanguage language, @NotNull DifficultyLevel difficulty, @NotBlank String topic, @NotBlank String description, String sampleInput, String sampleOutput, String starterCode, @NotBlank String expectedTestOutput) {}
    public record CodingProblemDto(Long id, String problemCode, String title, ProgrammingLanguage language, DifficultyLevel difficulty, String topic, String description, String sampleInput, String sampleOutput, String starterCode, boolean solved) {}
    public record CodeSubmitRequest(@NotNull Long problemId, @NotNull ProgrammingLanguage language, @NotBlank String sourceCode) {}
    public record CodingSubmissionDto(Long id, Long problemId, String problemTitle, ProgrammingLanguage language, String verdict, Integer passedCases, Integer totalCases, Long executionMs, LocalDateTime submittedAt) {}

    public record InterviewQuestionDto(Long id, String topic, DifficultyLevel difficulty, String question, String modelAnswer, boolean bookmarked) {}
    public record StudyNoteRequest(Long interviewQuestionId, @NotBlank String title, @NotBlank String content) {}
    public record StudyNoteDto(Long id, Long interviewQuestionId, String title, String content, LocalDateTime updatedAt) {}
    public record RevisionScheduleDto(Long id, Long interviewQuestionId, String topic, String question, LocalDate nextReviewDate, Integer intervalDays) {}

    public record ResumeProjectInput(@NotBlank String title, String techStack, String description) {}
    public record CertificationInput(@NotBlank String title, @NotBlank String issuer, LocalDate issueDate) {}
    public record ResumeSaveRequest(@NotNull ResumeTemplateType templateName, String headline, String summary, String skillsCsv, String educationSummary, String achievementsSummary, List<ResumeProjectInput> projects, List<CertificationInput> certifications) {}
    public record ResumeDto(Long id, String fullName, String email, ResumeTemplateType templateName, String headline, String summary, String skillsCsv, String educationSummary, String achievementsSummary, List<ResumeProjectInput> projects, List<CertificationInput> certifications) {}

    public record LeaderboardEntryDto(Long userId, String fullName, String collegeName, Integer totalPoints, Integer weeklyPoints, Integer monthlyPoints, int rank) {}
    public record AchievementDto(String code, String name, String description, String badgeIcon, LocalDateTime earnedAt) {}
    public record NotificationDto(Long id, String title, String message, String category, Boolean isRead, LocalDateTime createdAt) {}
    public record AnnouncementRequest(@NotBlank String title, @NotBlank String content) {}
    public record AnnouncementDto(Long id, String title, String content, String createdBy, LocalDateTime createdAt) {}
    public record AuditLogDto(Long id, String actorUsername, String action, String entityType, String entityId, String details, String ipAddress, LocalDateTime createdAt) {}
}
