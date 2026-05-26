package com.example.signature.service;

import com.example.signature.crypto.HashService;
import com.example.signature.crypto.SignatureService;
import com.example.signature.crypto.VerificationService;
import com.example.signature.keystore.KeyStoreLoader;
import org.springframework.stereotype.Service;

import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.cert.Certificate;

@Service
public class DigitalSignatureService {

    private final KeyStoreLoader keyStoreLoader;
    private final HashService hashService;
    private final SignatureService signatureService;
    private final VerificationService verificationService;

    public DigitalSignatureService(KeyStoreLoader keyStoreLoader) {
        this.keyStoreLoader = keyStoreLoader;
        this.hashService = new HashService();
        // using SHA256withRSA as a sensible default
        this.signatureService = new SignatureService("SHA256withRSA");
        this.verificationService = new VerificationService("SHA256withRSA");
    }

    public String sign(String payload) throws Exception {
        PrivateKey pk = keyStoreLoader.getPrivateKey();
        if (pk == null) throw new IllegalStateException("Private key not available");
        byte[] digest = hashService.sha256(payload);
        return signatureService.sign(pk, digest);
    }

    public boolean verify(String payload, String signature) throws Exception {
        Certificate cert = keyStoreLoader.getCertificate();
        if (cert == null) throw new IllegalStateException("Certificate not available");
        PublicKey pub = cert.getPublicKey();
        byte[] digest = hashService.sha256(payload);
        return verificationService.verify(pub, digest, signature);
    }
}

