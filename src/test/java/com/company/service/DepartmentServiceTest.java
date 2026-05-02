package com.company.service;

import com.company.entity.Department;
import com.company.exception.ResourceNotFoundException;
import com.company.repository.DepartmentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataIntegrityViolationException;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class DepartmentServiceTest {

    @Mock
    private DepartmentRepository departmentRepository;

    @InjectMocks
    private DepartmentService departmentService;

    private Department department;

    @BeforeEach
    void setUp() {
        department = new Department("George Orwell", "British", 1903, "English novelist.");
        department.setId(1L);
    }

    @Test
    void testGetAllDepartments_returnsList() {
        List<Department> departments = Arrays.asList(department,
            new Department("Jane Austen", "British", 1775, "Romance novelist."));
        when(departmentRepository.findAll()).thenReturn(departments);

        List<Department> result = departmentService.getAllDepartments();

        assertThat(result).hasSize(2);
        verify(departmentRepository, times(1)).findAll();
    }

    @Test
    void testGetDepartmentById_found() {
        when(departmentRepository.findById(1L)).thenReturn(Optional.of(department));

        Department result = departmentService.getDepartmentById(1L);

        assertThat(result).isNotNull();
        assertThat(result.getName()).isEqualTo("George Orwell");
    }

    @Test
    void testGetDepartmentById_notFound_throwsException() {
        when(departmentRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> departmentService.getDepartmentById(999L));
    }

    @Test
    void testSaveDepartment_success() {
        when(departmentRepository.save(any(Department.class))).thenReturn(department);

        Department saved = departmentService.saveDepartment(department);

        assertThat(saved).isNotNull();
        assertThat(saved.getName()).isEqualTo("George Orwell");
        verify(departmentRepository, times(1)).save(department);
    }

    @Test
    void testSaveDepartment_dataIntegrityViolation_throwsException() {
        when(departmentRepository.save(any(Department.class)))
            .thenThrow(new DataIntegrityViolationException("Constraint violation",
                new RuntimeException("Duplicate entry")));

        assertThrows(DataIntegrityViolationException.class, () -> departmentService.saveDepartment(department));
    }

    @Test
    void testUpdateDepartment_success() {
        Department updated = new Department("Eric Blair", "British", 1903, "Pen name: George Orwell.");
        when(departmentRepository.findById(1L)).thenReturn(Optional.of(department));
        when(departmentRepository.save(any(Department.class))).thenReturn(department);

        Department result = departmentService.updateDepartment(1L, updated);

        assertThat(result).isNotNull();
        verify(departmentRepository).save(any(Department.class));
    }

    @Test
    void testUpdateDepartment_notFound_throwsException() {
        when(departmentRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () ->
            departmentService.updateDepartment(999L, department));
    }

    @Test
    void testSearchByName_delegatesToRepository() {
        when(departmentRepository.searchByName("orwell")).thenReturn(List.of(department));

        List<Department> result = departmentService.searchByName("orwell");

        assertThat(result).hasSize(1);
        verify(departmentRepository).searchByName("orwell");
    }

    @Test
    void testGetByLocation_delegatesToRepository() {
        when(departmentRepository.findByLocation("British")).thenReturn(List.of(department));

        List<Department> result = departmentService.getByLocation("British");

        assertThat(result).hasSize(1);
        verify(departmentRepository).findByLocation("British");
    }
}
