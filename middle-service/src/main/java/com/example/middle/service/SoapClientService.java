package com.example.middle.service;

import com.example.middle.dto.ServerDTO;
import com.example.middle.soap.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.ws.client.core.WebServiceTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SoapClientService {

    private final WebServiceTemplate webServiceTemplate;

    @Value("${soap.service.url}")
    private String soapServiceUrl;

    @Autowired
    public SoapClientService(WebServiceTemplate webServiceTemplate) {
        this.webServiceTemplate = webServiceTemplate;
    }

    public ServerDTO createServer(String name, Boolean status) {
        CreateServerRequest request = new CreateServerRequest();
        request.setName(name);
        request.setStatus(status);

        CreateServerResponse response = (CreateServerResponse) webServiceTemplate
                .marshalSendAndReceive(soapServiceUrl, request);
        
        return convertToDTO(response.getServer());
    }

    public List<ServerDTO> getAllServers() {
        GetAllServersRequest request = new GetAllServersRequest();
        GetAllServersResponse response = (GetAllServersResponse) webServiceTemplate
                .marshalSendAndReceive(soapServiceUrl, request);
        
        List<ServerInfo> servers = response.getServers();
        if (servers == null || servers.isEmpty()) {
            return new ArrayList<>();
        }
        return servers.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public ServerDTO getServerById(Long id) {
        GetServerByIdRequest request = new GetServerByIdRequest();
        request.setId(id);

        GetServerByIdResponse response = (GetServerByIdResponse) webServiceTemplate
                .marshalSendAndReceive(soapServiceUrl, request);
        
        return convertToDTO(response.getServer());
    }

    public ServerDTO renameServer(Long id, String newName) {
        RenameServerRequest request = new RenameServerRequest();
        request.setId(id);
        request.setNewName(newName);

        RenameServerResponse response = (RenameServerResponse) webServiceTemplate
                .marshalSendAndReceive(soapServiceUrl, request);
        
        return convertToDTO(response.getServer());
    }

    public Boolean getServerStatus(Long id) {
        GetServerStatusRequest request = new GetServerStatusRequest();
        request.setId(id);

        GetServerStatusResponse response = (GetServerStatusResponse) webServiceTemplate
                .marshalSendAndReceive(soapServiceUrl, request);
        
        return response.getStatus();
    }

    public ServerDTO startServer(Long id) {
        StartServerRequest request = new StartServerRequest();
        request.setId(id);

        StartServerResponse response = (StartServerResponse) webServiceTemplate
                .marshalSendAndReceive(soapServiceUrl, request);
        
        return convertToDTO(response.getServer());
    }

    public ServerDTO stopServer(Long id) {
        StopServerRequest request = new StopServerRequest();
        request.setId(id);

        StopServerResponse response = (StopServerResponse) webServiceTemplate
                .marshalSendAndReceive(soapServiceUrl, request);
        
        return convertToDTO(response.getServer());
    }

    public void deleteServer(Long id) {
        DeleteServerRequest request = new DeleteServerRequest();
        request.setId(id);

        DeleteServerResponse response = (DeleteServerResponse) webServiceTemplate
                .marshalSendAndReceive(soapServiceUrl, request);
        
        if (!response.getSuccess()) {
            throw new RuntimeException(response.getMessage());
        }
    }

    private ServerDTO convertToDTO(ServerInfo serverInfo) {
        if (serverInfo == null) {
            return null;
        }
        return new ServerDTO(serverInfo.getId(), serverInfo.getName(), serverInfo.getStatus());
    }
}

