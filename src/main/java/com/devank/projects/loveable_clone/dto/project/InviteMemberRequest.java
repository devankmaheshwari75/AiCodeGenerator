package com.devank.projects.loveable_clone.dto.project;

import com.devank.projects.loveable_clone.entities.Project;

public record InviteMemberRequest(
        String email, ProjectRole role
) {
}
