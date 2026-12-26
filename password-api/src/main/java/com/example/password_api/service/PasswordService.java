package com.example.password_api.service;

import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;

@Service
public class PasswordService {

    private final Map<String, String> credentials = new HashMap<>();

    public String setPassword(String username, String password) {

        if (credentials.containsKey(username)) {

            credentials.put(username, password);
            return "Password updated successfully";

        }

        credentials.put(username, password);

        return "Password set successfully";
    }

    public String getPassword(String username) {

        return credentials.get(username);
    }
}    


