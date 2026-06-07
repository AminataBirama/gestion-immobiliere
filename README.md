# Gestion Immobilière

Projet de gestion immobilière avec authentification multi-utilisateurs et interface AdminLTE.

## Fonctionnalités

### Rôles et Permissions

- **ADMIN**: Accès total au système
  - Gestion complète des utilisateurs
  - Gestion complète des propriétés
  - Accès aux rapports

- **MANAGER**: Gestion des propriétés
  - CRUD sur les propriétés
  - Consultation de ses propriétés
  - Pas d'accès à la gestion des utilisateurs

- **CLIENT**: Consultation uniquement
  - Consultation des propriétés disponibles
  - Pas d'accès à la modification

## Installation

### Prérequis
- Java 17+
- MySQL 8.0+
- Maven 3.6+

### Configuration

1. Créer une base de données MySQL:
```sql
CREATE DATABASE gestion_immobiliere;
```

2. Modifier `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/gestion_immobiliere
spring.datasource.username=root
spring.datasource.password=votre_mot_de_passe
```

3. Compiler et lancer:
```bash
mvn clean install
mvn spring-boot:run
```

### Utilisateurs de Test

| Email | Mot de passe | Rôle |
|-------|-------------|------|
| admin@immobilier.com | admin123 | ADMIN |
| manager@immobilier.com | manager123 | MANAGER |
| client@immobilier.com | client123 | CLIENT |

## Accès

L'application sera disponible sur: `http://localhost:8080`

## Structure du Projet

```
gestion-immobiliere/
├── src/
│   ├── main/
│   │   ├── java/com/immobilier/
│   │   │   ├── config/
│   │   │   ├── controller/
│   │   │   ├── entity/
│   │   │   ├── repository/
│   │   │   ├── service/
│   │   │   └── GestionImmobiliereApplication.java
│   │   └── resources/
│   │       ├── templates/
│   │       └── static/
│   └── test/
└── pom.xml
```