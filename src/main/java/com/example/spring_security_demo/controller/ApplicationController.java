package com.example.spring_security_demo.controller;

import com.example.spring_security_demo.service.ApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ApplicationController {

    @Autowired
    ApplicationService applicationService;

    @GetMapping("/data")
    public ResponseEntity<String> getResponse(){
        String response=applicationService.generateResponse();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/public/data")
    public ResponseEntity<String> getPublicDataResponse(){
        String response="Public Data Response";
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/controlledData")
    public ResponseEntity<String> getDataResponse(){
        String response="ControlledData";
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/secure")
    public ResponseEntity<String> getResp(){
        return ResponseEntity.status(HttpStatus.OK).body("Secure Response");
    }
}
