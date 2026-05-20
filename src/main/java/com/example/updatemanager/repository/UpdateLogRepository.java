package com.example.updatemanager.repository;

import com.example.updatemanager.entity.UpdateLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UpdateLogRepository extends JpaRepository<UpdateLog, Long> {
}