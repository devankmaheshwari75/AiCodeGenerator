package com.devank.projects.loveable_clone.dto.project;

public record UsageTodayResponse(

        int tokensUsed,
        int tokensLimit ,
        int previewsRunning,
        int previewsLimit

) {
}
