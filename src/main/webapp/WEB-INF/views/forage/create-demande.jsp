<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Create Demande</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/resultat.css">
</head>
<body>
    <jsp:include page="../inc/nav.jsp" />
    
    <div class="container mt-4">
        <div class="header">
            <h1>Insert Nouveau Demande</h1>
            <p>Please fill in all the details below</p>
        </div>
        
        <div class="form-container">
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
            
        <div class="table-container">
            <form action="${pageContext.request.contextPath}/demandes/insert" method="POST" id="insertForm">
                <div class="form-group">
                    <label for="client" class="required">Client</label>
                    <select name="client" id="client" required>
                        <option value="">Select a client</option>
                        <c:forEach var="client" items="${clients}">
                            <option value="${client.id}">${client.nom}</option>
                        </c:forEach>
                    </select>
                </div>
                
                <div class="form-group">
                    <label for="district" class="required">District</label>
                    <select name="district" id="district" required>
                        <option value="">Select a district</option>
                        <c:forEach var="district" items="${districts}">
                            <option value="${district.id}">${district.nom}</option>
                        </c:forEach>
                    </select>
                </div>
                <button type="submit" class="btn-submit">Insert Demande</button>
            </form>
            </div>
        </div>
    </div>
</body>
</html>