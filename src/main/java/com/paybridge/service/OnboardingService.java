package com.paybridge.service;

import com.paybridge.model.Merchant;
import com.paybridge.model.OnboardRequest;
import com.paybridge.model.OnboardResponse;
import org.springframework.stereotype.Service;

@Service
public class OnboardingService {

    private final MerchantService merchantService;
    private final PlatformConfigResolver platformConfigResolver;

    public OnboardingService(MerchantService merchantService, PlatformConfigResolver platformConfigResolver) {
        this.merchantService = merchantService;
        this.platformConfigResolver = platformConfigResolver;
    }

    public OnboardResponse onboard(OnboardRequest request) {
        validateRequired(request.getMerchantId(), "merchantId");
        validateRequired(request.getBusinessName(), "businessName");
        validateRequired(request.getGateway(), "gateway");
        validateRequired(request.getApiKey(), "apiKey");
        validateRequired(request.getApiSecret(), "apiSecret");
        validateRequired(request.getPlatform(), "platform");

        Merchant merchant = new Merchant(
                request.getMerchantId(),
                request.getBusinessName(),
                request.getGateway(),
                request.getApiKey(),
                request.getApiSecret(),
                request.getPlatform()
        );
        merchantService.register(merchant);

        OnboardResponse response = platformConfigResolver.resolve(request);
        response.setStatus("LIVE");
        response.setTimeToIntegrate("< 60 seconds");
        return response;
    }

    private void validateRequired(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new RuntimeException("Missing required field: " + fieldName);
        }
    }
}
