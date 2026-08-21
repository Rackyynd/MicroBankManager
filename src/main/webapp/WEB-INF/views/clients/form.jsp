<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>${client != null ? 'Modifier' : 'Nouveau'} client</title>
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
        <h3>${client != null ? 'Modifier le client' : 'Nouveau client'}</h3>
        <a href="${pageContext.request.contextPath}/clients" class="btn btn-outline-secondary">
            <i class="bi bi-arrow-left me-1"></i> Retour
        </a>
    </div>

    <c:if test="${erreur != null}">
        <div class="alert alert-danger">${erreur}</div>
    </c:if>

    <div class="mb-card p-4" style="max-width: 640px;">
        <form method="post" action="${pageContext.request.contextPath}/clients">

            <c:choose>
                <c:when test="${client != null}">
                    <input type="hidden" name="action" value="update">
                    <input type="hidden" name="id" value="${client.id}">
                </c:when>
                <c:otherwise>
                    <input type="hidden" name="action" value="create">
                </c:otherwise>
            </c:choose>

            <div class="row g-3">
                <div class="col-md-6">
                    <label class="form-label small fw-semibold">Nom</label>
                    <input type="text" name="nom" class="form-control" value="${client.nom}" required>
                </div>
                <div class="col-md-6">
                    <label class="form-label small fw-semibold">Prénom</label>
                    <input type="text" name="prenom" class="form-control" value="${client.prenom}" required>
                </div>
                <div class="col-md-6">
                    <label class="form-label small fw-semibold">Date de naissance</label>
                    <input type="date" name="dateNaissance" class="form-control" value="${client.dateNaissance}" required>
                </div>
                <div class="col-md-6">
                    <label class="form-label small fw-semibold">Téléphone</label>
                    <input type="text" name="telephone" class="form-control" value="${client.telephone}" required>
                </div>
                <div class="col-md-6">
                    <label class="form-label small fw-semibold">Email</label>
                    <input type="email" name="email" class="form-control" value="${client.email}">
                </div>
                <div class="col-md-6">
                    <label class="form-label small fw-semibold">Numéro de pièce</label>
                    <input type="text" name="numeroPiece" class="form-control" value="${client.numeroPiece}" required>
                </div>
                <div class="col-12">
                    <label class="form-label small fw-semibold">Adresse</label>
                    <input type="text" name="adresse" class="form-control" value="${client.adresse}">
                </div>
            </div>

            <button type="submit" class="btn btn-primary mt-4">
                <i class="bi bi-check-lg me-1"></i> Enregistrer
            </button>
        </form>
    </div>

</div>

</body>
</html>
