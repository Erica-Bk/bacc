<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Liste des Details</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/resultat.css">
</head>
<body>
    <jsp:include page="../inc/nav.jsp" />
    
    <div class="container mt-4">
        <h1 class="text-center mb-4">ETU003537</h1>
        <h2 class="text-center mb-4">Liste des Details</h2>
        
        <c:if test="${not empty param.success}">
            <div class="alert alert-success alert-dismissible fade show" role="alert">
                ${param.success}
                <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
            </div>
        </c:if>
        <c:if test="${not empty param.error}">
            <div class="alert alert-danger alert-dismissible fade show" role="alert">
                ${param.error}
                <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
            </div>
        </c:if>
        
        <div class="table-container">
            <table class="table table-striped table-hover">
                <thead class="table-dark">
                    <tr>
                        <th>ID</th>
                        <th>Devis</th>
                        <th>Client</th>
                        <th>Lieu</th>
                        <th>Libelle</th>
                        <th>Montant</th>
                        <th>Quantite</th>
                        <th>Type</th>
                        <th>Date Details</th>
                    </tr>
                </thead>
                <tbody>
                    <c:choose>
                        <c:when test="${not empty details}">
                            <c:forEach var="detail" items="${details}">
                                <tr>
                                    <td>${detail.id}</td>
                                    <td>Demande #${detail.devis.demande.id}</td>
                                    <td>${detail.devis.demande.client.nom}</td>
                                    <td>${detail.devis.demande.district.nom}</td>
                                    <td>${detail.nom}</td>
                                    <td>${detail.montant}</td>
                                    <td>${detail.quantite}</td>
                                    <td>${detail.devis.type.nom}</td>
                                    <td>${detail.date}</td>
                                </tr>
                            </c:forEach>
                        </c:when>
                        <c:otherwise>
                            <tr>
                                <td colspan="4" class="text-center">Aucune detail trouvée</td>
                            </tr>
                        </c:otherwise>
                    </c:choose>
                </tbody>
            </table>
        </div>

        <div class="text-center mt-4">
            <a href="${pageContext.request.contextPath}/devis/create" class="btn btn-success">Ajouter Detail</a>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>