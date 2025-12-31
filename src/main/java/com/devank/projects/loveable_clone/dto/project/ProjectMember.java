package com.devank.projects.loveable_clone.dto.project;

import java.time.Instant;

public record ProjectMember(
        Long id,
        String email,
        String name,
        String avatarUrl,
        ProjectRole role,
        Instant invitedAt

) {
}
