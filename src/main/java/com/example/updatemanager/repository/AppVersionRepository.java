package com.example.updatemanager.repository;

import com.example.updatemanager.entity.AppVersion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AppVersionRepository extends JpaRepository<AppVersion, Long> {

    Optional<AppVersion> findTopByPlatformAndActiveTrueOrderByReleaseDateDesc(String platform);
}