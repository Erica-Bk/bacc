<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Create Devis</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/resultat.css">
    <style>
        .devis-form {
            border: 1px solid #ddd;
            padding: 15px;
            margin-bottom: 15px;
            border-radius: 5px;
            position: relative;
        }
        .remove-form {
            position: absolute;
            top: 10px;
            right: 10px;
        }
        .form-header {
            margin-bottom: 15px;
            padding-bottom: 10px;
            border-bottom: 1px solid #eee;
        }
        .demande-details {
            background-color: #f8f9fa;
            border: 1px solid #dee2e6;
            border-radius: 5px;
            padding: 15px;
            margin-top: 10px;
            margin-bottom: 20px;
            animation: fadeIn 0.3s ease-in;
        }
        @keyframes fadeIn {
            from { opacity: 0; transform: translateY(-10px); }
            to { opacity: 1; transform: translateY(0); }
        }
        .demande-details h3 {
            margin-top: 0;
            margin-bottom: 15px;
            color: #495057;
        }
        .demande-details p {
            margin-bottom: 8px;
        }
        .error {
            color: #dc3545;
            background-color: #f8d7da;
            border: 1px solid #f5c6cb;
            border-radius: 5px;
            padding: 10px;
            margin-top: 10px;
            animation: fadeIn 0.3s ease-in;
        }
        .loading {
            color: #0c5460;
            background-color: #d1ecf1;
            border: 1px solid #bee5eb;
            border-radius: 5px;
            padding: 10px;
            margin-top: 10px;
            animation: fadeIn 0.3s ease-in;
        }
        .required:after {
            content: " *";
            color: red;
        }
        .input-group {
            position: relative;
        }
        .input-status {
            position: absolute;
            right: 10px;
            top: 50%;
            transform: translateY(-50%);
            font-size: 1.2em;
        }
        .valid-icon {
            color: #28a745;
        }
        .invalid-icon {
            color: #dc3545;
        }
        .spinner-border-sm {
            width: 1rem;
            height: 1rem;
            border-width: 0.2em;
        }
        .total-container {
            background-color: #e9ecef;
            border: 2px solid #28a745;
            border-radius: 8px;
            padding: 15px;
            margin: 20px 0;
            text-align: right;
            animation: fadeIn 0.3s ease-in;
        }
        .total-container h4 {
            margin: 0;
            color: #28a745;
            font-weight: bold;
        }
        .total-container .total-amount {
            font-size: 1.5em;
            font-weight: bold;
            color: #28a745;
        }
    </style>
