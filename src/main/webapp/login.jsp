<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>MicroBank Manager - Connexion</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css" rel="stylesheet">
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&display=swap" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/assets/css/style.css" rel="stylesheet">
</head>
<body>

<div class="mb-login-wrapper">
    <div class="mb-login-card">
        <div class="mb-login-icon">
            <i class="bi bi-bank2"></i>
        </div>
        <h4 class="text-center mb-1 fw-bold">MicroBank Manager</h4>
        <p class="text-center text-muted mb-4" style="font-size: 0.9rem;">Connectez-vous à votre espace agent</p>

        <% if (request.getParameter("error") != null) { %>
        <div class="alert alert-danger py-2 small">
            <i class="bi bi-exclamation-circle me-1"></i> Login ou mot de passe incorrect
        </div>
        <% } %>

        <form method="post" action="login">
            <div class="mb-3">
                <label class="form-label small fw-semibold">Login</label>
                <div class="input-group">
                    <span class="input-group-text bg-white"><i class="bi bi-person"></i></span>
                    <input type="text" name="login" class="form-control" required>
                </div>
            </div>
            <div class="mb-4">
                <label class="form-label small fw-semibold">Mot de passe</label>
                <div class="input-group">
                    <span class="input-group-text bg-white"><i class="bi bi-lock"></i></span>
                    <input type="password" name="motDePasse" class="form-control" required>
                </div>
            </div>
            <button type="submit" class="btn btn-primary w-100 py-2 fw-semibold">Se connecter</button>
        </form>
    </div>
</div>

</body>
</html>
