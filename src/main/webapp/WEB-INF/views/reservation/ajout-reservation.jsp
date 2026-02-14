<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Ajouter une Réservation</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style-ajout-vehicule.css">
</head>
<body>
    <div class="container">

        <h1 class="text-center">ETU3612</h1>

        <h2 class="text-center">Ajouter une Nouvelle Réservation</h2>
        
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
        
        <div class="form-card">
            <form:form method="POST" action="/reservation/ajouter" modelAttribute="reservation">
                <div class="mb-3">
                    <label for="nom" class="form-label required">Nom</label>
                    <form:input path="nom" class="form-control" 
                                placeholder="Nom du client" required="true"/>
                    <form:errors path="nom" class="text-danger"/>
                </div>
                
                <div class="mb-3">
                    <label for="prenom" class="form-label">Prénom</label>
                    <form:input path="prenom" class="form-control" 
                                placeholder="Prénom du client"/>
                    <form:errors path="prenom" class="text-danger"/>
                </div>
                
                <div class="mb-3">
                    <label for="nbrpersonnes" class="form-label required">Nombre de personnes</label>
                    <form:input path="nbrpersonnes" type="number" class="form-control" 
                                min="1" max="50" required="true"/>
                    <form:errors path="nbrpersonnes" class="text-danger"/>
                </div>
                
                <div class="mb-3">
                    <label for="dateHeureArrivee" class="form-label required">Date et heure d'arrivée</label>
                    <form:input path="dateHeureArrivee" type="datetime-local" class="form-control" 
                                required="true"/>
                    <form:errors path="dateHeureArrivee" class="text-danger"/>
                </div>
                
                <div class="mb-3">
                    <label for="hotel.id" class="form-label required">Hôtel</label>
                    <form:select path="hotel.id" class="form-select" required="true">
                        <option value="">Sélectionnez un hôtel</option>
                        <c:forEach var="hotel" items="${hotels}">
                            <option value="${hotel.id}">${hotel.nom}</option>
                        </c:forEach>
                    </form:select>
                    <form:errors path="hotel.id" class="text-danger"/>
                </div>
                
                <div class="d-grid gap-2 d-md-flex justify-content-md-end">
                    <a href="/reservation/list" class="btn btn-secondary me-md-2">Annuler</a>
                    <button type="submit" class="btn btn-success">Ajouter la réservation</button>
                </div>
            </form:form>
        </div>
        
        <div class="text-center mt-4">
            <a href="/reservation/list" class="btn btn-primary">Retour à la liste</a>
        </div>
    </div>
</body>
</html>