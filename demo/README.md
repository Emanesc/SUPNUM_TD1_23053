# Server Management API

API REST et SOAP Spring Boot pour la gestion et le monitoring des serveurs dans un data center.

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
- **Spring Web Services** - Pour les services SOAP
- **MySQL** - Base de données
- **SpringDoc OpenAPI (Swagger)** - Documentation de l'API REST
- **Java 17**

## Prérequis

- Java 17 ou supérieur
- Maven 3.6+
- MySQL (version 8.0 ou supérieure)

## Configuration

### Base de données

1. Créer une base de données MySQL nommée `server_management` :
```sql
CREATE DATABASE server_management;
```

2. Les paramètres de connexion sont déjà configurés dans `src/main/resources/application.properties` :
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/server_management
spring.datasource.username=root
spring.datasource.password=
```

**Note** : Si votre utilisateur MySQL a un mot de passe, modifiez la propriété `spring.datasource.password` dans le fichier `application.properties`.

## Installation et exécution

1. Cloner le dépôt
2. Naviguer vers le dossier `demo`
3. Compiler le projet :
```
mvn clean install
```

4. Lancer l'application :
```
mvn spring-boot:run
```

L'application sera accessible sur `http://localhost:8080`

## Documentation de l'API

### API REST

Une fois l'application démarrée, la documentation Swagger/OpenAPI est accessible via :
- **Swagger UI** : http://localhost:8080/swagger-ui.html
- **API Docs (JSON)** : http://localhost:8080/api-docs

### Services SOAP

Les services SOAP sont accessibles via :
- **WSDL** : http://localhost:8080/ws/servers.wsdl
- **Endpoint SOAP** : http://localhost:8080/ws
- **Namespace** : http://example.com/demo/soap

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
│   │   │   ├── config/          # Configuration (OpenAPI, WebService)
│   │   │   ├── controller/      # Contrôleurs REST
│   │   │   ├── exception/       # Gestion des exceptions
│   │   │   ├── model/           # Modèles de données
│   │   │   ├── repository/      # Repositories JPA
│   │   │   ├── service/         # Services métier
│   │   │   ├── soap/            # Classes SOAP (endpoints, requests, responses)
│   │   └── resources/
│   │       ├── application.properties
│   │       └── servers.xsd      # Schéma XSD pour les services SOAP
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
```
curl -X POST http://localhost:8080/api/servers \
  -H "Content-Type: application/json" \
  -d '{"name": "Serveur-Web-01", "status": false}'
```

### Démarrer un serveur
```
curl -X PUT http://localhost:8080/api/servers/1/start
```

### Arrêter un serveur
```
curl -X PUT http://localhost:8080/api/servers/1/stop
```

### Supprimer un serveur
```
curl -X DELETE http://localhost:8080/api/servers/1
```

## Services SOAP

L'application expose également tous les services via SOAP. Le WSDL est disponible à l'adresse : http://localhost:8080/ws/servers.wsdl

### Opérations SOAP disponibles

1. **createServer** - Créer un nouveau serveur
2. **getAllServers** - Lister tous les serveurs
3. **getServerById** - Récupérer un serveur par ID
4. **renameServer** - Renommer un serveur
5. **getServerStatus** - Récupérer le statut d'un serveur
6. **startServer** - Démarrer un serveur
7. **stopServer** - Arrêter un serveur
8. **deleteServer** - Supprimer un serveur

### Exemple d'utilisation SOAP

#### Créer un serveur (SOAP)
```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" 
                  xmlns:demo="http://example.com/demo/soap">
   <soapenv:Header/>
   <soapenv:Body>
      <demo:createServerRequest>
         <demo:name>Serveur-Web-01</demo:name>
         <demo:status>false</demo:status>
      </demo:createServerRequest>
   </soapenv:Body>
</soapenv:Envelope>
```

#### Démarrer un serveur (SOAP)
```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" 
                  xmlns:demo="http://example.com/demo/soap">
   <soapenv:Header/>
   <soapenv:Body>
      <demo:startServerRequest>
         <demo:id>1</demo:id>
      </demo:startServerRequest>
   </soapenv:Body>
</soapenv:Envelope>
```

Les outils comme **SoapUI** ou **Postman** pour tester les services SOAP.