package com.employee_system.Employee_System.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.employee_system.Employee_System.entity.EmployeeEntity;
import com.employee_system.Employee_System.repository.EmployeeSystemRepository;

@Service
public class EmployeeSystemService {

    @Autowired
    private EmployeeSystemRepository repository;

    // SAVE or UPDATE
    public void saveEmployee(EmployeeEntity employee) {
        repository.save(employee);
    }

    // FETCH ALL
    public List<EmployeeEntity> getAllEmp() {
        return repository.findAll();
    }

    // FETCH BY ID
    public EmployeeEntity getEmpById(int id) {
        return repository.findById(id).orElse(null);
    }

    // DELETE
    public void deleteEmp(int id) {
        repository.deleteById(id);
    }
}

