package com.B8.Inventory.Management.System.repository;

import com.B8.Inventory.Management.System.model.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {
}
