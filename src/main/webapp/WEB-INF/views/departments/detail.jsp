<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <name>${department.name} - LibraryMS</name>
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
        <h1>&#128100; ${department.name}</h1>
        <div style="display:flex;gap:0.5rem;">
            <a href="/departments/edit/${department.id}" class="btn btn-warning">Edit Department</a>
            <a href="/departments" class="btn btn-secondary">&#8592; Back</a>
        </div>
    </div>

    <div class="card">
        <div class="detail-grid">
            <div class="detail-item">
                <label>Full Name</label>
                <p>${department.name}</p>
            </div>
            <div class="detail-item">
                <label>Location</label>
                <p><span class="badge badge-green">${department.location}</span></p>
            </div>
            <div class="detail-item">
                <label>Birth Year</label>
                <p>${department.establishedYear}</p>
            </div>
            <div class="detail-item">
                <label>Total Employees</label>
                <p><span class="badge badge-blue">${department.employees.size()}</span></p>
            </div>
            <div class="detail-item detail-full">
                <label>Descriptiongraphy</label>
                <p>${not empty department.description ? department.description : 'No descriptiongraphy available.'}</p>
            </div>
        </div>
    </div>

    <!-- Employees by this department -->
    <h2 style="margin-bottom:1rem; color:#1a365d;">Employees by ${department.name}</h2>
    <div class="table-wrapper">
        <table>
            <thead>
                <tr>
                    <th>#</th>
                    <th>Name</th>
                    <th>Role</th>
                    <th>Year</th>
                    <th>ISBN</th>
                    <th>Copies</th>
                    <th>Action</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="employee" items="${department.employees}" varStatus="status">
                    <tr>
                        <td>${status.index + 1}</td>
                        <td><strong>${employee.name}</strong></td>
                        <td><span class="badge badge-blue">${employee.role}</span></td>
                        <td>${employee.joinedYear}</td>
                        <td>${employee.email}</td>
                        <td>${employee.salary}</td>
                        <td><a href="/employees/edit/${employee.id}" class="btn btn-warning btn-sm">Edit</a></td>
                    </tr>
                </c:forEach>
                <c:if test="${empty department.employees}">
                    <tr><td colspan="7">
                        <div class="empty-state"><p>No employees by this department.</p></div>
                    </td></tr>
                </c:if>
            </tbody>
        </table>
    </div>
</div>

<div class="footer">&copy; 2024 Company Management System</div>
</body>
</html>
