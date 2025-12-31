package com.devank.projects.loveable_clone.dto.project;

public record PlanResponse(
        Long id,
        String name,

        Integer maxProject,
        Integer maxTokensPerDay,
        Integer maxPreviews,
        Boolean unlimitedAi,

        String  price
) {
}
