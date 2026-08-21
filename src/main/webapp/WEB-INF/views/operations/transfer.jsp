<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Virement</title>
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
        <h3>Virement - Compte ${compte.numeroCompte}</h3>
        <a href="${pageContext.request.contextPath}/accounts/details?id=${compte.id}" class="btn btn-outline-secondary">
            <i class="bi bi-arrow-left me-1"></i> Retour
        </a>
    </div>

    <c:if test="${erreur != null}">
        <div class="alert alert-danger">${erreur}</div>
    </c:if>

    <div class="mb-card p-4" style="max-width: 480px;">
        <p class="text-muted mb-3">Solde actuel : <strong>${compte.solde} FCFA</strong></p>

        <form method="post" action="${pageContext.request.contextPath}/operations/transfer">
            <input type="hidden" name="accountId" value="${compte.id}">

            <div class="mb-3">
                <label class="form-label small fw-semibold">Numéro du compte destinataire</label>
                <input type="text" name="numeroCompteDestination" class="form-control" required>
            </div>

            <div class="mb-4">
                <label class="form-label small fw-semibold">Montant à transférer (FCFA)</label>
                <input type="number" name="montant" class="form-control" min="1" step="1" required>
            </div>

            <button type="submit" class="btn btn-primary w-100">
                <i class="bi bi-arrow-left-right me-1"></i> Transférer
            </button>
        </form>
    </div>

</div>

</body>
</html>
