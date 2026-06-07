package com.placement.predictor.controller;

import com.placement.predictor.dto.LoginRequest;
import com.placement.predictor.dto.LoginResponse;
import com.placement.predictor.dto.RegisterRequest;
import com.placement.predictor.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest request) {
        return userService.registerUser(request);
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {
        return userService.loginUser(request);
    }
}