package com.uber.clone.driver_service.Driverrepository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.uber.clone.driver_service.entity.Driver;

@Repository
public interface DriverRespository  extends JpaRepository<Driver, Long> {
    List<Driver> findByOnlineTrue();
}
