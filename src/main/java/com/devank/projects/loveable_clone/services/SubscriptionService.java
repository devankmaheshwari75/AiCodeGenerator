package com.devank.projects.loveable_clone.services;

import com.devank.projects.loveable_clone.dto.project.CheckoutRequest;
import com.devank.projects.loveable_clone.dto.project.CheckoutResponse;
import com.devank.projects.loveable_clone.dto.project.PlanResponse;
import com.devank.projects.loveable_clone.dto.project.SubsriptionResponse;
import org.jspecify.annotations.Nullable;

public interface SubscriptionService {
    SubsriptionResponse getCurrentSubscription(Long userId);

     CheckoutResponse createCheckoutSessionUrl(CheckoutRequest request, Long userId);

     PortalResponse openCustomerPortal(Long userId);
}
