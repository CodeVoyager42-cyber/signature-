package com.example.signature.crypto;

import java.security.PublicKey;
import java.security.Signature;
import java.util.Base64;

public class VerificationService {

    private final String algorithm;

    public VerificationService(String algorithm) {
        this.algorithm = algorithm;
    }

    public boolean verify(PublicKey publicKey, byte[] data, String signatureBase64) throws Exception {
        Signature sig = Signature.getInstance(algorithm);
        sig.initVerify(publicKey);
        sig.update(data);
        // Be permissive: accept standard Base64 and URL-safe Base64, and tolerate common copy/paste whitespace
        if (signatureBase64 == null) {
            throw new IllegalArgumentException("signature is null");
        }
        String s = signatureBase64.trim();
        // Remove surrounding quotes if present and all whitespace/newlines
        if (s.startsWith("\"") && s.endsWith("\"")) {
            s = s.substring(1, s.length() - 1);
        }
        s = s.replaceAll("\\s+", "");

        byte[] sigBytes;
        try {
            sigBytes = Base64.getDecoder().decode(s);
        } catch (IllegalArgumentException e) {
            // try URL-safe decoder as a fallback
            sigBytes = Base64.getUrlDecoder().decode(s);
        }

        return sig.verify(sigBytes);
    }
}

