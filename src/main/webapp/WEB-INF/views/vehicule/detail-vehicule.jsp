<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Détails du Véhicule</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style-detail-vehicule.css">
</head>
<body>
    <div class="container">

        <h1 class="text-center">ETU3612</h1>

        <h2 class="text-center">Détails du Véhicule</h2>
        
        <c:choose>
            <c:when test="${not empty vehicule}">
                <div class="detail-card">
                    <div class="detail-item row">
                        <div class="col-md-3 label">ID :</div>
                        <div class="col-md-9 value">${vehicule.id}</div>
                    </div>
                    
                    <div class="detail-item row">
                        <div class="col-md-3 label">Numéro :</div>
                        <div class="col-md-9 value">${vehicule.numero}</div>
                    </div>
                    
                    <div class="detail-item row">
                        <div class="col-md-3 label">Nombre de places :</div>
                        <div class="col-md-9 value">${vehicule.nbrPlaces}</div>
                    </div>
                    
                    <div class="detail-item row">
                        <div class="col-md-3 label">Carburant :</div>
                        <div class="col-md-9 value">
                            ${vehicule.carburant.nom}
                            <c:if test="${empty vehicule.carburant.nom}"></c:if>
                        </div>
                    </div>
                    
                </div>
            </c:when>
            
        </c:choose>
        
        <div class="text-center mt-4">
            <a href="/vehicule/list" class="btn btn-primary">Retour à la liste</a>
            <a href="/vehicule/ajout-vehicule" class="btn btn-success">Ajouter véhicule</a>
            <%-- <a href="/greeting" class="btn btn-secondary">Greeting</a> --%>
        </div>
    </div>

</body>
</html>