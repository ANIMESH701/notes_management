package com.example.restApi.repository;

import com.example.restApi.model.user;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface userRepository extends JpaRepository<user,Long> {
    Optional<user> findByUsernameAndPassword(String username, String password);
    Optional<Object> findByUsername(String username);
}
