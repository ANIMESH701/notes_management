package com.example.restApi.repository;

import com.example.restApi.model.Token;
import com.example.restApi.model.user;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;

import java.util.Optional;

public interface tokenRepository extends JpaRepository<Token,Long> {
    public Optional<Token> findByToken(String token);
    @Modifying
    @Transactional
        void deleteByToken (String token);
    Optional<user> findByUsernameAndPassword(String username, String password);
}
