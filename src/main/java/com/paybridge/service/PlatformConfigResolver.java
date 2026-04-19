package com.paybridge.service;

import com.paybridge.model.OnboardRequest;
import com.paybridge.model.OnboardResponse;
import java.util.List;
import java.util.Locale;
import org.springframework.stereotype.Component;

@Component
public class PlatformConfigResolver {

    public OnboardResponse resolve(OnboardRequest request) {
        // SIMULATED AI AUTO-CONFIG
        // Production: LLM receives platform type, merchant context, and gateway docs
        // ? generates platform-specific embed config and setup instructions automatically
        // ? merchant never reads API documentation
        // Current: rule-based resolver as proof-of-concept
        String gateway = normalize(request.getGateway());
        String platform = normalize(request.getPlatform());
        String snippet;
        String summary;

        if ("razorpay".equals(gateway) && "shopify".equals(platform)) {
            snippet = "<script src='https://paybridge.io/sdk/razorpay.js' data-key='{apiKey}' data-merchant='{merchantId}' data-platform='shopify'></script>";
            summary = "Razorpay configured for Shopify. Paste inside checkout.liquid template. No additional setup needed.";
        } else if ("razorpay".equals(gateway) && "woocommerce".equals(platform)) {
            snippet = "<script src='https://paybridge.io/sdk/razorpay.js' data-key='{apiKey}' data-merchant='{merchantId}' data-platform='woocommerce'></script>";
            summary = "Razorpay configured for WooCommerce. Paste inside your payment gateway plugin template.";
        } else if ("razorpay".equals(gateway) && "custom".equals(platform)) {
            snippet = "<script src='https://paybridge.io/sdk/razorpay.js' data-key='{apiKey}' data-merchant='{merchantId}'></script>";
            summary = "Razorpay configured. Paste this snippet before your checkout button.";
        } else if ("cashfree".equals(gateway) && "shopify".equals(platform)) {
            snippet = "<script src='https://paybridge.io/sdk/cashfree.js' data-app-id='{apiKey}' data-merchant='{merchantId}' data-platform='shopify'></script>";
            summary = "Cashfree configured for Shopify. Integration is in beta ? test before going live.";
        } else if ("cashfree".equals(gateway) && "woocommerce".equals(platform)) {
            snippet = "<script src='https://paybridge.io/sdk/cashfree.js' data-app-id='{apiKey}' data-merchant='{merchantId}' data-platform='woocommerce'></script>";
            summary = "Cashfree configured for WooCommerce. Paste inside your payment plugin template.";
        } else if ("cashfree".equals(gateway) && "custom".equals(platform)) {
            snippet = "<script src='https://paybridge.io/sdk/cashfree.js' data-app-id='{apiKey}' data-merchant='{merchantId}'></script>";
            summary = "Cashfree configured. Paste before checkout.";
        } else if ("payu".equals(gateway)) {
            snippet = "<script src='https://paybridge.io/sdk/payu.js' data-key='{apiKey}' data-merchant='{merchantId}'></script>";
            summary = "PayU configured. Paste snippet at checkout. Platform-specific hooks coming soon.";
        } else {
            snippet = "<script src='https://paybridge.io/sdk/generic.js' data-merchant='{merchantId}'></script>";
            summary = "Generic config generated. Verify gateway settings before going live.";
        }

        snippet = snippet
                .replace("{apiKey}", request.getApiKey())
                .replace("{merchantId}", request.getMerchantId());

        return new OnboardResponse(
                request.getMerchantId(),
                request.getBusinessName(),
                request.getGateway(),
                request.getPlatform(),
                null,
                null,
                snippet,
                summary,
                nextSteps()
        );
    }

    private List<String> nextSteps() {
        return List.of(
                "Paste the embed snippet in your platform's checkout section",
                "Test using your gateway's sandbox/test mode",
                "Switch to production API keys when ready to go live"
        );
    }

    private String normalize(String value) {
        return value == null ? "" : value.trim().toLowerCase(Locale.ROOT);
    }
}
