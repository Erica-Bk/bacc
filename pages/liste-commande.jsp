<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="shop.*, backoffice.*" %>
<%@ page import="java.math.BigDecimal" %>

<%
Shop dao = new Shop();
Cart[] cart = null;

Remise rLigne = null;
Remise rTotal = null;

int minLigne = Integer.MAX_VALUE;
int redLigne = 0;

int minTotal = Integer.MAX_VALUE;
int redTotal = 0;

BigDecimal subTotal = BigDecimal.ZERO;          
BigDecimal remiseLignes = BigDecimal.ZERO;      
BigDecimal totalAfterLine = BigDecimal.ZERO;    
BigDecimal remisePanier = BigDecimal.ZERO;      
BigDecimal totalAPayer = BigDecimal.ZERO;       

try {
    Object cid = session.getAttribute("clientId");
    if (cid == null) {
        Exception e = new Exception("Veuillez vous connecter pour voir votre panier.");
        request.setAttribute("error", e);
        request.getRequestDispatcher("../index.jsp").forward(request, response);
        return;
    }
    int idClient = (Integer) cid;

    cart = dao.getCartOpenByClient(idClient);

    rLigne = dao.getRemiseByType("ligne");
    rTotal = dao.getRemiseByType("total");

    if (rLigne != null) {
        minLigne = rLigne.getMinimumAchat();
        redLigne = rLigne.getReduction();
    }
    if (rTotal != null) {
        minTotal = rTotal.getMinimumAchat();
        redTotal = rTotal.getReduction();
    }

    if (cart != null) {
        for (Cart row : cart) {

            BigDecimal lineBrut = BigDecimal.valueOf(row.getItemPrice())
                    .multiply(BigDecimal.valueOf(row.getQuantite()));
            subTotal = subTotal.add(lineBrut);

            BigDecimal lineAfter = lineBrut;

            if (redLigne > 0 && row.getQuantite() >= minLigne) {
                BigDecimal factor = BigDecimal.valueOf(100 - redLigne)
                        .divide(BigDecimal.valueOf(100));
                lineAfter = lineBrut.multiply(factor);
                remiseLignes = remiseLignes.add(lineBrut.subtract(lineAfter));
            }

            totalAfterLine = totalAfterLine.add(lineAfter);
        }
    }

    totalAPayer = totalAfterLine;

    if (cart != null && redTotal > 0 && cart.length >= minTotal) {
        BigDecimal factor = BigDecimal.valueOf(100 - redTotal)
                .divide(BigDecimal.valueOf(100));
        BigDecimal afterTotal = totalAfterLine.multiply(factor);

        remisePanier = totalAfterLine.subtract(afterTotal);
        totalAPayer = afterTotal;
    }

} catch (Exception e) {
    request.setAttribute("error", e);
    request.getRequestDispatcher("../models/modele.jsp?page=liste-produit").forward(request, response);
    return;
}

Exception err = (Exception) request.getAttribute("error");
%>

