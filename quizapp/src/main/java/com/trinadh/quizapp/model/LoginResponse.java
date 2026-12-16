
package com.trinadh.quizapp.model;

public class LoginResponse {

    private String message;
    private String username;
    private Role role;

    public LoginResponse() {
    }

    public LoginResponse(String message, String username, Role role) {
        this.message = message;
        this.username = username;
        this.role = role;
    }

    public String getMessage() {
        return message;
    }

    public String getUsername() {
        return username;
    }

    public Role getRole() {
        return role;
    }
}
