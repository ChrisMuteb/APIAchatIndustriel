package com.lasuperbe.APIAchatIndustriel.model.dto;

import java.io.Serializable;

public class APIAchatIndustrielError implements Serializable {

    private String field;
    private String message;

    public APIAchatIndustrielError(String field, String message) {
        this.field = field;
        this.message = message;
    }

    public String getField() {
        return field;
    }

    public String getMessage() {
        return message;
    }
}
