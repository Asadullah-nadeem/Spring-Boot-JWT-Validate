package org.example.demo;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import javax.xml.crypto.Data;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.Date;

public class JwtUtil {

//    private static final SecretKey key;
//    static {
//        SecureRandom random = new SecureRandom();
//        byte[] secret = new byte[32];
//        random.nextBytes(secret);
////        System.out.println("Generated Key: " + Base64.getEncoder().encodeToString(secret));
//        key = Keys.hmacShaKeyFor(secret);
//    }

    private static final long EXPIRATION_TIME = 1000 * 60 * 60;
    private static final String SECRET_KEY = "fMAJxgoW5NypnAGTu57JojS35A6+NDgALdiOnzN0Y3o=";

    private static final SecretKey key = Keys.hmacShaKeyFor(SECRET_KEY.getBytes(StandardCharsets.UTF_8));

    public static String generateToken(String username){
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    public static boolean validateTime(String token){
        try{
            Jwts.parserBuilder()
                    .setSigningKey(key)
                    .build()
                    .parseClaimsJws(token);
            return true;
        }catch (JwtException e){
            return false;
        }
    }

    public static String getUsername(String token){
        return Jwts
                .parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }
}
