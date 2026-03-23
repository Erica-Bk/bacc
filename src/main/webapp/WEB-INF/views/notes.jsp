<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Liste des Notes</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/resultat.css">
</head>
<body>
    <div>
        <nav class="navbar navbar-expand-lg navbar-dark bg-dark p-3">
            <strong class="text-white me-3">ETU003537</strong>
            <div class="navbar-nav">
                <a href="${pageContext.request.contextPath}/note/list" class="nav-link">List</a>
                <a href="${pageContext.request.contextPath}/notes" class="nav-link">Notes</a>
            </div>
        </nav>
    </div>
    
    <div class="container mt-4">
        <h1 class="text-center mb-4">ETU003537</h1>
        <h2 class="text-center mb-4">Liste des Notes Finales</h2>
        
        <div class="table-container">
            <table class="table table-striped table-hover">
                <thead class="table-dark">
                    <tr>
                        <th>Candidat</th>
                        <th>Matière</th>
                        <th>Note</th>
                    </tr>
                </thead>
                <tbody>
                    <c:choose>
                        <c:when test="${not empty notes}">
                            <c:forEach var="note" items="${notes}">
                                <tr>
                                    <td>${note.candidatNom}</td>
                                    <td>${note.matiereNom}</td>
                                    <td>
                                        <fmt:formatNumber value="${note.valeur}" type="number" minFractionDigits="2" maxFractionDigits="2"/>
                                    </td>
                                </tr>
                            </c:forEach>
                        </c:when>
                        <c:otherwise>
                            <tr>
                                <td colspan="3" class="text-center">Aucune note trouvée</td>
                            </tr>
                        </c:otherwise>
                    </c:choose>
                </tbody>
            </table>
        </div>

        <div class="text-center mt-4">
            <a href="${pageContext.request.contextPath}/note/ajout-note" class="btn btn-success">Ajouter Note</a>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>