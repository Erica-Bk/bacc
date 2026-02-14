<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Liste des Réservations</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style-liste.css">
</head>
<body>
    <div class="container">

        <h1 class="text-center">ETU3612</h1>

        <h2 class="text-center mb-4">Liste des Réservations</h2>
        
        <c:if test="${not empty success}">
            <div class="alert alert-success alert-dismissible fade show">
                ${success}
                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
            </div>
        </c:if>
        
        <c:if test="${not empty error}">
            <div class="alert alert-danger alert-dismissible fade show">
                ${error}
                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
            </div>
        </c:if>
        
        <div class="table-container">
            <table class="table table-striped table-hover">
                <thead class="table-dark">
                    <tr>
                        <th>ID</th>
                        <th>Nom</th>
                        <th>Prénom</th>
                        <th>Nombre de personnes</th>
                        <th>Date et heure d'arrivée</th>
                        <th>Hôtel</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <c:choose>
                        <c:when test="${not empty reservations}">
                            <c:forEach var="reservation" items="${reservations}">
                                <tr>
                                    <td>${reservation.id}</td>
                                    <td>${reservation.nom}</td>
                                    <td>${reservation.prenom}</td>
                                    <td>${reservation.nbrpersonnes}</td>
                                    <td>
                                        ${reservation.dateHeureArrivee}
                                    </td>
                                    <td>
                                        <c:choose>
                                            <c:when test="${not empty reservation.hotel}">
                                                ${reservation.hotel.nom}
                                            </c:when>
                                            <c:otherwise>
                                                <span class="text-muted">Non spécifié</span>
                                            </c:otherwise>
                                        </c:choose>
                                    </td>
                                    <td>
                                        <a href="/reservation/details/${reservation.id}" 
                                           class="btn btn-secondary">Détails</a>
                                        <a href="/reservation/supprimer/${reservation.id}" 
                                           class="btn btn-danger"
                                           onclick="return confirm('Supprimer la réservation de ${reservation.nom} ${reservation.prenom} ?')">
                                           Supprimer
                                        </a>
                                    </td>
                                </tr>
                            </c:forEach>
                        </c:when>
                        <c:otherwise>
                            <tr>
                                <td colspan="7" class="text-center text-muted">
                                    Aucune réservation trouvée
                                </td>
                            </tr>
                        </c:otherwise>
                    </c:choose>
                </tbody>
            </table>
        </div>

        <div class="text-center mt-4">
            <a href="/reservation/ajout-reservation" class="btn btn-success">Ajouter une Réservation</a>
        </div>
    </div>
</body>
</html>