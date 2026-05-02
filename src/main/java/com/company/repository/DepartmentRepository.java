package com.company.repository;

import com.company.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long> {

    /**
     * Find departments by location.
     */
    List<Department> findByLocation(String location);

    /**
     * Find departments born after a specific year.
     */
    List<Department> findByEstablishedYearGreaterThan(Integer year);

    /**
     * Search departments by name (case-insensitive).
     */
    @Query("SELECT a FROM Department a WHERE LOWER(a.name) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<Department> searchByName(String name);
}
