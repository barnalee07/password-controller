package com.example.password_api;
import org.springframework.web.bind.annotation.*;

@RestController
public class PasswordController {

    String password = "";

    // API 1: Set Password
    @PostMapping("/set-password")
    public String setPassword(@RequestBody String newPassword) {

        password = newPassword;

        return "Password set successfully";
    }

    // API 2: Get Password
    @GetMapping("/get-password")
    public String getPassword() {

        return password;
    }
} 
