# MicroBank Manager

Application web de gestion d'une institution de microfinance, développée en Java Jakarta EE dans le cadre du module de Développement Web Java (L3 IAGE, ISI).

## Fonctionnalités

### Authentification
- Connexion par login / mot de passe (`HttpSession`)
- Protection des pages internes via un `Filter` (`AuthFilter`) — redirection vers la page de connexion si non connecté
- Déconnexion (destruction de la session)
- Deux rôles : `AGENT` et `ADMIN`

### Gestion des clients
- Ajout, modification, suppression, consultation d'un client
- Liste des clients avec recherche (nom, prénom, téléphone, numéro de pièce)
- Pagination réalisée avec JPA (`setFirstResult` / `setMaxResults`)
- Fiche client détaillée avec la liste de ses comptes

### Gestion des comptes
- Ouverture d'un compte (courant ou épargne) pour un client, avec dépôt initial
- Génération automatique d'un numéro de compte unique
- Liste des comptes paginée
- Fiche détail d'un compte : titulaire, type, solde, statut, date d'ouverture

### Opérations bancaires
- Dépôt, retrait, virement entre comptes
- Toutes les opérations financières sont exécutées dans une transaction JPA (`EntityManager`) : en cas d'erreur, `rollback` automatique — aucune modification partielle n'est conservée
- Règles métier appliquées : montant positif, compte(s) actif(s), solde suffisant, comptes distincts pour un virement
- Un virement génère deux lignes d'opération liées (débit côté source, crédit côté destination)

### Historique des opérations
- Consultation de l'historique d'un compte
- Filtres combinés : type d'opération, période (date début/fin), montant minimum/maximum
- Pagination JPA

### Édition et export
- Génération d'un relevé de compte au format **PDF** (infos client/compte, liste des opérations, totaux dépôts/retraits, solde final)
- Export de l'historique (avec filtres appliqués) au format **CSV**

### Tableau de bord
- Nombre total de clients
- Nombre total de comptes
- Solde total de la banque
- Nombre d'opérations effectuées le jour même

### Gestion des utilisateurs (ADMIN uniquement)
- Création d'agents ou d'administrateurs
- Activation / désactivation d'un compte utilisateur

## Outils et technologies utilisés

| Catégorie | Technologie |
|---|---|
| Langage | Java 17 |
| Framework web | Jakarta EE 10 (Servlets, JSP, JSTL) |
| Persistance | JPA (Jakarta Persistence) avec Hibernate comme provider |
| Base de données | PostgreSQL |
| Serveur d'application | Apache Tomcat 10.1 |
| Build | Maven |
| Génération PDF | OpenPDF |
| Interface | Bootstrap 5, Bootstrap Icons |
| IDE | IntelliJ IDEA Ultimate |

## Architecture

Le projet suit une architecture MVC classique :

```
src/main/java/sn/isi/microbank/
├── controller/   → Servlets et Filter (LoginServlet, ClientServlet, AccountServlet,
│                   OperationServlet, StatementServlet, ExportCsvServlet, UserServlet, AuthFilter...)
├── model/        → Entités JPA (User, Client, Account, Operation)
├── dao/          → Accès aux données (ClientDAO, AccountDAO, OperationDAO, UserDAO)
├── service/      → Logique métier et transactions (OperationService)
└── util/         → JPAUtil (EntityManagerFactory)

src/main/webapp/
├── login.jsp
├── assets/css/style.css
└── WEB-INF/
    ├── web.xml
    ├── includes/sidebar.jsp
    └── views/
        ├── dashboard.jsp
        ├── clients/ (list, form, details)
        ├── accounts/ (list, form, details)
        ├── operations/ (list, deposit, withdraw, transfer)
        └── users/list.jsp
```

## Modèle de données

```
Client 1 -------- * Account
Account 1 ------- * Operation
User 1 ---------- * Operation
```

## Installation et lancement

### Prérequis
- Java 17
- Maven
- PostgreSQL
- Apache Tomcat 10.1

### Base de données
1. Créer une base PostgreSQL nommée `microbank_db`
2. Adapter les identifiants de connexion dans `src/main/resources/META-INF/persistence.xml`
3. Les tables sont créées automatiquement au premier lancement (`hibernate.hbm2ddl.auto=update`)

### Compte de test
Un premier utilisateur ADMIN doit être inséré manuellement en base :

```sql
INSERT INTO users (nom, prenom, login, mot_de_passe, role, statut)
VALUES ('Admin', 'Systeme', 'admin', 'admin123', 'ADMIN', true);
```

Connexion : `admin` / `admin123`

### Lancement
1. Ouvrir le projet dans IntelliJ IDEA
2. Configurer un run configuration Tomcat Server (Local), déployer l'artifact `war exploded`
3. Lancer le serveur
4. Accéder à `http://localhost:8080/<nom-du-context>/`

## Difficultés rencontrées

- Naming des colonnes générées automatiquement par Hibernate (camelCase converti en minuscules sans séparateur) : résolu en explicitant `@Column(name = "...")` sur les champs composés
- Conflit de nom entre l'attribut de requête `page` (numéro de pagination) et une variable du même nom utilisée pour surligner le menu actif dans la sidebar : résolu en renommant cette dernière en `activePage`
