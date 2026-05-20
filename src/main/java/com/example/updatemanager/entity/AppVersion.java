package com.example.updatemanager.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
public class AppVersion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String version;

    private String platform;

    private LocalDateTime releaseDate;

    private String changelog;

    @Enumerated(EnumType.STRING)
    private UpdateType updateType;

    private boolean active;
}