<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Liste des Vehicules</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/resultat.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/resultat.css">
</head>
<body>
    <div>
        <nav>
            <strong>ETU003537</strong>
            <a href="${pageContext.request.contextPath}/vehicule/list">Liste véhicules</a>
            <a href="${pageContext.request.contextPath}/vehicule/insert">Ajouter véhicule</a>
            <a href="${pageContext.request.contextPath}/dashboard">Dashboard</a>
        </nav>
    </div>

    <div class="container">
        <div class="form-card">
            <div class="form-header">
                <h2><i class="bi bi-plus-circle"></i> Nouveau véhicule</h2>
                <p>Remplissez le formulaire ci-dessous pour enregistrer un véhicule dans la base de données</p>
            </div>

            <form action="${pageContext.request.contextPath}/vehicule/save" method="post" class="row g-4">
                <div class="col-md-6">
                    <label for="marque" class="form-label">Marque <span class="required-star">*</span></label>
                    <input type="text" class="form-control" id="marque" name="marque" placeholder="Ex: Toyota, Renault, BMW" required maxlength="100">
                    <div class="invalid-feedback">
                        Veuillez saisir la marque du véhicule.
                    </div>
                </div>

                <div class="col-md-6">
                    <label for="modele" class="form-label">Modèle <span class="required-star">*</span></label>
                    <input type="text" class="form-control" id="modele" name="modele" placeholder="Ex: Clio, Mégane, X5" required maxlength="100">
                </div>

                <div class="col-md-4">
                    <label for="annee" class="form-label">Année <span class="required-star">*</span></label>
                    <input type="number" class="form-control" id="annee" name="annee" placeholder="2024" min="1900" max="2030" required>
                </div>

                <div class="col-md-4">
                    <label for="immatriculation" class="form-label">Immatriculation <span class="required-star">*</span></label>
                    <input type="text" class="form-control" id="immatriculation" name="immatriculation" placeholder="AB-123-CD" required maxlength="20">
                    <small class="text-muted">Format: Lettres et chiffres, unique.</small>
                </div>

                <div class="col-md-4">
                    <label for="carburant" class="form-label">Carburant <span class="required-star">*</span></label>
                    <select class="form-select" id="carburant" name="carburant" required>
                        <option value="" disabled selected>-- Choisissez --</option>
                        <option value="Essence">Essence</option>
                        <option value="Diesel">Diesel</option>
                        <option value="Électrique">Électrique</option>
                        <option value="Hybride">Hybride</option>
                        <option value="GPL">GPL</option>
                    </select>
                </div>

                <div class="col-md-6">
                    <label for="kilometrage" class="form-label">Kilométrage (km)</label>
                    <input type="number" class="form-control" id="kilometrage" name="kilometrage" placeholder="Ex: 45000" min="0" step="1">
                    <small class="text-muted">Optionnel, valeur entière positive.</small>
                </div>

                <div class="col-md-6">
                    <label for="prix" class="form-label">Prix (€) <span class="required-star">*</span></label>
                    <input type="number" class="form-control" id="prix" name="prix" placeholder="Ex: 19990.99" step="0.01" min="0" required>
                </div>

                <div class="col-md-6">
                    <label for="statut" class="form-label">Statut <span class="required-star">*</span></label>
                    <select class="form-select" id="statut" name="statut" required>
                        <option value="Disponible" selected>Disponible</option>
                        <option value="Vendu">Vendu</option>
                        <option value="En maintenance">En maintenance</option>
                        <option value="Réservé">Réservé</option>
                    </select>
                </div>

                <div class="col-md-6">
                    <label for="couleur" class="form-label">Couleur</label>
                    <input type="text" class="form-control" id="couleur" name="couleur" placeholder="Ex: Rouge, Bleu métallisé, Blanc" maxlength="50">
                </div>

                <div class="col-12">
                    <label for="description" class="form-label">Description additionnelle</label>
                    <textarea class="form-control" id="description" name="description" rows="3" placeholder="Options, équipements, remarques..."></textarea>
                </div>

                <div class="col-md-6">
                    <label for="dateAjout" class="form-label">Date d'ajout</label>
                    <input type="date" class="form-control" id="dateAjout" name="dateAjout">
                    <small class="text-muted">Laisser vide pour utiliser la date actuelle.</small>
                </div>

                <div class="col-md-6">
                    <label for="categorie" class="form-label">Catégorie</label>
                    <select class="form-select" id="categorie" name="categorie">
                        <option value="" selected>-- Non spécifié --</option>
                        <option value="Citadine">Citadine</option>
                        <option value="Berline">Berline</option>
                        <option value="SUV">SUV</option>
                        <option value="Utilitaire">Utilitaire</option>
                        <option value="Sportive">Sportive</option>
                    </select>
                </div>

                <div class="col-12 mt-4">
                    <div class="action-buttons d-flex justify-content-start gap-3">
                        <button type="submit" class="btn btn-success btn-submit px-4 py-2">
                            <i class="bi bi-check-lg"></i> Enregistrer le véhicule
                        </button>
                        <button type="reset" class="btn btn-secondary btn-cancel px-4 py-2">
                            <i class="bi bi-arrow-repeat"></i> Réinitialiser
                        </button>
                        <a href="${pageContext.request.contextPath}/vehicule/list" class="btn btn-outline-secondary px-4 py-2">
                            <i class="bi bi-x-lg"></i> Annuler & retour
                        </a>
                    </div>
                </div>
            </form>
        </div>

        <div class="alert alert-light mt-3 shadow-sm border-0" role="alert">
            <i class="bi bi-info-circle-fill text-success"></i> 
            <strong>Note :</strong> Les champs marqués d'un <span class="text-danger">*</span> sont obligatoires. L'immatriculation doit être unique dans la base.
        </div>
    </div>
</html>