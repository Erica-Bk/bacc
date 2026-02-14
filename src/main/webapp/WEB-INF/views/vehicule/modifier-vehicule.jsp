<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Modifier Véhicule</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style-modifier-vehicule.css">
</head>
<body>
    <div class="container">
        <h2 class="text-center">Modifier le Véhicule #${vehicule.id}</h2>
        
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
            <form:form method="POST" action="/vehicule/update/${vehicule.id}" modelAttribute="vehicule">
                <form:hidden path="id" />
                
                <div class="mb-3">
                    <label for="numero" class="form-label required">Numéro d'immatriculation</label>
                    <form:input path="numero" class="form-control" 
                                placeholder="Ex: 1234TAB" required="true"/>
                    <form:errors path="numero" class="text-danger"/>
                </div>
                
                <div class="mb-3">
                    <label for="nbrPlaces" class="form-label required">Nombre de places</label>
                    <form:input path="nbrPlaces" type="number" class="form-control" 
                                min="1" max="100" required="true"/>
                    <form:errors path="nbrPlaces" class="text-danger"/>
                </div>
                
                <div class="mb-3">
                    <label for="carburant.id" class="form-label required">Type de carburant</label>
                    <form:select path="carburant.id" class="form-select" required="true">
                        <option value="">-- Sélectionnez un carburant --</option>
                        <c:forEach var="carburant" items="${carburants}">
                            <option value="${carburant.id}" 
                                <c:if test="${carburant.id == vehicule.carburant.id}">selected</c:if>>
                                ${carburant.nom}
                            </option>
                        </c:forEach>
                    </form:select>
                    <form:errors path="carburant.id" class="text-danger"/>
                </div>
                
                <div class="d-grid gap-2 d-md-flex justify-content-md-end">
                    <a href="/vehicule/list" class="btn btn-secondary me-md-2">Annuler</a>
                    <button type="submit" class="btn btn-warning">Modifier le véhicule</button>
                </div>
            </form:form>
        </div>
        
        <div class="text-center mt-4">
            <a href="/vehicule/list" class="btn btn-primary">← Retour à la liste</a>
        </div>
    </div>
</body>
</html>