package com.ajac.utilities.presentation.views.components;

import jakarta.annotation.PostConstruct;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import javax.swing.border.Border;
import java.util.HashMap;
import java.util.Map;

@Setter
@Configuration
@ConfigurationProperties(prefix = "ui")
public class BorderManager {

  private Map<String, BorderProperty> borderLines;
  private final Map<String, Border> loadesBorders = new HashMap<>();
  private final Border defaultBorder = javax.swing.BorderFactory.createEmptyBorder();

  @PostConstruct
  private void loadBorders() {
    if (borderLines != null) {
      for (Map.Entry<String, BorderProperty> entry : borderLines.entrySet()) {
        String key = entry.getKey();
        BorderProperty properties = entry.getValue();
        Border border = javax.swing.BorderFactory.createLineBorder(
            java.awt.Color.decode(properties.color()), properties.width(), properties.radios());
        loadesBorders.put(key, border);
      }
    }
  }

  public Border getBorderBy(String name) {
    return loadesBorders.getOrDefault(name, defaultBorder);
  }

  public record BorderProperty(String color, boolean radios, int width) {}
}
