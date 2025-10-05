package com.uber.clone.driver_service.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.uber.clone.driver_service.entity.Driver;
import com.uber.clone.driver_service.service.DriverService;

import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/drivers")

@RequiredArgsConstructor
public class DriverController {


      private final DriverService driverService;

    @PostMapping("/register")
    public ResponseEntity<Driver> register(@RequestBody Driver driver) {
        return ResponseEntity.ok(driverService.registerDriver(driver));
    }

    @PatchMapping("/{id}/go-online")
    public ResponseEntity<Driver> goOnline(@PathVariable Long id,
                                           @RequestParam double lat,
                                           @RequestParam double lon) {
        return ResponseEntity.ok(driverService.goOnline(id, lat, lon));
    }

    @PatchMapping("/{id}/go-offline")
    public ResponseEntity<Driver> goOffline(@PathVariable Long id) {
        return ResponseEntity.ok(driverService.goOffline(id));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Driver> getDriver(@PathVariable Long id) {
        return driverService.getDriver(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

}
