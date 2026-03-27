package com.interviewsync.util;

import lombok.AllArgsConstructor;


public class ApiResponse {
    public boolean success;
    public String message;
    public Object data;

    public ApiResponse(boolean success, String message, Object data) {
        this.success = success;
        this.message = message;
        this.data = data;
    }
}
