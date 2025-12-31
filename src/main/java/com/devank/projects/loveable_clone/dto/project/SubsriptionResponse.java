package com.devank.projects.loveable_clone.dto.project;

import com.devank.projects.loveable_clone.entities.Plan;
import com.devank.projects.loveable_clone.entities.SubscriptionStatus;
import com.devank.projects.loveable_clone.entities.User;

import java.time.Instant;

public record SubsriptionResponse(

  PlanResponse plan,
  String status,
  Instant periodEnd,
  Long tokensUsedThisCycle
) {
}
