package com.example.updatemanager.dto;

import com.example.updatemanager.entity.UpdateType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class AppVersionRequest {

    @NotBlank(message = "Version is required")
    private String version;

    @NotBlank(message = "Platform is required")
    private String platform;

    @NotBlank(message = "Changelog is required")
    private String changelog;

    @NotNull(message = "Update type is required")
    private UpdateType updateType;

    @NotNull(message = "Active status is required")
    private Boolean active;

    public String getVersion() {
        return version;
    }

    public String getPlatform() {
        return platform;
    }

    public String getChangelog() {
        return changelog;
    }

    public UpdateType getUpdateType() {
        return updateType;
    }

    public Boolean getActive() {
        return active;
    }
}