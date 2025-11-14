package com.ajac.utilities.presentation.views.uimanagers;

import org.springframework.stereotype.Component;

import javax.swing.*;

@Component
public class MainUiManager {

  private JPanel mainPanel;

  public void initManinPanel(JPanel mainPanel) {
    this.mainPanel = mainPanel;
  }

  public void switchPanel(JPanel panel) {
    mainPanel.removeAll();
    mainPanel.add(panel);
    mainPanel.revalidate();
    mainPanel.repaint();
  }
}
