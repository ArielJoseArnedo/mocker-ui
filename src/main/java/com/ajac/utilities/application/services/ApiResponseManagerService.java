package com.ajac.utilities.application.services;

import com.ajac.utilities.application.ports.PathInformationRepository;
import com.ajac.utilities.domain.apis.PathInformation;
import com.ajac.utilities.domain.apis.Request;
import com.ajac.utilities.domain.apis.Response;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class ApiResponseManagerService {

  private final PathInformationRepository pathInformationRepository;
  private final ObjectMapper objectMapper = new ObjectMapper();

  public Mono<ResponseEntity<JsonNode>> getResponse(String method, String path) {
    return pathInformationRepository.findByMethodAndPath(method, path)
      .map(this::validate)
      .map(response -> {
        final var httpHeaders = new org.springframework.http.HttpHeaders();
        httpHeaders.add("Content-Type", "application/json");

        // Si el body es un JsonNode de tipo texto (String), necesitamos parsearlo
        JsonNode body = response.getBody();
        if (body != null && body.isTextual()) {
          try {
            // El body está almacenado como String, lo parseamos a JsonNode real
            body = objectMapper.readTree(body.asText());
          } catch (Exception e) {
            // Si falla el parseo, devolvemos el body como está
          }
        }

        return ResponseEntity.status(response.getStatusCode())
          .headers(httpHeaders)
          .body(body);
      })
      .switchIfEmpty(Mono.just(ResponseEntity.badRequest().build()));
  }

  public Mono<ResponseEntity<String>> getResponseString(String method, String path) {
    return Mono.empty();
  }

  private Response validate(PathInformation pathInformation) {
    return pathInformation.getResponses().getFirst();
  }
}
