package com.B8.Inventory.Management.System.service;

import com.B8.Inventory.Management.System.model.Employee;
import com.B8.Inventory.Management.System.repository.EmployeeRepository; // You likely have this
import org.springframework.stereotype.Service;
import java.util.List;

@Service // CRITICAL: This tells Spring to create this bean
public class EmployeeService {

    private final EmployeeRepository repository;

    // Constructor injection for the repository
    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public void saveEmployee(Employee employee) {
        repository.save(employee);
    }

    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }
}