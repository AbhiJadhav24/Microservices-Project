package com.example.orderservice.Fallback;

import com.example.orderservice.Client.UserClient;
import org.springframework.stereotype.Component;

@Component
public class UserFallback implements UserClient {

    @Override
    public Object getUser(Long id) {

        System.out.println("Fallback Executed!");

        return "User Service is temporarily down!";
    }
}
