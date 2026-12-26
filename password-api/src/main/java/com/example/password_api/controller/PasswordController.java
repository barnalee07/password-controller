package com.example.password_api.controller;
import com.example.password_api.request.PasswordRequest;
import com.example.password_api.service.PasswordService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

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

        log.info("Received request to set password for usr: {}" , request.getUsername());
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
} 
