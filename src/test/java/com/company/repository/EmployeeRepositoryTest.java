package com.company.repository;

import com.company.dto.EmployeeDepartmentDTO;
import com.company.entity.Department;
import com.company.entity.Employee;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class EmployeeRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private EmployeeRepository employeeRepository;

    private Department department;
    private Employee employee1;
    private Employee employee2;

    @BeforeEach
    void setUp() {
        department = entityManager.persistAndFlush(
            new Department("George Orwell", "British", 1903, "English novelist."));

        Department department2 = entityManager.persistAndFlush(
            new Department("Jane Austen", "British", 1775, "Romance novelist."));

        employee1 = entityManager.persistAndFlush(
            new Employee("Nineteen Eighty-Four", "Dystopian", 1949, "ISBN-001", 5, department));
        employee2 = entityManager.persistAndFlush(
            new Employee("Animal Farm", "Satire", 1945, "ISBN-002", 3, department));
        entityManager.persistAndFlush(
            new Employee("Pride and Prejudice", "Romance", 1813, "ISBN-003", 9, department2));
    }

    @Test
    void testFindAll_returnsAllEmployees() {
        List<Employee> employees = employeeRepository.findAll();
        assertThat(employees).hasSize(3);
    }

    @Test
    void testFindById_exists() {
        Optional<Employee> result = employeeRepository.findById(employee1.getId());
        assertThat(result).isPresent();
        assertThat(result.get().getName()).isEqualTo("Nineteen Eighty-Four");
    }

    @Test
    void testFindById_notExists() {
        Optional<Employee> result = employeeRepository.findById(999L);
        assertThat(result).isNotPresent();
    }

    @Test
    void testFindByRole() {
        List<Employee> result = employeeRepository.findByRole("Satire");
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getName()).isEqualTo("Animal Farm");
    }

    @Test
    void testFindByDepartmentId() {
        List<Employee> result = employeeRepository.findByDepartmentId(department.getId());
        assertThat(result).hasSize(2);
        assertThat(result).extracting(Employee::getName)
            .containsExactlyInAnyOrder("Nineteen Eighty-Four", "Animal Farm");
    }

    @Test
    void testFindByEmail_found() {
        Optional<Employee> result = employeeRepository.findByEmail("ISBN-001");
        assertThat(result).isPresent();
        assertThat(result.get().getName()).isEqualTo("Nineteen Eighty-Four");
    }

    @Test
    void testFindByEmail_notFound() {
        Optional<Employee> result = employeeRepository.findByEmail("ISBN-999");
        assertThat(result).isNotPresent();
    }

    @Test
    void testFindAllEmployeesWithDepartments_innerJoin() {
        List<EmployeeDepartmentDTO> result = employeeRepository.findAllEmployeesWithDepartments();
        assertThat(result).hasSize(3);
        // All DTOs should have non-null department info (INNER JOIN)
        result.forEach(dto -> {
            assertThat(dto.getDepartmentName()).isNotNull();
            assertThat(dto.getEmployeeName()).isNotNull();
        });
    }

    @Test
    void testFindEmployeesPublishedAfter() {
        List<EmployeeDepartmentDTO> result = employeeRepository.findEmployeesPublishedAfter(1940);
        assertThat(result).hasSize(2);
        assertThat(result).extracting(EmployeeDepartmentDTO::getEmployeeName)
            .containsExactlyInAnyOrder("Nineteen Eighty-Four", "Animal Farm");
    }

    @Test
    void testSearchByName_partialMatch() {
        List<Employee> result = employeeRepository.searchByName("farm");
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getName()).isEqualTo("Animal Farm");
    }

    @Test
    void testSave_persistsEmployee() {
        Employee newEmployee = new Employee("Coming Up for Air", "Fiction", 1939, "ISBN-004", 2, department);
        Employee saved = employeeRepository.save(newEmployee);
        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getEmail()).isEqualTo("ISBN-004");
    }
}
