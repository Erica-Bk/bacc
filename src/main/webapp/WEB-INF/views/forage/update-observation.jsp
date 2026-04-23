<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Update Observation</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/resultat.css">
</head>
<body>
    <jsp:include page="../inc/nav.jsp" />
    
    <div class="container mt-4">
        <div class="header">
            <h1>Update Observation</h1>
            <p>Please modify the details below</p>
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
                <form action="${pageContext.request.contextPath}/observations/update" method="POST" id="updateForm">
                    
                    <input type="hidden" name="id" value="${statusDemande.id}">
                    <input type="hidden" name="statusInitial" value="${statusDemande.status.id}">
                    
                    <div class="form-group">
                        <label for="demande" class="required">Demande</label>
                        <select id="demande" name="demande" class="form-control" required>
                            <c:forEach items="${demandes}" var="d">
                                <option value="${d.id}" ${d.id == demande.id ? 'selected' : ''}>
                                    ${d.id} - ${d.client.nom}
                                </option>
                            </c:forEach>
                        </select>
                    </div>

                    <div class="form-group">
                        <label for="status" class="required">Status</label>
                        <select id="status" name="status" class="form-control" required>
                            <c:forEach items="${statusList}" var="s">
                                <option value="${s.id}" ${s.id == status.id ? 'selected' : ''}>
                                    ${s.nom}
                                </option>
                            </c:forEach>
                        </select>
                    </div>

                    <div class="form-group">
                        <label for="date" class="required">Date</label>
                        <input type="date" id="date" name="date" class="form-control" value="${date}" required>
                    </div>

                    <div class="form-group">
                        <label for="observation" class="required">Observation</label>
                        <input type="text" id="observation" name="observation" class="form-control" value="${observation}" required>
                    </div>
                    
                    <button type="submit" class="btn-submit">Update Status Demande</button>
                </form>
            </div>
        </div>
    </div>
</body>
</html>