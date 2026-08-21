<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Clients</title>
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
        <h3>Clients</h3>
        <a href="${pageContext.request.contextPath}/clients/form" class="btn btn-primary">
            <i class="bi bi-plus-lg me-1"></i> Nouveau client
        </a>
    </div>

    <div class="mb-card p-3 mb-3">
        <form method="get" action="${pageContext.request.contextPath}/clients" class="d-flex gap-2">
            <div class="input-group">
                <span class="input-group-text bg-white"><i class="bi bi-search"></i></span>
                <input type="text" name="search" value="${search}" placeholder="Rechercher par nom, prénom, téléphone..." class="form-control">
            </div>
            <button type="submit" class="btn btn-outline-primary">Rechercher</button>
        </form>
    </div>

    <div class="mb-card p-3">
        <table class="table table-hover align-middle mb-0">
            <thead>
            <tr>
                <th>Nom</th>
                <th>Prénom</th>
                <th>Téléphone</th>
                <th>Email</th>
                <th>Statut</th>
                <th class="text-end">Actions</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="client" items="${clients}">
                <tr>
                    <td class="fw-semibold">${client.nom}</td>
                    <td>${client.prenom}</td>
                    <td>${client.telephone}</td>
                    <td>${client.email}</td>
                    <td>
                        <span class="mb-badge ${client.statut == 'ACTIF' ? 'mb-badge-actif' : 'mb-badge-inactif'}">${client.statut}</span>
                    </td>
                    <td class="text-end">
                        <a href="${pageContext.request.contextPath}/clients/details?id=${client.id}" class="btn btn-sm btn-outline-secondary">
                            <i class="bi bi-eye"></i>
                        </a>
                        <a href="${pageContext.request.contextPath}/clients/edit?id=${client.id}" class="btn btn-sm btn-outline-primary">
                            <i class="bi bi-pencil"></i>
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
                        <a class="page-link" href="${pageContext.request.contextPath}/clients?page=${i}&search=${search}">${i + 1}</a>
                    </li>
                </c:forEach>
            </ul>
        </nav>
    </c:if>

</div>

</body>
</html>
