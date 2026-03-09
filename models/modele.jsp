<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%
    String layout = request.getParameter("page") != null ? (String) request.getParameter("page") : "home";
    layout = "../pages/" + layout + ".jsp";

    Object cid = session.getAttribute("clientId");
    if (cid == null) {
        Exception e = new Exception("Veuillez vous connecter pour voir votre panier.");
        request.setAttribute("error", e);
        response.sendRedirect("../index.jsp");
        return;
    }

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

<body>
  <nav class="navbar navbar-expand-lg navbar-dark bg-dark sticky-top shadow-sm">
    <div class="container">
      <a class="navbar-brand fw-bold" href="?page=home">
        ShoeStore
      </a>

      <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#mainNav"
              aria-controls="mainNav" aria-expanded="false" aria-label="Ouvrir le menu">
        <span class="navbar-toggler-icon"></span>
      </button>

      <div class="collapse navbar-collapse" id="mainNav">
        <ul class="navbar-nav ms-auto align-items-lg-center gap-lg-2">
          <li class="nav-item">
            <a class="nav-link active" aria-current="page" href="?page=home">Accueil</a>
          </li>
          <li class="nav-item">
            <a class="nav-link" href="?page=liste-produit">Liste produits</a>
          </li>
          <li class="nav-item">
            <a class="nav-link" href="?page=liste-commande">Ma commande</a>
          </li>
          <li class="nav-item">
            <a class="nav-link" href="?page=backoffice">Backoffice</a>
          </li>

          <li class="nav-item ms-lg-3">
            <a class="btn btn-warning btn-sm fw-semibold" href="produits">
              Voir les nouveautés
            </a>
          </li>

          <%
            Object clientId = session.getAttribute("clientId");
            if (clientId != null) {
          %>
            <li class="nav-item ms-lg-3">
              <form action="../traitement/traitement-logout.jsp" method="post" class="m-0">
                <button type="submit" class="btn btn-outline-light btn-sm">
                  Déconnexion
                </button>
              </form>
            </li>
          <%
            }
          %>

        </ul>
      </div>
    </div>
  </nav>

  <main class="container my-5">
    <jsp:include page="<%= layout %>" />
  </main>

  <footer class="border-top">
    <div class="container py-4 d-flex flex-column flex-md-row justify-content-between align-items-center gap-2">
      <div class="text-muted small">
        © 2026 ShoeStore. Tous droits réservés.
      </div>
      <div class="d-flex gap-3 small">
        <a class="link-secondary text-decoration-none" href="#">CGV</a>
        <a class="link-secondary text-decoration-none" href="#">Confidentialité</a>
        <a class="link-secondary text-decoration-none" href="#">Contact</a>
      </div>
    </div>
  </footer>

</body>
</html>
