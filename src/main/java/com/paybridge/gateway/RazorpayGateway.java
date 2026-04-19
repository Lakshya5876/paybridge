package com.paybridge.gateway;

import com.paybridge.model.Merchant;
import com.paybridge.model.PaymentRequest;
import com.paybridge.model.PaymentResponse;
import java.util.UUID;
import org.springframework.stereotype.Component;

@Component
public class RazorpayGateway implements PaymentGateway {

    private static final String BASE_URL = "https://rzp.io/mock/";

    @Override
    public PaymentResponse initiatePayment(Merchant merchant, PaymentRequest request) {
        // SIMULATED AI AUTO-CONFIG
        // In production: LLM parses merchant's platform (Shopify, WooCommerce, custom)
        // and auto-maps required fields → zero manual config needed
        // Current: rule-based mapping as proof-of-concept
        String referenceId = "rzp_ref_" + UUID.randomUUID().toString().substring(0, 8) + "_" + request.getOrderId();
        String paymentUrl = BASE_URL + request.getOrderId();

        return new PaymentResponse("initiated", getGatewayName(), paymentUrl, referenceId);
    }

    @Override
    public String getGatewayName() {
        return "razorpay";
    }
}
