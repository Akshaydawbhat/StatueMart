package com.statuemart.userservice.controller;

import com.statuemart.userservice.dto.LoginRequest;
import com.statuemart.userservice.dto.LoginResponse;
import com.statuemart.userservice.dto.UserDTO;
import com.statuemart.userservice.model.User;
import com.statuemart.userservice.service.JwtService;
import com.statuemart.userservice.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserService userService;
    @Autowired private JwtService jwtService;

    @PostMapping("/register")
    public ResponseEntity<UserDTO> register(@RequestBody User user) {
        User saved = userService.register(user);
        return ResponseEntity.ok(new UserDTO(saved.getEmail(), saved.getName(), saved.getRole()));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest login) {
        if (!userService.validateCredentials(login.getEmail(), login.getPassword())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
        }

        User user = userService.findByEmail(login.getEmail()).get();
        String token = jwtService.generateToken(user);
        return ResponseEntity.ok(new LoginResponse(token, new UserDTO(user.getEmail(), user.getName(), user.getRole())));
    }
}