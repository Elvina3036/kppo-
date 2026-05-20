package com.example.updatemanager.controller;

import com.example.updatemanager.dto.AppVersionRequest;
import com.example.updatemanager.entity.AppVersion;
import com.example.updatemanager.service.AppVersionService;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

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
    @GetMapping("/report")
    public ResponseEntity<String> generateReport() {

        List<AppVersion> versions = service.getAllVersions();

        StringBuilder report = new StringBuilder();

        report.append("APP VERSIONS REPORT\n\n");

        for (AppVersion version : versions) {

            report.append("ID: ").append(version.getId()).append("\n");
            report.append("Version: ").append(version.getVersion()).append("\n");
            report.append("Platform: ").append(version.getPlatform()).append("\n");
            report.append("Changelog: ").append(version.getChangelog()).append("\n");
            report.append("Update Type: ").append(version.getUpdateType()).append("\n");
            report.append("Active: ").append(version.isActive()).append("\n");
            report.append("------------------------\n");
        }

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=report.txt")
                .contentType(MediaType.TEXT_PLAIN)
                .body(report.toString());
    }
}