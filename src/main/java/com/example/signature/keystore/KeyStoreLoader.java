package com.example.signature.keystore;

import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;

import java.io.InputStream;
import java.security.Key;
import java.security.KeyStore;
import java.security.PrivateKey;
import java.security.cert.Certificate;

public class KeyStoreLoader {
    private final String keyStorePath;
    private final String password;
    private final String alias;
    private final String type;

    public KeyStoreLoader(String keyStorePath, String password, String alias, String type) {
        this.keyStorePath = keyStorePath;
        this.password = password;
        this.alias = alias;
        this.type = type == null ? "PKCS12" : type;
    }

    private KeyStore loadKeyStore() throws Exception {
        KeyStore ks = KeyStore.getInstance(type);
        Resource res;
        if (keyStorePath.startsWith("classpath:")) {
            String cp = keyStorePath.substring("classpath:".length());
            res = new ClassPathResource(cp);
            try (InputStream is = res.getInputStream()) {
                ks.load(is, password.toCharArray());
            }
        } else {
            // Fallback: treat as filesystem path
            try (InputStream is = new java.io.FileInputStream(keyStorePath)) {
                ks.load(is, password.toCharArray());
            }
        }
        return ks;
    }

    public PrivateKey getPrivateKey() throws Exception {
        KeyStore ks = loadKeyStore();
        Key key = ks.getKey(alias, password.toCharArray());
        if (key instanceof PrivateKey) {
            return (PrivateKey) key;
        }
        return null;
    }

    public Certificate getCertificate() throws Exception {
        KeyStore ks = loadKeyStore();
        return ks.getCertificate(alias);
    }
}

