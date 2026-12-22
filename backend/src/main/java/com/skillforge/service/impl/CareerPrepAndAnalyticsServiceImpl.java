package com.skillforge.service.impl;

import com.skillforge.dto.SkillForgeDtos.*;
import com.skillforge.entity.ExamEngineEntities.ExamResultEntity;
import com.skillforge.entity.GamificationSystemEntities.*;
import com.skillforge.entity.IdentityProfileEntities.*;
import com.skillforge.entity.PracticeInterviewResumeEntities.*;
import com.skillforge.enums.ResumeTemplateType;
import com.skillforge.exception.SkillForgeExceptions.ResourceNotFoundException;
import com.skillforge.mapper.SkillForgeMapper;
import com.skillforge.repository.SkillForgeRepositories.*;
import com.skillforge.service.CareerPrepAndAnalyticsService;
import com.skillforge.util.AuditHelper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class CareerPrepAndAnalyticsServiceImpl implements CareerPrepAndAnalyticsService {
    private final InterviewQuestionRepo iqRepo;
    private final BookmarkRepo bookmarkRepo;
    private final StudyNoteRepo noteRepo;
    private final RevisionScheduleRepo revRepo;
    private final ResumeRepo resumeRepo;
    private final ResumeProjectRepo projectRepo;
    private final CertificationRepo certRepo;
    private final LeaderboardRepo leaderboardRepo;
    private final UserAchievementRepo userAchRepo;
    private final NotificationRepo notifRepo;
    private final AnnouncementRepo annRepo;
    private final AuditLogRepo auditLogRepo;
    private final UserRepo userRepo;
    private final ExamResultRepo resultRepo;
    private final CodingSubmissionRepo subRepo;
    private final LearningProgressRepo progressRepo;
    private final StudentProfileRepo studentRepo;
    private final AuditHelper auditHelper;

    private UserEntity currentUser() {
        return userRepo.findByEmail(auditHelper.currentUsername())
            .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }

    @Override
    @Transactional(readOnly = true)
    public List<InterviewQuestionDto> listInterviewQuestions(String topic) {
        UserEntity u = currentUser();
        Set<Long> bms = bookmarkRepo.findByUserId(u.getId()).stream()
            .filter(b -> "INTERVIEW".equals(b.getTargetType())).map(BookmarkEntity::getTargetId).collect(Collectors.toSet());
        List<InterviewQuestionEntity> list = (topic != null && !topic.isBlank()) ? iqRepo.findByTopicIgnoreCase(topic) : iqRepo.findAll();
        return list.stream().map(q -> new InterviewQuestionDto(q.getId(), q.getTopic(), q.getDifficulty(), q.getQuestion(), q.getModelAnswer(), bms.contains(q.getId()))).toList();
    }

    @Override
    public void toggleBookmark(String targetType, Long targetId) {
        UserEntity u = currentUser();
        Optional<BookmarkEntity> existing = bookmarkRepo.findByUserIdAndTargetTypeAndTargetId(u.getId(), targetType, targetId);
        if (existing.isPresent()) bookmarkRepo.delete(existing.get());
        else bookmarkRepo.save(BookmarkEntity.builder().user(u).targetType(targetType).targetId(targetId).build());
    }

    @Override
    @Transactional(readOnly = true)
    public List<StudyNoteDto> listMyNotes() {
        return noteRepo.findByUserIdOrderByUpdatedAtDesc(currentUser().getId()).stream()
            .map(n -> new StudyNoteDto(n.getId(), n.getInterviewQuestionId(), n.getTitle(), n.getContent(), n.getUpdatedAt())).toList();
    }

    @Override
    public StudyNoteDto createNote(StudyNoteRequest req) {
        StudyNoteEntity n = noteRepo.save(StudyNoteEntity.builder()
            .user(currentUser()).interviewQuestionId(req.interviewQuestionId())
            .title(req.title()).content(req.content()).build());
        return new StudyNoteDto(n.getId(), n.getInterviewQuestionId(), n.getTitle(), n.getContent(), n.getUpdatedAt());
    }

    @Override
    @Transactional(readOnly = true)
    public List<RevisionScheduleDto> listMyRevisions() {
        return revRepo.findByUserIdOrderByNextReviewDateAsc(currentUser().getId()).stream()
            .map(r -> new RevisionScheduleDto(r.getId(), r.getInterviewQuestion().getId(), r.getInterviewQuestion().getTopic(), r.getInterviewQuestion().getQuestion(), r.getNextReviewDate(), r.getIntervalDays())).toList();
    }

    @Override
    public RevisionScheduleDto scheduleRevision(Long interviewQuestionId, int intervalDays) {
        InterviewQuestionEntity iq = iqRepo.findById(interviewQuestionId).orElseThrow(() -> new ResourceNotFoundException("Interview question not found"));
        RevisionScheduleEntity r = revRepo.save(RevisionScheduleEntity.builder()
            .user(currentUser()).interviewQuestion(iq)
            .nextReviewDate(LocalDate.now().plusDays(Math.max(1, intervalDays)))
            .intervalDays(Math.max(1, intervalDays)).build());
        return new RevisionScheduleDto(r.getId(), iq.getId(), iq.getTopic(), iq.getQuestion(), r.getNextReviewDate(), r.getIntervalDays());
    }

    @Override
    @Transactional(readOnly = true)
    public ResumeDto getMyResume() {
        UserEntity u = currentUser();
        ResumeEntity res = resumeRepo.findByUserId(u.getId()).orElse(null);
        if (res == null) {
            return new ResumeDto(null, u.getFullName(), u.getEmail(), ResumeTemplateType.ATS_PRO, "", "", "", "", "", List.of(), List.of());
        }
        List<ResumeProjectInput> projs = projectRepo.findByResumeId(res.getId()).stream()
            .map(p -> new ResumeProjectInput(p.getTitle(), p.getTechStack(), p.getDescription())).toList();
        List<CertificationInput> certs = certRepo.findByResumeId(res.getId()).stream()
            .map(c -> new CertificationInput(c.getTitle(), c.getIssuer(), c.getIssueDate())).toList();
        return new ResumeDto(res.getId(), u.getFullName(), u.getEmail(), res.getTemplateName(), res.getHeadline(), res.getSummary(), res.getSkillsCsv(), res.getEducationSummary(), res.getAchievementsSummary(), projs, certs);
    }

    @Override
    public ResumeDto saveMyResume(ResumeSaveRequest req) {
        UserEntity u = currentUser();
        ResumeEntity res = resumeRepo.findByUserId(u.getId()).orElse(ResumeEntity.builder().user(u).build());
        res.setTemplateName(req.templateName());
        res.setHeadline(req.headline());
        res.setSummary(req.summary());
        res.setSkillsCsv(req.skillsCsv());
        res.setEducationSummary(req.educationSummary());
        res.setAchievementsSummary(req.achievementsSummary());
        ResumeEntity saved = resumeRepo.save(res);

        projectRepo.deleteAll(projectRepo.findByResumeId(saved.getId()));
        if (req.projects() != null) {
            for (ResumeProjectInput p : req.projects()) {
                projectRepo.save(ResumeProjectEntity.builder().resume(saved).title(p.title()).techStack(p.techStack()).description(p.description()).build());
            }
        }
        certRepo.deleteAll(certRepo.findByResumeId(saved.getId()));
        if (req.certifications() != null) {
            for (CertificationInput c : req.certifications()) {
                certRepo.save(CertificationEntity.builder().resume(saved).title(c.title()).issuer(c.issuer()).issueDate(c.issueDate()).build());
            }
        }
        auditHelper.record("UPDATE_RESUME", "RESUME", saved.getId().toString(), "Template=" + req.templateName());
        return getMyResume();
    }

    @Override
    @Transactional(readOnly = true)
    public List<LeaderboardEntryDto> getLeaderboard(String period, String collegeFilter) {
        List<LeaderboardEntity> list = switch (period == null ? "GLOBAL" : period.toUpperCase()) {
            case "WEEKLY" -> leaderboardRepo.findAllByOrderByWeeklyPointsDesc();
            case "MONTHLY" -> leaderboardRepo.findAllByOrderByMonthlyPointsDesc();
            default -> leaderboardRepo.findAllByOrderByTotalPointsDesc();
        };
        AtomicInteger rank = new AtomicInteger(1);
        return list.stream()
            .filter(l -> collegeFilter == null || collegeFilter.isBlank() || l.getCollegeName().toLowerCase().contains(collegeFilter.toLowerCase()))
            .map(l -> new LeaderboardEntryDto(l.getUser().getId(), l.getUser().getFullName(), l.getCollegeName(), l.getTotalPoints(), l.getWeeklyPoints(), l.getMonthlyPoints(), rank.getAndIncrement()))
            .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<AchievementDto> listMyAchievements() {
        return userAchRepo.findByUserId(currentUser().getId()).stream()
            .map(ua -> new AchievementDto(ua.getAchievement().getCode(), ua.getAchievement().getName(), ua.getAchievement().getDescription(), ua.getAchievement().getBadgeIcon(), ua.getEarnedAt())).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<NotificationDto> listMyNotifications() {
        return notifRepo.findByUserIdOrderByCreatedAtDesc(currentUser().getId()).stream()
            .map(SkillForgeMapper::toNotificationDto).toList();
    }

    @Override
    public void markNotificationRead(Long id) {
        NotificationEntity n = notifRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Notification not found"));
        n.setIsRead(true);
        notifRepo.save(n);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AnnouncementDto> listAnnouncements() {
        return annRepo.findAllByOrderByCreatedAtDesc().stream().map(SkillForgeMapper::toAnnouncementDto).toList();
    }

    @Override
    public AnnouncementDto createAnnouncement(AnnouncementRequest req) {
        AnnouncementEntity saved = annRepo.save(AnnouncementEntity.builder()
            .title(req.title()).content(req.content()).createdBy(auditHelper.currentUsername()).build());
        auditHelper.record("CREATE_ANNOUNCEMENT", "ANNOUNCEMENT", saved.getId().toString(), req.title());
        return SkillForgeMapper.toAnnouncementDto(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AuditLogDto> listAuditLogs() {
        return auditLogRepo.findTop150ByOrderByCreatedAtDesc().stream().map(SkillForgeMapper::toAuditDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Map<String, Object> buildAnalyticsDashboard() {
        UserEntity u = currentUser();
        List<ExamResultEntity> myResults = resultRepo.findByAttemptUserId(u.getId());
        if (myResults.isEmpty()) myResults = resultRepo.findAll();

        BigDecimal avgScore = myResults.isEmpty() ? BigDecimal.ZERO
            : myResults.stream().map(ExamResultEntity::getScore).reduce(BigDecimal.ZERO, BigDecimal::add)
                .divide(BigDecimal.valueOf(myResults.size()), 2, RoundingMode.HALF_UP);
        BigDecimal maxScore = myResults.stream().map(ExamResultEntity::getScore).max(BigDecimal::compareTo).orElse(BigDecimal.ZERO);
        BigDecimal avgAcc = myResults.isEmpty() ? BigDecimal.ZERO
            : myResults.stream().map(ExamResultEntity::getAccuracyPercent).reduce(BigDecimal.ZERO, BigDecimal::add)
                .divide(BigDecimal.valueOf(myResults.size()), 2, RoundingMode.HALF_UP);

        long solvedCoding = subRepo.findByUserIdOrderBySubmittedAtDesc(u.getId()).stream()
            .filter(s -> "ACCEPTED".equals(s.getVerdict())).map(s -> s.getCodingProblem().getId()).distinct().count();
        StudentProfileEntity sp = studentRepo.findByUserId(u.getId()).orElse(null);

        List<LearningProgressEntity> progress = progressRepo.findByUserId(u.getId());
        if (progress.isEmpty()) progress = progressRepo.findAll();
        List<Map<String, Object>> topicPerf = progress.stream()
            .collect(Collectors.toMap(LearningProgressEntity::getTopic,
                lp -> Map.<String, Object>of("topic", lp.getTopic(), "pct", Math.min(100, (lp.getCompletedItems() * 100) / Math.max(1, lp.getTotalItems())), "minutes", lp.getMinutesSpent()),
                (a, b) -> a))
            .values().stream().toList();

        List<String> strongTopics = topicPerf.stream().filter(m -> ((Integer) m.get("pct")) >= 70).map(m -> String.valueOf(m.get("topic"))).toList();
        List<String> weakTopics = topicPerf.stream().filter(m -> ((Integer) m.get("pct")) < 70).map(m -> String.valueOf(m.get("topic"))).toList();

        Map<String, Object> kpis = new LinkedHashMap<>();
        kpis.put("testsAttempted", myResults.size());
        kpis.put("averageScore", avgScore);
        kpis.put("highestScore", maxScore);
        kpis.put("accuracyPercent", avgAcc);
        kpis.put("codingSolved", solvedCoding);
        kpis.put("totalPoints", sp != null ? sp.getTotalPoints() : 0);
        kpis.put("dailyStreak", sp != null ? sp.getDailyStreak() : 0);
        kpis.put("totalStudents", studentRepo.count());
        kpis.put("strongTopics", strongTopics);
        kpis.put("weakTopics", weakTopics);

        Map<String, Object> out = new LinkedHashMap<>();
        out.put("kpis", kpis);
        out.put("topicPerformance", topicPerf);
        out.put("recentResults", myResults.stream().limit(8).map(r -> Map.<String, Object>of(
            "exam", r.getAttempt().getExamination().getTitle(),
            "score", r.getScore(),
            "accuracy", r.getAccuracyPercent()
        )).toList());
        return out;
    }
}
