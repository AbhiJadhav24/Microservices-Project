package com.example.orderservice.Client;

import com.example.orderservice.Fallback.UserFallback;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
        name = "USER-SERVICE",
        fallback = UserFallback.class
)
public interface UserClient {

    @GetMapping("/users/{id}")
    Object getUser(@PathVariable Long id);
}
