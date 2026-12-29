package com.example.password_api.service;

import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j 
public class PasswordService {

    private final Map<String, String> credentials = new HashMap<>();

    public String setPassword(String username, String password) {

        if (credentials.containsKey(username)) {

            log.info("Password exist for student: {}" , username);
            return "Password already exists";

        }

        credentials.put(username, password);
        log.info("Password stored for user: {}" , username);

        return "Password stored successfully";
    }

    public String getPassword(String username) {

        if(!credentials.containsKey(username))
        {
            log.warn("Student not found: {}" , username);
            return "Password not found";
        }

        return credentials.get(username);

    }

    public boolean login(String username , String password)
    {

        if(!credentials.containsKey(username))
        {
            log.warn("Login failed: student not found");
            return false;
        }

        boolean isValid = credentials.get(username).equals(password);

        if(isValid)
        {
            log.info("Student login successful: {}" , username);
        }
        else{
            log.warn("login failed: invalid password for {}" , username);
        }

        return isValid;

    }

    // Delete password when student is deleted
    public String deletePassword(String username) {

        if (!credentials.containsKey(username)) {
            return "Password not found";
        }

        credentials.remove(username);

        log.info("Password deleted for user: {}", username);

        return "Password deleted successfully";
    }

    // Reset password during forgot password
    public String resetPassword(String username, String newPassword) {

        if (!credentials.containsKey(username)) {
            return "User not found";
        }

        credentials.put(username, newPassword);

        log.info("Password reset for user: {}", username);

        return "Password reset successfully";
    }

} 


