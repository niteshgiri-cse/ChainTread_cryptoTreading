package com.nitesh.CryptoTreading.config;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class JwtConstant {


    private String jwtSecret="sdfsjresjotwehuijnvnjalerhtwerorte";

    public static String SECRETE_KEY;

    public static final String JWT_HEADER = "Authorization";

    @PostConstruct
    public void init() {
        SECRETE_KEY = jwtSecret;
    }
}
