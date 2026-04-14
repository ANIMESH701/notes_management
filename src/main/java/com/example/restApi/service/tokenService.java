package com.example.restApi.service;
import com.example.restApi.model.Token;
import com.example.restApi.repository.tokenRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

    @Service
    public class tokenService {

        @Autowired
        private tokenRepository tokenRepository;

        public void saveToken(String jwt, String username) {
            Token token = new Token();
            token.setToken(jwt);
            token.setUsername(username);
            token.setPassword(token.getPassword());
            token.setCreatesAt(LocalDateTime.now());
            token.setExpiresAt(LocalDateTime.now().plusMinutes(30));
            token.setExpired(false);
            tokenRepository.save(token);
        }

        public boolean isTokenValid(String token) {
            Optional<Token> optional = tokenRepository.findByToken(token);
            if (optional.isEmpty()) return false;

            Token t = optional.get();
            if (t.isExpired() || t.getExpiresAt().isBefore(LocalDateTime.now())) {
                t.setExpired(true);
                tokenRepository.save(t);
                return false;
            }
            return true;
        }
    public String getUsernameFromToken(String token) {
        return tokenRepository.findByToken(token)
                .map(Token::getUsername)
                .orElse(null);
    }
    public String generateToken(String username) {
        String tokenValue = UUID.randomUUID().toString();
        Token token = new Token();
        token.setToken(tokenValue);
        token.setUsername(username);
        token.setCreatesAt(LocalDateTime.now());
        token.setExpiresAt(LocalDateTime.now().plusMinutes(30));
        token.setExpired(false);
        tokenRepository.save(token);
        return tokenValue;
    }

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

        public void deleteToken(String token) {
            tokenRepository.deleteByToken(token);
        }
}