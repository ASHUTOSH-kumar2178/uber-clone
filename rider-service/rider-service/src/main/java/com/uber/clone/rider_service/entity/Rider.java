package com.uber.clone.rider_service.entity;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "riders")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Rider {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;   // Reference to Auth Service User

    private String name;

    private String email;

    private String phone;

    private String homeLocation;

    private String workLocation;
}

