package com.ajac.utilities.presentation.controllers;

import com.ajac.utilities.application.services.ApiResponseManagerService;
import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/json")
public class ApiJsonController extends BaseController{

  public ApiJsonController(ApiResponseManagerService responseService) {
    super(responseService);
  }

  @GetMapping(path = "/**")
  public Mono<ResponseEntity<JsonNode>> get(ServerWebExchange exchange) {
    return getResponse(exchange);
  }

  @PostMapping(path = "/**")
  public Mono<ResponseEntity<JsonNode>> post(ServerWebExchange exchange) {
    return getResponse(exchange);
  }

  @PatchMapping(path = "/**")
  public Mono<ResponseEntity<JsonNode>> patch(ServerWebExchange exchange) {
    return getResponse(exchange);
  }
}
