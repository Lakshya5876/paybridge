package com.paybridge.gateway;

import com.paybridge.model.Merchant;
import com.paybridge.model.PaymentRequest;
import com.paybridge.model.PaymentResponse;

public interface PaymentGateway {

    PaymentResponse initiatePayment(Merchant merchant, PaymentRequest request);

    String getGatewayName();
}
