package com.skillforge.controller;

import com.skillforge.dto.SkillForgeDtos.*;
import com.skillforge.service.AuthService;
import jakarta.servlet.http.HttpServletRequest;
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
public class AuthController {
    private final AuthService authService;

    @GetMapping("/health")
    public Map<String, Object> health() {
        return Map.of("success", true, "status", "UP", "service", "SkillForge Enterprise Career & Assessment API");
    }

    @PostMapping("/auth/login")
    public ApiResponse<AuthResponse> login(@Valid @RequestBody LoginRequest req, HttpServletRequest httpReq) {
        return ApiResponse.ok("Authenticated", authService.login(req, httpReq.getRemoteAddr()));
    }

    @PostMapping("/auth/register")
    public ResponseEntity<ApiResponse<AuthResponse>> register(@Valid @RequestBody RegisterStudentRequest req, HttpServletRequest httpReq) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok("Student account registered", authService.registerStudent(req, httpReq.getRemoteAddr())));
    }

    @GetMapping("/auth/me")
    public ApiResponse<AuthUserDto> me() {
        return ApiResponse.ok(authService.currentProfile());
    }

    @PostMapping("/auth/password-reset-request")
    public ApiResponse<String> resetReq(@RequestParam String email) {
        return ApiResponse.ok("Reset token issued", authService.requestPasswordReset(email));
    }

    @PostMapping("/auth/password-reset")
    public ApiResponse<Void> resetComplete(@Valid @RequestBody PasswordResetRequest req) {
        authService.completePasswordReset(req);
        return ApiResponse.ok("Password reset complete", null);
    }

    @PostMapping("/auth/change-password")
    public ApiResponse<Void> changePassword(@Valid @RequestBody ChangePasswordRequest req) {
        authService.changePassword(req);
        return ApiResponse.ok("Password updated", null);
    }

    @GetMapping("/users")
    @PreAuthorize("hasAnyRole('ADMIN','PLACEMENT_COORDINATOR')")
    public ApiResponse<List<AuthUserDto>> listUsers() {
        return ApiResponse.ok(authService.listAllUsers());
    }

    @PatchMapping("/users/{id}/status")
    @PreAuthorize("hasRole('ADMIN')")
    public ApiResponse<AuthUserDto> toggleUser(@PathVariable Long id, @RequestParam boolean active) {
        return ApiResponse.ok("User status updated", authService.toggleUserActive(id, active));
    }
}
