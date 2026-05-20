package com.example.updatemanager.controller;

import com.example.updatemanager.entity.UserDevice;
import com.example.updatemanager.service.UserDeviceService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/devices")
public class UserDeviceController {

    private final UserDeviceService service;

    public UserDeviceController(UserDeviceService service) {
        this.service = service;
    }

    @PostMapping
    public UserDevice saveDevice(
            @RequestParam String userId,
            @RequestParam String platform,
            @RequestParam String currentVersion
    ) {
        return service.saveDevice(userId, platform, currentVersion);
    }

    @GetMapping
    public List<UserDevice> getAllDevices() {
        return service.getAllDevices();
    }
}