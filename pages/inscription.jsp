<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<%
Exception err = (Exception) request.getAttribute("error");
%>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1" />
    <title>ShoeStore</title>

    <link rel="stylesheet" href="../assets/css/style.css">
    <link rel="stylesheet" href="../assets/css/typography.css">
    <link rel="stylesheet" href="../assets/bootstrap/css/bootstrap.min.css">
    <link rel="stylesheet" href="../assets/bootstrap/icons/bootstrap-icons.min.css">
    <link rel="shortcut icon" href="../favicon.ico" type="image/x-icon">
</head>

<body class="bg-light">
<div class="container py-5">
  <div class="row justify-content-center">
    <div class="col-12 col-md-8 col-lg-6">

      <div class="text-center mb-4">
        <h2 class="fw-bold m-0">Créer un compte</h2>
        <div class="text-muted">Inscription acheteur</div>
      </div>

      <% if (err != null) { %>
        <div class="alert alert-danger">
          <strong>Erreur :</strong> <%= err.getMessage() %>
        </div>
      <% } %>

      <div class="card shadow-sm">
        <div class="card-body p-4">

          <form action="../traitement/traitement-inscription.jsp" method="post" class="row g-3">

            <div class="col-md-6">
              <label class="form-label">Nom</label>
              <input type="text" name="name" class="form-control" required>
            </div>

            <div class="col-md-6">
              <label class="form-label">Prénom</label>
              <input type="text" name="forename" class="form-control" required>
            </div>

            <div class="col-12">
              <label class="form-label">Email</label>
              <input type="email" name="email" class="form-control" required>
            </div>

            <div class="col-md-6">
              <label class="form-label">Date de naissance</label>
              <input type="date" name="birthday" class="form-control" required>
            </div>

            <div class="col-md-6">
              <label class="form-label">Mot de passe</label>
              <input type="password" name="password" class="form-control" required>
            </div>

            <div class="col-12 d-grid">
              <button class="btn btn-warning btn-lg fw-semibold">S'inscrire</button>
            </div>

            <div class="text-center small">
              Déjà un compte ?
              <a class="text-decoration-none fw-semibold" href="../index.jsp">Se connecter</a>
            </div>

          </form>

        </div>
      </div>

    </div>
  </div>
</div>
</body>