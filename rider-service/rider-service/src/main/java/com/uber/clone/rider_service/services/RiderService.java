package com.uber.clone.rider_service.services;

import com.uber.clone.rider_service.entity.Rider;

import com.uber.clone.rider_service.repository.RiderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class RiderService {

    private final RiderRepository riderRepository;
    private final AuthClient authClient; // <-- Injected Feign Client

    public Rider registerRider(Rider rider) {
        // 1️⃣ Call Auth Service to check if user exists
        Object userResponse = authClient.getUserById(rider.getUserId());

        if (userResponse == null) {
            throw new RuntimeException("User not found in Auth Service");
        }

        // 2️⃣ Optionally, check role
        Map<String, Object> userMap = (Map<String, Object>) userResponse;
        if (!"RIDER".equals(userMap.get("role"))) {
            throw new RuntimeException("User role is not RIDER");
        }

        // 3️⃣ Save Rider profile
        return riderRepository.save(rider);
    }

    public Optional<Rider> getRiderByUserId(Long userId) {
        return riderRepository.findByUserId(userId);
    }

    public Rider updateRiderProfile(Long userId, Rider updatedRider) {
        Rider rider = riderRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Rider not found"));

        rider.setPhone(updatedRider.getPhone());
        rider.setHomeLocation(updatedRider.getHomeLocation());
        rider.setWorkLocation(updatedRider.getWorkLocation());
        return riderRepository.save(rider);
    }
}
