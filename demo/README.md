# Server Management API

API REST Spring Boot pour la gestion et le monitoring des serveurs dans un data center.

## Description

Cette application permet de gérer un ensemble de serveurs avec les fonctionnalités suivantes :
- Création de serveurs
- Liste de tous les serveurs
- Renommage de serveurs
- Consultation du statut d'un serveur
- Démarrage d'un serveur
- Arrêt d'un serveur
- Suppression d'un serveur (avec contrainte : un serveur en cours d'exécution ne peut pas être supprimé)

## Technologies utilisées

- **Spring Boot 3.5.10**
- **Spring Data JPA** - Pour la gestion de la persistance
- **PostgreSQL** - Base de données
- **SpringDoc OpenAPI (Swagger)** - Documentation de l'API
- **Java 17**

## Prérequis

- Java 17 ou supérieur
- Maven 3.6+
- PostgreSQL (version 12 ou supérieure)

## Configuration

### Base de données

1. Créer une base de données PostgreSQL nommée `server_management` :
```sql
CREATE DATABASE server_management;
```

2. Configurer les paramètres de connexion dans `src/main/resources/application.properties` :
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/server_management
spring.datasource.username=postgres
spring.datasource.password=postgres
```

## Installation et exécution

1. Cloner le dépôt
2. Naviguer vers le dossier `demo`
3. Compiler le projet :
```bash
mvn clean install
```

4. Lancer l'application :
```bash
mvn spring-boot:run
```

L'application sera accessible sur `http://localhost:8080`

## Documentation de l'API

Une fois l'application démarrée, la documentation Swagger/OpenAPI est accessible via :
- **Swagger UI** : http://localhost:8080/swagger-ui.html
- **API Docs (JSON)** : http://localhost:8080/api-docs

## Endpoints REST

### 1. Créer un serveur
- **URL** : `POST /api/servers`
- **Body** :
```json
{
  "name": "Serveur-01",
  "status": false
}
```

### 2. Lister tous les serveurs
- **URL** : `GET /api/servers`

### 3. Récupérer un serveur par ID
- **URL** : `GET /api/servers/{id}`

### 4. Renommer un serveur
- **URL** : `PUT /api/servers/{id}/rename?newName=NouveauNom`

### 5. Récupérer le statut d'un serveur
- **URL** : `GET /api/servers/{id}/status`

### 6. Démarrer un serveur
- **URL** : `PUT /api/servers/{id}/start`

### 7. Arrêter un serveur
- **URL** : `PUT /api/servers/{id}/stop`

### 8. Supprimer un serveur
- **URL** : `DELETE /api/servers/{id}`
- **Note** : Un serveur en cours d'exécution (status = true) ne peut pas être supprimé.

## Structure du projet

```
demo/
├── src/
│   ├── main/
│   │   ├── java/com/example/demo/
│   │   │   ├── config/          # Configuration (OpenAPI)
│   │   │   ├── controller/      # Contrôleurs REST
│   │   │   ├── exception/       # Gestion des exceptions
│   │   │   ├── model/           # Modèles de données
│   │   │   ├── repository/      # Repositories JPA
│   │   │   ├── service/         # Services métier
│   │   │   └── DemoApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
└── pom.xml
```

## Modèle de données

### Server
- `id` (Long) : Identifiant unique
- `name` (String) : Nom du serveur (unique, obligatoire)
- `status` (Boolean) : Statut du serveur (false = arrêté, true = démarré)

## Exemples d'utilisation

### Créer un serveur
```bash
curl -X POST http://localhost:8080/api/servers \
  -H "Content-Type: application/json" \
  -d '{"name": "Serveur-Web-01", "status": false}'
```

### Démarrer un serveur
```bash
curl -X PUT http://localhost:8080/api/servers/1/start
```

### Arrêter un serveur
```bash
curl -X PUT http://localhost:8080/api/servers/1/stop
```

### Supprimer un serveur
```bash
curl -X DELETE http://localhost:8080/api/servers/1
```

## Auteur

Développé dans le cadre du TD1 - Architecture SOA & WebServices

