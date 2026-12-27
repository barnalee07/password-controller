package com.example.password_api.service;

import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;
import com.example.password_api.model.Student;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j 
public class PasswordService {

    private final Map<String, Student> credentials = new HashMap<>();

    public String setPassword(String username, String password) {

        if (credentials.containsKey(username)) {

            Student student = credentials.get(username);
            student.setPassword(password);
            log.info("Password updated for student: {}" , username);

            return "Student Password updated successfully";

        }

        Student student = new Student(username, password);
        credentials.put(username, student);
        log.info("New Student registered: {}" , username);

        return "Student registered successfully";
    }

    public String getPassword(String username) {

        Student student = credentials.get(username);
        if(student == null)
        {
            log.warn("Student not found: {}" , username);
            return null;
        }

        return student.getPassword();

    }

    public boolean login(String username , String password)
    {

        Student student = credentials.get(username);

        if(student == null)
        {
            log.warn("Login failed: student not found");
            return false;
        }

        boolean isValid = student.getPassword().equals(password);

        if(isValid)
        {
            log.info("Student login successful: {}" , username);
        }
        else{
            log.warn("login failed: invalid password for {}" , username);
        }

        return isValid;

    }
}    


