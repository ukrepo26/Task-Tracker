package com.example.task_tracker.util;

import io.jsonwebtoken.Jwts;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JwtUtil {


    private final SecretKey key = Jwts.SIG.HS256.key().build();

  public String generateToken(String username){
      return Jwts.builder()
              .subject(username)
              .issuedAt(new Date())
              .expiration(new Date(System.currentTimeMillis() + 1000*60*60*10))
              .signWith(key)
              .compact();
  }

  public String extractUsername(String token){
      return Jwts.parser().verifyWith(key).build()
              .parseSignedClaims(token).getPayload().getSubject();
  }

  public boolean validateToken(String token , String username){
      return extractUsername(token).equals(username);
  }

}
