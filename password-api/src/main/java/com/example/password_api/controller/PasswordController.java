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

    // Get Password
    @GetMapping("/get-password/{username}")
    public String getPassword(@PathVariable String username) {

        log.info("Received request to retrieve password for user: {}" , username);

        return passwordService.getPassword(username);

    }

    
    // Store password
    @PostMapping("/set-password")
    public ResponseEntity<String> setPassword(@RequestBody PasswordRequest request) {

        log.info("Received request to store password for: {}",
                request.getUsername());
        
        String response = passwordService.setPassword(request.getUsername(),request.getPassword());
        if(response.equals("Password stored successfully"))
        {
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        }
        return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
        
    }

    // Verify password
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequest request) {

        log.info("Login verification request for: {}",
                request.getUsername());

        boolean result = passwordService.login(
                request.getUsername(),
                request.getPassword()
        );

        if (result) {
            return ResponseEntity.ok("Login successful");
        }

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body("Invalid username or password");
    }

    // Delete password
    @DeleteMapping("/delete-password/{username}")
    public String deletePassword(@PathVariable String username) {

        log.info("Received request to delete password for: {}", username);

        return passwordService.deletePassword(username);
    }

    // Reset password
    @PutMapping("/reset-password")
    public String resetPassword(@RequestBody PasswordRequest request) {

        log.info("Received password reset request for: {}",request.getUsername());

        return passwordService.resetPassword(
                request.getUsername(),
                request.getPassword()
        );
    }
}


