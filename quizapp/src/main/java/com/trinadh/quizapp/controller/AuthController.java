package com.trinadh.quizapp.controller;

import com.trinadh.quizapp.model.LoginRequest;
import com.trinadh.quizapp.model.LoginResponse;
import com.trinadh.quizapp.model.RegisterRequest;
import com.trinadh.quizapp.service.AuthService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/Auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @RequestBody LoginRequest request) {

        return ResponseEntity.ok(
                authService.login(request)
        );
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(
            @RequestBody RegisterRequest request) {

        return authService.register(request);
    }
}