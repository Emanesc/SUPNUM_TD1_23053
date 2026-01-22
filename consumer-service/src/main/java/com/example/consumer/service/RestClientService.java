package com.example.consumer.service;

import com.example.consumer.dto.ServerDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.List;

@Service
public class RestClientService {

    private final WebClient webClient;
    private final String baseUrl;

    public RestClientService(@Value("${middle.service.url}") String baseUrl) {
        this.baseUrl = baseUrl;
        this.webClient = WebClient.builder()
                .baseUrl(baseUrl)
                .build();
    }

    public ServerDTO createServer(ServerDTO serverDTO) {
        return webClient.post()
                .bodyValue(serverDTO)
                .retrieve()
                .bodyToMono(ServerDTO.class)
                .block();
    }

    public List<ServerDTO> getAllServers() {
        return webClient.get()
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<List<ServerDTO>>() {})
                .block();
    }

    public ServerDTO getServerById(Long id) {
        return webClient.get()
                .uri("/{id}", id)
                .retrieve()
                .bodyToMono(ServerDTO.class)
                .block();
    }

    public ServerDTO renameServer(Long id, String newName) {
        return webClient.put()
                .uri("/{id}/rename?newName={newName}", id, newName)
                .retrieve()
                .bodyToMono(ServerDTO.class)
                .block();
    }

    public Boolean getServerStatus(Long id) {
        return webClient.get()
                .uri("/{id}/status", id)
                .retrieve()
                .bodyToMono(Boolean.class)
                .block();
    }

    public ServerDTO startServer(Long id) {
        return webClient.put()
                .uri("/{id}/start", id)
                .retrieve()
                .bodyToMono(ServerDTO.class)
                .block();
    }

    public ServerDTO stopServer(Long id) {
        return webClient.put()
                .uri("/{id}/stop", id)
                .retrieve()
                .bodyToMono(ServerDTO.class)
                .block();
    }

    public void deleteServer(Long id) {
        webClient.delete()
                .uri("/{id}", id)
                .retrieve()
                .toBodilessEntity()
                .block();
    }
}