</head>
<body>
    <jsp:include page="../inc/nav.jsp" />
    
    <div class="container mt-4">
        <div class="header">
            <h1>Nouveau Devis</h1>
        </div>
        
        <div class="form-container">
            <c:if test="${not empty param.success}">
                <div class="alert alert-success" id="alertMsg">
                    ${param.success}
                </div>
            </c:if>
            <c:if test="${not empty param.error}">
                <div class="alert alert-danger" id="alertMsg">
                    ${param.error}
                </div>
            </c:if>
            
            <form action="${pageContext.request.contextPath}/devis/insert" method="POST" id="insertForm">
                <div class="form-group mb-3">
                    <label for="demande" class="required">Demande ID</label>
                    <div class="input-group">
                        <input type="number" name="demande" id="demande" class="form-control" required placeholder="Enter demande ID" autocomplete="off">
                        <span class="input-status" id="inputStatus"></span>
                    </div>
                </div>
                
                <div id="result"></div>
                
                <div class="form-group mb-3">
                    <label for="type" class="required">Type</label>
                    <select name="type" id="type" class="form-control" required>
                        <option value="">Select a type</option>
                        <c:forEach var="type" items="${types}">
                            <option value="${type.id}">${type.nom}</option>
                        </c:forEach>
                    </select>
                </div>
                
                <div id="devis-forms-container">
                    <div class="devis-form" id="devis-form-1">
                        <div class="form-header">
                            <button type="button" class="btn btn-sm btn-danger remove-form" onclick="removeDevisForm(1)">Remove</button>
                        </div>
                        
                        <div class="form-group">
                            <label for="montant_1" class="required">Montant</label>
                            <input type="number" step="0.01" name="montant[]" id="montant_1" class="form-control montant-input" required oninput="calculateTotal()">
                        </div>
                        
                        <div class="form-group">
                            <label for="quantite_1" class="required">Quantité</label>
                            <input type="number" step="0.01" name="quantite[]" id="quantite_1" class="form-control quantite-input" required oninput="calculateTotal()">
                        </div>

                        <div class="form-group">
                            <label for="libelle_1" class="required">Libellé</label>
                            <input type="text" name="libelle[]" id="libelle_1" class="form-control" required>
                        </div>
                    </div>
                </div>
                
                <!-- Total Amount Display -->
                <div class="total-container" id="totalContainer">
                    <h4>Total Montant</h4>
                    <div class="total-amount" id="totalAmount">0.00</div>
                </div>
                
                <div class="form-group mt-3">
                    <button type="button" class="btn btn-secondary" onclick="addDevisForm()">Add New Detail</button>
                </div>

                <div class="form-group mt-3">
                    <button type="submit" class="btn btn-primary">Create Devis</button>
                </div>
            </form>
        </div>
    </div>
    
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    <script>
        let devisCount = 1;
        let debounceTimer;
        let currentFetchId = null;
        
        function calculateTotal() {
            let total = 0;
            const montantInputs = document.querySelectorAll('.montant-input');
            const quantiteInputs = document.querySelectorAll('.quantite-input');
            
            for (let i = 0; i < montantInputs.length; i++) {
                const montant = parseFloat(montantInputs[i].value) || 0;
                const quantite = parseFloat(quantiteInputs[i].value) || 0;
                total += montant * quantite;
            }
            
            const totalAmountSpan = document.getElementById('totalAmount');
            if (totalAmountSpan) {
                totalAmountSpan.textContent = total.toFixed(2);
            }
            
            // Optional: Change color based on total amount
            const totalContainer = document.getElementById('totalContainer');
            if (totalContainer) {
                if (total > 10000) {
                    totalContainer.style.borderColor = '#dc3545';
                    totalContainer.querySelector('h4').style.color = '#dc3545';
                    totalAmountSpan.style.color = '#dc3545';
                } else if (total > 5000) {
                    totalContainer.style.borderColor = '#ffc107';
                    totalContainer.querySelector('h4').style.color = '#ffc107';
                    totalAmountSpan.style.color = '#ffc107';
                } else {
                    totalContainer.style.borderColor = '#28a745';
                    totalContainer.querySelector('h4').style.color = '#28a745';
                    totalAmountSpan.style.color = '#28a745';
                }
            }
        }
        
        function addDevisForm() {
            devisCount++;
            const container = document.getElementById('devis-forms-container');
            const newForm = document.createElement('div');
            newForm.className = 'devis-form';
            newForm.id = 'devis-form-' + devisCount;
            newForm.innerHTML = 
                '<div class="form-header">' +
                    '<button type="button" class="btn btn-sm btn-danger remove-form" onclick="removeDevisForm(' + devisCount + ')">Remove</button>' +
                '</div>' +
                '<div class="form-group">' +
                    '<label for="montant_' + devisCount + '" class="required">Montant</label>' +
                    '<input type="number" step="0.01" name="montant[]" id="montant_' + devisCount + '" class="form-control montant-input" required oninput="calculateTotal()">' +
                '</div>' +
                '<div class="form-group">' +
                    '<label for="quantite_' + devisCount + '" class="required">Quantité</label>' +
                    '<input type="number" step="0.01" name="quantite[]" id="quantite_' + devisCount + '" class="form-control quantite-input" required oninput="calculateTotal()">' +
                '</div>' +
                '<div class="form-group">' +
                    '<label for="libelle_' + devisCount + '" class="required">Libellé</label>' +
                    '<input type="text" name="libelle[]" id="libelle_' + devisCount + '" class="form-control" required>' +
                '</div>';
            container.appendChild(newForm);
            calculateTotal();
        }
        
        function removeDevisForm(formId) {
            const formToRemove = document.getElementById('devis-form-' + formId);
            if (formToRemove && devisCount > 1) {
                formToRemove.remove();
                renumberForms();
                calculateTotal();
            } else if (devisCount === 1) {
                alert("At least one detail is required!");
            }
        }
        
        function renumberForms() {
            const forms = document.querySelectorAll('.devis-form');
            devisCount = forms.length;
            forms.forEach((form, index) => {
                const newNumber = index + 1;
                form.id = 'devis-form-' + newNumber;
                const removeBtn = form.querySelector('.remove-form');
                if (removeBtn) {
                    removeBtn.setAttribute('onclick', 'removeDevisForm(' + newNumber + ')');
                }
                
                const montantInput = form.querySelector('input[name="montant[]"]');
                const quantiteInput = form.querySelector('input[name="quantite[]"]');
                const libelleInput = form.querySelector('input[name="libelle[]"]');
                const montantLabel = form.querySelector('label[for^="montant_"]');
                const quantiteLabel = form.querySelector('label[for^="quantite_"]');
                const libelleLabel = form.querySelector('label[for^="libelle_"]');
                
                if (montantInput) {
                    montantInput.id = 'montant_' + newNumber;
                    montantInput.classList.add('montant-input');
                    montantInput.setAttribute('oninput', 'calculateTotal()');
                }
                if (quantiteInput) {
                    quantiteInput.id = 'quantite_' + newNumber;
                    quantiteInput.classList.add('quantite-input');
                    quantiteInput.setAttribute('oninput', 'calculateTotal()');
                }
                if (libelleInput) libelleInput.id = 'libelle_' + newNumber;
                if (montantLabel) montantLabel.setAttribute('for', 'montant_' + newNumber);
                if (quantiteLabel) quantiteLabel.setAttribute('for', 'quantite_' + newNumber);
                if (libelleLabel) libelleLabel.setAttribute('for', 'libelle_' + newNumber);
            });
        }
        
        function updateInputStatus(isLoading, isValid) {
            const statusSpan = document.getElementById('inputStatus');
            if (isLoading) {
                statusSpan.innerHTML = '<div class="spinner-border spinner-border-sm text-primary" role="status"><span class="visually-hidden">Loading...</span></div>';
            } else if (isValid === true) {
                statusSpan.innerHTML = '<span class="valid-icon">✓</span>';
            } else if (isValid === false) {
                statusSpan.innerHTML = '<span class="invalid-icon">✗</span>';
            } else {
                statusSpan.innerHTML = '';
            }
        }
        
        function fetchDemande(id) {
            const resultDiv = document.getElementById('result');
            const demandeId = parseInt(id);
            
            if (!id || isNaN(demandeId) || demandeId <= 0) {
                resultDiv.innerHTML = '';
                updateInputStatus(false, null);
                return;
            }
            
            const thisFetchId = Date.now();
            currentFetchId = thisFetchId;
            
            updateInputStatus(true);
            resultDiv.innerHTML = '<div class="loading">Loading demande details...</div>';
            
            const contextPath = '${pageContext.request.contextPath}';
            
            fetch(contextPath + '/devis/demande?id=' + demandeId)
                .then(response => {
                    if (!response.ok) {
                        return response.json().then(errorData => {
                            throw new Error(errorData.error || 'Demande non existant ;-;');
                        });
                    }
                    return response.json();
                })
                .then(data => {
                    if (currentFetchId === thisFetchId) {
                        displayDemande(data);
                        updateInputStatus(false, true);
                    }
                })
                .catch(error => {
                    if (currentFetchId === thisFetchId) {
                        resultDiv.innerHTML = '<div class="error"><strong>Error:</strong> ' + error.message + '</div>';
                        updateInputStatus(false, false);
                    }
                });
        }
        
        function displayDemande(demande) {
            let formattedDate = 'N/A';
            if (demande.date) {
                try {
                    const dateObj = new Date(demande.date);
                    formattedDate = dateObj.toLocaleDateString('fr-FR');
                } catch(e) {
                    formattedDate = demande.date;
                }
            }
            
            let clientName = 'N/A';
            if (demande.client) {
                clientName = demande.client.nom || demande.client.name || 'Client ID: ' + demande.client.id;
            }
            
            let districtName = 'N/A';
            if (demande.district) {
                districtName = demande.district.nom || demande.district.name || 'District ID: ' + demande.district.id;
            }
            
            function escapeHtml(text) {
                if (!text) return 'N/A';
                return String(text)
                    .replace(/&/g, '&amp;')
                    .replace(/</g, '&lt;')
                    .replace(/>/g, '&gt;')
                    .replace(/"/g, '&quot;')
                    .replace(/'/g, '&#39;');
            }
            
            const html = 
                '<div class="demande-details">' +
                    '<h3>Demande Details</h3>' +
                    '<p><strong>ID:</strong> ' + (demande.id || 'N/A') + '</p>' +
                    '<p><strong>Client:</strong> ' + escapeHtml(clientName) + '</p>' +
                    '<p><strong>District:</strong> ' + escapeHtml(districtName) + '</p>' +
                    '<p><strong>Date:</strong> ' + formattedDate + '</p>' +
                '</div>';
            
            document.getElementById('result').innerHTML = html;
        }
        
        function setupAutoFetch() {
            const demandeInput = document.getElementById('demande');
            
            demandeInput.addEventListener('input', function(e) {
                clearTimeout(debounceTimer);
                
                const value = e.target.value;
                
                if (!value) {
                    document.getElementById('result').innerHTML = '';
                    updateInputStatus(false, null);
                    return;
                }
                
                debounceTimer = setTimeout(function() {
                    fetchDemande(value);
                }, 500);
            });
            
            demandeInput.addEventListener('blur', function(e) {
                clearTimeout(debounceTimer);
                if (e.target.value) {
                    fetchDemande(e.target.value);
                }
            });
        }
        
        // Auto-hide alert messages after 5 seconds
        setTimeout(function() {
            var alertMsg = document.getElementById('alertMsg');
            if (alertMsg) {
                alertMsg.style.display = 'none';
            }
        }, 5000);
        
        // Form validation
        document.getElementById('insertForm').addEventListener('submit', function(e) {
            const demandeInput = document.getElementById('demande');
            const typeSelect = document.getElementById('type');
            
            if (!demandeInput.value) {
                e.preventDefault();
                alert('Please enter a Demande ID');
                return false;
            }
            
            if (!typeSelect.value) {
                e.preventDefault();
                alert('Please select a Type');
                return false;
            }
            
            const montantInputs = document.querySelectorAll('input[name="montant[]"]');
            const quantiteInputs = document.querySelectorAll('input[name="quantite[]"]');
            const libelleInputs = document.querySelectorAll('input[name="libelle[]"]');
            
            for (let i = 0; i < montantInputs.length; i++) {
                if (!montantInputs[i].value) {
                    e.preventDefault();
                    alert('Please fill in all montant fields');
                    return false;
                }
                if (!quantiteInputs[i].value) {
                    e.preventDefault();
                    alert('Please fill in all quantité fields');
                    return false;
                }
                if (!libelleInputs[i].value) {
                    e.preventDefault();
                    alert('Please fill in all libellé fields');
                    return false;
                }
            }
            return true;
        });
        
        document.addEventListener('DOMContentLoaded', function() {
            setupAutoFetch();
            calculateTotal();
        });
    </script>
</body>
</html>