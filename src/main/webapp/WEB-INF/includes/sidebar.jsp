<div class="mb-sidebar">
    <div class="mb-sidebar-brand">
        <i class="bi bi-bank2"></i>
        <span>MicroBank</span>
    </div>

    <a href="${pageContext.request.contextPath}/dashboard" class="mb-nav-link ${activePage == 'dashboard' ? 'active' : ''}">
        <i class="bi bi-grid-1x2"></i> Tableau de bord
    </a>
    <a href="${pageContext.request.contextPath}/clients" class="mb-nav-link ${activePage == 'clients' ? 'active' : ''}">
        <i class="bi bi-people"></i> Clients
    </a>
    <a href="${pageContext.request.contextPath}/accounts" class="mb-nav-link ${activePage == 'accounts' ? 'active' : ''}">
        <i class="bi bi-credit-card"></i> Comptes
    </a>

    <div class="mb-sidebar-footer">
        <a href="${pageContext.request.contextPath}/logout" class="mb-nav-link">
            <i class="bi bi-box-arrow-right"></i> Déconnexion
        </a>
    </div>
</div>
