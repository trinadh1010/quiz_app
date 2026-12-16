package com.trinadh.quizapp.model;

import lombok.Data;

@Data
public class RegisterRequest {

    private String username;
    private String password;
    private Role role;
}