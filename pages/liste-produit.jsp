<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="shop.*, tools.*" %>

<%
    Shop dao = new Shop();
    Item[] items = dao.getAllItems();
%>


<div class="container py-5">
  <div class="d-flex justify-content-between align-items-center mb-4">
    <h2 class="fw-bold m-0">Chaussures disponibles</h2>
    <a href="index.jsp" class="btn btn-outline-dark btn-sm">Retour accueil</a>
  </div>

  <div class="row g-4">
    <%
      if (items != null) {
        for (Item it : items) {

          String photoStr = it.getPhoto();
          String firstPhoto = "../assets/images/products/default.png";

          if (photoStr != null && !photoStr.trim().isEmpty()) {
              String[] photos = photoStr.split(";");
              if (photos.length > 0 && photos[0] != null && !photos[0].trim().isEmpty()) {
                  firstPhoto = "../assets/images/products/" + photos[0].trim();
              }
          }
    %>

      <div class="col-12 col-sm-6 col-lg-4">
        <div class="card h-100 shadow-sm">
          <img src="<%= firstPhoto %>" class="card-img-top" style="height:220px; object-fit:cover;" alt="Photo produit">
          <div class="card-body d-flex flex-column">
            <h5 class="card-title fw-bold"><%= it.getName() %></h5>
            <p class="card-text text-muted small mb-3">
              <%= it.getDescription() %>
            </p>

            <div class="mt-auto d-flex justify-content-between align-items-center">
              <span class="fw-bold"><%= dao.formatMoney(it.getPrice()) %></span>
              <a class="btn btn-warning btn-sm fw-semibold" href="?page=detail-produit&id=<%= it.getIdItem() %>">
                Voir
              </a>
            </div>
          </div>
        </div>
      </div>

    <%
        }
      }
    %>
  </div>
</div>

