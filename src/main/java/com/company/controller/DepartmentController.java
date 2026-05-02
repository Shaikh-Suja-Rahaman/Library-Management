package com.company.controller;

import com.company.entity.Department;
import com.company.exception.ResourceNotFoundException;
import com.company.service.DepartmentService;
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
@RequestMapping("/departments")
public class DepartmentController {

    private final DepartmentService departmentService;

    @Autowired
    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    /**
     * LIST all departments.
     */
    @GetMapping
    public String listDepartments(Model model) {
        List<Department> departments = departmentService.getAllDepartments();
        model.addAttribute("departments", departments);
        model.addAttribute("pageName", "All Departments");
        return "departments/list";
    }

    /**
     * SHOW add department form.
     */
    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("department", new Department());
        model.addAttribute("pageName", "Add New Department");
        model.addAttribute("formAction", "/departments/save");
        return "departments/form";
    }

    /**
     * SAVE new department (Create).
     */
    @PostMapping("/save")
    public String saveDepartment(@Valid @ModelAttribute("department") Department department,
                              BindingResult bindingResult,
                              Model model,
                              RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("pageName", "Add New Department");
            model.addAttribute("formAction", "/departments/save");
            return "departments/form";
        }
        try {
            departmentService.saveDepartment(department);
            redirectAttributes.addFlashAttribute("successMessage", "Department '" + department.getName() + "' added successfully!");
        } catch (DataIntegrityViolationException e) {
            model.addAttribute("errorMessage", "Error saving department: " + e.getMessage());
            model.addAttribute("pageName", "Add New Department");
            model.addAttribute("formAction", "/departments/save");
            return "departments/form";
        }
        return "redirect:/departments";
    }

    /**
     * SHOW edit department form (Update).
     */
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        try {
            Department department = departmentService.getDepartmentById(id);
            model.addAttribute("department", department);
            model.addAttribute("pageName", "Edit Department");
            model.addAttribute("formAction", "/departments/update/" + id);
            return "departments/form";
        } catch (ResourceNotFoundException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/departments";
        }
    }

    /**
     * UPDATE existing department.
     */
    @PostMapping("/update/{id}")
    public String updateDepartment(@PathVariable Long id,
                                @Valid @ModelAttribute("department") Department department,
                                BindingResult bindingResult,
                                Model model,
                                RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("pageName", "Edit Department");
            model.addAttribute("formAction", "/departments/update/" + id);
            return "departments/form";
        }
        try {
            departmentService.updateDepartment(id, department);
            redirectAttributes.addFlashAttribute("successMessage", "Department updated successfully!");
        } catch (ResourceNotFoundException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        } catch (DataIntegrityViolationException e) {
            model.addAttribute("errorMessage", "Error updating department: " + e.getMessage());
            model.addAttribute("pageName", "Edit Department");
            model.addAttribute("formAction", "/departments/update/" + id);
            return "departments/form";
        }
        return "redirect:/departments";
    }

    /**
     * VIEW single department details.
     */
    @GetMapping("/{id}")
    public String viewDepartment(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        try {
            Department department = departmentService.getDepartmentById(id);
            model.addAttribute("department", department);
            model.addAttribute("pageName", "Department Details");
            return "departments/detail";
        } catch (ResourceNotFoundException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/departments";
        }
    }
}
