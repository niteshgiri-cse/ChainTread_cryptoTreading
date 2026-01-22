package com.nitesh.CryptoTreading.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/home")
public class HealthCheck {
@GetMapping
    public String home(){
    return "Backend run properly";
}
}
