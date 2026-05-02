<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <name>Employees - LibraryMS</name>
    <link rel="stylesheet" href="/WEB-INF/css/style.css">
</head>
<body>
<nav class="navbar">
    <a class="navbar-brand" href="/">&#128218; LibraryMS</a>
    <ul class="navbar-nav">
        <li><a href="/">Dashboard</a></li>
        <li><a href="/departments">Departments</a></li>
        <li><a href="/employees">Employees</a></li>
    </ul>
</nav>

<div class="container">
    <div class="page-header">
        <h1>&#128218; Employees</h1>
        <a href="/employees/new" class="btn btn-primary">&#43; Add Employee</a>
    </div>

    <c:if test="${not empty successMessage}">
        <div class="alert alert-success">&#10003; ${successMessage}</div>
    </c:if>
    <c:if test="${not empty errorMessage}">
        <div class="alert alert-error">&#10007; ${errorMessage}</div>
    </c:if>

    <p style="font-size:0.85rem; color:#718096; margin-bottom:1rem;">
        This view uses a custom INNER JOIN query to fetch employees with their department details.
    </p>

    <div class="table-wrapper">
        <table>
            <thead>
                <tr>
                    <th>#</th>
                    <th>Name</th>
                    <th>Role</th>
                    <th>Year</th>
                    <th>ISBN</th>
                    <th>Department</th>
                    <th>Location</th>
                    <th>Copies</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="employee" items="${employees}" varStatus="status">
                    <tr>
                        <td>${status.index + 1}</td>
                        <td><strong>${employee.employeeName}</strong></td>
                        <td><span class="badge badge-blue">${employee.role}</span></td>
                        <td>${employee.joinedYear}</td>
                        <td style="font-size:0.82rem;">${employee.email}</td>
                        <td><a href="/departments/${employee.departmentId}" style="color:#2b6cb0;">${employee.departmentName}</a></td>
                        <td><span class="badge badge-green">${employee.location}</span></td>
                        <td>${employee.salary}</td>
                        <td style="display:flex;gap:0.5rem;">
                            <a href="/employees/${employee.employeeId}" class="btn btn-secondary btn-sm">View</a>
                            <a href="/employees/edit/${employee.employeeId}" class="btn btn-warning btn-sm">Edit</a>
                        </td>
                    </tr>
                </c:forEach>
                <c:if test="${empty employees}">
                    <tr>
                        <td colspan="9">
                            <div class="empty-state">
                                <p>No employees found.</p>
                                <a href="/employees/new" class="btn btn-primary">Add First Employee</a>
                            </div>
                        </td>
                    </tr>
                </c:if>
            </tbody>
        </table>
    </div>
</div>

<div class="footer">&copy; 2024 Company Management System</div>
</body>
</html>
