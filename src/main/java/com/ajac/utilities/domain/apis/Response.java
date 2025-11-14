package com.ajac.utilities.domain.apis;


import com.fasterxml.jackson.databind.JsonNode;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.Map;


@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Response {
  private Integer statusCode;
  private Map<String, String> headers;
  private JsonNode body;
}
