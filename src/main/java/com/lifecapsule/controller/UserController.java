package com.lifecapsule.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.lifecapsule.entity.User;
import com.lifecapsule.service.UserService;

@Controller
public class UserController {

@Autowired
private UserService userService;
@PostMapping("/register")
public String registerUser(User user) {

    System.out.println("Full Name: " + user.getFullName());
    System.out.println("Email: " + user.getEmail());
    System.out.println("Password: " + user.getPassword());

    userService.registerUser(user);

    return "redirect:/login";
}
@PostMapping("/login")
public String loginUser(
        @RequestParam String email,
        @RequestParam String password){

    User user = userService.loginUser(email,password);

    if(user != null){
        return "index";
    }

    return "login";
}
}