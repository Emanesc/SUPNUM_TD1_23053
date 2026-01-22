# Contrats de Communication - Partie B

Ce document décrit les contrats de communication entre les trois services de l'architecture SOA.

## Architecture

```
┌─────────────────┐
│ Service SOAP    │ (Port 8080)
│ (soap-service)  │
└────────┬────────┘
         │ SOAP
         ▼
┌─────────────────┐
│ Middle-Service  │ (Port 8081)
│   REST          │
└────────┬────────┘
         │ REST
         ▼
┌─────────────────┐
│ Consumer Service│ (Port 8082)
│   REST          │
└─────────────────┘
```

## 1. Service SOAP (soap-service)

### Endpoint SOAP
- **URL Base** : `http://localhost:8080/ws`
- **WSDL** : `http://localhost:8080/ws/servers.wsdl`
- **Namespace** : `http://example.com/demo/soap`

### Opérations SOAP disponibles

#### 1.1. createServer
- **Action** : Créer un nouveau serveur
- **Request** :
```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" 
                  xmlns:demo="http://example.com/demo/soap">
   <soapenv:Body>
      <demo:createServerRequest>
         <demo:name>Serveur-01</demo:name>
         <demo:status>false</demo:status>
      </demo:createServerRequest>
   </soapenv:Body>
</soapenv:Envelope>
```
- **Response** :
```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/">
   <soapenv:Body>
      <createServerResponse>
         <server>
            <id>1</id>
            <name>Serveur-01</name>
            <status>false</status>
         </server>
      </createServerResponse>
   </soapenv:Body>
</soapenv:Envelope>
```

#### 1.2. getAllServers
- **Action** : Lister tous les serveurs
- **Request** :
```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" 
                  xmlns:demo="http://example.com/demo/soap">
   <soapenv:Body>
      <demo:getAllServersRequest/>
   </soapenv:Body>
</soapenv:Envelope>
```
- **Response** :
```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/">
   <soapenv:Body>
      <getAllServersResponse>
         <servers>
            <server>
               <id>1</id>
               <name>Serveur-01</name>
               <status>false</status>
            </server>
         </servers>
      </getAllServersResponse>
   </soapenv:Body>
</soapenv:Envelope>
```

#### 1.3. getServerById
- **Action** : Récupérer un serveur par ID
- **Request** :
```xml
<demo:getServerByIdRequest>
   <demo:id>1</demo:id>
</demo:getServerByIdRequest>
```

#### 1.4. renameServer
- **Action** : Renommer un serveur
- **Request** :
```xml
<demo:renameServerRequest>
   <demo:id>1</demo:id>
   <demo:newName>NouveauNom</demo:newName>
</demo:renameServerRequest>
```

#### 1.5. getServerStatus
- **Action** : Récupérer le statut d'un serveur
- **Request** :
```xml
<demo:getServerStatusRequest>
   <demo:id>1</demo:id>
</demo:getServerStatusRequest>
```

#### 1.6. startServer
- **Action** : Démarrer un serveur
- **Request** :
```xml
<demo:startServerRequest>
   <demo:id>1</demo:id>
</demo:startServerRequest>
```

#### 1.7. stopServer
- **Action** : Arrêter un serveur
- **Request** :
```xml
<demo:stopServerRequest>
   <demo:id>1</demo:id>
</demo:stopServerRequest>
```

#### 1.8. deleteServer
- **Action** : Supprimer un serveur
- **Request** :
```xml
<demo:deleteServerRequest>
   <demo:id>1</demo:id>
</demo:deleteServerRequest>
```

## 2. Middle-Service REST (middle-service)

### Endpoint REST
- **URL Base** : `http://localhost:8081/api/servers`
- **Format** : JSON
- **Documentation Swagger** : `http://localhost:8081/swagger-ui.html`

### Endpoints REST disponibles

#### 2.1. POST /api/servers
- **Méthode HTTP** : `POST`
- **Description** : Créer un nouveau serveur
- **Request Body** (JSON) :
```json
{
  "name": "Serveur-01",
  "status": false
}
```
- **Response** (201 Created) :
```json
{
  "id": 1,
  "name": "Serveur-01",
  "status": false
}
```

#### 2.2. GET /api/servers
- **Méthode HTTP** : `GET`
- **Description** : Lister tous les serveurs
- **Response** (200 OK) :
```json
[
  {
    "id": 1,
    "name": "Serveur-01",
    "status": false
  },
  {
    "id": 2,
    "name": "Serveur-02",
    "status": true
  }
]
```

#### 2.3. GET /api/servers/{id}
- **Méthode HTTP** : `GET`
- **Description** : Récupérer un serveur par ID
- **Paramètres** :
  - `id` (Path) : Long - ID du serveur
- **Response** (200 OK) :
```json
{
  "id": 1,
  "name": "Serveur-01",
  "status": false
}
```

