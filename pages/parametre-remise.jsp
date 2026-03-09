<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<%

Exception err = (Exception) request.getAttribute("error");
%>

<div class="container py-4">
  <div class="d-flex justify-content-between align-items-center mb-3">
    <h3 class="fw-bold m-0">Paramètres de réduction</h3>
    <a href="../models/modele.jsp?page=index-backoffice" class="btn btn-outline-dark btn-sm">Retour</a>
  </div>

  <% if (err != null) { %>
    <div class="alert alert-danger">
      <strong>Erreur :</strong> <%= err.getMessage() %>
    </div>
  <% } %>

  <div class="row g-3">

    <div class="col-12 col-lg-6">
      <div class="card shadow-sm">
        <div class="card-body">
          <h5 class="fw-bold">Paramètre remise</h5>

            <form action="../traitement/traitement-remise.jsp" method="post" class="row g-3">
                <div class="col-12 col-md-4">
                <label class="form-label">Type remise</label>
                <select name="type_remise" id="type_remise" class="form-select" required
                        onchange="applyPreset()">
                    <option value="ligne">ligne (quantité)</option>
                    <option value="total">total (produits différents)</option>
                </select>
                </div>

                <div class="col-6 col-md-4">
                <label class="form-label">Minimum achat</label>
                <input type="number" name="minimum_achat" id="minimum_achat"
                        class="form-control" min="1" required value="1">
                <div class="form-text" id="hintMin">
                    Exemple ligne : quantité ≥ 2
                </div>
                </div>

                <div class="col-6 col-md-4">
                <label class="form-label">Réduction (%)</label>
                <input type="number" name="reduction" id="reduction"
                        class="form-control" min="1" max="100" required value="0">
                <div class="form-text" id="hintRed">
                    Exemple : -10%
                </div>
                </div>

                <div class="col-12 d-grid">
                <button class="btn btn-warning fw-semibold">Enregistrer</button>
                </div>
            </form>

        </div>
      </div>
    </div>

  </div>
</div>
