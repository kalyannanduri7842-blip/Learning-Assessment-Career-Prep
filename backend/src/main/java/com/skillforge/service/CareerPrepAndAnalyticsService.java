package com.skillforge.service;

import com.skillforge.dto.SkillForgeDtos.*;
import java.util.List;
import java.util.Map;

public interface CareerPrepAndAnalyticsService {
    List<InterviewQuestionDto> listInterviewQuestions(String topic);
    void toggleBookmark(String targetType, Long targetId);
    List<StudyNoteDto> listMyNotes();
    StudyNoteDto createNote(StudyNoteRequest request);
    List<RevisionScheduleDto> listMyRevisions();
    RevisionScheduleDto scheduleRevision(Long interviewQuestionId, int intervalDays);
    ResumeDto getMyResume();
    ResumeDto saveMyResume(ResumeSaveRequest request);
    List<LeaderboardEntryDto> getLeaderboard(String period, String collegeFilter);
    List<AchievementDto> listMyAchievements();
    List<NotificationDto> listMyNotifications();
    void markNotificationRead(Long id);
    List<AnnouncementDto> listAnnouncements();
    AnnouncementDto createAnnouncement(AnnouncementRequest request);
    List<AuditLogDto> listAuditLogs();
    Map<String, Object> buildAnalyticsDashboard();
}
