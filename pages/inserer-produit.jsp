<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="shop.*, tools.*" %>

<%
    if (session.getAttribute("userId") == null) {
        response.sendRedirect("models/modele.jsp?page=backoffice");
        return;
    }

    Shop dao = new Shop();
    Category[] categories = dao.getAllCategories();
    Brand[] brands = dao.getAllBrands();
    Color[] colors = dao.getAllColors();
%>

<div class="container py-5">
    <%
    Exception erreur = (Exception) request.getAttribute("error");
    if (erreur != null) {
    %>
        <p style="color:red;">
            Erreur : <%= erreur.getMessage() %>
        </p>
    <%
    }
    %>

    <h2 class="fw-bold mb-4">Ajouter un nouveau produit</h2>

    <form action="../traitement/traitement-inserer.jsp" method="post" class="card shadow-sm p-4" enctype="multipart/form-data">

    <div class="row g-3">

        <div class="col-md-6">
            <label class="form-label">Nom du produit</label>
            <input type="text" name="name" class="form-control" required>
        </div>

        <div class="col-md-6">
            <label class="form-label">Prix (Ar)</label>
            <input type="number" name="price" class="form-control" required>
        </div>

        <div class="col-md-6">
        <label class="form-label">Catégorie</label>
        <select name="category" class="form-select" required>
            <option value="">Choisir...</option>
            <% for(Category c : categories) { %>
            <option value="<%= c.getIdCategory() %>"><%= c.getDesignation() %></option>
            <% } %>
        </select>
    </div>

    <div class="col-md-6">
        <label class="form-label">Marque</label>
        <select name="brand" class="form-select" required>
        <option value="">Choisir...</option>
            <% for(Brand b : brands) { %>
            <option value="<%= b.getIdBrand() %>"><%= b.getDesignation() %></option>
            <% } %>
        </select>
    </div>

    <div class="col-md-6">
        <label class="form-label">Couleur</label>
        <select name="color" class="form-select" required>
        <option value="">Choisir...</option>
            <% for(Color col : colors) { %>
            <option value="<%= col.getIdColor() %>"><%= col.getDesignation() %></option>
            <% } %>
        </select>
    </div>

    <div class="col-md-6">
        <label class="form-label">Photo (URL ou nom fichier)</label>
        <input type="file" name="photos" class="form-control" multiple required>
    </div>

    <div class="col-md-6">
        <label class="form-label">Date mise en vente</label>
        <input type="date" name="date" class="form-control" required>
    </div>

    <div class="col-12">
        <label class="form-label">Description</label>
        <textarea name="description" class="form-control" rows="3" required></textarea>
    </div>

    <div class="col-12 text-end">
        <button class="btn btn-success px-4">Enregistrer</button>
        <a href="index-backoffice.jsp" class="btn btn-secondary">Annuler</a>
    </div>

    </div>
    </form>

</div>
