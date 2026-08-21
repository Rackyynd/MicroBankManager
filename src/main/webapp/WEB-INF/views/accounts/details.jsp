<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Détails compte</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css" rel="stylesheet">
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&display=swap" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/assets/css/style.css" rel="stylesheet">
</head>
<body>

<c:set var="activePage" value="accounts" scope="request"/>
<jsp:include page="/WEB-INF/includes/sidebar.jsp"/>

<div class="mb-content">

    <div class="mb-topbar">
        <h3>Compte ${compte.numeroCompte}</h3>
        <div>
            <a href="${pageContext.request.contextPath}/accounts/statement?id=${compte.id}" class="btn btn-outline-success">
                <i class="bi bi-file-earmark-pdf me-1"></i> Relevé PDF
            </a>
            <a href="${pageContext.request.contextPath}/operations?accountId=${compte.id}" class="btn btn-outline-primary">
                <i class="bi bi-arrow-left-right me-1"></i> Opérations
            </a>
            <a href="${pageContext.request.contextPath}/accounts" class="btn btn-outline-secondary">
                <i class="bi bi-arrow-left me-1"></i> Retour
            </a>
        </div>
    </div>

    <div class="row g-3">
        <div class="col-md-6">
            <div class="mb-card p-4">
                <h6 class="text-muted mb-3">Informations du compte</h6>
                <p class="mb-2"><strong>Titulaire :</strong> ${compte.client.prenom} ${compte.client.nom}</p>
                <p class="mb-2"><strong>Type :</strong> ${compte.type}</p>
                <p class="mb-2"><strong>Date d'ouverture :</strong> ${compte.dateOuverture}</p>
                <p class="mb-0"><strong>Statut :</strong>
                    <span class="mb-badge ${compte.statut == 'ACTIF' ? 'mb-badge-actif' : 'mb-badge-inactif'}">${compte.statut}</span>
                </p>
            </div>
        </div>

        <div class="col-md-6">
            <div class="mb-stat-card">
                <div class="mb-stat-icon" style="background:#16a34a;"><i class="bi bi-cash-stack"></i></div>
                <div>
                    <div class="mb-stat-value">${compte.solde} FCFA</div>
                    <div class="mb-stat-label">Solde actuel</div>
                </div>
            </div>
        </div>
    </div>

</div>

</body>
</html>
