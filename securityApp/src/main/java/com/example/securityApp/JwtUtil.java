package com.example.securityApp;

import java.security.Key;
import java.util.Date;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

	
	private String secret = "mysecretKey";
	
	private Key getSignKey() {
		return Keys.hmacShaKeyFor(secret.getBytes());
	}
	
	   public String generateToken(String username) {
		   return Jwts.builder()
				      .setSubject(username)
				      .setIssuedAt(new Date())
				      .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60))
				      .signWith(getSignKey())
				      .compact();
	   }
	   public String extractUsername(String token) {
		   return extractClaims(token).getSubject();
	   }
	   
	   private Claims extractClaims(String token) {
		   return Jwts.parserBuilder()
				   .setSigningKey(getSignKey())
				   .build()
				   .parseClaimsJwt(token)
				   .getBody();
	   }
}
