<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<%
    if (session.getAttribute("userId") == null) {
        response.sendRedirect("models/modele.jsp?page=backoffice");
        return;
    }
%>

<nav class="navbar navbar-dark bg-dark">
    <div class="container">
        <span class="navbar-brand fw-bold">ShoeStore — Backoffice</span>
        <a href="logout.jsp" class="text-warning text-decoration-none">Déconnexion</a>
    </div>
</nav>

<div class="container py-5">

    <h2 class="fw-bold mb-4">Gestion des produits</h2>

    <div class="list-group shadow-sm">

        <a href="../models/modele.jsp?page=inserer-produit" class="list-group-item list-group-item-action d-flex justify-content-between align-items-center">
        ➕ Insérer un nouveau produit
        </a>

        <a href="../models/modele.jsp?page=modifier-produit" class="list-group-item list-group-item-action d-flex justify-content-between align-items-center">
        ✏️ Modifier un produit
        </a>

        <a href="../models/modele.jsp?page=supprimer-produit" class="list-group-item list-group-item-action d-flex justify-content-between align-items-center text-danger">
        🗑️ Supprimer un produit
        </a>

        <a href="../models/modele.jsp?page=parametre-remise" class="list-group-item list-group-item-action d-flex justify-content-between align-items-center">
        ✏️ Paramètre remise
        </a>

    </div>

</div>
