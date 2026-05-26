package com.example.signature.model;

public class VerifyRequest {
    private String payload;
    private String signature;

    public VerifyRequest() {}

    public VerifyRequest(String payload, String signature) {
        this.payload = payload;
        this.signature = signature;
    }

    public String getPayload() {
        return payload;
    }

    public void setPayload(String payload) {
        this.payload = payload;
    }

    public String getSignature() {
        return signature;
    }

    public void setSignature(String signature) {
        this.signature = signature;
    }
}

