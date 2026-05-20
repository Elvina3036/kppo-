package com.example.updatemanager.service;

import com.example.updatemanager.dto.AppVersionRequest;
import com.example.updatemanager.entity.AppVersion;
import com.example.updatemanager.repository.AppVersionRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

import java.util.List;

@Service
public class AppVersionService {

    private final AppVersionRepository repository;

    public AppVersionService(AppVersionRepository repository) {
        this.repository = repository;
    }

    public List<AppVersion> getAllVersions() {
        return repository.findAll();
    }

    public AppVersion createVersion(AppVersionRequest request) {

        AppVersion appVersion = new AppVersion();

        appVersion.setVersion(request.getVersion());
        appVersion.setPlatform(request.getPlatform());
        appVersion.setChangelog(request.getChangelog());
        appVersion.setUpdateType(request.getUpdateType());
        appVersion.setReleaseDate(LocalDateTime.now());
        appVersion.setActive(request.getActive());

        return repository.save(appVersion);
    }

    public AppVersion updateVersion(Long id, AppVersionRequest request) {

        AppVersion appVersion = repository.findById(id)
                .orElseThrow();

        appVersion.setVersion(request.getVersion());
        appVersion.setPlatform(request.getPlatform());
        appVersion.setChangelog(request.getChangelog());
        appVersion.setActive(request.getActive());
        appVersion.setUpdateType(request.getUpdateType());

        return repository.save(appVersion);
    }

    public void deleteVersion(Long id) {
        repository.deleteById(id);
    }
    public AppVersion getLatestVersionByPlatform(String platform) {
        return repository.findTopByPlatformAndActiveTrueOrderByReleaseDateDesc(platform)
                .orElseThrow();
    }
}