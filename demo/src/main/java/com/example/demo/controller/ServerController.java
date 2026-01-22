package com.example.demo.controller;

import com.example.demo.model.Server;
import com.example.demo.service.ServerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/servers")
@Tag(name = "Server Management", description = "API pour la gestion et le monitoring des serveurs")
public class ServerController {

    private final ServerService serverService;

    public ServerController(ServerService serverService) {
        this.serverService = serverService;
    }

    @Operation(summary = "Créer un nouveau serveur", description = "Crée un nouveau serveur avec un nom et un statut initial")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Serveur créé avec succès",
                    content = @Content(schema = @Schema(implementation = Server.class))),
            @ApiResponse(responseCode = "400", description = "Requête invalide (nom déjà existant ou données invalides)")
    })
    @PostMapping
    public ResponseEntity<Server> createServer(@Valid @RequestBody Server server) {
        try {
            Server createdServer = serverService.createServer(server);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdServer);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @Operation(summary = "Lister tous les serveurs", description = "Récupère la liste de tous les serveurs")
    @ApiResponse(responseCode = "200", description = "Liste des serveurs récupérée avec succès")
    @GetMapping
    public ResponseEntity<List<Server>> getAllServers() {
        List<Server> servers = serverService.getAllServers();
        return ResponseEntity.ok(servers);
    }

    @Operation(summary = "Récupérer un serveur par ID", description = "Récupère les informations d'un serveur spécifique")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Serveur trouvé",
                    content = @Content(schema = @Schema(implementation = Server.class))),
            @ApiResponse(responseCode = "404", description = "Serveur non trouvé")
    })
    @GetMapping("/{id}")
    public ResponseEntity<Server> getServerById(
            @Parameter(description = "ID du serveur", required = true) @PathVariable Long id) {
        return serverService.getServerById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Renommer un serveur", description = "Modifie le nom d'un serveur existant")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Serveur renommé avec succès",
                    content = @Content(schema = @Schema(implementation = Server.class))),
            @ApiResponse(responseCode = "400", description = "Requête invalide (nom déjà existant)"),
            @ApiResponse(responseCode = "404", description = "Serveur non trouvé")
    })
    @PutMapping("/{id}/rename")
    public ResponseEntity<Server> renameServer(
            @Parameter(description = "ID du serveur", required = true) @PathVariable Long id,
            @Parameter(description = "Nouveau nom du serveur", required = true) @RequestParam String newName) {
        try {
            Server updatedServer = serverService.renameServer(id, newName);
            return ResponseEntity.ok(updatedServer);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @Operation(summary = "Récupérer le statut d'un serveur", description = "Récupère le statut (démarré/arrêté) d'un serveur")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Statut récupéré avec succès"),
            @ApiResponse(responseCode = "404", description = "Serveur non trouvé")
    })
    @GetMapping("/{id}/status")
    public ResponseEntity<Boolean> getServerStatus(
            @Parameter(description = "ID du serveur", required = true) @PathVariable Long id) {
        try {
            Boolean status = serverService.getServerStatus(id);
            return ResponseEntity.ok(status);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Démarrer un serveur", description = "Démarre un serveur (met son statut à true)")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Serveur démarré avec succès",
                    content = @Content(schema = @Schema(implementation = Server.class))),
            @ApiResponse(responseCode = "404", description = "Serveur non trouvé")
    })
    @PutMapping("/{id}/start")
    public ResponseEntity<Server> startServer(
            @Parameter(description = "ID du serveur", required = true) @PathVariable Long id) {
        try {
            Server server = serverService.startServer(id);
            return ResponseEntity.ok(server);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Arrêter un serveur", description = "Arrête un serveur (met son statut à false)")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Serveur arrêté avec succès",
                    content = @Content(schema = @Schema(implementation = Server.class))),
            @ApiResponse(responseCode = "404", description = "Serveur non trouvé")
    })
    @PutMapping("/{id}/stop")
    public ResponseEntity<Server> stopServer(
            @Parameter(description = "ID du serveur", required = true) @PathVariable Long id) {
        try {
            Server server = serverService.stopServer(id);
            return ResponseEntity.ok(server);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Supprimer un serveur", description = "Supprime un serveur. Un serveur en cours d'exécution ne peut pas être supprimé")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Serveur supprimé avec succès"),
            @ApiResponse(responseCode = "400", description = "Impossible de supprimer un serveur en cours d'exécution"),
            @ApiResponse(responseCode = "404", description = "Serveur non trouvé")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteServer(
            @Parameter(description = "ID du serveur", required = true) @PathVariable Long id) {
        try {
            serverService.deleteServer(id);
            return ResponseEntity.noContent().build();
        } catch (IllegalStateException e) {
            return ResponseEntity.badRequest().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }
}

