package com.example.loging_level_three.security;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class jwt_utill {

    final String SECRECT="thulakshana-jwt-secret-key-2026-123456789";
    private final Key key_obj= Keys.hmacShaKeyFor(SECRECT.getBytes());

    //genarate token
    public String genarate_token(String username,String user_role){
        return Jwts.builder()
                .setSubject(username)
                .claim("role",user_role)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis()+86400000))
                .signWith(key_obj, SignatureAlgorithm.HS256)
                .compact();
    }

    //extract token
    public String extract_username(String subject_token_value){
        return Jwts.parser()
                .verifyWith((javax.crypto.SecretKey)key_obj)
                .build()
                .parseSignedClaims(subject_token_value)
                .getPayload()
                .getSubject();
    }

    public String extract_role(String role_token_value){
        return Jwts.parser()
                .verifyWith((javax.crypto.SecretKey)key_obj)
                .build()
                .parseSignedClaims(role_token_value)
                .getPayload()
                .get("role", String.class);
    }

    //validate token
    public boolean validation_token(String token_value){
        try{
            Jwts.parser()
                    .verifyWith((javax.crypto.SecretKey)key_obj)
                    .build()
                    .parseSignedClaims(token_value);
            return true;
        }catch (Exception e){
            return false;
        }
    }



}
