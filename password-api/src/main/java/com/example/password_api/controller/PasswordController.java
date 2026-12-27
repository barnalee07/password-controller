package com.example.password_api.controller;
import com.example.password_api.request.PasswordRequest;
import com.example.password_api.request.LoginRequest;
import com.example.password_api.service.PasswordService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

@Slf4j 
@RestController
public class PasswordController {
    
    private final PasswordService passwordService;

    public PasswordController(PasswordService passwordService)
    {
        this.passwordService = passwordService;
    }

    // API 1: Set Password
    @PostMapping("/set-password")
    public String setPassword(@RequestBody PasswordRequest request) {

        log.info("Received request to set password for user: {}" , request.getUsername());
        String result = passwordService.setPassword(request.getUsername(), request.getPassword());
        log.info("Password request completed for user: {}" , request.getUsername());

        return result;
    }

    // API 2: Get Password
    @GetMapping("/get-password/{username}")
    public String getPassword(@PathVariable String username) {

        log.info("Received request to retrieve password for user: {}" , username);

        return passwordService.getPassword(username);

    }

    //student login
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequest request) {

        log.info("Login request received for: {}",
                request.getUsername());

        boolean result = passwordService.login(
                request.getUsername(),
                request.getPassword()
        );

        if (result) {
            log.info("Login successful for: {}", request.getUsername());

            return ResponseEntity.ok("Login successful");
        }

        log.warn("Login failed for: {}", request.getUsername());

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid username or password");

    }
}

