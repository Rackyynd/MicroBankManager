<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Comptes</title>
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
        <h3>Comptes</h3>
        <a href="${pageContext.request.contextPath}/accounts/form" class="btn btn-primary">
            <i class="bi bi-plus-lg me-1"></i> Ouvrir un compte
        </a>
    </div>

    <div class="mb-card p-3">
        <table class="table table-hover align-middle mb-0">
            <thead>
            <tr>
                <th>Numéro</th>
                <th>Titulaire</th>
                <th>Type</th>
                <th>Solde</th>
                <th>Statut</th>
                <th class="text-end">Actions</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="compte" items="${comptes}">
                <tr>
                    <td class="fw-semibold">${compte.numeroCompte}</td>
                    <td>${compte.client.prenom} ${compte.client.nom}</td>
                    <td>${compte.type}</td>
                    <td>${compte.solde} FCFA</td>
                    <td>
                        <span class="mb-badge ${compte.statut == 'ACTIF' ? 'mb-badge-actif' : 'mb-badge-inactif'}">${compte.statut}</span>
                    </td>
                    <td class="text-end">
                        <a href="${pageContext.request.contextPath}/accounts/details?id=${compte.id}" class="btn btn-sm btn-outline-secondary">
                            <i class="bi bi-eye"></i>
                        </a>
                    </td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </div>

    <c:if test="${totalPages > 0}">
        <nav class="mt-3">
            <ul class="pagination">
                <c:forEach begin="0" end="${totalPages - 1}" var="i">
                    <li class="page-item ${i == page ? 'active' : ''}">
                        <a class="page-link" href="${pageContext.request.contextPath}/accounts?page=${i}">${i + 1}</a>
                    </li>
                </c:forEach>
            </ul>
        </nav>
    </c:if>

</div>

</body>
</html>
