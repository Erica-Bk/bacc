<%@ page import="java.util.List" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="model.Note" %>
<%@ page import="model.Candidat" %>
<%@ page import="model.Matiere" %>
<%@ page import="service.OptimisationService" %>
<%@ page import="service.NoteService" %>
<%@ page import="service.CandidatService" %>
<%@ page import="service.MatiereService" %>

<%
    List<Candidat> candidats = CandidatService.list();
    List<Matiere> matieres = MatiereService.list();
    List<Note> notesFinal = new ArrayList<>();

    for(Candidat candidat : candidats) {
        for(Matiere matiere : matieres) {
            List<Note> notes = NoteService.findByCandidatAndMatiere(candidat, matiere);
            
            if (notes != null && !notes.isEmpty()) {
                OptimisationService optimisationService = new OptimisationService();
                double noteValue = optimisationService.optimiser(notes, matiere.getId());
                
                Note optimizedNote = new Note();
                optimizedNote.setId(0);
                optimizedNote.setCandidat(candidat);
                optimizedNote.setMatiere(matiere);
                optimizedNote.setNote(noteValue);
                
                notesFinal.add(optimizedNote);
            }
        }
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Liste des Notes</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/resultat.css">
</head>
<body>
    <!-- Navbar with form -->
    <nav class="navbar navbar-expand-lg navbar-dark bg-dark">
        <div class="container">
            <a class="navbar-brand" href="${pageContext.request.contextPath}">Gestion Notes</a>
            <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
                <span class="navbar-toggler-icon"></span>
            </button>
            <div class="collapse navbar-collapse" id="navbarNav">
                <ul class="navbar-nav me-auto">
                    <li class="nav-item">
                        <a class="nav-link active" href="${pageContext.request.contextPath}/notes/liste">Liste Notes</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="${pageContext.request.contextPath}/candidats/liste">Candidats</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="${pageContext.request.contextPath}/matieres/liste">Matières</a>
                    </li>
                </ul>
                <!-- Search Form -->
                <form class="d-flex" action="${pageContext.request.contextPath}/notes/rechercher" method="GET">
                    <input class="form-control me-2" type="search" name="candidat" placeholder="Rechercher par candidat" aria-label="Search">
                    <input class="form-control me-2" type="search" name="matiere" placeholder="Rechercher par matière" aria-label="Search">
                    <button class="btn btn-outline-success" type="submit">Rechercher</button>
                </form>
            </div>
        </div>
    </nav>

    <div class="container mt-4">
        <h2 class="text-center mb-4">Liste des Notes Optimisees</h2>
        
        <div class="table-responsive">
            <table class="table table-striped table-hover">
                <thead class="table-dark">
                    <tr>
                        <th>Candidat</th>
                        <th>Matiere</th>
                        <th>Note Optimisee</th>
                    </tr>
                </thead>
                <tbody>
                    <% if (notesFinal != null && !notesFinal.isEmpty()) { %>
                        <% for(Note note : notesFinal) { %>
                            <tr>
                                <td><%= note.getCandidat().getNom() %></td>
                                <td><%= note.getMatiere().getNom() %></td>
                                <td><%= note.getNote() %></td>
                            </tr>
                        <% } %>
                    <% } else { %>
                        <tr>
                            <td colspan="3" class="text-center">Aucune note trouvee</td>
                        </tr>
                    <% } %>
                </tbody>
            </table>
        </div>

        <!-- <div class="text-center mt-4">
            <a href="${pageContext.request.contextPath}/notes/ajout" class="btn btn-success">Ajouter Note</a>
        </div> -->
    </div>

</body>
</html>