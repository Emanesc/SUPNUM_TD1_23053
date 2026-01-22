package com.example.demo.service;

import com.example.demo.model.Server;
import com.example.demo.repository.ServerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ServerService {

    private final ServerRepository serverRepository;

    public ServerService(ServerRepository serverRepository) {
        this.serverRepository = serverRepository;
    }

    /**
     * Créer un nouveau serveur
     */
    public Server createServer(Server server) {
        if (serverRepository.existsByName(server.getName())) {
            throw new IllegalArgumentException("Un serveur avec le nom '" + server.getName() + "' existe déjà");
        }
        return serverRepository.save(server);
    }

    /**
     * Lister tous les serveurs
     */
    public List<Server> getAllServers() {
        return serverRepository.findAll();
    }

    /**
     * Renommer un serveur
     */
    public Server renameServer(Long id, String newName) {
        Server server = serverRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Serveur avec l'ID " + id + " introuvable"));

        if (serverRepository.existsByName(newName) && !server.getName().equals(newName)) {
            throw new IllegalArgumentException("Un serveur avec le nom '" + newName + "' existe déjà");
        }

        server.setName(newName);
        return serverRepository.save(server);
    }

    /**
     * Récupérer le statut d'un serveur
     */
    public Boolean getServerStatus(Long id) {
        Server server = serverRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Serveur avec l'ID " + id + " introuvable"));
        return server.getStatus();
    }

    /**
     * Démarrer un serveur (mettre son statut à true)
     */
    public Server startServer(Long id) {
        Server server = serverRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Serveur avec l'ID " + id + " introuvable"));
        server.setStatus(true);
        return serverRepository.save(server);
    }

    /**
     * Arrêter un serveur (mettre son statut à false)
     */
    public Server stopServer(Long id) {
        Server server = serverRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Serveur avec l'ID " + id + " introuvable"));
        server.setStatus(false);
        return serverRepository.save(server);
    }

    /**
     * Supprimer un serveur (un serveur en cours d'exécution ne peut pas être supprimé)
     */
    public void deleteServer(Long id) {
        Server server = serverRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Serveur avec l'ID " + id + " introuvable"));

        if (server.getStatus()) {
            throw new IllegalStateException("Impossible de supprimer un serveur en cours d'exécution. Veuillez d'abord l'arrêter.");
        }

        serverRepository.delete(server);
    }

    /**
     * Récupérer un serveur par son ID
     */
    public Optional<Server> getServerById(Long id) {
        return serverRepository.findById(id);
    }
}

