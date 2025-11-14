package com.ajac.utilities.presentation.views.components;

import jakarta.annotation.PostConstruct;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.awt.*;
import java.util.HashMap;
import java.util.Map;

@Setter
@Configuration
@ConfigurationProperties(prefix = "ui")
public class FontManager {

  private Map<String, FontProperties> fonts;
  private final Map<String, Font> loadedFonts = new HashMap<>();
  private final Font defaultFont = new Font("Veldana", Font.PLAIN, 12);

  @PostConstruct
  private void loadFonts() {
    if (fonts != null) {
      for (Map.Entry<String, FontProperties> entry : fonts.entrySet()) {
        String key = entry.getKey();
        FontProperties properties = entry.getValue();
        Font font = new Font(properties.name(), properties.style, properties.size());
        loadedFonts.put(key, font);
      }
    }
  }

  public Font getFontBy(String name) {
    return loadedFonts.getOrDefault(name, defaultFont);
  }

  public record FontProperties(String name, int style, int size) {}
}
