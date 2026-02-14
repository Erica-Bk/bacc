<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Liste des Véhicules</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style-liste.css">
</head>
<body>
    <div class="container">

        <h1 class="text-center">ETU3612</h1>

        <h2 class="text-center mb-4">Liste des Véhicules</h2>
        
        <div class="table-container">
            <table class="table table-striped table-hover">
                <thead class="table-dark">
                    <tr>
                        <th>ID</th>
                        <th>Numéro</th>
                        <th>Nombre de places</th>
                        <th>Carburant</th>
                        <th>Action</th>
                    </tr>
                </thead>
                <tbody>
                    <c:choose>
                        <c:when test="${not empty listes}">
                            <c:forEach var="vehicule" items="${listes}">
                                <tr>
                                    <td>${vehicule.id}</td>
                                    <td>${vehicule.numero}</td>
                                    <td>${vehicule.nbrPlaces}</td>
                                    <td>${vehicule.carburant.nom}</td>
                                    <td><a href="/vehicule/details/${vehicule.id}" class="btn btn-secondary">Voir details</a> <a href="/vehicule/supprimer/${vehicule.id}" class="btn btn-danger">Supprimer</a></td>
                                </tr>
                            </c:forEach>
                        </c:when>

                    </c:choose>
                </tbody>
            </table>
        </div>

        <div class="text-center mt-4">
            <a href="/vehicule/ajout-vehicule" class="btn btn-success">Ajouter Véhicule</a>
            <%-- <a href="/greeting" class="btn btn-secondary">Greeting</a> --%>
        </div>
    </div>

</body>
</html>