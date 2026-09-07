package com.lifecapsule.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lifecapsule.entity.User;
import com.lifecapsule.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public void registerUser(User user) {

        userRepository.save(user);

    }

    public User loginUser(String email, String password){

    User user = userRepository.findByEmail(email).orElse(null);

    if(user != null && user.getPassword().equals(password)){
        return user;
    }

    return null;
}
}