package com.ajac.utilities.infrastructure.persistence.converters;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.WritingConverter;
import org.springframework.stereotype.Component;

@Component
@WritingConverter
public class JsonNodeWriteConverter implements Converter<JsonNode, String> {

  private final ObjectMapper objectMapper = new ObjectMapper();

  @Override
  public String convert(JsonNode source) {
    try {
      return objectMapper.writeValueAsString(source);
    } catch (Exception e) {
      throw new RuntimeException("Error converting JsonNode to String", e);
    }
  }
}