<div class="container py-4">

  <div class="d-flex justify-content-between align-items-center mb-3">
    <h3 class="fw-bold m-0">Mon panier</h3>
    <a href="../models/modele.jsp?page=liste-produit" class="btn btn-outline-dark btn-sm">
      Continuer mes achats
    </a>
  </div>

  <% if (err != null) { %>
    <div class="alert alert-danger">
      <strong>Erreur :</strong> <%= err.getMessage() %>
    </div>
  <% } %>

  <% if (cart == null || cart.length == 0) { %>

    <div class="alert alert-info">Votre panier est vide.</div>

  <% } else { %>

    <div class="card shadow-sm">
      <div class="table-responsive">
        <table class="table align-middle mb-0">
          <thead class="table-light">
            <tr>
              <th>Produit</th>
              <th class="text-end">Prix</th>
              <th class="text-center">Qté</th>
              <th class="text-center">Subtotal</th>
              <th class="text-center">Total</th>
              <th class="text-end">Action</th>
            </tr>
          </thead>

          <tbody>
          <% for (Cart row : cart) {

                String photoStr = row.getItemPhoto();
                String firstPhoto = "default.png";
                if (photoStr != null && !photoStr.trim().isEmpty()) {
                    String[] photos = photoStr.split(";");
                    if (photos.length > 0 && photos[0] != null && !photos[0].trim().isEmpty()) {
                        firstPhoto = photos[0].trim();
                    }
                }

                BigDecimal lineBrut = BigDecimal.valueOf(row.getItemPrice())
                        .multiply(BigDecimal.valueOf(row.getQuantite()));

                boolean ligneRemisee = (redLigne > 0 && row.getQuantite() >= minLigne);
                BigDecimal lineAfter = lineBrut;

                if (ligneRemisee) {
                    BigDecimal factor = BigDecimal.valueOf(100 - redLigne)
                            .divide(BigDecimal.valueOf(100));
                    lineAfter = lineBrut.multiply(factor);
                }
          %>

            <tr>
              <td>
                <div class="d-flex align-items-center gap-3">
                  <img src="../assets/images/products/<%= firstPhoto %>" alt="img"
                       style="width:70px;height:70px;object-fit:cover;border-radius:10px;">
                  <div>
                    <div class="fw-semibold"><%= row.getItemName() %></div>
                  </div>
                </div>
              </td>

              <td class="text-end"><%= dao.formatMoney(row.getItemPrice()) %></td>
                <td class="text-center">
                    <div class="d-inline-flex align-items-center gap-2">

                        <form action="../traitement/traitement-panier-qte.jsp" method="post" class="m-0">
                        <input type="hidden" name="id_cart" value="<%= row.getIdCart() %>">
                        <input type="hidden" name="action" value="dec">
                        <button type="submit" class="btn btn-outline-dark btn-sm" title="Diminuer">-</button>
                        </form>

                        <span class="fw-semibold" style="min-width: 28px; display:inline-block;">
                        <%= row.getQuantite() %>
                        </span>

                        <form action="../traitement/traitement-panier-qte.jsp" method="post" class="m-0">
                        <input type="hidden" name="id_cart" value="<%= row.getIdCart() %>">
                        <input type="hidden" name="action" value="inc">
                        <button type="submit" class="btn btn-outline-dark btn-sm" title="Augmenter">+</button>
                        </form>

                    </div>
                </td>

              <td class="text-center"><%= dao.formatMoney(lineBrut) %></td>

              <td class="text-end fw-bold">
                <%= dao.formatMoney(lineAfter) %>
                <% if (ligneRemisee) { %>
                  <div class="small text-success">-<%= redLigne %>%</div>
                <% } %>
              </td>
                <td class="text-end">
                    <form action="../traitement/traitement-panier-supprimer.jsp" method="post" class="m-0">
                        <input type="hidden" name="id_cart" value="<%= row.getIdCart() %>">
                        <button type="submit" class="btn btn-outline-danger btn-sm">
                        Supprimer
                        </button>
                    </form>
                </td>

            </tr>

          <% } %>
          </tbody>
        </table>
      </div>
    </div>

    <div class="d-flex justify-content-end mt-3">
      <div class="card shadow-sm" style="min-width: 320px;">
        <div class="card-body">

            <div class="d-flex justify-content-between">
                <span class="text-muted">Sous-total</span>
                <span class="fw-bold"><%= dao.formatMoney(subTotal) %></span>
            </div>

          <% if (cart.length >= minTotal && redTotal > 0) { %>
            <div class="d-flex justify-content-between">
              <span class="text-muted">Remise panier</span>
              <span class="text-success fw-semibold">- <%= dao.formatMoney(remisePanier) %></span>
            </div>
            <div class="small text-success">
              Condition : <%= cart.length %> produits différents (≥ <%= minTotal %>) → -<%= redTotal %>%
            </div>
          <% } %>

          <hr>

          <div class="d-flex justify-content-between">
            <span class="text-muted">Total à payer</span>
            <span class="fw-bold"><%= dao.formatMoney(totalAPayer) %></span>
          </div>

        </div>
      </div>
    </div>

  <% } %>

</div>
