package com.lasuperbe.APIAchatIndustriel.model.dto;

import java.io.Serializable;

public class APIAchatIndustrielErrorResponse implements Serializable {

    private String type;
    private String title;
    private Integer status;
    private String detail;
    private APIAchatIndustrielError apiAchatIndustrielError;

    public APIAchatIndustrielErrorResponse(String type, String title, Integer status, String detail) {
        this.type = type;
        this.title = title;
        this.status = status;
        this.detail = detail;
    }

    public APIAchatIndustrielErrorResponse(String type, String title, Integer status, String detail, APIAchatIndustrielError apiAchatIndustrielError) {
        this.type = type;
        this.title = title;
        this.status = status;
        this.detail = detail;
        this.apiAchatIndustrielError = apiAchatIndustrielError;
    }

    public String getType() {
        return type;
    }

    public String getTitle() {
        return title;
    }

    public Integer getStatus() {
        return status;
    }

    public String getDetail() {
        return detail;
    }

    public APIAchatIndustrielError getApiAchatIndustrielError() {
        return apiAchatIndustrielError;
    }
}
