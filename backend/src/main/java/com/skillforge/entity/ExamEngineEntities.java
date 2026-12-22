package com.skillforge.entity;

import com.skillforge.entity.IdentityProfileEntities.UserEntity;
import com.skillforge.enums.AttemptStatus;
import com.skillforge.enums.DifficultyLevel;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class ExamEngineEntities {

    @Entity(name = "QuestionCategoryEntity")
    @Table(name = "question_categories")
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class QuestionCategoryEntity {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @Column(nullable = false, unique = true, length = 40)
        private String code;
        @Column(nullable = false, length = 120)
        private String name;
        @Column(name = "domain_type", nullable = false, length = 40)
        private String domainType;
    }

    @Entity(name = "QuestionEntity")
    @Table(name = "questions")
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class QuestionEntity {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "category_id", nullable = false)
        private QuestionCategoryEntity category;
        @Column(nullable = false, length = 800)
        private String prompt;
        @Column(name = "option_a", nullable = false, length = 300)
        private String optionA;
        @Column(name = "option_b", nullable = false, length = 300)
        private String optionB;
        @Column(name = "option_c", nullable = false, length = 300)
        private String optionC;
        @Column(name = "option_d", nullable = false, length = 300)
        private String optionD;
        @Column(name = "correct_option", nullable = false, length = 5)
        private String correctOption;
        @Column(length = 600)
        private String explanation;
        @Enumerated(EnumType.STRING) @Column(nullable = false, length = 20)
        private DifficultyLevel difficulty;
        @Column(name = "created_by", length = 150)
        private String createdBy;
    }

    @Entity(name = "ExaminationEntity")
    @Table(name = "examinations")
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class ExaminationEntity {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @Column(name = "exam_code", nullable = false, unique = true, length = 40)
        private String examCode;
        @Column(nullable = false, length = 180)
        private String title;
        @ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "category_id", nullable = false)
        private QuestionCategoryEntity category;
        @Column(name = "duration_minutes", nullable = false)
        private Integer durationMinutes;
        @Column(name = "marks_per_question", nullable = false, precision = 6, scale = 2)
        private BigDecimal marksPerQuestion;
        @Column(name = "negative_mark_per_wrong", nullable = false, precision = 6, scale = 2)
        @Builder.Default
        private BigDecimal negativeMarkPerWrong = BigDecimal.ZERO;
        @Column(name = "randomize_questions", nullable = false) @Builder.Default
        private Boolean randomizeQuestions = true;
        @Column(nullable = false) @Builder.Default
        private Boolean published = true;
        @Column(name = "created_by", length = 150)
        private String createdBy;
        @CreationTimestamp @Column(name = "created_at", nullable = false, updatable = false)
        private LocalDateTime createdAt;
    }

    @Entity(name = "ExamSectionEntity")
    @Table(name = "exam_sections")
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class ExamSectionEntity {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "examination_id", nullable = false)
        private ExaminationEntity examination;
        @Column(nullable = false, length = 120)
        private String title;
        @Column(name = "section_order", nullable = false)
        private Integer sectionOrder;
    }

    @Entity(name = "ExamQuestionEntity")
    @Table(name = "exam_questions")
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class ExamQuestionEntity {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "examination_id", nullable = false)
        private ExaminationEntity examination;
        @ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "question_id", nullable = false)
        private QuestionEntity question;
        @ManyToOne(fetch = FetchType.EAGER) @JoinColumn(name = "section_id")
        private ExamSectionEntity section;
    }

    @Entity(name = "ExamAttemptEntity")
    @Table(name = "exam_attempts")
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class ExamAttemptEntity {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "examination_id", nullable = false)
        private ExaminationEntity examination;
        @ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "user_id", nullable = false)
        private UserEntity user;
        @Column(name = "started_at", nullable = false)
        private LocalDateTime startedAt;
        @Column(name = "expires_at", nullable = false)
        private LocalDateTime expiresAt;
        @Column(name = "submitted_at")
        private LocalDateTime submittedAt;
        @Enumerated(EnumType.STRING) @Column(nullable = false, length = 30)
        @Builder.Default
        private AttemptStatus status = AttemptStatus.IN_PROGRESS;
    }

    @Entity(name = "StudentAnswerEntity")
    @Table(name = "student_answers")
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class StudentAnswerEntity {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "attempt_id", nullable = false)
        private ExamAttemptEntity attempt;
        @ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "question_id", nullable = false)
        private QuestionEntity question;
        @Column(name = "selected_option", length = 5)
        private String selectedOption;
        @Column(name = "marked_for_review", nullable = false) @Builder.Default
        private Boolean markedForReview = false;
    }

    @Entity(name = "ExamResultEntity")
    @Table(name = "exam_results")
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class ExamResultEntity {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @OneToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "attempt_id", nullable = false, unique = true)
        private ExamAttemptEntity attempt;
        @Column(name = "total_questions", nullable = false)
        private Integer totalQuestions;
        @Column(name = "correct_count", nullable = false)
        private Integer correctCount;
        @Column(name = "wrong_count", nullable = false)
        private Integer wrongCount;
        @Column(nullable = false, precision = 8, scale = 2)
        private BigDecimal score;
        @Column(name = "max_score", nullable = false, precision = 8, scale = 2)
        private BigDecimal maxScore;
        @Column(name = "accuracy_percent", nullable = false, precision = 5, scale = 2)
        private BigDecimal accuracyPercent;
        @CreationTimestamp @Column(name = "evaluated_at", nullable = false, updatable = false)
        private LocalDateTime evaluatedAt;
    }
}
