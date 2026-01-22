package com.example.middle.controller;

import com.example.middle.dto.ServerDTO;
import com.example.middle.service.SoapClientService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/servers")
@Tag(name = "Server Management REST API", description = "API REST pour la gestion des serveurs via le service SOAP")
public class ServerRestController {

    private final SoapClientService soapClientService;

    public ServerRestController(SoapClientService soapClientService) {
        this.soapClientService = soapClientService;
    }

    @Operation(summary = "Créer un nouveau serveur", description = "Crée un nouveau serveur via le service SOAP")
    @PostMapping
    public ResponseEntity<ServerDTO> createServer(@RequestBody ServerDTO serverDTO) {
        try {
            ServerDTO created = soapClientService.createServer(serverDTO.getName(), serverDTO.getStatus());
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @Operation(summary = "Lister tous les serveurs", description = "Récupère la liste de tous les serveurs via le service SOAP")
    @GetMapping
    public ResponseEntity<List<ServerDTO>> getAllServers() {
        try {
            List<ServerDTO> servers = soapClientService.getAllServers();
            return ResponseEntity.ok(servers);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @Operation(summary = "Récupérer un serveur par ID", description = "Récupère un serveur spécifique via le service SOAP")
    @GetMapping("/{id}")
    public ResponseEntity<ServerDTO> getServerById(
            @Parameter(description = "ID du serveur", required = true) @PathVariable Long id) {
        try {
            ServerDTO server = soapClientService.getServerById(id);
            return ResponseEntity.ok(server);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Renommer un serveur", description = "Renomme un serveur via le service SOAP")
    @PutMapping("/{id}/rename")
    public ResponseEntity<ServerDTO> renameServer(
            @Parameter(description = "ID du serveur", required = true) @PathVariable Long id,
            @Parameter(description = "Nouveau nom", required = true) @RequestParam String newName) {
        try {
            ServerDTO server = soapClientService.renameServer(id, newName);
            return ResponseEntity.ok(server);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @Operation(summary = "Récupérer le statut d'un serveur", description = "Récupère le statut d'un serveur via le service SOAP")
    @GetMapping("/{id}/status")
    public ResponseEntity<Boolean> getServerStatus(
            @Parameter(description = "ID du serveur", required = true) @PathVariable Long id) {
        try {
            Boolean status = soapClientService.getServerStatus(id);
            return ResponseEntity.ok(status);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Démarrer un serveur", description = "Démarre un serveur via le service SOAP")
    @PutMapping("/{id}/start")
    public ResponseEntity<ServerDTO> startServer(
            @Parameter(description = "ID du serveur", required = true) @PathVariable Long id) {
        try {
            ServerDTO server = soapClientService.startServer(id);
            return ResponseEntity.ok(server);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Arrêter un serveur", description = "Arrête un serveur via le service SOAP")
    @PutMapping("/{id}/stop")
    public ResponseEntity<ServerDTO> stopServer(
            @Parameter(description = "ID du serveur", required = true) @PathVariable Long id) {
        try {
            ServerDTO server = soapClientService.stopServer(id);
            return ResponseEntity.ok(server);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Supprimer un serveur", description = "Supprime un serveur via le service SOAP")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteServer(
            @Parameter(description = "ID du serveur", required = true) @PathVariable Long id) {
        try {
            soapClientService.deleteServer(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
}

