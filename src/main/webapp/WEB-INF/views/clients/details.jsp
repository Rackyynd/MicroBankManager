<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Détails client</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css" rel="stylesheet">
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&display=swap" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/assets/css/style.css" rel="stylesheet">
</head>
<body>

<c:set var="activePage" value="clients" scope="request"/>
<jsp:include page="/WEB-INF/includes/sidebar.jsp"/>

<div class="mb-content">

    <div class="mb-topbar">
        <h3>${client.prenom} ${client.nom}</h3>
        <div>
            <a href="${pageContext.request.contextPath}/clients/edit?id=${client.id}" class="btn btn-outline-primary">
                <i class="bi bi-pencil me-1"></i> Modifier
            </a>
            <a href="${pageContext.request.contextPath}/clients" class="btn btn-outline-secondary">
                <i class="bi bi-arrow-left me-1"></i> Retour
            </a>
        </div>
    </div>

    <div class="row g-3">
        <div class="col-md-6">
            <div class="mb-card p-4">
                <h6 class="text-muted mb-3">Informations personnelles</h6>
                <p class="mb-2"><strong>Téléphone :</strong> ${client.telephone}</p>
                <p class="mb-2"><strong>Email :</strong> ${client.email}</p>
                <p class="mb-2"><strong>Adresse :</strong> ${client.adresse}</p>
                <p class="mb-2"><strong>Numéro de pièce :</strong> ${client.numeroPiece}</p>
                <p class="mb-2"><strong>Date de naissance :</strong> ${client.dateNaissance}</p>
                <p class="mb-0"><strong>Statut :</strong>
                    <span class="mb-badge ${client.statut == 'ACTIF' ? 'mb-badge-actif' : 'mb-badge-inactif'}">${client.statut}</span>
                </p>
            </div>
        </div>

        <div class="col-md-6">
            <div class="mb-card p-4">
                <div class="d-flex justify-content-between align-items-center mb-3">
                    <h6 class="text-muted mb-0">Comptes</h6>
                    <a href="${pageContext.request.contextPath}/accounts/form?clientId=${client.id}" class="btn btn-sm btn-primary">
                        <i class="bi bi-plus-lg"></i> Ouvrir un compte
                    </a>
                </div>
                <c:choose>
                    <c:when test="${empty client.comptes}">
                        <p class="text-muted small mb-0">Aucun compte pour ce client.</p>
                    </c:when>
                    <c:otherwise>
                        <c:forEach var="compte" items="${client.comptes}">
                            <div class="d-flex justify-content-between align-items-center py-2 border-bottom">
                                <div>
                                    <div class="fw-semibold">${compte.numeroCompte}</div>
                                    <div class="text-muted small">${compte.type}</div>
                                </div>
                                <div class="fw-semibold">${compte.solde} FCFA</div>
                            </div>
                        </c:forEach>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>
    </div>

</div>

</body>
</html>
