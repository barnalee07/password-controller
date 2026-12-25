package com.example.password_api;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

@RestController
public class PasswordController {
    
    private static final Logger logger =
        LoggerFactory.getLogger(PasswordController.class);
    String password = "";

    // API 1: Set Password
    @PostMapping("/set-password")
    public String setPassword(@RequestBody String newPassword) {

        password = newPassword;
        logger.info("Password updated successfully");

        return "Password set successfully";
    }

    // API 2: Get Password
    @GetMapping("/get-password")
    public String getPassword() {

        logger.info("Received request to retrieve password");

        return password;
    }
} 
