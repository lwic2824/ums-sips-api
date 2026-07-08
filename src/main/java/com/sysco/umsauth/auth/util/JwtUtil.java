package com.sysco.ifg.auth.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.function.Function;

public final class JwtUtil {

    private JwtUtil() {}

    public static Claims extractAllClaims(String token, String secret) {
        SecretKey key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        return Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public static <T> T extractClaim(String token, String secret, Function<Claims, T> claimsResolver) {
        return claimsResolver.apply(extractAllClaims(token, secret));
    }

    public static String extractSubject(String token, String secret) {
        return extractClaim(token, secret, Claims::getSubject);
    }

    public static boolean isTokenExpired(String token, String secret) {
        Date expiration = extractClaim(token, secret, Claims::getExpiration);
        return expiration != null && expiration.before(new Date());
    }
}

