package com.company.repository;

import com.company.entity.Department;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class DepartmentRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private DepartmentRepository departmentRepository;

    private Department department1;
    private Department department2;

    @BeforeEach
    void setUp() {
        department1 = entityManager.persistAndFlush(
            new Department("George Orwell", "British", 1903, "English novelist."));
        department2 = entityManager.persistAndFlush(
            new Department("Jane Austen", "British", 1775, "English romance novelist."));
        entityManager.persistAndFlush(
            new Department("Gabriel Garcia Marquez", "Colombian", 1927, "Magical realism department."));
    }

    @Test
    void testFindById_exists() {
        Optional<Department> result = departmentRepository.findById(department1.getId());
        assertThat(result).isPresent();
        assertThat(result.get().getName()).isEqualTo("George Orwell");
    }

    @Test
    void testFindById_notExists() {
        Optional<Department> result = departmentRepository.findById(999L);
        assertThat(result).isNotPresent();
    }

    @Test
    void testFindAll_returnsAllDepartments() {
        List<Department> departments = departmentRepository.findAll();
        assertThat(departments).hasSize(3);
    }

    @Test
    void testFindByLocation_british() {
        List<Department> britishDepartments = departmentRepository.findByLocation("British");
        assertThat(britishDepartments).hasSize(2);
        assertThat(britishDepartments).extracting(Department::getName)
            .containsExactlyInAnyOrder("George Orwell", "Jane Austen");
    }

    @Test
    void testFindByLocation_nonExistent() {
        List<Department> result = departmentRepository.findByLocation("Martian");
        assertThat(result).isEmpty();
    }

    @Test
    void testFindByEstablishedYearGreaterThan() {
        List<Department> result = departmentRepository.findByEstablishedYearGreaterThan(1800);
        assertThat(result).hasSize(2);
        assertThat(result).extracting(Department::getName)
            .containsExactlyInAnyOrder("George Orwell", "Gabriel Garcia Marquez");
    }

    @Test
    void testSearchByName_caseInsensitive() {
        List<Department> result = departmentRepository.searchByName("orwell");
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getName()).isEqualTo("George Orwell");
    }

    @Test
    void testSearchByName_partialMatch() {
        List<Department> result = departmentRepository.searchByName("jane");
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getName()).isEqualTo("Jane Austen");
    }

    @Test
    void testSave_persistsDepartment() {
        Department newDepartment = new Department("Leo Tolstoy", "Russian", 1828, "War and Peace department.");
        Department saved = departmentRepository.save(newDepartment);
        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getName()).isEqualTo("Leo Tolstoy");
    }

    @Test
    void testUpdate_changesAttributes() {
        department1.setLocation("American");
        departmentRepository.save(department1);
        Department updated = departmentRepository.findById(department1.getId()).orElseThrow();
        assertThat(updated.getLocation()).isEqualTo("American");
    }
}
