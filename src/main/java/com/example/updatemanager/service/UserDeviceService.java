package com.example.updatemanager.service;

import com.example.updatemanager.entity.UserDevice;
import com.example.updatemanager.repository.UserDeviceRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class UserDeviceService {

    private final UserDeviceRepository repository;

    public UserDeviceService(UserDeviceRepository repository) {
        this.repository = repository;
    }

    public UserDevice saveDevice(String userId, String platform, String currentVersion) {

        UserDevice device = repository.findByUserIdAndPlatform(userId, platform)
                .orElse(new UserDevice());

        device.setUserId(userId);
        device.setPlatform(platform);
        device.setCurrentVersion(currentVersion);
        device.setLastSeen(LocalDateTime.now());

        return repository.save(device);
    }

    public List<UserDevice> getAllDevices() {
        return repository.findAll();
    }
}