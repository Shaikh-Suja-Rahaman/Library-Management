package com.company.repository;

import com.company.dto.EmployeeDepartmentDTO;
import com.company.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    /**
     * Find employees by role.
     */
    List<Employee> findByRole(String role);

    /**
     * Find employees by department ID.
     */
    List<Employee> findByDepartmentId(Long departmentId);

    /**
     * Find employee by ISBN (unique).
     */
    Optional<Employee> findByEmail(String email);

    /**
     * Custom INNER JOIN query between Employee and Department using JPQL.
     * Returns a list of EmployeeDepartmentDTO with combined data from both tables.
     */
    @Query("SELECT new com.company.dto.EmployeeDepartmentDTO(" +
           "b.id, b.name, b.role, b.joinedYear, b.email, b.salary, " +
           "a.id, a.name, a.location, a.establishedYear) " +
           "FROM Employee b INNER JOIN b.department a " +
           "ORDER BY a.name, b.name")
    List<EmployeeDepartmentDTO> findAllEmployeesWithDepartments();

    /**
     * Find employees published after a specific year with department details (INNER JOIN).
     */
    @Query("SELECT new com.company.dto.EmployeeDepartmentDTO(" +
           "b.id, b.name, b.role, b.joinedYear, b.email, b.salary, " +
           "a.id, a.name, a.location, a.establishedYear) " +
           "FROM Employee b INNER JOIN b.department a " +
           "WHERE b.joinedYear > :year " +
           "ORDER BY b.joinedYear DESC")
    List<EmployeeDepartmentDTO> findEmployeesPublishedAfter(Integer year);

    /**
     * Search employees by name (case-insensitive).
     */
    @Query("SELECT b FROM Employee b WHERE LOWER(b.name) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<Employee> searchByName(String name);
}
