package com.uber.clone.rider_service.controller;


import com.uber.clone.rider_service.entity.Rider;
import com.uber.clone.rider_service.services.RiderService;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/riders")
@RequiredArgsConstructor
public class RiderController {

    private final RiderService riderService;

    @PostMapping("/register")
    public Rider registerRider(@RequestBody Rider rider) {
        return riderService.registerRider(rider);
    }

    @GetMapping("/{userId}")
    public Rider getRider(@PathVariable Long userId) {
        return riderService.getRiderByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Rider not found"));
    }

    @PutMapping("/{userId}")
    public Rider updateProfile(@PathVariable Long userId, @RequestBody Rider rider) {
        return riderService.updateRiderProfile(userId, rider);
    }
}

