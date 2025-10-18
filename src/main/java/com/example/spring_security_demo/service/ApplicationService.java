package com.example.spring_security_demo.service;

import org.springframework.stereotype.Service;

@Service
public class ApplicationService {
    public String generateResponse(){
        return "Default String";
    }
}
