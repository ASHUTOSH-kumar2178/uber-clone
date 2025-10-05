package com.uber.clone.driver_service.entity;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

public class User {

    private Long userId;

    private String name;
    

    private String email;

    private String password;

    private String role;

}
