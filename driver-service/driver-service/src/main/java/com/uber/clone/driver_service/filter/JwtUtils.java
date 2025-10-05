package com.uber.clone.driver_service.filter;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtils {

    
       private final  static String secretKey = "your-256-bit-secret-your-256-bit-secret"; // min 256 bits for HS256

      public static boolean validateToken(String token){
        try{

            Jwts.parserBuilder()
            .setSigningKey(secretKey.getBytes())
            .build()
            .parseClaimsJws(token);

            return true;
        }
        catch(Exception e){
            return false;
        }
      }

      public static Claims getAllClaims(String token){
        return Jwts.parserBuilder()
                .setSigningKey(secretKey)
                .build()
                .parseClaimsJws(token)
                .getBody();

      }
}
