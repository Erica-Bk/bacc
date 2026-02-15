<%-- <%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Résultat optimisation</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style-liste.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style-resultat-optimisation.css">

</head>
<body>

<div class="resultat-container">


<h2>Résultat optimisation</h2>

<c:if test="${empty resultat}">
    <p>Aucun résultat.</p>
    <p><a href="<%= request.getContextPath() %>/optimisation">← Retour</a></p>
</c:if>

<c:if test="${not empty resultat}">

    <p><b>Date :</b> ${resultat.date}</p>
    <p><b>Temps d'attente (TA) :</b> ${resultat.tempsAttente} minutes</p>
    <p><b>Vitesse moyenne :</b> ${resultat.vitesseMoyenne} km/h</p>

    <hr/>

    <h3>1) Groupes</h3>

    <table border="1" cellpadding="6" cellspacing="0">
        <thead>
        <tr>
            <th>Début</th>
            <th>Fin</th>
            <th>Réservations</th>
        </tr>
        </thead>

        <tbody>
        <c:forEach var="g" items="${resultat.groupes}">
            <tr>
                <td>${g.debut}</td>
                <td>${g.fin}</td>
                <td>
                    <ul>
                        <c:forEach var="r" items="${g.reservations}">
                            <li>
                                <b>${r.nom} ${r.prenom}</b>
                                - ${r.nbrPersonnes} pers
                                - ${r.hotel}
                                - (${r.dateHeureArrivee})
                            </li>
                        </c:forEach>
                    </ul>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>

    <hr/>

    <h3>2) Trajets</h3>

    <table border="1" cellpadding="6" cellspacing="0">
        <thead>
        <tr>
            <th>Véhicule</th>
            <th>Places</th>
            <th>Carburant</th>
            <th>Départ</th>
            <th>Retour TNR</th>
            <th>Disponible au TNR à</th>
            <th>Durée (min)</th>
            <th>Dépôts</th>
        </tr>
        </thead>

        <tbody>
        <c:forEach var="t" items="${resultat.trajets}">
            <tr>
                <td>${t.vehicule}</td>
                <td>${t.nbrPlacesVehicule}</td>
                <td>${t.carburant}</td>
                <td>${t.heureDepart}</td>
                <td>${t.heureRetourTnr}</td>
                <td>${t.heureRetourTnr}</td>
                <td>${t.dureeMinutes}</td>
                <td>
                    <ol>
                        <c:forEach var="r" items="${t.depots}">
                            <li>
                                <b>${r.nom} ${r.prenom}</b>
                                - ${r.nbrPersonnes} pers
                                - ${r.hotel}
                                - (${r.dateHeureArrivee})
                            </li>
                        </c:forEach>
                    </ol>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>

    <p><a href="<%= request.getContextPath() %>/optimisation">← Retour</a></p>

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
    <title>Résultat optimisation</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style-liste.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style-resultat-optimisation.css">
</head>

<body>

<div class="resultat-container">

    <h2 class="mb-4">Résultat optimisation</h2>

    <c:if test="${empty resultat}">
        <div class="alert alert-warning">
            Aucun résultat.
        </div>
        <p>
            <a class="btn btn-outline-secondary" href="<%= request.getContextPath() %>/optimisation">← Retour</a>
        </p>
    </c:if>

    <c:if test="${not empty resultat}">

        <!-- Bloc paramètres -->
        <div class="parametre-box">
            <p class="mb-1"><b>Date :</b> ${resultat.date}</p>
            <p class="mb-1"><b>Temps d'attente (TA) :</b> ${resultat.tempsAttente} minutes</p>
            <p class="mb-0"><b>Vitesse moyenne :</b> ${resultat.vitesseMoyenne} km/h</p>
        </div>

        <!-- Groupes -->
        <h3 class="section-title">1) Groupes</h3>

        <table class="table table-bordered table-hover table-groupes">
            <thead>
            <tr>
                <th>Début</th>
                <th>Fin</th>
                <th>Réservations</th>
            </tr>
            </thead>

            <tbody>
            <c:forEach var="g" items="${resultat.groupes}">
                <tr>
                    <td>${g.debut}</td>
                    <td>${g.fin}</td>
                    <td>
                        <ul class="mb-0">
                            <c:forEach var="r" items="${g.reservations}">
                                <li>
                                    <b>${r.nom} ${r.prenom}</b>
                                    - ${r.nbrPersonnes} pers
                                    - ${r.hotel}
                                    - (${r.dateHeureArrivee})
                                </li>
                            </c:forEach>
                        </ul>
                    </td>
                </tr>
            </c:forEach>
            </tbody>
        </table>

        <!-- Trajets -->
        <h3 class="section-title">2) Trajets</h3>

        <table class="table table-bordered table-hover table-trajets">
            <thead>
            <tr>
                <th>Véhicule</th>
                <th>Places</th>
                <th>Carburant</th>
                <th>Départ</th>
                <th>Retour TNR</th>
                <th>Disponibilité</th>
                <th>Durée (min)</th>
                <th>Dépôts</th>
            </tr>
            </thead>

            <tbody>
            <c:forEach var="t" items="${resultat.trajets}">
                <tr>
                    <td>${t.vehicule}</td>
                    <td>${t.nbrPlacesVehicule}</td>
                    <td>${t.carburant}</td>
                    <td>${t.heureDepart}</td>
                    <td>${t.heureRetourTnr}</td>
                    <td>
                        <span class="disponible-text">
                            Disponible au TNR à : ${t.heureRetourTnr}
                        </span>
                    </td>
                    <td>${t.dureeMinutes}</td>
                    <td>
                        <ol class="mb-0">
                            <c:forEach var="r" items="${t.depots}">
                                <li>
                                    <b>${r.nom} ${r.prenom}</b>
                                    - ${r.nbrPersonnes} pers
                                    - ${r.hotel}
                                    - (${r.dateHeureArrivee})
                                </li>
                            </c:forEach>
                        </ol>
                    </td>
                </tr>
            </c:forEach>
            </tbody>
        </table>

        <p class="mt-3">
            <a class="btn btn-outline-secondary" href="<%= request.getContextPath() %>/optimisation">← Retour</a>
        </p>

    </c:if>

</div>

</body>
</html>
