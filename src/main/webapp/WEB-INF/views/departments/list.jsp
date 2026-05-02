<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <name>Departments - LibraryMS</name>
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
        <h1>&#128100; Departments</h1>
        <a href="/departments/new" class="btn btn-primary">&#43; Add Department</a>
    </div>

    <c:if test="${not empty successMessage}">
        <div class="alert alert-success">&#10003; ${successMessage}</div>
    </c:if>
    <c:if test="${not empty errorMessage}">
        <div class="alert alert-error">&#10007; ${errorMessage}</div>
    </c:if>

    <div class="table-wrapper">
        <table>
            <thead>
                <tr>
                    <th>#</th>
                    <th>Name</th>
                    <th>Location</th>
                    <th>Birth Year</th>
                    <th>Employees</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="department" items="${departments}" varStatus="status">
                    <tr>
                        <td>${status.index + 1}</td>
                        <td><strong>${department.name}</strong></td>
                        <td><span class="badge badge-green">${department.location}</span></td>
                        <td>${department.establishedYear}</td>
                        <td><span class="badge badge-blue">${department.employees.size()} employee(s)</span></td>
                        <td style="display:flex;gap:0.5rem;">
                            <a href="/departments/${department.id}" class="btn btn-secondary btn-sm">View</a>
                            <a href="/departments/edit/${department.id}" class="btn btn-warning btn-sm">Edit</a>
                        </td>
                    </tr>
                </c:forEach>
                <c:if test="${empty departments}">
                    <tr>
                        <td colspan="6">
                            <div class="empty-state">
                                <p>No departments found.</p>
                                <a href="/departments/new" class="btn btn-primary">Add First Department</a>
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
