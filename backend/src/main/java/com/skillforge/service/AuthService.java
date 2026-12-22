package com.skillforge.service;

import com.skillforge.dto.SkillForgeDtos.*;
import java.util.List;

public interface AuthService {
    AuthResponse login(LoginRequest request, String clientIp);
    AuthResponse registerStudent(RegisterStudentRequest request, String clientIp);
    AuthUserDto currentProfile();
    String requestPasswordReset(String email);
    void completePasswordReset(PasswordResetRequest request);
    void changePassword(ChangePasswordRequest request);
    List<AuthUserDto> listAllUsers();
    AuthUserDto toggleUserActive(Long userId, boolean active);
}
