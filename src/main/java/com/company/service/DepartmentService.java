package com.company.service;

import com.company.entity.Department;
import com.company.exception.ResourceNotFoundException;
import com.company.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class DepartmentService {

    private final DepartmentRepository departmentRepository;

    @Autowired
    public DepartmentService(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    /**
     * Retrieve all departments.
     */
    @Transactional(readOnly = true)
    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    /**
     * Find department by ID.
     */
    @Transactional(readOnly = true)
    public Department getDepartmentById(Long id) {
        return departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department", id));
    }

    /**
     * Create a new department.
     */
    public Department saveDepartment(Department department) {
        try {
            return departmentRepository.save(department);
        } catch (DataIntegrityViolationException e) {
            throw new DataIntegrityViolationException("Failed to save department: " + e.getMostSpecificCause().getMessage());
        }
    }

    /**
     * Update an existing department.
     */
    public Department updateDepartment(Long id, Department updatedDepartment) {
        Department existing = getDepartmentById(id);
        existing.setName(updatedDepartment.getName());
        existing.setLocation(updatedDepartment.getLocation());
        existing.setEstablishedYear(updatedDepartment.getEstablishedYear());
        existing.setDescription(updatedDepartment.getDescription());
        try {
            return departmentRepository.save(existing);
        } catch (DataIntegrityViolationException e) {
            throw new DataIntegrityViolationException("Failed to update department: " + e.getMostSpecificCause().getMessage());
        }
    }

    /**
     * Search departments by name.
     */
    @Transactional(readOnly = true)
    public List<Department> searchByName(String name) {
        return departmentRepository.searchByName(name);
    }

    /**
     * Find departments by location.
     */
    @Transactional(readOnly = true)
    public List<Department> getByLocation(String location) {
        return departmentRepository.findByLocation(location);
    }
}
