package com.paybridge.model;

public class OnboardRequest {

    private String merchantId;
    private String businessName;
    private String gateway;
    private String apiKey;
    private String apiSecret;
    private String platform;

    public OnboardRequest() {
    }

    public OnboardRequest(String merchantId, String businessName, String gateway, String apiKey, String apiSecret, String platform) {
        this.merchantId = merchantId;
        this.businessName = businessName;
        this.gateway = gateway;
        this.apiKey = apiKey;
        this.apiSecret = apiSecret;
        this.platform = platform;
    }

    public String getMerchantId() {
        return merchantId;
    }

    public void setMerchantId(String merchantId) {
        this.merchantId = merchantId;
    }

    public String getBusinessName() {
        return businessName;
    }

    public void setBusinessName(String businessName) {
        this.businessName = businessName;
    }

    public String getGateway() {
        return gateway;
    }

    public void setGateway(String gateway) {
        this.gateway = gateway;
    }

    public String getApiKey() {
        return apiKey;
    }

    public void setApiKey(String apiKey) {
        this.apiKey = apiKey;
    }

    public String getApiSecret() {
        return apiSecret;
    }

    public void setApiSecret(String apiSecret) {
        this.apiSecret = apiSecret;
    }

    public String getPlatform() {
        return platform;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }
}
