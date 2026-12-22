package com.skillforge.service.impl;

import com.skillforge.dto.SkillForgeDtos.*;
import com.skillforge.entity.GamificationSystemEntities.LeaderboardEntity;
import com.skillforge.entity.IdentityProfileEntities.*;
import com.skillforge.enums.RoleType;
import com.skillforge.exception.SkillForgeExceptions.*;
import com.skillforge.mapper.SkillForgeMapper;
import com.skillforge.repository.SkillForgeRepositories.*;
import com.skillforge.security.JwtTokenProvider;
import com.skillforge.service.AuthService;
import com.skillforge.util.AuditHelper;
import com.skillforge.validation.AuthRateLimiter;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class AuthServiceImpl implements AuthService {
    private final AuthenticationManager authManager;
    private final UserRepo userRepo;
    private final RoleRepo roleRepo;
    private final StudentProfileRepo studentRepo;
    private final LeaderboardRepo leaderboardRepo;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;
    private final AuthRateLimiter rateLimiter;
    private final AuditHelper auditHelper;

    @Override
    public AuthResponse login(LoginRequest req, String clientIp) {
        rateLimiter.checkLimit("LOGIN:" + clientIp);
        authManager.authenticate(new UsernamePasswordAuthenticationToken(req.email(), req.password()));
        UserEntity user = userRepo.findByEmail(req.email()).orElseThrow(() -> new ResourceNotFoundException("User not found"));
        List<String> roles = user.getRoles().stream().map(r -> r.getName().name()).sorted().toList();
        String token = jwtTokenProvider.generateToken(user.getEmail(), roles);
        StudentProfileEntity sp = studentRepo.findByUserId(user.getId()).orElse(null);
        auditHelper.record("LOGIN", "USER", user.getId().toString(), "Roles=" + roles);
        return new AuthResponse(token, SkillForgeMapper.toUserDto(user, sp));
    }

    @Override
    public AuthResponse registerStudent(RegisterStudentRequest req, String clientIp) {
        rateLimiter.checkLimit("REGISTER:" + clientIp);
        if (userRepo.existsByEmail(req.email())) {
            throw new ConflictException("Account already exists for email: " + req.email());
        }
        RoleEntity studentRole = roleRepo.findByName(RoleType.STUDENT).orElseThrow(() -> new ResourceNotFoundException("STUDENT role missing"));
        UserEntity user = userRepo.save(UserEntity.builder()
            .fullName(req.fullName()).email(req.email())
            .passwordHash(passwordEncoder.encode(req.password()))
            .active(true).emailVerified(true).roles(Set.of(studentRole)).build());
        StudentProfileEntity sp = studentRepo.save(StudentProfileEntity.builder()
            .user(user).collegeName(req.collegeName()).degree(req.degree())
            .graduationYear(req.graduationYear()).targetRole(req.targetRole())
            .dailyStreak(1).totalPoints(0).build());
        leaderboardRepo.save(LeaderboardEntity.builder()
            .user(user).collegeName(req.collegeName()).totalPoints(0).weeklyPoints(0).monthlyPoints(0).build());
        String token = jwtTokenProvider.generateToken(user.getEmail(), List.of(RoleType.STUDENT.name()));
        auditHelper.record("STUDENT_REGISTER", "USER", user.getId().toString(), user.getEmail());
        return new AuthResponse(token, SkillForgeMapper.toUserDto(user, sp));
    }

    @Override
    @Transactional(readOnly = true)
    public AuthUserDto currentProfile() {
        UserEntity u = userRepo.findByEmail(auditHelper.currentUsername()).orElseThrow(() -> new ResourceNotFoundException("Profile not found"));
        return SkillForgeMapper.toUserDto(u, studentRepo.findByUserId(u.getId()).orElse(null));
    }

    @Override
    public String requestPasswordReset(String email) {
        UserEntity u = userRepo.findByEmail(email).orElseThrow(() -> new ResourceNotFoundException("User not found"));
        String tok = "SF-RST-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase();
        u.setResetToken(tok);
        u.setResetTokenExpiry(LocalDateTime.now().plusMinutes(30));
        userRepo.save(u);
        return tok;
    }

    @Override
    public void completePasswordReset(PasswordResetRequest req) {
        UserEntity u = userRepo.findByEmail(req.email()).orElseThrow(() -> new ResourceNotFoundException("User not found"));
        if (!req.token().equals(u.getResetToken()) || u.getResetTokenExpiry() == null || u.getResetTokenExpiry().isBefore(LocalDateTime.now())) {
            throw new BadRequestException("Invalid or expired password reset token");
        }
        u.setPasswordHash(passwordEncoder.encode(req.newPassword()));
        u.setResetToken(null);
        u.setResetTokenExpiry(null);
        userRepo.save(u);
    }

    @Override
    public void changePassword(ChangePasswordRequest req) {
        UserEntity u = userRepo.findByEmail(auditHelper.currentUsername()).orElseThrow(() -> new ResourceNotFoundException("User not found"));
        if (!passwordEncoder.matches(req.currentPassword(), u.getPasswordHash())) {
            throw new BadRequestException("Current password is incorrect");
        }
        u.setPasswordHash(passwordEncoder.encode(req.newPassword()));
        userRepo.save(u);
        auditHelper.record("CHANGE_PASSWORD", "USER", u.getId().toString(), "Password changed");
    }

    @Override
    @Transactional(readOnly = true)
    public List<AuthUserDto> listAllUsers() {
        return userRepo.findAll().stream()
            .map(u -> SkillForgeMapper.toUserDto(u, studentRepo.findByUserId(u.getId()).orElse(null)))
            .toList();
    }

    @Override
    public AuthUserDto toggleUserActive(Long userId, boolean active) {
        UserEntity u = userRepo.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User not found"));
        u.setActive(active);
        UserEntity saved = userRepo.save(u);
        auditHelper.record("USER_STATUS_UPDATE", "USER", userId.toString(), "active=" + active);
        return SkillForgeMapper.toUserDto(saved, studentRepo.findByUserId(userId).orElse(null));
    }
}
