package com.apiGateway.filter;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;

@Component
public class JwtUtils {

    private final String secretKey="my-name-is-bobby-this-is-my-secret-key-123456789*#";
    private final SecretKey key= Keys.hmacShaKeyFor(secretKey.getBytes());


    public void validateToken(String  token){
         Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token);
    }
}
