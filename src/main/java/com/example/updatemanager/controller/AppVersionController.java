package com.example.updatemanager.controller;

import com.example.updatemanager.dto.AppVersionRequest;
import com.example.updatemanager.entity.AppVersion;
import com.example.updatemanager.service.AppVersionService;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/versions")

public class AppVersionController {

    private final AppVersionService service;

    public AppVersionController(AppVersionService service) {
        this.service = service;
    }

    @GetMapping
    public List<AppVersion> getAllVersions() {
        return service.getAllVersions();
    }

    @PostMapping
    public AppVersion createVersion(@Valid @RequestBody AppVersionRequest request) {
        return service.createVersion(request);
    }

    @PutMapping("/{id}")
    public AppVersion updateVersion(
            @PathVariable Long id,
            @Valid @RequestBody AppVersionRequest request
    ) {
        return service.updateVersion(id, request);
    }

    @DeleteMapping("/{id}")
    public void deleteVersion(@PathVariable Long id) {
        service.deleteVersion(id);
    }
    @GetMapping("/latest/{platform}")
    public AppVersion getLatestVersionByPlatform(@PathVariable String platform) {
        return service.getLatestVersionByPlatform(platform);
    }
}