package com.example.authservice.DTO;

import lombok.Data;

@Data
public class LoginRequest {

    private String username;
    private String password;
}
