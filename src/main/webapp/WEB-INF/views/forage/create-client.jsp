<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Create Client</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/resultat.css">
</head>
<body>
    <div>
        <nav class="navbar navbar-expand-lg navbar-dark bg-dark p-3">
            <strong class="text-white me-3">ETU003537</strong>
            <div class="navbar-nav">
                <a href="${pageContext.request.contextPath}/demandes/list" class="nav-link">List</a>
                <a href="${pageContext.request.contextPath}/demandes/create" class="nav-link">Create Demande</a>
            </div>
        </nav>
    </div>
    
    <div class="container mt-4">
        <div class="header">
            <h1>Insert Nouveau Client</h1>
            <p>Please fill in all the details below</p>
        </div>
        
        <div class="form-container">
            <%-- Display success or error message --%>
            <c:if test="${not empty param.success}">
                <div class="alert alert-success" id="alertMsg">
                    ${param.success}
                </div>
            </c:if>
            <c:if test="${not empty param.error}">
                <div class="alert alert-error" id="alertMsg">
                    ${param.error}
                </div>
            </c:if>
            
            <form action="${pageContext.request.contextPath}/clients/insert" method="POST" id="insertForm">
                <div class="form-group">
                    <label for="nom" class="required">Nom</label>
                    <input type="text" name="nom" id="nom" required>
                </div> 
                
                <div class="form-group">
                    <label for="contact" class="required">Contact</label>
                    <input type="text" name="contact" id="contact" required>
                </div>
                <button type="submit" class="btn-submit">Insert Client</button>
            </form>
        </div>
    </div>
</body>
</html>