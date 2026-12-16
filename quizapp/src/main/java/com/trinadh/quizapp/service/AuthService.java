
package com.trinadh.quizapp.service;

import com.trinadh.quizapp.dao.UserDao;
import com.trinadh.quizapp.model.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AuthService {

    @Autowired
    private UserDao userDao;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public LoginResponse login(LoginRequest request) {

        User user = userDao.findByUsername(request.getUsername())
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.UNAUTHORIZED,
                                "Invalid username or password"
                        )
                );

        if (!passwordEncoder.matches(
                request.getPassword(),
                user.getPassword())) {

            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Invalid username or password"
            );
        }

        return new LoginResponse(
                "Login successful",
                user.getUsername(),
                user.getRole()
        );
    }

    public ResponseEntity<String> register(RegisterRequest request) {

        // Check whether username already exists
        if (userDao.existsByUsername(request.getUsername())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Username already exists"
            );
        }

        // Validate role
        if (request.getRole() == null ||
                request.getRole() == Role.ADMIN) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Only TEACHER and STUDENT registration is allowed"
            );
        }

        // Create new user
        User user = new User();

        user.setUsername(request.getUsername());

        // Encrypt password using BCrypt
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        user.setRole(request.getRole());

        // Save user in PostgreSQL
        userDao.save(user);

        return ResponseEntity.ok("Registration successful");
    }
}
