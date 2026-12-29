package com.lasuperbe.APIAchatIndustriel.model.dto;

public class APIAchatIndustrileAuthResponse {

    private String accessToken;
    private String tokenType;
    private String expiresIn;

    public APIAchatIndustrileAuthResponse() {
    }

    public String getAccessToken() {
        return accessToken;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }

    public String getTokenType() {
        return tokenType;
    }

    public void setTokenType(String tokenType) {
        this.tokenType = tokenType;
    }

    public String getExpiresIn() {
        return expiresIn;
    }

    public void setExpiresIn(String expiresIn) {
        this.expiresIn = expiresIn;
    }
}
