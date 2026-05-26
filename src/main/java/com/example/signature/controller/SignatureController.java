package com.example.signature.controller;

import com.example.signature.model.SignRequest;
import com.example.signature.model.SignResponse;
import com.example.signature.model.VerifyRequest;
import com.example.signature.model.VerifyResponse;
import com.example.signature.service.DigitalSignatureService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/signature")
public class SignatureController {

    private final DigitalSignatureService digitalSignatureService;

    public SignatureController(DigitalSignatureService digitalSignatureService) {
        this.digitalSignatureService = digitalSignatureService;
    }

    @PostMapping("/sign")
    public ResponseEntity<SignResponse> sign(@RequestBody SignRequest request) {
        try {
            String signature = digitalSignatureService.sign(request.getPayload());
            SignResponse resp = new SignResponse(signature, "SHA256withRSA");
            return ResponseEntity.ok(resp);
        } catch (Exception ex) {
            return ResponseEntity.status(500).body(new SignResponse(null, "error: " + ex.getMessage()));
        }
    }

    @PostMapping("/verify")
    public ResponseEntity<VerifyResponse> verify(@RequestBody VerifyRequest request) {
        try {
            boolean ok = digitalSignatureService.verify(request.getPayload(), request.getSignature());
            VerifyResponse resp = new VerifyResponse(ok, ok ? "valid" : "invalid");
            return ResponseEntity.ok(resp);
        } catch (Exception ex) {
            return ResponseEntity.status(500).body(new VerifyResponse(false, "error: " + ex.getMessage()));
        }
    }
}

