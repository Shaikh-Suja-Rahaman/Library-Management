<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <name>${employee.name} - LibraryMS</name>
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
        <h1>&#128218; ${employee.name}</h1>
        <div style="display:flex;gap:0.5rem;">
            <a href="/employees/edit/${employee.id}" class="btn btn-warning">Edit Employee</a>
            <a href="/employees" class="btn btn-secondary">&#8592; Back</a>
        </div>
    </div>

    <div class="card">
        <div class="detail-grid">
            <div class="detail-item">
                <label>Name</label>
                <p><strong>${employee.name}</strong></p>
            </div>
            <div class="detail-item">
                <label>Role</label>
                <p><span class="badge badge-blue">${employee.role}</span></p>
            </div>
            <div class="detail-item">
                <label>Published Year</label>
                <p>${employee.joinedYear}</p>
            </div>
            <div class="detail-item">
                <label>ISBN</label>
                <p>${not empty employee.email ? employee.email : 'N/A'}</p>
            </div>
            <div class="detail-item">
                <label>Available Copies</label>
                <p>${employee.salary}</p>
            </div>
        </div>
    </div>

    <!-- Department Info -->
    <h2 style="margin-bottom:1rem; color:#1a365d;">Department Information</h2>
    <div class="card">
        <div class="detail-grid">
            <div class="detail-item">
                <label>Name</label>
                <p><a href="/departments/${employee.department.id}" style="color:#2b6cb0;">${employee.department.name}</a></p>
            </div>
            <div class="detail-item">
                <label>Location</label>
                <p><span class="badge badge-green">${employee.department.location}</span></p>
            </div>
            <div class="detail-item">
                <label>Birth Year</label>
                <p>${employee.department.establishedYear}</p>
            </div>
            <div class="detail-item detail-full">
                <label>Descriptiongraphy</label>
                <p>${not empty employee.department.description ? employee.department.description : 'No descriptiongraphy available.'}</p>
            </div>
        </div>
    </div>
</div>

<div class="footer">&copy; 2024 Company Management System</div>
</body>
</html>
