# 📦 Système de Gestion de Stock — Application Full Stack Java

Application desktop complète intégrant un backend **Spring Boot** et un frontend **JavaFX** pour la gestion automatisée des stocks, commandes et fournisseurs d'une entreprise.

---

## 📋 Description

Ce système permet de gérer l'ensemble du cycle de vie d'un inventaire : suivi en temps réel des produits, gestion des entrées/sorties de stock, traitement des commandes clients et fournisseurs, avec un tableau de bord par rôle (Admin, Magasinier, Client) et génération de rapports PDF/CSV.

---

## ✨ Fonctionnalités

- **Authentification sécurisée** — Connexion avec rôles (Admin / Magasinier / Client) via JWT
- **Tableau de bord Admin** — Statistiques globales, KPIs, évolution des ventes, top clients/produits
- **Tableau de bord Magasinier** — Vue opérationnelle des stocks et mouvements
- **Tableau de bord Client** — Catalogue produits, panier, suivi de commandes
- **Gestion des produits** — CRUD complet avec catégories
- **Gestion du stock** — Entrées, sorties, historique des mouvements
- **Alertes de stock** — Notifications automatiques pour les niveaux critiques
- **Commandes clients** — Création, suivi, facturation
- **Commandes fournisseurs** — Gestion des approvisionnements
- **Gestion des fournisseurs & clients** — CRUD avec profils détaillés
- **Statistiques avancées** — Rapports ventes, évolution stock, commandes par période
- **Export PDF & CSV** — Génération de factures et bons de livraison

---

## 🏗️ Architecture

### Frontend — JavaFX + FXML

| Vue (FXML) | Description |
|---|---|
| `login.fxml` | Authentification utilisateur |
| `dashboard.fxml` | Tableau de bord Admin |
| `magasinier_dashboard.fxml` | Tableau de bord Magasinier |
| `client_dashboard.fxml` | Espace client (catalogue + panier) |
| `stock.fxml` | Gestion du stock |
| `alerts_view.fxml` | Alertes de stock bas |
| `fournisseur-view.fxml` | Gestion des fournisseurs |
| `client-view.fxml` | Gestion des clients |
| `GestionDeCommande.fxml` | Gestion des commandes |
| `statistiques.fxml` | Rapports et graphiques |
| `admin-profile-view.fxml` | Profil administrateur |
| `magasinier-view.fxml` | Gestion des magasiniers |

### Backend — Spring Boot

| Module | Description |
|---|---|
| `controller/AuthController` | Authentification & génération JWT |
| `controller/ProduitController` | CRUD produits & catégories |
| `controller/StockController` | Entrées, sorties, historique stock |
| `controller/AlerteStockController` | Alertes niveau critique |
| `controller/CommandeClientController` | Gestion commandes clients |
| `controller/CommandeFournisseurController` | Gestion commandes fournisseurs |
| `controller/FournisseurController` | CRUD fournisseurs |
| `controller/ClientController` | CRUD clients |
| `controller/StatistiquesController` | Rapports & statistiques |
| `controller/DashboardController` | Données tableaux de bord |
| `security/JwtService` | Génération & validation JWT |
| `security/SecurityConfig` | Configuration Spring Security |

### Entités JPA (Base de données)

| Entité | Description |
|---|---|
| `Admin` | Administrateur système |
| `Magasinier` | Responsable stock |
| `Client` | Client de l'entreprise |
| `Produit` | Article en inventaire |
| `Categorie` | Catégorie de produit |
| `Stock` | État du stock par produit |
| `EntreeStock` | Mouvement d'entrée |
| `SortieStock` | Mouvement de sortie |
| `AlerteStock` | Seuil d'alerte critique |
| `CommandeClient` | Commande passée par un client |
| `CommandeFournisseur` | Commande passée à un fournisseur |
| `LigneCommande` | Détail d'une ligne de commande |
| `Facture` | Facture générée |
| `Fournisseur` | Fournisseur référencé |

---

## 🛠️ Technologies

