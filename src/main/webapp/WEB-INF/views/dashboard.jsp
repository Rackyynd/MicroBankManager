<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Tableau de bord</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css" rel="stylesheet">
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&display=swap" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/assets/css/style.css" rel="stylesheet">
</head>
<body>

<c:set var="activePage" value="dashboard" scope="request"/>
<jsp:include page="/WEB-INF/includes/sidebar.jsp"/>

<div class="mb-content">

    <div class="mb-topbar">
        <div>
            <h3>Tableau de bord</h3>
            <p class="text-muted mb-0" style="font-size: 0.9rem;">Bienvenue, ${sessionScope.user.prenom} ${sessionScope.user.nom}</p>
        </div>
        <span class="mb-badge mb-badge-actif">${sessionScope.user.role}</span>
    </div>

    <div class="row g-3">
        <div class="col-md-3">
            <div class="mb-stat-card">
                <div class="mb-stat-icon" style="background:#2563eb;"><i class="bi bi-people"></i></div>
                <div>
                    <div class="mb-stat-value">${nbClients}</div>
                    <div class="mb-stat-label">Clients</div>
                </div>
            </div>
        </div>
        <div class="col-md-3">
            <div class="mb-stat-card">
                <div class="mb-stat-icon" style="background:#16a34a;"><i class="bi bi-credit-card"></i></div>
                <div>
                    <div class="mb-stat-value">${nbComptes}</div>
                    <div class="mb-stat-label">Comptes</div>
                </div>
            </div>
        </div>
        <div class="col-md-3">
            <div class="mb-stat-card">
                <div class="mb-stat-icon" style="background:#d97706;"><i class="bi bi-cash-stack"></i></div>
                <div>
                    <div class="mb-stat-value">${soldeTotal} FCFA</div>
                    <div class="mb-stat-label">Solde total</div>
                </div>
            </div>
        </div>
        <div class="col-md-3">
            <div class="mb-stat-card">
                <div class="mb-stat-icon" style="background:#7c3aed;"><i class="bi bi-arrow-left-right"></i></div>
                <div>
                    <div class="mb-stat-value">${nbOperationsJour}</div>
                    <div class="mb-stat-label">Opérations du jour</div>
                </div>
            </div>
        </div>
    </div>

</div>

</body>
</html>
