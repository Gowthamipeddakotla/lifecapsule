package com.lifecapsule.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    // First page when the application starts
    @GetMapping("/")
    public String home() {
        return "index";
    }

    // Login page
    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    // Registration page
    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    // Dashboard page
    @GetMapping("/dashboard")
    public String dashboardPage() {
        return "index";
    }

    // Create capsule page
    @GetMapping("/createCapsule")
    public String createCapsule() {
        return "createCapsule";
    }

    @GetMapping("/add-memory")
    public String addMemoryPage() {
        return "add-memory";
    }
}