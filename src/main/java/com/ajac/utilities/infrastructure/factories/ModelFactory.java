package com.ajac.utilities.infrastructure.factories;

import com.ajac.utilities.domain.apis.Request;
import com.ajac.utilities.domain.apis.Response;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ModelFactory {

  private final ObjectMapper objectMapper;

  public Request createRequest(
    String method,
    String path
  ) {
    return Request.builder()
      .method(method)
      .path(path)
      .build();
  }

  public Response createResponse(
    int status,
    String body
  ) {

    return Response.builder()
      .statusCode(status)
      .body(convertToJsonNode(body))
      .build();
  }

  @SneakyThrows
  private JsonNode convertToJsonNode(String body) {
    return objectMapper.convertValue(body, JsonNode.class);
  }
}
