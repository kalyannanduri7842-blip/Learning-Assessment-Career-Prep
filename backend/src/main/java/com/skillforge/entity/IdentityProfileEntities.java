package com.skillforge.entity;

import com.skillforge.enums.RoleType;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

public class IdentityProfileEntities {

    @Entity(name = "RoleEntity")
    @Table(name = "roles")
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class RoleEntity {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @Enumerated(EnumType.STRING) @Column(nullable = false, unique = true, length = 40)
        private RoleType name;
        @Column(length = 255)
        private String description;
    }

    @Entity(name = "UserEntity")
    @Table(name = "users", indexes = @Index(name = "idx_sf_users_email", columnList = "email"))
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class UserEntity {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @Column(name = "full_name", nullable = false, length = 120)
        private String fullName;
        @Column(nullable = false, unique = true, length = 150)
        private String email;
        @Column(name = "password_hash", nullable = false, length = 255)
        private String passwordHash;
        @Column(nullable = false) @Builder.Default
        private Boolean active = true;
        @Column(name = "email_verified", nullable = false) @Builder.Default
        private Boolean emailVerified = true;
        @Column(name = "reset_token", length = 100)
        private String resetToken;
        @Column(name = "reset_token_expiry")
        private LocalDateTime resetTokenExpiry;
        @ManyToMany(fetch = FetchType.EAGER)
        @JoinTable(name = "user_roles", joinColumns = @JoinColumn(name = "user_id"), inverseJoinColumns = @JoinColumn(name = "role_id"))
        @Builder.Default
        private Set<RoleEntity> roles = new HashSet<>();
        @CreationTimestamp @Column(name = "created_at", nullable = false, updatable = false)
        private LocalDateTime createdAt;
        @UpdateTimestamp @Column(name = "updated_at", nullable = false)
        private LocalDateTime updatedAt;
    }

    @Entity(name = "StudentProfileEntity")
    @Table(name = "student_profiles")
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class StudentProfileEntity {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @OneToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "user_id", nullable = false, unique = true)
        private UserEntity user;
        @Column(name = "college_name", nullable = false, length = 180)
        private String collegeName;
        @Column(length = 80)
        private String degree;
        @Column(name = "graduation_year")
        private Integer graduationYear;
        @Column(name = "target_role", length = 100)
        private String targetRole;
        @Column(name = "daily_streak", nullable = false) @Builder.Default
        private Integer dailyStreak = 0;
        @Column(name = "total_points", nullable = false) @Builder.Default
        private Integer totalPoints = 0;
    }

    @Entity(name = "InstructorProfileEntity")
    @Table(name = "instructor_profiles")
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class InstructorProfileEntity {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @OneToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "user_id", nullable = false, unique = true)
        private UserEntity user;
        @Column(nullable = false, length = 150)
        private String specialization;
        @Column(name = "years_experience")
        private Integer yearsExperience;
        @Column(length = 400)
        private String bio;
    }
}
