<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Détails de la Réservation</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style-detail-vehicule.css">
</head>
<body>
    <div class="container">

        <h1 class="text-center">ETU3612</h1>

        <h2 class="text-center">Détails de la Réservation #${reservation.id}</h2>
        
        <c:choose>
            <c:when test="${not empty reservation}">
                <div class="detail-card">
                    <div class="detail-item row">
                        <div class="col-md-3 label">ID :</div>
                        <div class="col-md-9 value">${reservation.id}</div>
                    </div>
                    
                    <div class="detail-item row">
                        <div class="col-md-3 label">Nom :</div>
                        <div class="col-md-9 value">${reservation.nom}</div>
                    </div>
                    
                    <div class="detail-item row">
                        <div class="col-md-3 label">Prénom :</div>
                        <div class="col-md-9 value">${reservation.prenom}</div>
                    </div>
                    
                    <div class="detail-item row">
                        <div class="col-md-3 label">Nombre de personnes :</div>
                        <div class="col-md-9 value">${reservation.nbrpersonnes}</div>
                    </div>
                    
                    <div class="detail-item row">
                        <div class="col-md-3 label">Date et heure d'arrivée :</div>
                        <div class="col-md-9 value">
                            <fmt:formatDate value="${reservation.dateHeureArrivee}" pattern="dd/MM/yyyy HH:mm" />
                        </div>
                    </div>
                    
                    <div class="detail-item row">
                        <div class="col-md-3 label">Hôtel :</div>
                        <div class="col-md-9 value">
                            ${reservation.hotel.nom}
                            <c:if test="${empty reservation.hotel.nom}">
                                <span class="text-muted">Non spécifié</span>
                            </c:if>
                        </div>
                    </div>
                </div>
            </c:when>
            
        </c:choose>
        
        <div class="text-center mt-4">
            <a href="/reservation/list" class="btn btn-primary">← Retour à la liste</a>
            <a href="/reservation/ajout-reservation" class="btn btn-success">Ajouter une réservation</a>
        </div>
    </div>
</body>
</html>