package com.example.consumer.controller;

import com.example.consumer.dto.ServerDTO;
import com.example.consumer.service.RestClientService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/servers")
@Tag(name = "Consumer Service API", description = "Service consommateur qui appelle le middle-service REST")
public class ServerConsumerController {

    private final RestClientService restClientService;

    public ServerConsumerController(RestClientService restClientService) {
        this.restClientService = restClientService;
    }

    @Operation(summary = "Créer un serveur", description = "Crée un serveur via le middle-service")
    @PostMapping
    public ResponseEntity<ServerDTO> createServer(@RequestBody ServerDTO serverDTO) {
        try {
            ServerDTO created = restClientService.createServer(serverDTO);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @Operation(summary = "Lister tous les serveurs", description = "Récupère tous les serveurs via le middle-service")
    @GetMapping
    public ResponseEntity<List<ServerDTO>> getAllServers() {
        try {
            List<ServerDTO> servers = restClientService.getAllServers();
            return ResponseEntity.ok(servers);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @Operation(summary = "Récupérer un serveur par ID", description = "Récupère un serveur via le middle-service")
    @GetMapping("/{id}")
    public ResponseEntity<ServerDTO> getServerById(
            @Parameter(description = "ID du serveur", required = true) @PathVariable Long id) {
        try {
            ServerDTO server = restClientService.getServerById(id);
            return ResponseEntity.ok(server);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Renommer un serveur", description = "Renomme un serveur via le middle-service")
    @PutMapping("/{id}/rename")
    public ResponseEntity<ServerDTO> renameServer(
            @Parameter(description = "ID du serveur", required = true) @PathVariable Long id,
            @Parameter(description = "Nouveau nom", required = true) @RequestParam String newName) {
        try {
            ServerDTO server = restClientService.renameServer(id, newName);
            return ResponseEntity.ok(server);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @Operation(summary = "Récupérer le statut d'un serveur", description = "Récupère le statut via le middle-service")
    @GetMapping("/{id}/status")
    public ResponseEntity<Boolean> getServerStatus(
            @Parameter(description = "ID du serveur", required = true) @PathVariable Long id) {
        try {
            Boolean status = restClientService.getServerStatus(id);
            return ResponseEntity.ok(status);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Démarrer un serveur", description = "Démarre un serveur via le middle-service")
    @PutMapping("/{id}/start")
    public ResponseEntity<ServerDTO> startServer(
            @Parameter(description = "ID du serveur", required = true) @PathVariable Long id) {
        try {
            ServerDTO server = restClientService.startServer(id);
            return ResponseEntity.ok(server);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Arrêter un serveur", description = "Arrête un serveur via le middle-service")
    @PutMapping("/{id}/stop")
    public ResponseEntity<ServerDTO> stopServer(
            @Parameter(description = "ID du serveur", required = true) @PathVariable Long id) {
        try {
            ServerDTO server = restClientService.stopServer(id);
            return ResponseEntity.ok(server);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Supprimer un serveur", description = "Supprime un serveur via le middle-service")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteServer(
            @Parameter(description = "ID du serveur", required = true) @PathVariable Long id) {
        try {
            restClientService.deleteServer(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
}

