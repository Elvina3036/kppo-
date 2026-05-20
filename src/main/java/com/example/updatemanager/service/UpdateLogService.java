package com.example.updatemanager.service;

import com.example.updatemanager.entity.UpdateLog;
import com.example.updatemanager.repository.UpdateLogRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class UpdateLogService {

    private final UpdateLogRepository repository;

    public UpdateLogService(UpdateLogRepository repository) {
        this.repository = repository;
    }

    public UpdateLog saveLog(String userId, String platform, String installedVersion) {
        UpdateLog log = new UpdateLog();

        log.setUserId(userId);
        log.setPlatform(platform);
        log.setInstalledVersion(installedVersion);
        log.setInstalledAt(LocalDateTime.now());

        return repository.save(log);
    }

    public List<UpdateLog> getAllLogs() {
        return repository.findAll();
    }
}