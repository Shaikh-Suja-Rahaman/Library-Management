package com.company.service;

import com.company.dto.EmployeeDepartmentDTO;
import com.company.entity.Department;
import com.company.entity.Employee;
import com.company.exception.ResourceNotFoundException;
import com.company.repository.DepartmentRepository;
import com.company.repository.EmployeeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataIntegrityViolationException;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class EmployeeServiceTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @Mock
    private DepartmentRepository departmentRepository;

    @InjectMocks
    private EmployeeService employeeService;

    private Department department;
    private Employee employee;

    @BeforeEach
    void setUp() {
        department = new Department("George Orwell", "British", 1903, "English novelist.");
        department.setId(1L);

        employee = new Employee("Nineteen Eighty-Four", "Dystopian", 1949, "ISBN-001", 5, department);
        employee.setId(1L);
    }

    @Test
    void testGetAllEmployees_returnsList() {
        when(employeeRepository.findAll()).thenReturn(List.of(employee));

        List<Employee> result = employeeService.getAllEmployees();

        assertThat(result).hasSize(1);
        verify(employeeRepository).findAll();
    }

    @Test
    void testGetEmployeeById_found() {
        when(employeeRepository.findById(1L)).thenReturn(Optional.of(employee));

        Employee result = employeeService.getEmployeeById(1L);

        assertThat(result).isNotNull();
        assertThat(result.getName()).isEqualTo("Nineteen Eighty-Four");
    }

    @Test
    void testGetEmployeeById_notFound_throwsException() {
        when(employeeRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> employeeService.getEmployeeById(999L));
    }

    @Test
    void testSaveEmployee_success() {
        when(employeeRepository.save(any(Employee.class))).thenReturn(employee);

        Employee saved = employeeService.saveEmployee(employee);

        assertThat(saved).isNotNull();
        assertThat(saved.getName()).isEqualTo("Nineteen Eighty-Four");
        verify(employeeRepository).save(employee);
    }

    @Test
    void testSaveEmployee_duplicateEmail_throwsException() {
        when(employeeRepository.save(any(Employee.class)))
            .thenThrow(new DataIntegrityViolationException("Constraint violation",
                new RuntimeException("Unique index violation on ISBN")));

        assertThrows(DataIntegrityViolationException.class, () -> employeeService.saveEmployee(employee));
    }

    @Test
    void testUpdateEmployee_success() {
        Employee updated = new Employee("1984", "Dystopian Fiction", 1949, "ISBN-001", 10, department);
        when(employeeRepository.findById(1L)).thenReturn(Optional.of(employee));
        when(departmentRepository.findById(1L)).thenReturn(Optional.of(department));
        when(employeeRepository.save(any(Employee.class))).thenReturn(employee);

        Employee result = employeeService.updateEmployee(1L, updated, 1L);

        assertThat(result).isNotNull();
        verify(employeeRepository).save(any(Employee.class));
    }

    @Test
    void testUpdateEmployee_employeeNotFound_throwsException() {
        when(employeeRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
            () -> employeeService.updateEmployee(999L, employee, 1L));
    }

    @Test
    void testUpdateEmployee_departmentNotFound_throwsException() {
        when(employeeRepository.findById(1L)).thenReturn(Optional.of(employee));
        when(departmentRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
            () -> employeeService.updateEmployee(1L, employee, 999L));
    }

    @Test
    void testGetAllEmployeesWithDepartments_innerJoinResult() {
        EmployeeDepartmentDTO dto = new EmployeeDepartmentDTO(1L, "Nineteen Eighty-Four", "Dystopian",
            1949, "ISBN-001", 5, 1L, "George Orwell", "British", 1903);
        when(employeeRepository.findAllEmployeesWithDepartments()).thenReturn(List.of(dto));

        List<EmployeeDepartmentDTO> result = employeeService.getAllEmployeesWithDepartments();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getDepartmentName()).isEqualTo("George Orwell");
    }

    @Test
    void testGetEmployeesByRole_delegatesToRepository() {
        when(employeeRepository.findByRole("Dystopian")).thenReturn(List.of(employee));

        List<Employee> result = employeeService.getEmployeesByRole("Dystopian");

        assertThat(result).hasSize(1);
        verify(employeeRepository).findByRole("Dystopian");
    }

    @Test
    void testSearchByName_delegatesToRepository() {
        when(employeeRepository.searchByName("1984")).thenReturn(List.of(employee));

        List<Employee> result = employeeService.searchByName("1984");

        assertThat(result).hasSize(1);
        verify(employeeRepository).searchByName("1984");
    }
}
