package com.paybridge.controller;

import com.paybridge.model.OnboardRequest;
import com.paybridge.model.OnboardResponse;
import com.paybridge.service.OnboardingService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/merchant")
public class OnboardingController {

    private final OnboardingService onboardingService;

    public OnboardingController(OnboardingService onboardingService) {
        this.onboardingService = onboardingService;
    }

    @PostMapping("/onboard")
    public OnboardResponse onboard(@RequestBody OnboardRequest request) {
        return onboardingService.onboard(request);
    }
}
