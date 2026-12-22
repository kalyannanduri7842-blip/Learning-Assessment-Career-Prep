package com.skillforge.entity;

import com.skillforge.entity.IdentityProfileEntities.UserEntity;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

public class GamificationSystemEntities {

    @Entity(name = "LeaderboardEntity")
    @Table(name = "leaderboards")
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class LeaderboardEntity {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @OneToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "user_id", nullable = false, unique = true)
        private UserEntity user;
        @Column(name = "college_name", nullable = false, length = 180)
        private String collegeName;
        @Column(name = "total_points", nullable = false) @Builder.Default
        private Integer totalPoints = 0;
        @Column(name = "weekly_points", nullable = false) @Builder.Default
        private Integer weeklyPoints = 0;
        @Column(name = "monthly_points", nullable = false) @Builder.Default
        private Integer monthlyPoints = 0;
    }

    @Entity(name = "PointLedgerEntity")
    @Table(name = "point_ledger", uniqueConstraints = @UniqueConstraint(name = "uk_pts_dedup", columnNames = {"user_id", "source_type", "source_entity_id"}))
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class PointLedgerEntity {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "user_id", nullable = false)
        private UserEntity user;
        @Column(name = "source_type", nullable = false, length = 40)
        private String sourceType;
        @Column(name = "source_entity_id", nullable = false)
        private Long sourceEntityId;
        @Column(name = "points_awarded", nullable = false)
        private Integer pointsAwarded;
        @CreationTimestamp @Column(name = "awarded_at", nullable = false, updatable = false)
        private LocalDateTime awardedAt;
    }

    @Entity(name = "AchievementEntity")
    @Table(name = "achievements")
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class AchievementEntity {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @Column(nullable = false, unique = true, length = 40)
        private String code;
        @Column(nullable = false, length = 120)
        private String name;
        @Column(nullable = false, length = 300)
        private String description;
        @Column(name = "badge_icon", nullable = false, length = 40)
        private String badgeIcon;
    }

    @Entity(name = "UserAchievementEntity")
    @Table(name = "user_achievements")
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class UserAchievementEntity {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "user_id", nullable = false)
        private UserEntity user;
        @ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "achievement_id", nullable = false)
        private AchievementEntity achievement;
        @CreationTimestamp @Column(name = "earned_at", nullable = false, updatable = false)
        private LocalDateTime earnedAt;
    }

    @Entity(name = "NotificationEntity")
    @Table(name = "notifications")
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class NotificationEntity {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "user_id", nullable = false)
        private UserEntity user;
        @Column(nullable = false, length = 180)
        private String title;
        @Column(nullable = false, length = 400)
        private String message;
        @Column(nullable = false, length = 40)
        private String category;
        @Column(name = "is_read", nullable = false) @Builder.Default
        private Boolean isRead = false;
        @CreationTimestamp @Column(name = "created_at", nullable = false, updatable = false)
        private LocalDateTime createdAt;
    }

    @Entity(name = "AnnouncementEntity")
    @Table(name = "announcements")
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class AnnouncementEntity {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @Column(nullable = false, length = 180)
        private String title;
        @Column(nullable = false, length = 600)
        private String content;
        @Column(name = "created_by", nullable = false, length = 150)
        private String createdBy;
        @CreationTimestamp @Column(name = "created_at", nullable = false, updatable = false)
        private LocalDateTime createdAt;
    }

    @Entity(name = "AuditLogEntity")
    @Table(name = "audit_logs")
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class AuditLogEntity {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @Column(name = "actor_username", nullable = false, length = 150)
        private String actorUsername;
        @Column(nullable = false, length = 80)
        private String action;
        @Column(name = "entity_type", nullable = false, length = 80)
        private String entityType;
        @Column(name = "entity_id", length = 80)
        private String entityId;
        @Column(length = 400)
        private String details;
        @Column(name = "ip_address", length = 64)
        private String ipAddress;
        @CreationTimestamp @Column(name = "created_at", nullable = false, updatable = false)
        private LocalDateTime createdAt;
    }
}
