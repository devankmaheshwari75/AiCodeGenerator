package com.devank.projects.loveable_clone.services;

import com.devank.projects.loveable_clone.dto.project.PlanLimitResponse;
import com.devank.projects.loveable_clone.dto.project.UsageTodayResponse;
import org.jspecify.annotations.Nullable;

public interface UsageService {
     UsageTodayResponse getTodayUsageOfUser(Long userId);

     PlanLimitResponse getCurrentSubscriptionLimits(Long userId);
}
