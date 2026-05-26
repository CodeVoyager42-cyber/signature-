package com.example.signature.crypto;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

public class HashService {

    public byte[] sha256(String input) throws Exception {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        return md.digest(input.getBytes(StandardCharsets.UTF_8));
    }
}

