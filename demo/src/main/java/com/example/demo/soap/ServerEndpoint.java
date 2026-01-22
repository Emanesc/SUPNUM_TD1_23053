package com.example.demo.soap;

import com.example.demo.model.Server;
import com.example.demo.service.ServerService;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import java.util.List;
import java.util.stream.Collectors;

@Endpoint
public class ServerEndpoint {

    private static final String NAMESPACE_URI = "http://example.com/demo/soap";

    private final ServerService serverService;

    public ServerEndpoint(ServerService serverService) {
        this.serverService = serverService;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "createServerRequest")
    @ResponsePayload
    public CreateServerResponse createServer(@RequestPayload CreateServerRequest request) {
        CreateServerResponse response = new CreateServerResponse();
        try {
            Server server = new Server();
            server.setName(request.getName());
            server.setStatus(request.getStatus());
            Server createdServer = serverService.createServer(server);
            response.setServer(convertToServerInfo(createdServer));
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Erreur lors de la création du serveur: " + e.getMessage());
        }
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getAllServersRequest")
    @ResponsePayload
    public GetAllServersResponse getAllServers(@RequestPayload GetAllServersRequest request) {
        GetAllServersResponse response = new GetAllServersResponse();
        List<Server> servers = serverService.getAllServers();
        List<ServerInfo> serverInfos = servers.stream()
                .map(this::convertToServerInfo)
                .collect(Collectors.toList());
        response.setServers(serverInfos);
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getServerByIdRequest")
    @ResponsePayload
    public GetServerByIdResponse getServerById(@RequestPayload GetServerByIdRequest request) {
        GetServerByIdResponse response = new GetServerByIdResponse();
        Server server = serverService.getServerById(request.getId())
                .orElseThrow(() -> new RuntimeException("Serveur avec l'ID " + request.getId() + " introuvable"));
        response.setServer(convertToServerInfo(server));
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "renameServerRequest")
    @ResponsePayload
    public RenameServerResponse renameServer(@RequestPayload RenameServerRequest request) {
        RenameServerResponse response = new RenameServerResponse();
        try {
            Server server = serverService.renameServer(request.getId(), request.getNewName());
            response.setServer(convertToServerInfo(server));
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Erreur lors du renommage du serveur: " + e.getMessage());
        }
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getServerStatusRequest")
    @ResponsePayload
    public GetServerStatusResponse getServerStatus(@RequestPayload GetServerStatusRequest request) {
        GetServerStatusResponse response = new GetServerStatusResponse();
        try {
            Boolean status = serverService.getServerStatus(request.getId());
            response.setStatus(status);
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Serveur avec l'ID " + request.getId() + " introuvable");
        }
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "startServerRequest")
    @ResponsePayload
    public StartServerResponse startServer(@RequestPayload StartServerRequest request) {
        StartServerResponse response = new StartServerResponse();
        try {
            Server server = serverService.startServer(request.getId());
            response.setServer(convertToServerInfo(server));
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Serveur avec l'ID " + request.getId() + " introuvable");
        }
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "stopServerRequest")
    @ResponsePayload
    public StopServerResponse stopServer(@RequestPayload StopServerRequest request) {
        StopServerResponse response = new StopServerResponse();
        try {
            Server server = serverService.stopServer(request.getId());
            response.setServer(convertToServerInfo(server));
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Serveur avec l'ID " + request.getId() + " introuvable");
        }
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "deleteServerRequest")
    @ResponsePayload
    public DeleteServerResponse deleteServer(@RequestPayload DeleteServerRequest request) {
        DeleteServerResponse response = new DeleteServerResponse();
        try {
            serverService.deleteServer(request.getId());
            response.setSuccess(true);
            response.setMessage("Serveur supprimé avec succès");
        } catch (IllegalStateException e) {
            response.setSuccess(false);
            response.setMessage("Impossible de supprimer un serveur en cours d'exécution. Veuillez d'abord l'arrêter.");
        } catch (IllegalArgumentException e) {
            response.setSuccess(false);
            response.setMessage("Serveur avec l'ID " + request.getId() + " introuvable");
        }
        return response;
    }

    private ServerInfo convertToServerInfo(Server server) {
        ServerInfo serverInfo = new ServerInfo();
        serverInfo.setId(server.getId());
        serverInfo.setName(server.getName());
        serverInfo.setStatus(server.getStatus());
        return serverInfo;
    }
}

