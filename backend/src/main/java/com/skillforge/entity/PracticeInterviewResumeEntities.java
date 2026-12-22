package com.skillforge.entity;

import com.skillforge.entity.IdentityProfileEntities.UserEntity;
import com.skillforge.enums.DifficultyLevel;
import com.skillforge.enums.ProgrammingLanguage;
import com.skillforge.enums.ResumeTemplateType;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class PracticeInterviewResumeEntities {

    @Entity(name = "CodingProblemEntity")
    @Table(name = "coding_problems")
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class CodingProblemEntity {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @Column(name = "problem_code", nullable = false, unique = true, length = 40)
        private String problemCode;
        @Column(nullable = false, length = 180)
        private String title;
        @Enumerated(EnumType.STRING) @Column(nullable = false, length = 30)
        private ProgrammingLanguage language;
        @Enumerated(EnumType.STRING) @Column(nullable = false, length = 20)
        private DifficultyLevel difficulty;
        @Column(nullable = false, length = 80)
        private String topic;
        @Column(nullable = false, length = 1200)
        private String description;
        @Column(name = "sample_input", length = 400)
        private String sampleInput;
        @Column(name = "sample_output", length = 400)
        private String sampleOutput;
        @Column(name = "starter_code", length = 1000)
        private String starterCode;
    }

    @Entity(name = "TestCaseEntity")
    @Table(name = "test_cases")
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class TestCaseEntity {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "coding_problem_id", nullable = false)
        private CodingProblemEntity codingProblem;
        @Column(name = "input_data", nullable = false, length = 400)
        private String inputData;
        @Column(name = "expected_output", nullable = false, length = 400)
        private String expectedOutput;
        @Column(name = "is_sample", nullable = false) @Builder.Default
        private Boolean isSample = false;
    }

    @Entity(name = "CodingSubmissionEntity")
    @Table(name = "coding_submissions")
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class CodingSubmissionEntity {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "coding_problem_id", nullable = false)
        private CodingProblemEntity codingProblem;
        @ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "user_id", nullable = false)
        private UserEntity user;
        @Enumerated(EnumType.STRING) @Column(nullable = false, length = 30)
        private ProgrammingLanguage language;
        @Column(name = "source_code", nullable = false, length = 4000)
        private String sourceCode;
        @Column(nullable = false, length = 40)
        private String verdict;
        @Column(name = "passed_cases", nullable = false)
        private Integer passedCases;
        @Column(name = "total_cases", nullable = false)
        private Integer totalCases;
        @Column(name = "execution_ms", nullable = false)
        private Long executionMs;
        @CreationTimestamp @Column(name = "submitted_at", nullable = false, updatable = false)
        private LocalDateTime submittedAt;
    }

    @Entity(name = "InterviewQuestionEntity")
    @Table(name = "interview_questions")
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class InterviewQuestionEntity {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @Column(nullable = false, length = 100)
        private String topic;
        @Enumerated(EnumType.STRING) @Column(nullable = false, length = 20)
        private DifficultyLevel difficulty;
        @Column(nullable = false, length = 600)
        private String question;
        @Column(name = "model_answer", nullable = false, length = 1500)
        private String modelAnswer;
    }

    @Entity(name = "BookmarkEntity")
    @Table(name = "bookmarks", uniqueConstraints = @UniqueConstraint(name = "uk_bm_user_target", columnNames = {"user_id", "target_type", "target_id"}))
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class BookmarkEntity {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "user_id", nullable = false)
        private UserEntity user;
        @Column(name = "target_type", nullable = false, length = 40)
        private String targetType;
        @Column(name = "target_id", nullable = false)
        private Long targetId;
        @CreationTimestamp @Column(name = "created_at", nullable = false, updatable = false)
        private LocalDateTime createdAt;
    }

    @Entity(name = "StudyNoteEntity")
    @Table(name = "study_notes")
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class StudyNoteEntity {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "user_id", nullable = false)
        private UserEntity user;
        @Column(name = "interview_question_id")
        private Long interviewQuestionId;
        @Column(nullable = false, length = 180)
        private String title;
        @Column(nullable = false, length = 1500)
        private String content;
        @UpdateTimestamp @Column(name = "updated_at", nullable = false)
        private LocalDateTime updatedAt;
    }

    @Entity(name = "LearningProgressEntity")
    @Table(name = "learning_progress")
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class LearningProgressEntity {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "user_id", nullable = false)
        private UserEntity user;
        @Column(nullable = false, length = 100)
        private String topic;
        @Column(name = "completed_items", nullable = false) @Builder.Default
        private Integer completedItems = 0;
        @Column(name = "total_items", nullable = false) @Builder.Default
        private Integer totalItems = 10;
        @Column(name = "minutes_spent", nullable = false) @Builder.Default
        private Integer minutesSpent = 0;
    }

    @Entity(name = "RevisionScheduleEntity")
    @Table(name = "revision_schedules")
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class RevisionScheduleEntity {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "user_id", nullable = false)
        private UserEntity user;
        @ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "interview_question_id", nullable = false)
        private InterviewQuestionEntity interviewQuestion;
        @Column(name = "next_review_date", nullable = false)
        private LocalDate nextReviewDate;
        @Column(name = "interval_days", nullable = false) @Builder.Default
        private Integer intervalDays = 3;
    }

    @Entity(name = "ResumeEntity")
    @Table(name = "resumes")
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class ResumeEntity {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @OneToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "user_id", nullable = false, unique = true)
        private UserEntity user;
        @Enumerated(EnumType.STRING) @Column(name = "template_name", nullable = false, length = 40)
        @Builder.Default
        private ResumeTemplateType templateName = ResumeTemplateType.ATS_PRO;
        @Column(length = 200)
        private String headline;
        @Column(length = 1000)
        private String summary;
        @Column(name = "skills_csv", length = 600)
        private String skillsCsv;
        @Column(name = "education_summary", length = 500)
        private String educationSummary;
        @Column(name = "achievements_summary", length = 600)
        private String achievementsSummary;
        @UpdateTimestamp @Column(name = "updated_at", nullable = false)
        private LocalDateTime updatedAt;
    }

    @Entity(name = "ResumeProjectEntity")
    @Table(name = "resume_projects")
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class ResumeProjectEntity {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "resume_id", nullable = false)
        private ResumeEntity resume;
        @Column(nullable = false, length = 180)
        private String title;
        @Column(name = "tech_stack", length = 200)
        private String techStack;
        @Column(length = 600)
        private String description;
    }

    @Entity(name = "CertificationEntity")
    @Table(name = "certifications")
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class CertificationEntity {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "resume_id", nullable = false)
        private ResumeEntity resume;
        @Column(nullable = false, length = 180)
        private String title;
        @Column(nullable = false, length = 150)
        private String issuer;
        @Column(name = "issue_date")
        private LocalDate issueDate;
    }
}
