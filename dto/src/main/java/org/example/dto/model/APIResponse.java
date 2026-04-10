package org.example.dto.model;
/*
* This class Used for showing Message and Object when we will create Object
* */

import lombok.Data;

@Data
public class APIResponse {

    private String message;
    private Object object;

    public APIResponse(String message, Object object) {
        this.message = message;
        this.object = object;
    }
}
