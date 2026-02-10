package com.employee_system.Employee_System.controller;

// import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.employee_system.Employee_System.entity.EmployeeEntity;
import com.employee_system.Employee_System.service.EmployeeSystemService;

@Controller
public class EmployeeSystemController {

    @Autowired
    private EmployeeSystemService service;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("emp", service.getAllEmp());
        return "index";
    }

    @GetMapping("/add_employee")
    public String showAddEmployeePage(Model model) {
        model.addAttribute("employee", new EmployeeEntity());
        return "add_employee";
    }

    @PostMapping("/register")
    public String register(@ModelAttribute("employee") EmployeeEntity employee) {
        service.saveEmployee(employee);
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable int id, Model model) {
        model.addAttribute("employee", service.getEmpById(id));
        return "edit_employee";
    }

    @PostMapping("/update")
    public String update(@ModelAttribute("employee") EmployeeEntity employee) {
        service.saveEmployee(employee);
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable int id) {
        service.deleteEmp(id);
        return "redirect:/";
    }
}
