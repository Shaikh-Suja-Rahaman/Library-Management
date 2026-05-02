<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <name>${pageName} - LibraryMS</name>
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
        <h1>&#128218; ${pageName}</h1>
        <a href="/employees" class="btn btn-secondary">&#8592; Back to Employees</a>
    </div>

    <c:if test="${not empty errorMessage}">
        <div class="alert alert-error">&#10007; ${errorMessage}</div>
    </c:if>

    <div class="form-card">
        <form:form action="${formAction}" method="post" modelAttribute="employee">
            <div class="form-group">
                <label class="form-label">Name <span class="required">*</span></label>
                <form:input path="name" cssClass="form-control" placeholder="e.g. The Great Gatsby" />
                <form:errors path="name" cssClass="error-text" />
            </div>

            <div class="form-group">
                <label class="form-label">Role <span class="required">*</span></label>
                <form:input path="role" cssClass="form-control" placeholder="e.g. Classic Fiction" />
                <form:errors path="role" cssClass="error-text" />
            </div>

            <div class="form-group">
                <label class="form-label">Published Year <span class="required">*</span></label>
                <form:input path="joinedYear" type="number" cssClass="form-control" placeholder="e.g. 1925" min="1000" max="2030" />
                <form:errors path="joinedYear" cssClass="error-text" />
            </div>

            <div class="form-group">
                <label class="form-label">ISBN</label>
                <form:input path="email" cssClass="form-control" placeholder="e.g. ISBN-0001" />
                <form:errors path="email" cssClass="error-text" />
            </div>

            <div class="form-group">
                <label class="form-label">Available Copies</label>
                <form:input path="salary" type="number" cssClass="form-control" placeholder="1" min="0" />
                <form:errors path="salary" cssClass="error-text" />
            </div>

            <div class="form-group">
                <label class="form-label">Department <span class="required">*</span></label>
                <select name="departmentId" class="form-control" required>
                    <option value="">-- Select Department --</option>
                    <c:forEach var="department" items="${departments}">
                        <option value="${department.id}"
                            <c:if test="${selectedDepartmentId == department.id}">selected</c:if>>
                            ${department.name} (${department.location})
                        </option>
                    </c:forEach>
                </select>
            </div>

            <div class="form-actions">
                <button type="submit" class="btn btn-primary">&#128190; Save Employee</button>
                <a href="/employees" class="btn btn-secondary">Cancel</a>
            </div>
        </form:form>
    </div>
</div>

<div class="footer">&copy; 2024 Company Management System</div>
</body>
</html>
