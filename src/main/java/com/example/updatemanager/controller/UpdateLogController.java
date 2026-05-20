package com.example.updatemanager.controller;

import com.example.updatemanager.entity.UpdateLog;
import com.example.updatemanager.service.UpdateLogService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/update/log")
public class UpdateLogController {

    private final UpdateLogService service;

    public UpdateLogController(UpdateLogService service) {
        this.service = service;
    }

    @PostMapping
    public UpdateLog saveLog(
            @RequestParam String userId,
            @RequestParam String platform,
            @RequestParam String installedVersion
    ) {
        return service.saveLog(userId, platform, installedVersion);
    }

    @GetMapping
    public List<UpdateLog> getAllLogs() {
        return service.getAllLogs();
    }
}