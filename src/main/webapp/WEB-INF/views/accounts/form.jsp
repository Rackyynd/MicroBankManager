<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Ouvrir un compte</title>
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
        <h3>Ouvrir un compte</h3>
        <a href="${pageContext.request.contextPath}/accounts" class="btn btn-outline-secondary">
            <i class="bi bi-arrow-left me-1"></i> Retour
        </a>
    </div>

    <div class="mb-card p-4" style="max-width: 560px;">
        <form method="post" action="${pageContext.request.contextPath}/accounts">

            <div class="mb-3">
                <label class="form-label small fw-semibold">Client</label>
                <c:choose>
                    <c:when test="${client != null}">
                        <input type="text" class="form-control" value="${client.prenom} ${client.nom}" disabled>
                        <input type="hidden" name="clientId" value="${client.id}">
                    </c:when>
                    <c:otherwise>
                        <select name="clientId" class="form-select" required>
                            <option value="">-- Choisir un client --</option>
                            <c:forEach var="c" items="${clients}">
                                <option value="${c.id}">${c.prenom} ${c.nom}</option>
                            </c:forEach>
                        </select>
                    </c:otherwise>
                </c:choose>
            </div>

            <div class="mb-3">
                <label class="form-label small fw-semibold">Type de compte</label>
                <select name="type" class="form-select" required>
                    <option value="COURANT">Compte courant</option>
                    <option value="EPARGNE">Compte épargne</option>
                </select>
            </div>

            <div class="mb-4">
                <label class="form-label small fw-semibold">Dépôt initial (FCFA)</label>
                <input type="number" name="depotInitial" class="form-control" min="0" step="1" value="0" required>
            </div>

            <button type="submit" class="btn btn-primary">
                <i class="bi bi-check-lg me-1"></i> Créer le compte
            </button>
        </form>
    </div>

</div>

</body>
</html>
