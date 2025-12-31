package com.devank.projects.loveable_clone.services;

import com.devank.projects.loveable_clone.dto.project.PlanResponse;
import org.jspecify.annotations.Nullable;

import java.util.List;

public interface PlanService {
     List<PlanResponse> getAllActivePlans();
}
