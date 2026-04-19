package com.paybridge.model;

public class PaymentRequest {

    private String merchantId;
    private long amount;
    private String currency;
    private String orderId;

    public PaymentRequest() {
    }

    public PaymentRequest(String merchantId, long amount, String currency, String orderId) {
        this.merchantId = merchantId;
        this.amount = amount;
        this.currency = currency;
        this.orderId = orderId;
    }

    public String getMerchantId() {
        return merchantId;
    }

    public void setMerchantId(String merchantId) {
        this.merchantId = merchantId;
    }

    public long getAmount() {
        return amount;
    }

    public void setAmount(long amount) {
        this.amount = amount;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }
}
