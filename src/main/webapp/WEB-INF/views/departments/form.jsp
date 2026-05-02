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
        <h1>&#128100; ${pageName}</h1>
        <a href="/departments" class="btn btn-secondary">&#8592; Back to Departments</a>
    </div>

    <c:if test="${not empty errorMessage}">
        <div class="alert alert-error">&#10007; ${errorMessage}</div>
    </c:if>

    <div class="form-card">
        <form:form action="${formAction}" method="post" modelAttribute="department">
            <div class="form-group">
                <label class="form-label">Name <span class="required">*</span></label>
                <form:input path="name" cssClass="form-control" placeholder="e.g. George Orwell" />
                <form:errors path="name" cssClass="error-text" />
            </div>

            <div class="form-group">
                <label class="form-label">Location <span class="required">*</span></label>
                <form:input path="location" cssClass="form-control" placeholder="e.g. British" />
                <form:errors path="location" cssClass="error-text" />
            </div>

            <div class="form-group">
                <label class="form-label">Birth Year <span class="required">*</span></label>
                <form:input path="establishedYear" type="number" cssClass="form-control" placeholder="e.g. 1903" min="1000" max="2010" />
                <form:errors path="establishedYear" cssClass="error-text" />
            </div>

            <div class="form-group">
                <label class="form-label">Descriptiongraphy</label>
                <form:textarea path="description" cssClass="form-control" placeholder="Short descriptiongraphy..." rows="4" />
                <form:errors path="description" cssClass="error-text" />
            </div>

            <div class="form-actions">
                <button type="submit" class="btn btn-primary">&#128190; Save Department</button>
                <a href="/departments" class="btn btn-secondary">Cancel</a>
            </div>
        </form:form>
    </div>
</div>

<div class="footer">&copy; 2024 Company Management System</div>
</body>
</html>
