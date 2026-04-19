package com.paybridge.model;

import java.util.List;

public class OnboardResponse {

    private String merchantId;
    private String businessName;
    private String gateway;
    private String platform;
    private String status;
    private String timeToIntegrate;
    private String embedSnippet;
    private String configSummary;
    private List<String> nextSteps;

    public OnboardResponse() {
    }

    public OnboardResponse(String merchantId, String businessName, String gateway, String platform, String status,
            String timeToIntegrate, String embedSnippet, String configSummary, List<String> nextSteps) {
        this.merchantId = merchantId;
        this.businessName = businessName;
        this.gateway = gateway;
        this.platform = platform;
        this.status = status;
        this.timeToIntegrate = timeToIntegrate;
        this.embedSnippet = embedSnippet;
        this.configSummary = configSummary;
        this.nextSteps = nextSteps;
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

    public String getPlatform() {
        return platform;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getTimeToIntegrate() {
        return timeToIntegrate;
    }

    public void setTimeToIntegrate(String timeToIntegrate) {
        this.timeToIntegrate = timeToIntegrate;
    }

    public String getEmbedSnippet() {
        return embedSnippet;
    }

    public void setEmbedSnippet(String embedSnippet) {
        this.embedSnippet = embedSnippet;
    }

    public String getConfigSummary() {
        return configSummary;
    }

    public void setConfigSummary(String configSummary) {
        this.configSummary = configSummary;
    }

    public List<String> getNextSteps() {
        return nextSteps;
    }

    public void setNextSteps(List<String> nextSteps) {
        this.nextSteps = nextSteps;
    }
}
