package com.employee_system.Employee_System.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.employee_system.Employee_System.entity.EmployeeEntity;

public interface EmployeeSystemRepository extends JpaRepository<EmployeeEntity, Integer> {
}
