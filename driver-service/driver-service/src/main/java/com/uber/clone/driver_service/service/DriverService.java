package com.uber.clone.driver_service.service;

import java.util.Optional;

import org.springframework.data.geo.Point;
import org.springframework.data.redis.core.GeoOperations;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import com.uber.clone.driver_service.Driverrepository.DriverRespository;
import com.uber.clone.driver_service.entity.Driver;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DriverService {

    private static final String REDIS_GEO_KEY = "drivers:locations";

    private final DriverRespository driverRepository;
    private final RedisTemplate<String, Object> redisTemplate;

    // ✅ Register a new driver
    public Driver registerDriver(Driver driver) {
        driver.setOnline(false);
        return driverRepository.save(driver);
    }

    // ✅ Mark driver online and store location in Redis GEO
    public Driver goOnline(Long driverId, Double lat, Double lon) {
        Driver driver = driverRepository.findById(driverId)
                .orElseThrow(() -> new RuntimeException("Driver not found"));

        driver.setOnline(true);
        driver.setCurrentLat(lat);
        driver.setCurrentLon(lon);
        driverRepository.save(driver);

        GeoOperations<String, Object> geoOps = redisTemplate.opsForGeo();
        geoOps.add(REDIS_GEO_KEY, new Point(lon, lat), "driver:" + driverId);

        return driver;
    }

    // ✅ Mark driver offline and remove from Redis GEO
    public Driver goOffline(Long driverId) {
        Driver driver = driverRepository.findById(driverId)
                .orElseThrow(() -> new RuntimeException("Driver not found"));

        driver.setOnline(false);
        driverRepository.save(driver);

        GeoOperations<String, Object> geoOps = redisTemplate.opsForGeo();
        geoOps.remove(REDIS_GEO_KEY, "driver:" + driverId);

        return driver;
    }

    // ✅ Get driver details
    public Optional<Driver> getDriver(Long driverId) {
        return driverRepository.findById(driverId);
    }
}
