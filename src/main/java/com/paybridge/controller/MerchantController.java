package com.paybridge.controller;

import com.paybridge.model.Merchant;
import com.paybridge.model.OnboardRequest;
import com.paybridge.model.OnboardResponse;
import com.paybridge.service.MerchantService;
import com.paybridge.service.PlatformConfigResolver;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/merchant")
public class MerchantController {

    private final MerchantService merchantService;
    private final PlatformConfigResolver platformConfigResolver;

    public MerchantController(MerchantService merchantService, PlatformConfigResolver platformConfigResolver) {
        this.merchantService = merchantService;
        this.platformConfigResolver = platformConfigResolver;
    }

    @PostMapping("/register")
    public Map<String, String> register(@RequestBody Merchant merchant) {
        Merchant registeredMerchant = merchantService.register(merchant);
        return Map.of(
                "status", "registered",
                "merchantId", registeredMerchant.getMerchantId()
        );
    }

    @GetMapping("/{merchantId}/status")
    public OnboardResponse getStatus(@PathVariable String merchantId) {
        Merchant merchant = merchantService.findById(merchantId);
        if (merchant == null) {
            throw new RuntimeException("Merchant not found: " + merchantId);
        }

        OnboardRequest request = new OnboardRequest(
                merchant.getMerchantId(),
                merchant.getName(),
                merchant.getGateway(),
                merchant.getApiKey(),
                merchant.getApiSecret(),
                merchant.getPlatform()
        );
        OnboardResponse response = platformConfigResolver.resolve(request);
        response.setStatus("LIVE");
        response.setTimeToIntegrate("< 60 seconds");
        return response;
    }
}
