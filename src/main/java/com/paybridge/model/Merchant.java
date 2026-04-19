package com.paybridge.model;

public class Merchant {

    private String merchantId;
    private String name;
    private String gateway;
    private String apiKey;
    private String apiSecret;
    private String platform;

    public Merchant() {
    }

    public Merchant(String merchantId, String name, String gateway, String apiKey, String apiSecret) {
        this(merchantId, name, gateway, apiKey, apiSecret, null);
    }

    public Merchant(String merchantId, String name, String gateway, String apiKey, String apiSecret, String platform) {
        this.merchantId = merchantId;
        this.name = name;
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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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
