package com.company.controller;

import com.company.service.DepartmentService;
import com.company.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final EmployeeService employeeService;
    private final DepartmentService departmentService;

    @Autowired
    public HomeController(EmployeeService employeeService, DepartmentService departmentService) {
        this.employeeService = employeeService;
        this.departmentService = departmentService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("totalEmployees", employeeService.getAllEmployees().size());
        model.addAttribute("totalDepartments", departmentService.getAllDepartments().size());
        model.addAttribute("recentEmployees", employeeService.getAllEmployeesWithDepartments());
        model.addAttribute("pageName", "Library Dashboard");
        return "index";
    }
}
