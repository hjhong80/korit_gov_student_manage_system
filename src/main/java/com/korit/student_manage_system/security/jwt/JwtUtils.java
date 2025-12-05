package com.korit.student_manage_system.security.jwt;

import io.jsonwebtoken.*;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JwtUtils {
    private final SecretKey KEY;

    public JwtUtils(@Value("${jwt.secret}") String secret) {
        System.out.println("JwtUtils : 생성자");
        KEY = Keys.hmacShaKeyFor(Decoders.BASE64.decode(secret));
    }

    public String generateAccessToken(String id) {
        System.out.println("JwtUtils : generateAccessToken");
        return Jwts.builder()
                .subject("AccessToken")
                .id(id)
                .expiration(new Date(new Date().getTime() + 1000L * 60L * 60L * 24L * 30L))         // 1 month
                .signWith(KEY)
                .compact();
    }

    public Claims getClaims(String token) throws JwtException {
        System.out.println("JwtUtils : getClaims");
        JwtParserBuilder jwtParserBuilder = Jwts.parser();

        jwtParserBuilder.setSigningKey(KEY);
        JwtParser jwtParser = jwtParserBuilder.build();
        return jwtParser.parseClaimsJws(token).getBody();
    }

    public boolean isBearer(String token) {
        System.out.println("JwtUtils : isBearer");
        if(token == null) {
            return false;
        }
        return token.startsWith("Bearer");
    }

    public String removeBearer(String bearerToken) {
        System.out.println("JwtUtils : removeBearer");
        return bearerToken.substring(7).trim();
    }



}