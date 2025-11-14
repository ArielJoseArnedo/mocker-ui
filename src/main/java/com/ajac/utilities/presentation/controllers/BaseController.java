package com.ajac.utilities.presentation.controllers;

import com.ajac.utilities.application.services.ApiResponseManagerService;
import com.fasterxml.jackson.databind.JsonNode;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.nio.charset.StandardCharsets;

@Slf4j
@RequiredArgsConstructor
public abstract class BaseController {

  protected final ApiResponseManagerService responseService;

  protected Mono<ResponseEntity<JsonNode>> getResponse(ServerWebExchange exchange) {

    final String method = exchange.getRequest().getMethod().name();
    final String path = exchange.getRequest().getPath().pathWithinApplication().value();

    return Mono.from(exchange.getRequest().getBody()).flatMap(dataBuffer -> {
      byte[] bodyRequest = new byte[dataBuffer.readableByteCount()];
      dataBuffer.read(bodyRequest);
      String payloadRequestBody = new String(bodyRequest, StandardCharsets.UTF_8);
      log.info("Peticion: {}", payloadRequestBody);
      return responseService.getResponse(method, path);
    }).switchIfEmpty(responseService.getResponse(method, path));
  }

  protected Mono<ResponseEntity<String>> getResponseText(ServerWebExchange exchange) {

    final String method = exchange.getRequest().getMethod().name();
    final String path = exchange.getRequest().getPath().pathWithinApplication().value();
    return Mono.from(exchange.getRequest().getBody()).flatMap(dataBuffer -> {
      byte[] bodyRequest = new byte[dataBuffer.readableByteCount()];
      dataBuffer.read(bodyRequest);
      String payloadRequestBody = new String(bodyRequest, StandardCharsets.UTF_8);
      log.info("Peticion: {}", payloadRequestBody);
      return responseService.getResponseString(method, path);
    }).switchIfEmpty(responseService.getResponseString(method, path));
  }
}
