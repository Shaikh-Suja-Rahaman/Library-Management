<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <name>Company Management System</name>
    <link rel="stylesheet" href="/WEB-INF/css/style.css">
</head>
<body>
<!-- Navbar -->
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
        <h1>&#128218; Library Dashboard</h1>
    </div>

    <!-- Flash messages -->
    <c:if test="${not empty successMessage}">
        <div class="alert alert-success">&#10003; ${successMessage}</div>
    </c:if>
    <c:if test="${not empty errorMessage}">
        <div class="alert alert-error">&#10007; ${errorMessage}</div>
    </c:if>

    <!-- Stats -->
    <div class="stats-grid">
        <div class="stat-card">
            <div class="stat-number">${totalEmployees}</div>
            <div class="stat-label">Total Employees</div>
        </div>
        <div class="stat-card green">
            <div class="stat-number">${totalDepartments}</div>
            <div class="stat-label">Total Departments</div>
        </div>
    </div>

    <!-- Quick Actions -->
    <h2 style="margin-bottom:1rem; color:#1a365d;">Quick Actions</h2>
    <div class="quick-actions">
        <a href="/employees" class="action-card blue">
            <div class="action-icon">&#128218;</div>
            <div class="action-name">View All Employees</div>
            <div class="action-desc">Browse complete employee catalog with departments</div>
        </a>
        <a href="/employees/new" class="action-card green">
            <div class="action-icon">&#43;</div>
            <div class="action-name">Add New Employee</div>
            <div class="action-desc">Add a new employee to the library</div>
        </a>
        <a href="/departments" class="action-card purple">
            <div class="action-icon">&#128100;</div>
            <div class="action-name">View All Departments</div>
            <div class="action-desc">Browse all registered departments</div>
        </a>
        <a href="/departments/new" class="action-card orange">
            <div class="action-icon">&#43;</div>
            <div class="action-name">Add New Department</div>
            <div class="action-desc">Register a new department</div>
        </a>
    </div>

    <!-- Recent Employees Table (Inner Join) -->
    <div class="card">
        <h2 style="margin-bottom:1rem; color:#1a365d;">Employee Catalog (with Department Details)</h2>
        <div class="table-wrapper">
            <table>
                <thead>
                    <tr>
                        <th>#</th>
                        <th>Employee Name</th>
                        <th>Role</th>
                        <th>Year</th>
                        <th>Department</th>
                        <th>Location</th>
                        <th>Copies</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="item" items="${recentEmployees}" varStatus="status">
                        <tr>
                            <td>${status.index + 1}</td>
                            <td><strong>${item.employeeName}</strong></td>
                            <td><span class="badge badge-blue">${item.role}</span></td>
                            <td>${item.joinedYear}</td>
                            <td>${item.departmentName}</td>
                            <td><span class="badge badge-green">${item.location}</span></td>
                            <td>${item.salary}</td>
                        </tr>
                    </c:forEach>
                    <c:if test="${empty recentEmployees}">
                        <tr><td colspan="7" class="empty-state"><p>No employees yet.</p></td></tr>
                    </c:if>
                </tbody>
            </table>
        </div>
    </div>
</div>

<div class="footer">
    &copy; 2024 Company Management System &mdash; Spring Boot + JPA + JSP
</div>
</body>
</html>
