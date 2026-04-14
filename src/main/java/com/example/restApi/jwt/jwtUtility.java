package com.example.restApi.jwt;
import com.example.restApi.model.Token;
import com.example.restApi.repository.tokenRepository;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.Optional;

@Component
    public class jwtUtility {

        private static final String SECRET =" yLfZXuV54dk6u1McKzL3q3xrbz4XNYxJ/8w9qAqxokY=";
        private static final long EXPIRATION = 1000 * 60 * 30; // 30 minutes

        private static Key getSigningKey() {
            return Keys.hmacShaKeyFor(SECRET.getBytes());
        }

        public static String generateToken(String username) {
            return Jwts.builder()
                    .setSubject(username)
                    .setIssuedAt(new Date())
                    .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION))
                    .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                    .compact();
        }
        public String extractUsername(String token) {
            return Jwts.parserBuilder()
                    .setSigningKey(getSigningKey())
                    .build()
                    .parseClaimsJws(token)
                    .getBody()
                    .getSubject();
        }

        public boolean isTokenValid(String token) {
            try {
                Jwts.parserBuilder().setSigningKey(getSigningKey()).build().parseClaimsJws(token);
                return true;
            } catch (JwtException e) {
                return false;
            }
        }
        @Autowired
        private tokenRepository tokenRepository;
        public boolean isValid(String token) {
            Optional<Token> t = tokenRepository.findByToken(token);
            if (t.isEmpty()) return false;

            Token tokenObj = t.get();
            if (tokenObj.isExpired() || tokenObj.getExpiresAt().isBefore(LocalDateTime.now())) {
                tokenObj.setExpired(true);
                tokenRepository.save(tokenObj);
                return false;
            }
            return true;
        }
}