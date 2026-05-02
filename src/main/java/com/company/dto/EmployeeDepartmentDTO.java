package com.company.dto;

/**
 * DTO for the inner join result between Employee and Department entities.
 */
public class EmployeeDepartmentDTO {

    private Long employeeId;
    private String employeeName;
    private String role;
    private Integer joinedYear;
    private String email;
    private Integer salary;
    private Long departmentId;
    private String departmentName;
    private String location;
    private Integer establishedYear;

    public EmployeeDepartmentDTO(Long employeeId, String employeeName, String role, Integer joinedYear,
                          String email, Integer salary,
                          Long departmentId, String departmentName, String location, Integer establishedYear) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.role = role;
        this.joinedYear = joinedYear;
        this.email = email;
        this.salary = salary;
        this.departmentId = departmentId;
        this.departmentName = departmentName;
        this.location = location;
        this.establishedYear = establishedYear;
    }

    // Getters
    public Long getEmployeeId() { return employeeId; }
    public String getEmployeeName() { return employeeName; }
    public String getRole() { return role; }
    public Integer getJoinedYear() { return joinedYear; }
    public String getEmail() { return email; }
    public Integer getSalary() { return salary; }
    public Long getDepartmentId() { return departmentId; }
    public String getDepartmentName() { return departmentName; }
    public String getLocation() { return location; }
    public Integer getEstablishedYear() { return establishedYear; }
}
