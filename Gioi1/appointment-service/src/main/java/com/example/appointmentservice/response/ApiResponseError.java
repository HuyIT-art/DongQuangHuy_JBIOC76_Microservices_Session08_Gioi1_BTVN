package com.example.appointmentservice.response;

public class ApiResponseError {

    private String message;

    public ApiResponseError(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
