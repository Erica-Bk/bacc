<%-- <%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Optimisation</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style-liste.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style-optimisation.css">
</head>
<body>
<div class="optimisation-container">


<h2 class="optimisation-title">Optimisation</h2>

<c:if test="${not empty error}">
    <p style="color:red;"><b>${error}</b></p>
</c:if>

<!-- 1) FILTRE (reste sur la même page /optimisation) -->
<form action="<%= request.getContextPath() %>/optimisation" method="get">
    <label>Date (filtre) :</label>
    <input type="date" name="date" value="${dateDefaut}" />
    <button type="submit">Filtrer</button>
    <a href="<%= request.getContextPath() %>/optimisation">Réinitialiser</a>
</form>

<br/>

<!-- 2) VOIR SCENARIOS (va vers /optimisation/resultat) -->
<form action="<%= request.getContextPath() %>/optimisation/resultat" method="get">
    <label>Date (obligatoire) :</label>
    <input type="date" name="date" value="${dateDefaut}" required />
    <button type="submit">Voir les scénarios</button>
</form>

<hr/>

<h3 class="optimisation-title">Liste des réservations</h3>

<c:if test="${empty reservations}">
    <p>Aucune réservation.</p>
</c:if>

<c:if test="${not empty reservations}">
    <table border="1" cellpadding="6" cellspacing="0" class="table-reservations">
        <thead>
        <tr>
            <th>ID</th>
            <th>Nom</th>
            <th>Prénom</th>
            <th>Personnes</th>
            <th>Date/Heure arrivée</th>
            <th>Hôtel</th>
        </tr>
        </thead>

        <tbody>
        <c:forEach var="r" items="${reservations}">
            <tr>
                <td>${r.id}</td>
                <td>${r.nom}</td>
                <td>${r.prenom}</td>
                <td>${r.nbrpersonnes}</td>
                <td>${r.dateHeureArrivee}</td>
                <td>${r.hotel.nom}</td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</c:if>

</div>

</body>
</html> --%>



<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Optimisation</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style-liste.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style-optimisation.css">
</head>

<body>

<div class="optimisation-container">

    <h2 class="optimisation-title">Optimisation</h2>

    <c:if test="${not empty error}">
        <div class="alert alert-danger">
            <b>${error}</b>
        </div>
    </c:if>

    <!-- Bloc filtres / actions -->
    <div class="filter-box">

        <!-- 1) FILTRE : reste sur /optimisation -->
        <form action="<%= request.getContextPath() %>/optimisation" method="get" class="row g-2 align-items-end">
            <div class="col-md-4">
                <label class="form-label">Date (filtre)</label>
                <input type="date" name="date" value="${dateDefaut}" class="form-control" />
            </div>

            <div class="col-md-8">
                <button type="submit" class="btn btn-secondary btn-optimisation">Filtrer</button>
                <a href="<%= request.getContextPath() %>/optimisation" class="btn btn-outline-secondary btn-optimisation">Réinitialiser</a>
            </div>
        </form>

        <hr/>

        <!-- 2) VOIR SCENARIOS : va vers /optimisation/resultat -->
        <form action="<%= request.getContextPath() %>/optimisation/resultat" method="get" class="row g-2 align-items-end">
            <div class="col-md-4">
                <label class="form-label">Date (obligatoire)</label>
                <input type="date" name="date" value="${dateDefaut}" required class="form-control" />
            </div>

            <div class="col-md-8">
                <button type="submit" class="btn btn-success btn-optimisation">Voir les scénarios</button>
            </div>
        </form>

    </div>

    <h3 class="mt-4">Liste des réservations</h3>

    <c:if test="${empty reservations}">
        <p>Aucune réservation.</p>
    </c:if>

    <c:if test="${not empty reservations}">
        <table class="table table-bordered table-hover table-reservations">
            <thead>
            <tr>
                <th>ID</th>
                <th>Nom</th>
                <th>Prénom</th>
                <th>Personnes</th>
                <th>Date/Heure arrivée</th>
                <th>Hôtel</th>
            </tr>
            </thead>

            <tbody>
            <c:forEach var="r" items="${reservations}">
                <tr>
                    <td>${r.id}</td>
                    <td>${r.nom}</td>
                    <td>${r.prenom}</td>
                    <td>${r.nbrpersonnes}</td>
                    <td>${r.dateHeureArrivee}</td>
                    <td>${r.hotel.nom}</td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </c:if>

</div>

</body>
</html>
