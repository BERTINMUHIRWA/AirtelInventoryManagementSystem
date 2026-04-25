package com.B8.Inventory.Management.System.service;

import com.B8.Inventory.Management.System.model.Assignment;
import com.B8.Inventory.Management.System.model.Asset;
import com.B8.Inventory.Management.System.model.Employee;
import com.B8.Inventory.Management.System.repository.AssignmentRepository;
import com.B8.Inventory.Management.System.repository.AssetRepository;
import com.B8.Inventory.Management.System.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class AssignmentService {

    private final AssignmentRepository assignmentRepo;
    private final AssetRepository assetRepo;
    private final EmployeeRepository employeeRepo;
    private final AuditLogService auditLogService;

    public AssignmentService(AssignmentRepository assignmentRepo,
                             AssetRepository assetRepo,
                             EmployeeRepository employeeRepo,
                             AuditLogService auditLogService) {
        this.assignmentRepo = assignmentRepo;
        this.assetRepo = assetRepo;
        this.employeeRepo = employeeRepo;
        this.auditLogService = auditLogService;
    }

    public List<Assignment> getAllAssignments() {
        return assignmentRepo.findAll();
    }

    public Assignment assignAsset(Long assetId, Long employeeId, LocalDate expectedReturnDate) {
        Asset asset = assetRepo.findById(assetId).orElseThrow();
        Employee employee = employeeRepo.findById(employeeId).orElseThrow();

        Assignment assignment = new Assignment();
        assignment.setAsset(asset);
        assignment.setEmployee(employee);
        assignment.setAssignedDate(LocalDate.now());
        assignment.setExpectedReturnDate(expectedReturnDate);
        assignment.setStatus("ASSIGNED");

        asset.setStatus("ASSIGNED");
        assetRepo.save(asset);

        Assignment saved = assignmentRepo.save(assignment);

        // Log assignment
        auditLogService.logAction("ASSIGN", asset, employee,
                "Asset assigned to employee: " + employee.getName());

        return saved;
    }

    public void returnAsset(Long assignmentId) {
        Assignment assignment = assignmentRepo.findById(assignmentId).orElseThrow();
        assignment.setActualReturnDate(LocalDate.now());
        assignment.setStatus("RETURNED");

        Asset asset = assignment.getAsset();
        asset.setStatus("AVAILABLE");
        assetRepo.save(asset);

        assignmentRepo.save(assignment);

        // Log return
        auditLogService.logAction("RETURN", asset, assignment.getEmployee(),
                "Asset returned by employee: " + assignment.getEmployee().getName());
    }
}
