<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%
    if (session.getAttribute("adminLogged") != null) {
        response.sendRedirect(request.getContextPath() + "/admin/dashboard.jsp");
        return;
    }

    String error = (String) request.getAttribute("error");
%>

<div class="container py-5">
    <div class="row justify-content-center">
        <div class="col-md-5">

            <div class="card shadow-sm rounded-4">
                <div class="card-body p-4">

                    <h3 class="text-center fw-bold mb-3">Connexion Admin</h3>

                    <% if (error != null) { %>
                    <div class="alert alert-danger"><%= error %></div>
                    <% } %>

                    <form action="../traitement/traitement-login.jsp" method="post">

                        <div class="mb-3">
                        <label class="form-label">Email</label>
                        <input type="email" name="email" class="form-control" required>
                        </div>

                        <div class="mb-3">
                        <label class="form-label">Mot de passe</label>
                        <input type="password" name="password" class="form-control" required>
                        </div>

                        <button class="btn btn-dark w-100 fw-semibold">Se connecter</button>

                    </form>

                </div>
            </div>

        </div>
    </div>
</div>
