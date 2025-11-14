/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.ajac.utilities.presentation.views.panels;

import com.ajac.utilities.application.services.ApiRequestManagerService;
import com.ajac.utilities.domain.apis.Request;
import com.ajac.utilities.domain.apis.Response;
import com.ajac.utilities.infrastructure.factories.ModelFactory;
import com.ajac.utilities.presentation.views.components.BorderManager;
import com.ajac.utilities.presentation.views.components.ComboBoxManager;
import com.ajac.utilities.presentation.views.components.FontManager;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import javax.swing.*;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;

@Component
@RequiredArgsConstructor
public class ServerMockPanel extends javax.swing.JPanel {

    private final FontManager fontManager;
    private final BorderManager borderManager;
    private final ComboBoxManager comboBoxManager;
    private final ModelFactory modelFactory;
    private final ApiRequestManagerService apiRequestManagerService;

    @PostConstruct
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        typeApiButtonGroup = new javax.swing.ButtonGroup();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        createTabbedPanel = new javax.swing.JPanel();
        insertRequestPanel = new javax.swing.JPanel();
        insertPathTextField = new javax.swing.JTextField();
        insertMethodComboBox = new javax.swing.JComboBox<>();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        insertResponsePanel = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        inserResponseTextArea = new javax.swing.JTextArea();
        insertHttpStatusComboBox = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        jsonRadioButton = new javax.swing.JRadioButton();
        textRadioButton = new javax.swing.JRadioButton();
        jLabel4 = new javax.swing.JLabel();
        buttonCreate = new javax.swing.JButton();
        listApiTabbledPanel = new javax.swing.JPanel();

