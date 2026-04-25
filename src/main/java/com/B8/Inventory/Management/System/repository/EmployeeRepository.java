package com.B8.Inventory.Management.System.repository;

import com.B8.Inventory.Management.System.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {}