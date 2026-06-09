package com.zincoid.utils;

import io.jsonwebtoken.Jwts;

import java.util.Date;
import java.util.Map;

public class JwtUtils
{
    private static final String SECRET_KEY = "Zincoid";
    private static final long EXPIRATION_TIME = 1000 * 60 * 60 * 12;

    public static String generateToken(Map<String, Object> claims) {
        return Jwts.builder()
                .signWith(io.jsonwebtoken.SignatureAlgorithm.HS256, SECRET_KEY)
                .addClaims(claims)
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .compact();
    }

    public static Map<String, Object> parseToken(String token) {
        return Jwts.parser()
                .setSigningKey(SECRET_KEY)
                .parseClaimsJws(token)
                .getBody();
    }
}
