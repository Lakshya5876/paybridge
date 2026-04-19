package com.paybridge.model;

public class PaymentResponse {

    private String status;
    private String gateway;
    private String paymentUrl;
    private String referenceId;

    public PaymentResponse() {
    }

    public PaymentResponse(String status, String gateway, String paymentUrl, String referenceId) {
        this.status = status;
        this.gateway = gateway;
        this.paymentUrl = paymentUrl;
        this.referenceId = referenceId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getGateway() {
        return gateway;
    }

    public void setGateway(String gateway) {
        this.gateway = gateway;
    }

    public String getPaymentUrl() {
        return paymentUrl;
    }

    public void setPaymentUrl(String paymentUrl) {
        this.paymentUrl = paymentUrl;
    }

    public String getReferenceId() {
        return referenceId;
    }

    public void setReferenceId(String referenceId) {
        this.referenceId = referenceId;
    }
}
