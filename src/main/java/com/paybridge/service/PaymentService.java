package com.paybridge.service;

import com.paybridge.gateway.PaymentGateway;
import com.paybridge.model.Merchant;
import com.paybridge.model.PaymentRequest;
import com.paybridge.model.PaymentResponse;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    private final MerchantService merchantService;
    private final Map<String, PaymentGateway> gateways;

    public PaymentService(MerchantService merchantService, List<PaymentGateway> paymentGateways) {
        this.merchantService = merchantService;
        this.gateways = new HashMap<>();
        for (PaymentGateway gateway : paymentGateways) {
            gateways.put(normalize(gateway.getGatewayName()), gateway);
        }
    }

    public PaymentResponse initiatePayment(PaymentRequest request) {
        Merchant merchant = merchantService.findById(request.getMerchantId());
        if (merchant == null) {
            throw new RuntimeException("Merchant not registered");
        }

        String gatewayName = normalize(merchant.getGateway());
        PaymentGateway gateway = gateways.get(gatewayName);
        if (gateway == null) {
            throw new RuntimeException("Gateway not supported: " + merchant.getGateway());
        }

        return gateway.initiatePayment(merchant, request);
    }

    private String normalize(String value) {
        return value == null ? "" : value.trim().toLowerCase(Locale.ROOT);
    }
}
