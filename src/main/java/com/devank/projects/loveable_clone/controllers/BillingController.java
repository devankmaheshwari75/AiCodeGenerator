package com.devank.projects.loveable_clone.controllers;

import com.devank.projects.loveable_clone.dto.project.CheckoutRequest;
import com.devank.projects.loveable_clone.dto.project.CheckoutResponse;
import com.devank.projects.loveable_clone.dto.project.PlanResponse;
import com.devank.projects.loveable_clone.dto.project.SubsriptionResponse;
import com.devank.projects.loveable_clone.entities.Plan;
import com.devank.projects.loveable_clone.services.PlanService;
import com.devank.projects.loveable_clone.services.PortalResponse;
import com.devank.projects.loveable_clone.services.SubscriptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController

@RequiredArgsConstructor
public class BillingController {

    private final PlanService planService;
    private final SubscriptionService subscriptionService;


    @GetMapping("/api/plans")
    public ResponseEntity<List<PlanResponse>>  getAllPlans(){
        return  ResponseEntity.ok(planService.getAllActivePlans());

    }

    @GetMapping("/api/me/subscription")
    public ResponseEntity<SubsriptionResponse> getMySubscription(){

        Long userId = 1L;

        return ResponseEntity.ok(subscriptionService.getCurrentSubscription(userId));

    }

    @PostMapping("/api/stripe/checkout")
    public ResponseEntity<CheckoutResponse> createCheckoutResponse (@RequestBody CheckoutRequest request){
        Long userId =1L;

        return ResponseEntity.ok(subscriptionService.createCheckoutSessionUrl(request , userId));

    }

    @PostMapping("/api/stripe/portal")
    public ResponseEntity<PortalResponse>  openCustomerPortal(){

        Long userId =1L;
        return ResponseEntity.ok(subscriptionService.openCustomerPortal(userId));

    }

}
