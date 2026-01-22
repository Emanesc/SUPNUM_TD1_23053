# Partie B - Architecture SOA avec Communication SOAP → REST

## Description

Cette partie implémente une architecture SOA avec trois services :
1. **Service SOAP** : Service de base exposant les opérations via SOAP
2. **Middle-Service REST** : Service intermédiaire qui consomme le SOAP et expose du REST
3. **Consumer Service REST** : Service consommateur qui consomme le middle-service REST

## Structure du Projet

```
.
├── soap-service/          # Service SOAP (Port 8080)
├── middle-service/        # Middle-Service REST (Port 8081)
├── consumer-service/      # Consumer Service REST (Port 8082)
└── CONTRATS_COMMUNICATION.md  # Documentation des contrats
```

## Démarrage des Services

### 1. Service SOAP
```bash
cd soap-service
mvn spring-boot:run
```
- Port : 8080
- WSDL : http://localhost:8080/ws/servers.wsdl

### 2. Middle-Service REST
```bash
cd middle-service
mvn spring-boot:run
```
- Port : 8081
- Swagger : http://localhost:8081/swagger-ui.html
- API Base : http://localhost:8081/api/servers

### 3. Consumer Service REST
```bash
cd consumer-service
mvn spring-boot:run
```
- Port : 8082
- Swagger : http://localhost:8082/swagger-ui.html
- API Base : http://localhost:8082/api/servers

## Ordre de Démarrage

1. Démarrer le **Service SOAP** en premier
2. Démarrer le **Middle-Service REST**
3. Démarrer le **Consumer Service REST**

## Tests

### Test via cURL

#### Créer un serveur via Consumer Service
```bash
curl -X POST http://localhost:8082/api/servers \
  -H "Content-Type: application/json" \
  -d '{"name": "Serveur-01", "status": false}'
```

#### Lister tous les serveurs
```bash
curl http://localhost:8082/api/servers
```

#### Démarrer un serveur
```bash
curl -X PUT http://localhost:8082/api/servers/1/start
```

## Documentation

Voir `CONTRATS_COMMUNICATION.md` pour la documentation complète des contrats de communication.

