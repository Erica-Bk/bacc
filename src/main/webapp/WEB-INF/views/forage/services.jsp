<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Liste des Services</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/resultat.css">
</head>
<body>
    <div>
        <nav class="navbar navbar-expand-lg navbar-dark bg-dark p-3">
            <strong class="text-white me-3">ETU003537</strong>
            <div class="navbar-nav">
                <a href="${pageContext.request.contextPath}/service/list" class="nav-link">List</a>
                <a href="${pageContext.request.contextPath}/services" class="nav-link">Services</a>
            </div>
        </nav>
    </div>
    
    <div class="container mt-4">
        <h1 class="text-center mb-4">ETU003537</h1>
        <h2 class="text-center mb-4">Liste des Services</h2>
        
        <div class="table-container">
            <table class="table table-striped table-hover">
                <thead class="table-dark">
                    <tr>
                        <th>ID</th>
                        <th>Client</th>
                        <th>District</th>
                        <th>Service</th>
                        <th>Devis</th>
                        <th>Date</th>
                        <th>Status</th>
                    </tr>
                </thead>
                <tbody>
                    <c:choose>
                        <c:when test="${not empty services}">
                            <c:forEach var="service" items="${services}">
                                <tr>
                                    <td>${service.clientNom}</td>
                                    <td>${service.districtNom}</td>
                                    <td>${service.districtNom}</td>
                                    <td>${service.typeNom}</td>
                                    <td>
                                        <fmt:formatNumber value="${service.montant}" type="number" minFractionDigits="2" maxFractionDigits="2"/>
                                    </td>
                                    <td>${service.date}</td>
                                    <td>${service.status}</td>
                                </tr>
                            </c:forEach>
                        </c:when>
                        <c:otherwise>
                            <tr>
                                <td colspan="3" class="text-center">Aucune demande trouvée</td>
                            </tr>
                        </c:otherwise>
                    </c:choose>
                </tbody>
            </table>
        </div>

        <div class="text-center mt-4">
            <a href="${pageContext.request.contextPath}/demande/ajout-demande" class="btn btn-success">Ajouter Demande</a>
        </div>
    </div>

</body>
</html>