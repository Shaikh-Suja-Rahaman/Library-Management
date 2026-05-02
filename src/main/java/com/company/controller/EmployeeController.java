package com.company.controller;

import com.company.dto.EmployeeDepartmentDTO;
import com.company.entity.Department;
import com.company.entity.Employee;
import com.company.exception.ResourceNotFoundException;
import com.company.service.DepartmentService;
import com.company.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService employeeService;
    private final DepartmentService departmentService;

    @Autowired
    public EmployeeController(EmployeeService employeeService, DepartmentService departmentService) {
        this.employeeService = employeeService;
        this.departmentService = departmentService;
    }

    /**
     * LIST all employees with department details (INNER JOIN view).
     */
    @GetMapping
    public String listEmployees(Model model) {
        List<EmployeeDepartmentDTO> employees = employeeService.getAllEmployeesWithDepartments();
        model.addAttribute("employees", employees);
        model.addAttribute("pageName", "All Employees");
        return "employees/list";
    }

    /**
     * SHOW add employee form.
     */
    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("employee", new Employee());
        model.addAttribute("departments", departmentService.getAllDepartments());
        model.addAttribute("pageName", "Add New Employee");
        model.addAttribute("formAction", "/employees/save");
        return "employees/form";
    }

    /**
     * SAVE new employee (Create).
     */
    @PostMapping("/save")
    public String saveEmployee(@Valid @ModelAttribute("employee") Employee employee,
                            BindingResult bindingResult,
                            @RequestParam("departmentId") Long departmentId,
                            Model model,
                            RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("departments", departmentService.getAllDepartments());
            model.addAttribute("pageName", "Add New Employee");
            model.addAttribute("formAction", "/employees/save");
            return "employees/form";
        }
        try {
            Department department = departmentService.getDepartmentById(departmentId);
            employee.setDepartment(department);
            employeeService.saveEmployee(employee);
            redirectAttributes.addFlashAttribute("successMessage", "Employee '" + employee.getName() + "' added successfully!");
        } catch (DataIntegrityViolationException e) {
            model.addAttribute("errorMessage", "Error: ISBN already exists or data integrity violation.");
            model.addAttribute("departments", departmentService.getAllDepartments());
            model.addAttribute("pageName", "Add New Employee");
            model.addAttribute("formAction", "/employees/save");
            return "employees/form";
        } catch (ResourceNotFoundException e) {
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("departments", departmentService.getAllDepartments());
            model.addAttribute("pageName", "Add New Employee");
            model.addAttribute("formAction", "/employees/save");
            return "employees/form";
        }
        return "redirect:/employees";
    }

    /**
     * SHOW edit employee form (Update).
     */
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        try {
            Employee employee = employeeService.getEmployeeById(id);
            model.addAttribute("employee", employee);
            model.addAttribute("departments", departmentService.getAllDepartments());
            model.addAttribute("selectedDepartmentId", employee.getDepartment().getId());
            model.addAttribute("pageName", "Edit Employee");
            model.addAttribute("formAction", "/employees/update/" + id);
            return "employees/form";
        } catch (ResourceNotFoundException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/employees";
        }
    }

    /**
     * UPDATE existing employee.
     */
    @PostMapping("/update/{id}")
    public String updateEmployee(@PathVariable Long id,
                              @Valid @ModelAttribute("employee") Employee employee,
                              BindingResult bindingResult,
                              @RequestParam("departmentId") Long departmentId,
                              Model model,
                              RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("departments", departmentService.getAllDepartments());
            model.addAttribute("selectedDepartmentId", departmentId);
            model.addAttribute("pageName", "Edit Employee");
            model.addAttribute("formAction", "/employees/update/" + id);
            return "employees/form";
        }
        try {
            employeeService.updateEmployee(id, employee, departmentId);
            redirectAttributes.addFlashAttribute("successMessage", "Employee updated successfully!");
        } catch (ResourceNotFoundException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        } catch (DataIntegrityViolationException e) {
            model.addAttribute("errorMessage", "Error: ISBN already in use by another employee.");
            model.addAttribute("departments", departmentService.getAllDepartments());
            model.addAttribute("selectedDepartmentId", departmentId);
            model.addAttribute("pageName", "Edit Employee");
            model.addAttribute("formAction", "/employees/update/" + id);
            return "employees/form";
        }
        return "redirect:/employees";
    }

    /**
     * VIEW single employee details.
     */
    @GetMapping("/{id}")
    public String viewEmployee(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        try {
            Employee employee = employeeService.getEmployeeById(id);
            model.addAttribute("employee", employee);
            model.addAttribute("pageName", "Employee Details");
            return "employees/detail";
        } catch (ResourceNotFoundException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/employees";
        }
    }
}
