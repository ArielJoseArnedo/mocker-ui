package com.ajac.utilities.presentation.controllers;

import com.ajac.utilities.application.services.ApiResponseManagerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/text")
public class ApiTextController extends BaseController {

  @Autowired
  public ApiTextController(ApiResponseManagerService responseService) {
    super(responseService);
  }

  @PostMapping(path = "/**")
  public Mono<ResponseEntity<String>> post(ServerWebExchange exchange) {
    return getResponseText(exchange);
  }
}
