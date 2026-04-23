<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Liste des Observations</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
    <jsp:include page="../inc/nav.jsp" />
    
    <div class="container mt-4">
        <h2 class="text-center mb-4">Liste des Observations</h2>
        
        <%-- Display success or error message --%>
        <c:if test="${not empty success}">
            <div class="alert alert-success alert-dismissible fade show" role="alert">
                ${success}
                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
            </div>
        </c:if>
        <c:if test="${not empty error}">
            <div class="alert alert-danger alert-dismissible fade show" role="alert">
                ${error}
                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
            </div>
        </c:if>
        
        <div class="table-container">
            <table class="table table-striped table-hover">
                <thead class="table-dark">
                    <tr>
                        <th>ID</th>
                        <th>Demande</th>
                        <th>Status</th>
                        <th>Date</th>
                        <th>Observation</th>
                        <th>Suprimer</th>
                    </tr>
                </thead>
                <tbody>
                    <c:choose>
                        <c:when test="${not empty statusDemandes}">
                            <c:forEach var="sd" items="${statusDemandes}">
                                <tr>
                                    <td>${sd.id}</td>
                                    <td>Demande #${sd.demande.id} - ${sd.demande.client.nom}</td>
                                    <td>${sd.status.nom}</td>
                                    <td>${sd.date}</td>
                                    <td>${sd.observation}</td>
                                    <td style="color: brown;">
                                        <a href="/observations/delete/${sd.id}">Suprimer</a>
                                        <a href="/observations/update/${sd.id}">Modifier</a>
                                    </td>
                                </tr>
                            </c:forEach>
                        </c:when>
                        <c:otherwise>
                            <tr>
                                <td colspan="5" class="text-center">Aucune observation trouvée</td>
                            </tr>
                        </c:otherwise>
                    </c:choose>
                </tbody>
            </table>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>