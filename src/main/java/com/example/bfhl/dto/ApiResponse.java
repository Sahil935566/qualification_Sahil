package com.example.bfhl.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
        "is_success",
        "official_email",
        "message",
        "data"
})
public class ApiResponse<T> {

    public boolean is_success;
    public String official_email;
    public String message;
    public T data;

    // ✅ Success response (data)
    public ApiResponse(boolean is_success, String official_email, T data) {
        this.is_success = is_success;
        this.official_email = official_email;
        this.data = data;
    }

    // ✅ Message / error response
    public ApiResponse(boolean is_success, String official_email, String message) {
        this.is_success = is_success;
        this.official_email = official_email;
        this.message = message;
    }
}