#### 2.4. PUT /api/servers/{id}/rename
- **Méthode HTTP** : `PUT`
- **Description** : Renommer un serveur
- **Paramètres** :
  - `id` (Path) : Long - ID du serveur
  - `newName` (Query) : String - Nouveau nom
- **Response** (200 OK) :
```json
{
  "id": 1,
  "name": "NouveauNom",
  "status": false
}
```

#### 2.5. GET /api/servers/{id}/status
- **Méthode HTTP** : `GET`
- **Description** : Récupérer le statut d'un serveur
- **Paramètres** :
  - `id` (Path) : Long - ID du serveur
- **Response** (200 OK) :
```json
false
```

#### 2.6. PUT /api/servers/{id}/start
- **Méthode HTTP** : `PUT`
- **Description** : Démarrer un serveur
- **Paramètres** :
  - `id` (Path) : Long - ID du serveur
- **Response** (200 OK) :
```json
{
  "id": 1,
  "name": "Serveur-01",
  "status": true
}
```

#### 2.7. PUT /api/servers/{id}/stop
- **Méthode HTTP** : `PUT`
- **Description** : Arrêter un serveur
- **Paramètres** :
  - `id` (Path) : Long - ID du serveur
- **Response** (200 OK) :
```json
{
  "id": 1,
  "name": "Serveur-01",
  "status": false
}
```

#### 2.8. DELETE /api/servers/{id}
- **Méthode HTTP** : `DELETE`
- **Description** : Supprimer un serveur
- **Paramètres** :
  - `id` (Path) : Long - ID du serveur
- **Response** (204 No Content)

## 3. Consumer Service REST (consumer-service)

### Endpoint REST
- **URL Base** : `http://localhost:8082/api/servers`
- **Format** : JSON
- **Documentation Swagger** : `http://localhost:8082/swagger-ui.html`

### Endpoints REST disponibles

Les endpoints du Consumer Service sont identiques à ceux du Middle-Service, mais ils appellent le Middle-Service au lieu du service SOAP directement.

#### 3.1. POST /api/servers
- **Méthode HTTP** : `POST`
- **Description** : Créer un serveur (via middle-service)
- **Request Body** (JSON) :
```json
{
  "name": "Serveur-01",
  "status": false
}
```
- **Response** (201 Created) :
```json
{
  "id": 1,
  "name": "Serveur-01",
  "status": false
}
```

#### 3.2. GET /api/servers
- **Méthode HTTP** : `GET`
- **Description** : Lister tous les serveurs (via middle-service)
- **Response** (200 OK) :
```json
[
  {
    "id": 1,
    "name": "Serveur-01",
    "status": false
  }
]
```

#### 3.3. GET /api/servers/{id}
- **Méthode HTTP** : `GET`
- **Description** : Récupérer un serveur par ID (via middle-service)
- **Paramètres** :
  - `id` (Path) : Long - ID du serveur

#### 3.4. PUT /api/servers/{id}/rename
- **Méthode HTTP** : `PUT`
- **Description** : Renommer un serveur (via middle-service)
- **Paramètres** :
  - `id` (Path) : Long - ID du serveur
  - `newName` (Query) : String - Nouveau nom

#### 3.5. GET /api/servers/{id}/status
- **Méthode HTTP** : `GET`
- **Description** : Récupérer le statut (via middle-service)
- **Paramètres** :
  - `id` (Path) : Long - ID du serveur

#### 3.6. PUT /api/servers/{id}/start
- **Méthode HTTP** : `PUT`
- **Description** : Démarrer un serveur (via middle-service)
- **Paramètres** :
  - `id` (Path) : Long - ID du serveur

#### 3.7. PUT /api/servers/{id}/stop
- **Méthode HTTP** : `PUT`
- **Description** : Arrêter un serveur (via middle-service)
- **Paramètres** :
  - `id` (Path) : Long - ID du serveur

#### 3.8. DELETE /api/servers/{id}
- **Méthode HTTP** : `DELETE`
- **Description** : Supprimer un serveur (via middle-service)
- **Paramètres** :
  - `id` (Path) : Long - ID du serveur

## Flux de Communication

1. **Consumer Service** → **Middle-Service** (REST/JSON)
2. **Middle-Service** → **SOAP Service** (SOAP/XML)
3. **SOAP Service** → Base de données MySQL

## Modèle de Données

### ServerDTO (JSON)
```json
{
  "id": 1,
  "name": "Serveur-01",
  "status": false
}
```

- `id` : Long - Identifiant unique
- `name` : String - Nom du serveur (unique, obligatoire)
- `status` : Boolean - Statut du serveur (false = arrêté, true = démarré)

## Codes de Statut HTTP

- `200 OK` : Requête réussie
- `201 Created` : Ressource créée avec succès
- `204 No Content` : Requête réussie, pas de contenu à retourner
- `400 Bad Request` : Requête invalide
- `404 Not Found` : Ressource non trouvée
- `500 Internal Server Error` : Erreur serveur

