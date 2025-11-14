package com.ajac.utilities.presentation.views.components;


import jakarta.annotation.PostConstruct;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;


@Setter
@Configuration
@ConfigurationProperties(prefix = "combo-box")
public class ComboBoxManager {

  private Map<String, Integer> httpCodes;

  @Getter
  private final DefaultComboBoxModel<String> httpCodesModel = new DefaultComboBoxModel<>();

  @PostConstruct
  public void loadModels() {
    if (httpCodes != null) {
      for (Map.Entry<String, Integer> entry : httpCodes.entrySet()) {
        String key = entry.getKey();
        Integer value = entry.getValue();
        httpCodesModel.addElement(value + " - " + key);
      }
    }
  }

  public DefaultComboBoxModel<String> getCustomModel(String modelName) {

    List<String> values = Optional.ofNullable(httpCodes)

    return new DefaultComboBoxModel<>() {

      private List<String> elements;

      @Override
      public int getSize() {
        return super.getSize();
      }

      @Override
      public String getElementAt(int index) {
        return super.getElementAt(index);
      }
    }
  }

  private record ModelProperty(String key, Integer value){}
}
