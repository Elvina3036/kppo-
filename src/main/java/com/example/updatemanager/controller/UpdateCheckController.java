package com.example.updatemanager.controller;

import com.example.updatemanager.entity.AppVersion;
import com.example.updatemanager.service.AppVersionService;
import com.example.updatemanager.service.UserDeviceService;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/update")
public class UpdateCheckController {

    private final AppVersionService appVersionService;
    private final UserDeviceService userDeviceService;

    public UpdateCheckController(
            AppVersionService appVersionService,
            UserDeviceService userDeviceService
    ) {
        this.appVersionService = appVersionService;
        this.userDeviceService = userDeviceService;
    }

    @GetMapping("/check")
    public Map<String, Object> checkUpdate(
            @RequestParam String userId,
            @RequestParam String current,
            @RequestParam String platform
    ) {
        userDeviceService.saveDevice(userId, platform, current);

        AppVersion latest = appVersionService.getLatestVersionByPlatform(platform);

        boolean updateAvailable = !latest.getVersion().equals(current);

        Map<String, Object> response = new HashMap<>();
        response.put("userId", userId);
        response.put("platform", platform);
        response.put("currentVersion", current);
        response.put("latestVersion", latest.getVersion());
        response.put("updateAvailable", updateAvailable);
        response.put("updateType", latest.getUpdateType());
        response.put("changelog", latest.getChangelog());

        return response;
    }
}