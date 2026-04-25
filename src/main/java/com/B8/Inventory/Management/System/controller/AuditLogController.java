package com.B8.Inventory.Management.System.controller;

import com.B8.Inventory.Management.System.service.AuditLogService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AuditLogController {

    private final AuditLogService auditLogService;

    public AuditLogController(AuditLogService auditLogService) {
        this.auditLogService = auditLogService;
    }

    @GetMapping("/audit-logs")
    public String listLogs(Model model) {
        model.addAttribute("logs", auditLogService.getAllLogs());
        return "auditlogs/list";
    }
}
