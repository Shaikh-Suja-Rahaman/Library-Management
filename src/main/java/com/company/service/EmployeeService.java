package com.company.service;

import com.company.dto.EmployeeDepartmentDTO;
import com.company.entity.Department;
import com.company.entity.Employee;
import com.company.exception.ResourceNotFoundException;
import com.company.repository.DepartmentRepository;
import com.company.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;

    @Autowired
    public EmployeeService(EmployeeRepository employeeRepository, DepartmentRepository departmentRepository) {
        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
    }

    /**
     * Retrieve all employees.
     */
    @Transactional(readOnly = true)
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    /**
     * Find employee by ID.
     */
    @Transactional(readOnly = true)
    public Employee getEmployeeById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee", id));
    }

    /**
     * Create a new employee.
     */
    public Employee saveEmployee(Employee employee) {
        try {
            return employeeRepository.save(employee);
        } catch (DataIntegrityViolationException e) {
            throw new DataIntegrityViolationException(
                "Failed to save employee. ISBN may already exist: " + e.getMostSpecificCause().getMessage());
        }
    }

    /**
     * Update an existing employee.
     */
    public Employee updateEmployee(Long id, Employee updatedEmployee, Long departmentId) {
        Employee existing = getEmployeeById(id);
        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Department", departmentId));

        existing.setName(updatedEmployee.getName());
        existing.setRole(updatedEmployee.getRole());
        existing.setJoinedYear(updatedEmployee.getJoinedYear());
        existing.setEmail(updatedEmployee.getEmail());
        existing.setSalary(updatedEmployee.getSalary());
        existing.setDepartment(department);

        try {
            return employeeRepository.save(existing);
        } catch (DataIntegrityViolationException e) {
            throw new DataIntegrityViolationException(
                "Failed to update employee. ISBN may already be in use: " + e.getMostSpecificCause().getMessage());
        }
    }

    /**
     * Get all employees with department details using INNER JOIN custom query.
     */
    @Transactional(readOnly = true)
    public List<EmployeeDepartmentDTO> getAllEmployeesWithDepartments() {
        return employeeRepository.findAllEmployeesWithDepartments();
    }

    /**
     * Get employees by role.
     */
    @Transactional(readOnly = true)
    public List<Employee> getEmployeesByRole(String role) {
        return employeeRepository.findByRole(role);
    }

    /**
     * Search employees by name.
     */
    @Transactional(readOnly = true)
    public List<Employee> searchByName(String name) {
        return employeeRepository.searchByName(name);
    }

    /**
     * Get employees by department.
     */
    @Transactional(readOnly = true)
    public List<Employee> getEmployeesByDepartment(Long departmentId) {
        return employeeRepository.findByDepartmentId(departmentId);
    }
}
