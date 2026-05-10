package com.foodordering.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "<h1>Online Food Ordering System API is Running!</h1>" +
               "<p>The backend is successfully connected to MySQL via XAMPP.</p>" +
               "<ul>" +
               "<li><b>API Base:</b> /api/v1</li>" +
               "<li><b>Auth:</b> /api/v1/auth</li>" +
               "<li><b>Food:</b> /api/v1/food</li>" +
               "</ul>";
    }
}
