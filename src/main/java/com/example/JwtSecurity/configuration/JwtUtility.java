package com.example.JwtSecurity.configuration;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JwtUtility {
    private String secretKey="thisis_mySecretKey1234@3122_+handsome09876338849";
    private SecretKey keys=Keys.hmacShaKeyFor(secretKey.getBytes());

    public String generateJwtToken(String username,Long time){
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis()+time))
                .signWith(keys, SignatureAlgorithm.HS256)
                .compact();
    }

    public Claims extractClaims(String realToken) {
        return Jwts.parser()
                .setSigningKey(keys)
                .build()
                .parseClaimsJws(realToken)
                .getBody();
    }

    public boolean validate(String userName, UserDetails userDetails, String realToken) {
        return userName.equals(userDetails.getUsername())&& isTokenExpired(realToken);
    }

    private boolean isTokenExpired(String realToken)
    {
        return extractClaims(realToken).getExpiration().before(new Date(System.currentTimeMillis()));
    }
}
