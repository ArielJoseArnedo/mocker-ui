package com.ajac.utilities.infrastructure.persistence.config;

import com.ajac.utilities.infrastructure.persistence.converters.JsonNodeReadConverter;
import com.ajac.utilities.infrastructure.persistence.converters.JsonNodeWriteConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.core.convert.MongoCustomConversions;

import java.util.Arrays;

@Configuration
public class MongoConfig {

  @Bean
  public MongoCustomConversions customConversions(
      JsonNodeReadConverter jsonNodeReadConverter,
      JsonNodeWriteConverter jsonNodeWriteConverter) {
    return new MongoCustomConversions(Arrays.asList(
        jsonNodeReadConverter,
        jsonNodeWriteConverter
    ));
  }
}

