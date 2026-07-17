package com.product.Config;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;

@Component
public class JwtUtils {
    private final String secretKey="my-name-is-bobby-this-is-my-secret-key-123456789*#";
    private final SecretKey key= Keys.hmacShaKeyFor(secretKey.getBytes());
    public Claims extractClaim(String token){
        return Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload();
    }
    public String extractUsername(String token){
        return extractClaim(token).getSubject();
    }
    public String extractRole(String token){
        return extractClaim(token).get("role",String.class);
    }
    public boolean validateToken(String token){
        try {
            extractClaim(token);
            return  true;
        } catch (Exception e) {
           return false;
        }

    }
}
