package com.example.authservice.Controller;

import com.example.authservice.DTO.LoginRequest;
import com.example.authservice.Security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final JwtUtil jwtUtil;

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {

        if (request.getUsername().equals("admin")
                && request.getPassword().equals("admin")) {

            return jwtUtil.generateToken(request.getUsername());
        }

        throw new RuntimeException("Invalid Credentials");
    }
}
