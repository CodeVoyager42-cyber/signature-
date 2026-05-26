package com.example.signature.crypto;

import java.security.PrivateKey;
import java.security.Signature;
import java.util.Base64;

public class SignatureService {

    private final String algorithm;

    public SignatureService(String algorithm) {
        this.algorithm = algorithm;
    }

    public String sign(PrivateKey privateKey, byte[] data) throws Exception {
        Signature sig = Signature.getInstance(algorithm);
        sig.initSign(privateKey);
        sig.update(data);
        byte[] signed = sig.sign();
        return Base64.getEncoder().encodeToString(signed);
    }
}

