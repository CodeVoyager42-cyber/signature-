package com.example.signature.model;

public class SignRequest {
    private String payload;

    public SignRequest() {}

    public SignRequest(String payload) {
        this.payload = payload;
    }

    public String getPayload() {
        return payload;
    }

    public void setPayload(String payload) {
        this.payload = payload;
    }
}

