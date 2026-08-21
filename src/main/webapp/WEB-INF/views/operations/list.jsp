<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Opérations</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css" rel="stylesheet">
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&display=swap" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/assets/css/style.css" rel="stylesheet">
</head>
<body>

<c:set var="activePage" value="operations" scope="request"/>
<jsp:include page="/WEB-INF/includes/sidebar.jsp"/>

<div class="mb-content">

    <div class="mb-topbar">
        <h3>Opérations - Compte ${compte.numeroCompte}</h3>
        <div>
            <a href="${pageContext.request.contextPath}/operations/deposit?accountId=${compte.id}" class="btn btn-outline-primary">
                <i class="bi bi-plus-circle"></i> Dépôt
            </a>
            <a href="${pageContext.request.contextPath}/operations/withdraw?accountId=${compte.id}" class="btn btn-outline-primary">
                <i class="bi bi-dash-circle"></i> Retrait
            </a>
            <a href="${pageContext.request.contextPath}/operations/transfer?accountId=${compte.id}" class="btn btn-outline-primary">
                <i class="bi bi-arrow-left-right"></i> Virement
            </a>
        </div>
    </div>

    <div class="mb-card p-3 mb-3">
        <form method="get" action="${pageContext.request.contextPath}/operations" class="row g-2 align-items-end">
            <input type="hidden" name="accountId" value="${compte.id}">

            <div class="col-md-2">
                <label class="form-label small">Type</label>
                <select name="type" class="form-select form-select-sm">
                    <option value="">Tous</option>
                    <option value="DEPOT" ${type == 'DEPOT' ? 'selected' : ''}>Dépôt</option>
                    <option value="RETRAIT" ${type == 'RETRAIT' ? 'selected' : ''}>Retrait</option>
                    <option value="VIREMENT" ${type == 'VIREMENT' ? 'selected' : ''}>Virement</option>
                </select>
            </div>
            <div class="col-md-2">
                <label class="form-label small">Du</label>
                <input type="date" name="du" value="${du}" class="form-control form-control-sm">
            </div>
            <div class="col-md-2">
                <label class="form-label small">Au</label>
                <input type="date" name="au" value="${au}" class="form-control form-control-sm">
            </div>
            <div class="col-md-2">
                <label class="form-label small">Montant min</label>
                <input type="number" name="montantMin" value="${montantMin}" class="form-control form-control-sm">
            </div>
            <div class="col-md-2">
                <label class="form-label small">Montant max</label>
                <input type="number" name="montantMax" value="${montantMax}" class="form-control form-control-sm">
            </div>
            <div class="col-md-2">
                <button type="submit" class="btn btn-sm btn-primary w-100">Filtrer</button>
            </div>
            <div class="col-md-2">
                <a href="${pageContext.request.contextPath}/operations/export?accountId=${compte.id}&type=${type}&du=${du}&au=${au}&montantMin=${montantMin}&montantMax=${montantMax}"
                   class="btn btn-sm btn-outline-success w-100">
                    <i class="bi bi-download"></i> CSV
                </a>
            </div>
        </form>
    </div>

    <div class="mb-card p-3">
        <table class="table table-hover align-middle mb-0">
            <thead>
            <tr>
                <th>Date</th>
                <th>Référence</th>
                <th>Type</th>
                <th>Montant</th>
                <th>Description</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="op" items="${operations}">
                <tr>
                    <td>${op.dateOperation}</td>
                    <td>${op.reference}</td>
                    <td>${op.type}</td>
                    <td class="fw-semibold ${op.type == 'DEPOT' ? 'text-success' : 'text-danger'}">
                            ${op.type == 'DEPOT' ? '+' : '-'}${op.montant} FCFA
                    </td>
                    <td>${op.description}</td>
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
                        <a class="page-link" href="${pageContext.request.contextPath}/operations?accountId=${compte.id}&page=${i}">${i + 1}</a>
                    </li>
                </c:forEach>
            </ul>
        </nav>
    </c:if>

</div>

</body>
</html>
