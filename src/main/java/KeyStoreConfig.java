package com.example.signature.config;

import com.example.signature.keystore.KeyStoreLoader;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KeyStoreConfig {

    @Value("${keystore.path}")
    private String keyStorePath;

    @Value("${keystore.password}")
    private String keyStorePassword;

    @Value("${keystore.alias}")
    private String keyAlias;

    @Value("${keystore.type:PKCS12}")
    private String keyStoreType;

    @Bean
    public KeyStoreLoader keyStoreLoader() {
        return new KeyStoreLoader(keyStorePath, keyStorePassword, keyAlias, keyStoreType);
    }
}

