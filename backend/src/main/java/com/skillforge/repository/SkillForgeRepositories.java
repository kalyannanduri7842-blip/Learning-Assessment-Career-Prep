package com.skillforge.repository;

import com.skillforge.entity.ExamEngineEntities.*;
import com.skillforge.entity.GamificationSystemEntities.*;
import com.skillforge.entity.IdentityProfileEntities.*;
import com.skillforge.entity.PracticeInterviewResumeEntities.*;
import com.skillforge.enums.RoleType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public class SkillForgeRepositories {
    public interface RoleRepo extends JpaRepository<RoleEntity, Long> {
        Optional<RoleEntity> findByName(RoleType name);
    }
    public interface UserRepo extends JpaRepository<UserEntity, Long> {
        Optional<UserEntity> findByEmail(String email);
        boolean existsByEmail(String email);
    }
    public interface StudentProfileRepo extends JpaRepository<StudentProfileEntity, Long> {
        Optional<StudentProfileEntity> findByUserId(Long userId);
    }
    public interface InstructorProfileRepo extends JpaRepository<InstructorProfileEntity, Long> {
        Optional<InstructorProfileEntity> findByUserId(Long userId);
    }
    public interface QuestionCategoryRepo extends JpaRepository<QuestionCategoryEntity, Long> {
        boolean existsByCode(String code);
    }
    public interface QuestionRepo extends JpaRepository<QuestionEntity, Long> {
        List<QuestionEntity> findByCategoryId(Long categoryId);
    }
    public interface ExaminationRepo extends JpaRepository<ExaminationEntity, Long> {
        boolean existsByExamCode(String examCode);
    }
    public interface ExamSectionRepo extends JpaRepository<ExamSectionEntity, Long> {}
    public interface ExamQuestionRepo extends JpaRepository<ExamQuestionEntity, Long> {
        List<ExamQuestionEntity> findByExaminationId(Long examId);
    }
    public interface ExamAttemptRepo extends JpaRepository<ExamAttemptEntity, Long> {
        List<ExamAttemptEntity> findByUserIdOrderByStartedAtDesc(Long userId);
    }
    public interface StudentAnswerRepo extends JpaRepository<StudentAnswerEntity, Long> {
        List<StudentAnswerEntity> findByAttemptId(Long attemptId);
        Optional<StudentAnswerEntity> findByAttemptIdAndQuestionId(Long attemptId, Long questionId);
    }
    public interface ExamResultRepo extends JpaRepository<ExamResultEntity, Long> {
        Optional<ExamResultEntity> findByAttemptId(Long attemptId);
        List<ExamResultEntity> findByAttemptUserId(Long userId);
    }
    public interface CodingProblemRepo extends JpaRepository<CodingProblemEntity, Long> {
        Page<CodingProblemEntity> findAll(Pageable pageable);
    }
    public interface TestCaseRepo extends JpaRepository<TestCaseEntity, Long> {
        List<TestCaseEntity> findByCodingProblemId(Long problemId);
    }
    public interface CodingSubmissionRepo extends JpaRepository<CodingSubmissionEntity, Long> {
        List<CodingSubmissionEntity> findByUserIdOrderBySubmittedAtDesc(Long userId);
    }
    public interface InterviewQuestionRepo extends JpaRepository<InterviewQuestionEntity, Long> {
        List<InterviewQuestionEntity> findByTopicIgnoreCase(String topic);
    }
    public interface BookmarkRepo extends JpaRepository<BookmarkEntity, Long> {
        List<BookmarkEntity> findByUserId(Long userId);
        Optional<BookmarkEntity> findByUserIdAndTargetTypeAndTargetId(Long userId, String type, Long id);
    }
    public interface StudyNoteRepo extends JpaRepository<StudyNoteEntity, Long> {
        List<StudyNoteEntity> findByUserIdOrderByUpdatedAtDesc(Long userId);
    }
    public interface LearningProgressRepo extends JpaRepository<LearningProgressEntity, Long> {
        List<LearningProgressEntity> findByUserId(Long userId);
    }
    public interface RevisionScheduleRepo extends JpaRepository<RevisionScheduleEntity, Long> {
        List<RevisionScheduleEntity> findByUserIdOrderByNextReviewDateAsc(Long userId);
    }
    public interface ResumeRepo extends JpaRepository<ResumeEntity, Long> {
        Optional<ResumeEntity> findByUserId(Long userId);
    }
    public interface ResumeProjectRepo extends JpaRepository<ResumeProjectEntity, Long> {
        List<ResumeProjectEntity> findByResumeId(Long resumeId);
    }
    public interface CertificationRepo extends JpaRepository<CertificationEntity, Long> {
        List<CertificationEntity> findByResumeId(Long resumeId);
    }
    public interface LeaderboardRepo extends JpaRepository<LeaderboardEntity, Long> {
        Optional<LeaderboardEntity> findByUserId(Long userId);
        List<LeaderboardEntity> findAllByOrderByTotalPointsDesc();
        List<LeaderboardEntity> findAllByOrderByWeeklyPointsDesc();
        List<LeaderboardEntity> findAllByOrderByMonthlyPointsDesc();
    }
    public interface PointLedgerRepo extends JpaRepository<PointLedgerEntity, Long> {
        boolean existsByUserIdAndSourceTypeAndSourceEntityId(Long userId, String sourceType, Long sourceEntityId);
    }
    public interface AchievementRepo extends JpaRepository<AchievementEntity, Long> {}
    public interface UserAchievementRepo extends JpaRepository<UserAchievementEntity, Long> {
        List<UserAchievementEntity> findByUserId(Long userId);
    }
    public interface NotificationRepo extends JpaRepository<NotificationEntity, Long> {
        List<NotificationEntity> findByUserIdOrderByCreatedAtDesc(Long userId);
    }
    public interface AnnouncementRepo extends JpaRepository<AnnouncementEntity, Long> {
        List<AnnouncementEntity> findAllByOrderByCreatedAtDesc();
    }
    public interface AuditLogRepo extends JpaRepository<AuditLogEntity, Long> {
        List<AuditLogEntity> findTop150ByOrderByCreatedAtDesc();
    }
}
