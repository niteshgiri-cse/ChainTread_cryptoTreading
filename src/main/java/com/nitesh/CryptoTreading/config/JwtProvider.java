package com.nitesh.CryptoTreading.config;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;

import javax.crypto.SecretKey;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

public class JwtProvider {


    private static final SecretKey key =
            Keys.hmacShaKeyFor(JwtConstant.SECRETE_KEY.getBytes());

    public static String generateToken(Authentication auth) {

        String roles = populateAuthorities(auth.getAuthorities());

        return Jwts.builder()
                .setSubject(auth.getName())   
                .setIssuedAt(new Date())
                .setExpiration(
                        new Date(System.currentTimeMillis() + 24 * 60 * 60 * 1000))
                .claim("roles", roles)
                .signWith(key)
                .compact();
    }

    public static String getEmailFromToken(String token) {
        Claims claims = Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();

        return claims.getSubject();
    }

    private static String populateAuthorities(
            Collection<? extends GrantedAuthority> authorities) {

        Set<String> authSet = new HashSet<>();
        for (GrantedAuthority ga : authorities) {
            authSet.add(ga.getAuthority());
        }
        return String.join(",", authSet);
    }

    public static String getEmailToken(String jwt) {
        if (jwt == null || jwt.isBlank()) {
            throw new IllegalArgumentException("JWT token is null or empty");
        }

        if (jwt.startsWith("Bearer ")) {
            jwt = jwt.substring(7).trim();
        }

        SecretKey key = Keys.hmacShaKeyFor(JwtConstant.SECRETE_KEY.getBytes());

        // Parse JWT
        Claims claims = Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(jwt)
                .getBody();

        // Email is stored in subject
        return claims.getSubject();
    }

}
