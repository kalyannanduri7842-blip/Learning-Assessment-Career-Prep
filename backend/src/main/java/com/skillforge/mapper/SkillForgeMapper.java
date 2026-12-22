package com.skillforge.mapper;

import com.skillforge.dto.SkillForgeDtos.*;
import com.skillforge.entity.GamificationSystemEntities.*;
import com.skillforge.entity.IdentityProfileEntities.*;
import com.skillforge.entity.PracticeInterviewResumeEntities.*;

public class SkillForgeMapper {
    public static AuthUserDto toUserDto(UserEntity u, StudentProfileEntity sp) {
        return new AuthUserDto(
            u.getId(), u.getFullName(), u.getEmail(),
            u.getRoles().stream().map(r -> r.getName().name()).sorted().toList(),
            u.getActive(), u.getEmailVerified(),
            sp != null ? sp.getCollegeName() : "SkillForge Academy",
            sp != null ? sp.getTotalPoints() : 0,
            sp != null ? sp.getDailyStreak() : 0
        );
    }

    public static CodingSubmissionDto toSubmissionDto(CodingSubmissionEntity s) {
        return new CodingSubmissionDto(
            s.getId(), s.getCodingProblem().getId(), s.getCodingProblem().getTitle(),
            s.getLanguage(), s.getVerdict(), s.getPassedCases(), s.getTotalCases(), s.getExecutionMs(), s.getSubmittedAt()
        );
    }

    public static NotificationDto toNotificationDto(NotificationEntity n) {
        return new NotificationDto(n.getId(), n.getTitle(), n.getMessage(), n.getCategory(), n.getIsRead(), n.getCreatedAt());
    }

    public static AnnouncementDto toAnnouncementDto(AnnouncementEntity a) {
        return new AnnouncementDto(a.getId(), a.getTitle(), a.getContent(), a.getCreatedBy(), a.getCreatedAt());
    }

    public static AuditLogDto toAuditDto(AuditLogEntity a) {
        return new AuditLogDto(a.getId(), a.getActorUsername(), a.getAction(), a.getEntityType(), a.getEntityId(), a.getDetails(), a.getIpAddress(), a.getCreatedAt());
    }
}
