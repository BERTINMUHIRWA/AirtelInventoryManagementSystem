package com.B8.Inventory.Management.System.controller;

import com.B8.Inventory.Management.System.service.AssignmentService;
import com.B8.Inventory.Management.System.repository.AssetRepository;
import com.B8.Inventory.Management.System.repository.EmployeeRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
@RequestMapping("/assignments")
public class AssignmentController {

    private final AssignmentService assignmentService;
    private final AssetRepository assetRepo;
    private final EmployeeRepository employeeRepo;

    public AssignmentController(AssignmentService assignmentService,
                                AssetRepository assetRepo,
                                EmployeeRepository employeeRepo) {
        this.assignmentService = assignmentService;
        this.assetRepo = assetRepo;
        this.employeeRepo = employeeRepo;
    }

    @GetMapping
    public String listAssignments(Model model) {
        model.addAttribute("assignments", assignmentService.getAllAssignments());
        return "assignments/list";
    }

    @GetMapping("/assign")
    public String assignForm(Model model) {
        model.addAttribute("assets", assetRepo.findAll());
        model.addAttribute("employees", employeeRepo.findAll());
        return "assignments/assign";
    }

    @PostMapping("/assign")
    public String assignAsset(@RequestParam Long assetId,
                              @RequestParam Long employeeId,
                              @RequestParam(required = false) String returnDate) {
        LocalDate parsedReturnDate = (returnDate != null && !returnDate.isEmpty())
                ? LocalDate.parse(returnDate)
                : null;

        System.out.println("Assigning assetId=" + assetId + " to employeeId=" + employeeId);

        assignmentService.assignAsset(assetId, employeeId, parsedReturnDate);
        return "redirect:/assignments";
    }

    @GetMapping("/return/{id}")
    public String returnAsset(@PathVariable Long id) {
        assignmentService.returnAsset(id);
        return "redirect:/assignments";
    }
}