### Frontend
![JavaFX](https://img.shields.io/badge/JavaFX-25.0.1-blue?style=flat&logo=java&logoColor=white)
![Java](https://img.shields.io/badge/Java-25-ED8B00?style=flat&logo=openjdk&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-3.9.11-C71A36?style=flat&logo=apache-maven&logoColor=white)
![Jackson](https://img.shields.io/badge/Jackson-2.15.2-green?style=flat)
![iText](https://img.shields.io/badge/iText_PDF-latest-red?style=flat)
![FontAwesomeFX](https://img.shields.io/badge/FontAwesomeFX-8.9-purple?style=flat)

### Backend
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.5.7-6DB33F?style=flat&logo=spring-boot&logoColor=white)
![Java](https://img.shields.io/badge/Java-21-ED8B00?style=flat&logo=openjdk&logoColor=white)
![Spring Security](https://img.shields.io/badge/Spring_Security-6.x-6DB33F?style=flat&logo=spring&logoColor=white)
![JWT](https://img.shields.io/badge/JWT-Auth0-000000?style=flat&logo=json-web-tokens&logoColor=white)
![Lombok](https://img.shields.io/badge/Lombok-1.18.42-pink?style=flat)

### Base de données
![MySQL](https://img.shields.io/badge/MySQL-8.0.44-4479A1?style=flat&logo=mysql&logoColor=white)
![Hibernate](https://img.shields.io/badge/Hibernate-6.6-59666C?style=flat&logo=hibernate&logoColor=white)

### DevOps
![Docker](https://img.shields.io/badge/Docker-Compose-2496ED?style=flat&logo=docker&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-Build-C71A36?style=flat&logo=apache-maven&logoColor=white)

---

## 📁 Structure du projet

```
gestion-stock-java/
├── backend/                                         # API REST Spring Boot
│   ├── src/main/java/com/gestiondestock/
│   │   ├── controller/                              # Endpoints REST
│   │   ├── service/                                 # Logique métier
│   │   ├── repository/                              # Accès base de données (JPA)
│   │   ├── entity/                                  # Entités Hibernate
│   │   ├── dto/                                     # Objets de transfert
│   │   ├── security/                                # JWT + Spring Security
│   │   └── exception/                               # Gestion globale des erreurs
│   ├── src/main/resources/
│   │   └── application.properties                   # Configuration (DB, JWT, port)
│   ├── Dockerfile
│   └── pom.xml
│
├── frontend/                                        # Application Desktop JavaFX
│   ├── src/main/java/gestiondestock/
│   │   ├── controller/                              # Contrôleurs FXML (UI)
│   │   ├── model/                                   # Modèles de données
│   │   ├── service/                                 # Appels API REST
│   │   ├── dao/                                     # DAO (Produit, Client, Panier)
│   │   └── util/                                    # CSV, PDF, Navigation
│   └── src/main/resources/
│       ├── fxml/                                    # Vues FXML (28 écrans)
│       ├── styles/                                  # Feuilles CSS
│       └── photos/                                  # Assets graphiques
│
├── docker-compose.yml
└── README.md
```

---

## 🚀 Installation

### Prérequis

- Java 21+ (backend) / Java 25+ (frontend)
- Maven 3.9+
- MySQL 8.0+
- Docker & Docker Compose *(optionnel)*

### Backend

```bash
cd backend

# Créer la base de données MySQL
mysql -u root -p
CREATE DATABASE gestion_stock;
EXIT;

# Configurer application.properties
spring.datasource.url=jdbc:mysql://localhost:3306/gestion_stock
spring.datasource.username=root
spring.datasource.password=votre_mot_de_passe

# Lancer le serveur
mvn clean install
mvn spring-boot:run
```

> 📌 API disponible sur `http://localhost:8080`

### Frontend

```bash
cd frontend
mvn clean install
mvn javafx:run
```

---

## 🐳 Lancement avec Docker

```bash
# Compiler le backend
cd backend
mvn clean package -DskipTests
cd ..

# Lancer tous les services
docker-compose up --build
```

---

## 🔑 Rôles & Accès

| Rôle | Accès |
|---|---|
| **Admin** | Gestion complète : produits, utilisateurs, fournisseurs, statistiques, alertes, profil |
| **Magasinier** | Entrées/sorties de stock, alertes, tableau de bord opérationnel, profil |
| **Client** | Catalogue produits, panier, commandes, tableau de bord, profil |

---

## ⚠️ Important

Ne pas committer les fichiers sensibles sur GitHub. Ajouter un `.gitignore` adapté :

```
# Maven
target/
*.class

# IDE
.idea/
*.iml

# Environnement
application.properties
```

---

## 👥 Équipe

| Nom | GitHub |
|---|---|
| Mouad Aeh | [@mouadaeh](https://github.com/mouadaeh) |
| Salma Ab | [@SalmaAb231](https://github.com/SalmaAb231) |
| Hanane Belhyane | [@hananebelhyane](https://github.com/hananebelhyane) |
| Meryem Al Moumi | [@MeryemAlMoumi](https://github.com/MeryemAlMoumi) |
