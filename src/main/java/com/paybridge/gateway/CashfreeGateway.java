package com.paybridge.gateway;

import com.paybridge.model.Merchant;
import com.paybridge.model.PaymentRequest;
import com.paybridge.model.PaymentResponse;
import org.springframework.stereotype.Component;

@Component
public class CashfreeGateway implements PaymentGateway {

    @Override
    public PaymentResponse initiatePayment(Merchant merchant, PaymentRequest request) {
        return new PaymentResponse("GATEWAY_STUB — coming soon", getGatewayName(), null, null);
    }

    @Override
    public String getGatewayName() {
        return "cashfree";
    }
}
