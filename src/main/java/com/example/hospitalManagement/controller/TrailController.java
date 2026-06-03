package com.example.hospitalManagement.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TrailController {

    @GetMapping("/")
    public String checkHealth(){
        return  "Hello from hospital management changeddd";
    }
}
