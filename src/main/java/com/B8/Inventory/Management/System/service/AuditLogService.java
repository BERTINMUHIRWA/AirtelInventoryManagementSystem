package com.B8.Inventory.Management.System.service;

import com.B8.Inventory.Management.System.model.AuditLog;
import com.B8.Inventory.Management.System.model.Asset;
import com.B8.Inventory.Management.System.model.Employee;
import com.B8.Inventory.Management.System.repository.AuditLogRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AuditLogService {

    private final AuditLogRepository auditLogRepo;

    public AuditLogService(AuditLogRepository auditLogRepo) {
        this.auditLogRepo = auditLogRepo;
    }

    public List<AuditLog> getAllLogs() {
        return auditLogRepo.findAll();
    }

    public void logAction(String action, Asset asset, Employee employee, String description) {
        AuditLog log = new AuditLog();
        log.setAction(action);
        log.setAsset(asset);
        log.setEmployee(employee);
        log.setDescription(description);
        log.setActionDate(LocalDateTime.now());
        auditLogRepo.save(log);
    }
}
