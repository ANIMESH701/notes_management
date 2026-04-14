package com.example.restApi.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
public class Token {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long Id;
    private String token;
    private String username;
    private String password;
    private LocalDateTime createsAt;
    private LocalDateTime expiresAt;
    private boolean isExpired;

    public boolean isExpired(){
        return true;
    }
}
