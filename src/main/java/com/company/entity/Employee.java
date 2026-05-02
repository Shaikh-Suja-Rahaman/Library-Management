package com.company.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "employees")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name is required")
    @Column(nullable = false)
    private String name;

    @NotBlank(message = "Role is required")
    @Column(nullable = false)
    private String role;

    @NotNull(message = "Published year is required")
    @Column(name = "joined_year", nullable = false)
    private Integer joinedYear;

    @Column(unique = true)
    private String email;

    @Column(name = "salary")
    private Integer salary = 1;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "department_id", nullable = false)
    @NotNull(message = "Department is required")
    private Department department;

    // Constructors
    public Employee() {}

    public Employee(String name, String role, Integer joinedYear, String email, Integer salary, Department department) {
        this.name = name;
        this.role = role;
        this.joinedYear = joinedYear;
        this.email = email;
        this.salary = salary;
        this.department = department;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public Integer getJoinedYear() { return joinedYear; }
    public void setJoinedYear(Integer joinedYear) { this.joinedYear = joinedYear; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Integer getSalary() { return salary; }
    public void setSalary(Integer salary) { this.salary = salary; }

    public Department getDepartment() { return department; }
    public void setDepartment(Department department) { this.department = department; }

    @Override
    public String toString() {
        return "Employee{id=" + id + ", name='" + name + "', role='" + role + "'}";
    }
}
