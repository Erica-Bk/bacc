<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="shop.Shop, shop.Item" %>

<%
    int id = 0;
    try {
        String idParam = request.getParameter("id");
        if (idParam == null || idParam.trim().isEmpty()) {
            Exception e = new Exception("ID produit manquant");
            request.setAttribute("error", e);
            request.getRequestDispatcher("../models/modele.jsp?page=liste-produit").forward(request, response);
            return;
        }
        id = Integer.parseInt(idParam);

    } catch (Exception e) {
        request.setAttribute("error", e);
        request.getRequestDispatcher("../models/modele.jsp?page=liste-produit").forward(request, response);
        return;
    }

    Shop dao = new Shop();
    Item it = null;

    try {
        it = dao.getItemByID(id);

        if (it == null) {
            Exception e = new Exception("Produit introuvable");
            request.setAttribute("error", e);
            request.getRequestDispatcher("../models/modele.jsp?page=liste-produit").forward(request, response);
            return;
        }

    } catch (Exception e) {
        request.setAttribute("error", e);
        request.getRequestDispatcher("../models/modele.jsp?page=liste-produit").forward(request, response);
        return;
    }

    String photoStr = it.getPhoto();
    String[] photos = new String[0];

    if (photoStr != null && !photoStr.trim().isEmpty()) {
        photos = photoStr.split(";");
    }
%>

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

<div class="container py-4">

  <a href="../models/modele.jsp?page=liste-produit" class="btn btn-outline-dark btn-sm mb-3">
    ← Retour
  </a>

  <div class="row g-4">

    <div class="col-lg-6">
      <div class="card shadow-sm">
        <div class="card-body">

          <%
            boolean hasPhoto = false;
            if (photos != null) {
                for (String p : photos) {
                    if (p != null && !p.trim().isEmpty()) { hasPhoto = true; break; }
                }
            }

            if (!hasPhoto) {
          %>
              <img src="../assets/images/products/default.png" class="img-fluid rounded" alt="Photo produit">
          <%
            } else {
          %>

          <div id="carouselPhotos" class="carousel slide" data-bs-ride="carousel">
            <div class="carousel-inner rounded">

              <%
                boolean first = true;
                for (String p : photos) {
                    if (p == null) continue;
                    p = p.trim();
                    if (p.isEmpty()) continue;
              %>
                <div class="carousel-item <%= first ? "active" : "" %>">
                  <img src="../assets/images/products/<%= p %>" class="d-block w-100"
                       style="height:420px; object-fit:cover;" alt="Photo">
                </div>
              <%
                    first = false;
                }
              %>

            </div>

            <button class="carousel-control-prev" type="button" data-bs-target="#carouselPhotos" data-bs-slide="prev">
              <span class="carousel-control-prev-icon" aria-hidden="true"></span>
              <span class="visually-hidden">Précédent</span>
            </button>

            <button class="carousel-control-next" type="button" data-bs-target="#carouselPhotos" data-bs-slide="next">
              <span class="carousel-control-next-icon" aria-hidden="true"></span>
              <span class="visually-hidden">Suivant</span>
            </button>
          </div>

          <%
            }
          %>

        </div>
      </div>
    </div>

    <div class="col-lg-6">
      <div class="card shadow-sm h-100">
        <div class="card-body">
          <h2 class="fw-bold"><%= it.getName() %></h2>

          <div class="fs-4 fw-bold text-success mb-2">
            <%= dao.formatMoney(it.getPrice()) %>
          </div>

          <p class="text-muted">
            <%= it.getDescription() %>
          </p>

          <div class="small text-muted mb-3">
            Mise en vente : <%= it.getPutToSaleDate() %>
          </div>

          <hr>

          <form class="d-grid gap-2" action="../traitement/traitement-panier.jsp" method="post">
            <input type="hidden" name="id" value="<%= id %>">

            <div>
              <label for="qty" class="form-label fw-semibold mb-1">Quantité</label>
              <input type="number" class="form-control" id="qty" name="qty" value="1" min="1" step="1" required>
              <div class="form-text">Minimum 1</div>
            </div>

            <button type="submit" class="btn btn-warning btn-lg fw-semibold">
              Ajouter au panier
            </button>

          </form>
          <a class="btn btn-outline-dark" href="../models/modele.jsp?page=liste-produit">
            Continuer mes achats
          </a>

        </div>
      </div>
    </div>

  </div>
</div>
