package com.authService.Config;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.security.Key;
import java.util.Date;

@Component
public class JwtUtils {
    private final String secretKey="my-name-is-bobby-this-is-my-secret-key-123456789*#";
    private final SecretKey key=Keys.hmacShaKeyFor(secretKey.getBytes());
    private final long ExpireDate=1000*60*60;


    public String generateToken(UserDetails userDetails){
        String role=userDetails.getAuthorities().iterator().next().getAuthority();
        return  Jwts.builder()
                .setSubject(userDetails.getUsername())
                .claim("role",role)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .signWith(key)
                .setExpiration(new Date(System.currentTimeMillis()+ExpireDate))
                .compact();
    }
    public Claims extractClaim(String token){
        return  Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token).getBody();
    }

    public String extractUsername(String token){
        return extractClaim(token).getSubject();
    }
    public boolean validate(String username,UserDetails userDetails,String  token){
        return username.equals(userDetails.getUsername()) && !isExpireToken(token);
    }

    private boolean isExpireToken(String token) {
        return extractClaim(token).getExpiration().before(new Date());
    }
}
