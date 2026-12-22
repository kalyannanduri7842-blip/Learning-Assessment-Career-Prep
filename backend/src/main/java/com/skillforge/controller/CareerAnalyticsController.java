package com.skillforge.controller;

import com.skillforge.dto.SkillForgeDtos.*;
import com.skillforge.service.CareerPrepAndAnalyticsService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class CareerAnalyticsController {
    private final CareerPrepAndAnalyticsService service;

    @GetMapping("/interview/questions")
    public ApiResponse<List<InterviewQuestionDto>> interviewQuestions(@RequestParam(required = false) String topic) {
        return ApiResponse.ok(service.listInterviewQuestions(topic));
    }

    @PostMapping("/bookmarks")
    public ApiResponse<Void> toggleBookmark(@RequestParam String targetType, @RequestParam Long targetId) {
        service.toggleBookmark(targetType, targetId);
        return ApiResponse.ok("Bookmark updated", null);
    }

    @GetMapping("/notes")
    public ApiResponse<List<StudyNoteDto>> listNotes() {
        return ApiResponse.ok(service.listMyNotes());
    }

    @PostMapping("/notes")
    public ResponseEntity<ApiResponse<StudyNoteDto>> createNote(@Valid @RequestBody StudyNoteRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok("Note saved", service.createNote(req)));
    }

    @GetMapping("/revisions")
    public ApiResponse<List<RevisionScheduleDto>> listRevisions() {
        return ApiResponse.ok(service.listMyRevisions());
    }

    @PostMapping("/revisions")
    public ResponseEntity<ApiResponse<RevisionScheduleDto>> scheduleRevision(@RequestParam Long interviewQuestionId, @RequestParam(defaultValue = "3") int intervalDays) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok("Spaced repetition scheduled", service.scheduleRevision(interviewQuestionId, intervalDays)));
    }

    @GetMapping("/resumes/me")
    public ApiResponse<ResumeDto> myResume() {
        return ApiResponse.ok(service.getMyResume());
    }

    @PutMapping("/resumes/me")
    public ApiResponse<ResumeDto> saveResume(@Valid @RequestBody ResumeSaveRequest req) {
        return ApiResponse.ok("Resume & portfolio saved", service.saveMyResume(req));
    }

    @GetMapping("/leaderboard")
    public ApiResponse<List<LeaderboardEntryDto>> leaderboard(@RequestParam(defaultValue = "GLOBAL") String period, @RequestParam(required = false) String college) {
        return ApiResponse.ok(service.getLeaderboard(period, college));
    }

    @GetMapping("/achievements/me")
    public ApiResponse<List<AchievementDto>> myAchievements() {
        return ApiResponse.ok(service.listMyAchievements());
    }

    @GetMapping("/notifications/me")
    public ApiResponse<List<NotificationDto>> myNotifications() {
        return ApiResponse.ok(service.listMyNotifications());
    }

    @PatchMapping("/notifications/{id}/read")
    public ApiResponse<Void> markRead(@PathVariable Long id) {
        service.markNotificationRead(id);
        return ApiResponse.ok("Notification read", null);
    }

    @GetMapping("/announcements")
    public ApiResponse<List<AnnouncementDto>> announcements() {
        return ApiResponse.ok(service.listAnnouncements());
    }

    @PostMapping("/announcements")
    @PreAuthorize("hasAnyRole('ADMIN','PLACEMENT_COORDINATOR','INSTRUCTOR')")
    public ResponseEntity<ApiResponse<AnnouncementDto>> createAnnouncement(@Valid @RequestBody AnnouncementRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok("Announcement posted", service.createAnnouncement(req)));
    }

    @GetMapping("/analytics/dashboard")
    public ApiResponse<Map<String, Object>> analyticsDashboard() {
        return ApiResponse.ok(service.buildAnalyticsDashboard());
    }

    @GetMapping("/audit-logs")
    @PreAuthorize("hasRole('ADMIN')")
    public ApiResponse<List<AuditLogDto>> auditLogs() {
        return ApiResponse.ok(service.listAuditLogs());
    }
}
