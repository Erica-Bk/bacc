<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Liste des Vehicules</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/resultat.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/resultat.css">
</head>
<body>
    <div>
        <nav>
            <strong>ETU003537</strong>
            <a href="/note/list">List</a>
            <a href="/notes">Notes</a>
        </nav>
    </div>
    <div class="container">

        <h2 class="text-center mb-4">Liste des Notes</h2>
        
        <div class="table-container">
            <table class="table table-striped table-hover">
                <thead class="table-dark">
                    <tr>
                        <th>ID</th>
                        <th>Candidat</th>
                        <th>Matiere</th>
                        <th>Correcteur</th>
                        <th>Note</th>
                        <th>Action</th>
                    </tr>
                </thead>
                <tbody>
                    <c:choose>
                        <c:when test="${not empty notes}">
                            <c:forEach var="note" items="${notes}">
                                <tr>
                                    <td>${note.id}</td>
                                    <td>${note.candidat.nom}</td>
                                    <td>${note.matiere.nom}</td>
                                    <td>${note.correcteur.nom}</td>
                                    <td>${note.note}</td>
                                    <td><a href="/note/details/${note.id}" class="btn btn-secondary">Voir details</a> <a href="/note/supprimer/${note.id}" class="btn btn-danger">Supprimer</a></td>
                                </tr>
                            </c:forEach>
                        </c:when>

                    </c:choose>
                </tbody>
            </table>
        </div>

        <div class="text-center mt-4">
            <a href="/note/ajout-note" class="btn btn-success">Ajouter Note</a>
            <%-- <a href="/greeting" class="btn btn-secondary">Greeting</a> --%>
        </div>
    </div>

</body>
</html>