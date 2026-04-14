package com.example.restApi.controller;
import com.example.restApi.jwt.jwtUtility;
import com.example.restApi.model.user;
import com.example.restApi.repository.tokenRepository;
import com.example.restApi.repository.userRepository;
import com.example.restApi.service.tokenService;
import com.example.restApi.service.userLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.Optional;

@RestController
    @RequestMapping("/auth")
    public class authController {
    @Autowired
    private tokenService tokenService;
    @Autowired
    private tokenRepository tokenRepository;
    @Autowired
    private userRepository userRepository;
    @Autowired
    private userLogService userLogService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> req) {
        String username = req.get("username");
        String password = req.get("password");
        Optional<user> user = userRepository.findByUsernameAndPassword(username, password);
        if (user.isPresent()) {
            String jwt = jwtUtility.generateToken(username);
            tokenService.saveToken(jwt, username);
            userLogService.log(username, "LOGIN_SUCCESS", "User logged in successfully");
            return ResponseEntity.ok(Map.of("token", jwt));
        }
        userLogService.log(username, "LOGIN_FAILED", "Invalid credentials");
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
    } 

    @PostMapping("/logout")
    public ResponseEntity<?> logout(@RequestHeader("Authorization") String authHeader) {
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String token = authHeader.substring(7);
            String username = tokenService.getUsernameFromToken(token);
            tokenService.deleteToken(token);
            if (username != null) {
                userLogService.log(username, "LOGOUT", "User logged out successfully");
            }  else {
                userLogService.log("UNKNOWN", "LOGOUT", "User logged out (username unknown)");
            }
            return ResponseEntity.ok("Logged out successfully");
        }
        userLogService.log("UNKNOWN", "LOGOUT_FAILED", "Token not provided");
        return ResponseEntity.badRequest().body("Token not provided");
    }
}
