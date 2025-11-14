package com.ajac.utilities.infrastructure.persistence.converters;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.ReadingConverter;
import org.springframework.stereotype.Component;

@Component
@ReadingConverter
public class JsonNodeReadConverter implements Converter<String, JsonNode> {

  private final ObjectMapper objectMapper = new ObjectMapper();

  @Override
  public JsonNode convert(String source) {
    try {
      return objectMapper.readTree(source);
    } catch (Exception e) {
      throw new RuntimeException("Error converting String to JsonNode", e);
    }
  }
}
