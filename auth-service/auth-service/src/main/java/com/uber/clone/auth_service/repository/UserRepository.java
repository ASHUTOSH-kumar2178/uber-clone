package com.uber.clone.auth_service.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.stereotype.Repository;

import com.uber.clone.auth_service.entity.User;

@Repository
@EnableJpaRepositories(basePackages = "com.uber.clone.auth_service.repository")
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);
}