        insertRequestPanel.setBackground(new java.awt.Color(255, 255, 255));
        insertRequestPanel.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 204, 255)), "Request"));

        insertPathTextField.setFont(fontManager.getFontBy("text-field")
        );
        insertPathTextField.setBorder(borderManager.getBorderBy("text-field-main-line")
        );

        insertMethodComboBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "POST", "GET", "PUT" }));

        jLabel1.setText("Path");

        jLabel2.setText("Method");

        javax.swing.GroupLayout insertRequestPanelLayout = new javax.swing.GroupLayout(insertRequestPanel);
        insertRequestPanel.setLayout(insertRequestPanelLayout);
        insertRequestPanelLayout.setHorizontalGroup(
            insertRequestPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(insertRequestPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(insertRequestPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, 714, Short.MAX_VALUE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(insertMethodComboBox, javax.swing.GroupLayout.Alignment.LEADING, 0, 714, Short.MAX_VALUE)
                    .addComponent(insertPathTextField, javax.swing.GroupLayout.Alignment.LEADING))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        insertRequestPanelLayout.setVerticalGroup(
            insertRequestPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(insertRequestPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(insertPathTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel2)
                .addGap(5, 5, 5)
                .addComponent(insertMethodComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        insertResponsePanel.setBackground(new java.awt.Color(255, 255, 255));
        insertResponsePanel.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 204, 255)), "Response"));

        inserResponseTextArea.setColumns(20);
        inserResponseTextArea.setRows(5);
        jScrollPane1.setViewportView(inserResponseTextArea);

        insertHttpStatusComboBox.setModel(comboBoxManager.getHttpCodesModel());
        insertHttpStatusComboBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                insertHttpStatusComboBoxActionPerformed(evt);
            }
        });

        jLabel3.setText("Http status");

        jsonRadioButton.setSelected(true);
        jsonRadioButton.setText("Json");
        jsonRadioButton.setActionCommand("JSON");
        typeApiButtonGroup.add(jsonRadioButton);

        textRadioButton.setText("Text");
        textRadioButton.setActionCommand("TEXT");
        typeApiButtonGroup.add(textRadioButton);

        jLabel4.setText("Type Response");

        javax.swing.GroupLayout insertResponsePanelLayout = new javax.swing.GroupLayout(insertResponsePanel);
        insertResponsePanel.setLayout(insertResponsePanelLayout);
        insertResponsePanelLayout.setHorizontalGroup(
            insertResponsePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(insertResponsePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(insertResponsePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 740, Short.MAX_VALUE)
                    .addGroup(insertResponsePanelLayout.createSequentialGroup()
                        .addGroup(insertResponsePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(insertHttpStatusComboBox, 0, 265, Short.MAX_VALUE)
                            .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(18, 18, 18)
                        .addGroup(insertResponsePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(insertResponsePanelLayout.createSequentialGroup()
                                .addComponent(jsonRadioButton, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(textRadioButton, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        insertResponsePanelLayout.setVerticalGroup(
            insertResponsePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, insertResponsePanelLayout.createSequentialGroup()
                .addGap(8, 8, 8)
                .addGroup(insertResponsePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jLabel4))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(insertResponsePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(insertHttpStatusComboBox, javax.swing.GroupLayout.DEFAULT_SIZE, 36, Short.MAX_VALUE)
                    .addComponent(jsonRadioButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(textRadioButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 634, Short.MAX_VALUE)
                .addContainerGap())
        );

        buttonCreate.setFont(fontManager.getFontBy("button-main")
        );
        buttonCreate.setText("Create");
        buttonCreate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                buttonCreateActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout createTabbedPanelLayout = new javax.swing.GroupLayout(createTabbedPanel);
        createTabbedPanel.setLayout(createTabbedPanelLayout);
        createTabbedPanelLayout.setHorizontalGroup(
            createTabbedPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, createTabbedPanelLayout.createSequentialGroup()
                .addGroup(createTabbedPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(createTabbedPanelLayout.createSequentialGroup()
                        .addComponent(insertRequestPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(insertResponsePanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(createTabbedPanelLayout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(buttonCreate, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(16, 16, 16))
        );
        createTabbedPanelLayout.setVerticalGroup(
            createTabbedPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(createTabbedPanelLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(createTabbedPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(insertRequestPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(insertResponsePanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(buttonCreate, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        jTabbedPane1.addTab("Create mock", createTabbedPanel);

        javax.swing.GroupLayout listApiTabbledPanelLayout = new javax.swing.GroupLayout(listApiTabbledPanel);
        listApiTabbledPanel.setLayout(listApiTabbledPanelLayout);
        listApiTabbledPanelLayout.setHorizontalGroup(
            listApiTabbledPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1526, Short.MAX_VALUE)
        );
        listApiTabbledPanelLayout.setVerticalGroup(
            listApiTabbledPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 811, Short.MAX_VALUE)
        );

        jTabbedPane1.addTab("List mocks", listApiTabbledPanel);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jTabbedPane1))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jTabbedPane1, javax.swing.GroupLayout.Alignment.TRAILING)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void insertHttpStatusComboBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_insertHttpStatusComboBoxActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_insertHttpStatusComboBoxActionPerformed

    private void buttonCreateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buttonCreateActionPerformed
        final String path = insertPathTextField.getText();
        final String method = Optional.ofNullable(insertMethodComboBox.getModel().getSelectedItem())
          .map(Object::toString)
          .map(String::toUpperCase)
          .orElse(null);
        final String actionCommand = typeApiButtonGroup.getSelection().getActionCommand();

        String pathBase = switch (actionCommand) {
            case "JSON" -> "/api/json";
            case "TEXT" -> "/api/text";
            default -> "";
        };


        final Request request = modelFactory.createRequest(method, pathBase.concat(path));

        final Integer statusCode = Optional.ofNullable(insertHttpStatusComboBox.getSelectedItem())
          .map(Object::toString)
          .map(s -> s.split(" - "))
          .map(Stream::of)
          .flatMap(Stream::findFirst)
          .map(Integer::parseInt)
          .orElse(0);
        final String body = inserResponseTextArea.getText();

        final Response response = modelFactory.createResponse(statusCode, body);

        apiRequestManagerService.save(request, response)
          .subscribe(v -> JOptionPane.showMessageDialog(this, "Successfully created mock response!"));
    }//GEN-LAST:event_buttonCreateActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton buttonCreate;
    private javax.swing.JPanel createTabbedPanel;
    private javax.swing.JTextArea inserResponseTextArea;
    private javax.swing.JComboBox<String> insertHttpStatusComboBox;
    private javax.swing.JComboBox<String> insertMethodComboBox;
    private javax.swing.JTextField insertPathTextField;
    private javax.swing.JPanel insertRequestPanel;
    private javax.swing.JPanel insertResponsePanel;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JRadioButton jsonRadioButton;
    private javax.swing.JPanel listApiTabbledPanel;
    private javax.swing.JRadioButton textRadioButton;
    private javax.swing.ButtonGroup typeApiButtonGroup;
    // End of variables declaration//GEN-END:variables
}
