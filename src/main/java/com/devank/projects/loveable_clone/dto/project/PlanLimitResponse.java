package com.devank.projects.loveable_clone.dto.project;

public record PlanLimitResponse(

        String planName,
        int maxTokensPerDay,
        int maxProjects,
        boolean unlimitedAi
) {
}
