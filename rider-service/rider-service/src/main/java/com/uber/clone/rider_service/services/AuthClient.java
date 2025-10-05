package com.uber.clone.rider_service.services;

import com.uber.clone.rider_service.entity.User;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.http.ResponseEntity;

@FeignClient(name = "AUTH-SERVICE")  // Eureka service name
public interface AuthClient {

    @GetMapping("/auth/user/{id}")
    ResponseEntity<User> getUserById(@PathVariable("id") Long id);
}
