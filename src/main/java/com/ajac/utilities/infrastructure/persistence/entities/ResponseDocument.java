package com.ajac.utilities.infrastructure.persistence.entities;

import com.fasterxml.jackson.databind.JsonNode;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Map;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "responses")
public class ResponseDocument {

  @Id
  private String id;

  private Integer statusCode;

  private Map<String, String> headers;

  private JsonNode body;

  private String requestId;
}
