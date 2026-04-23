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
            <form action="${pageContext.request.contextPath}/observations/insert" method="POST" id="insertForm">
                <div class="form-group">
                    <label for="demande" class="required">Demande</label>
                    <select name="demande" id="demande" required>
                        <option value="">Select a demande</option>
                        <c:forEach var="demande" items="${demandes}">
                            <option value="${demande.id}">${demande.client.nom} - Demande #${demande.id}</option>
                        </c:forEach>
                    </select>
                </div>
                
                <div class="form-group">
                    <label for="status" class="required">Status</label>
                    <select name="status" id="status" required>
                        <option value="">Select a status</option>
                        <c:forEach var="status" items="${status}">
                            <option value="${status.id}">${status.nom}</option>
                        </c:forEach>
                    </select>
                </div>
                
                <div class="form-group">
                    <label for="observation" class="required">Observation</label>
                    <input type="text" id="observation" name="observation" placeholder="Observation">
                </div>
                <button type="submit" class="btn-submit">Insert Demande</button>
            </form>
            </div>
        </div>
    </div>
</body>
</html>