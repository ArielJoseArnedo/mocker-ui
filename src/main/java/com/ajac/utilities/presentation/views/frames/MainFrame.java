
package com.ajac.utilities.presentation.views.frames;

import com.ajac.utilities.presentation.views.panels.CryptographyPanel;
import com.ajac.utilities.presentation.views.panels.ServerMockPanel;
import com.ajac.utilities.presentation.views.uimanagers.MainUiManager;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class MainFrame extends javax.swing.JFrame {

    private final MainUiManager mainUiManager;
    private final ServerMockPanel serverMockPanel;
    private final CryptographyPanel cryptographyPanel;

    @PostConstruct
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainPanel = new javax.swing.JPanel();
        barMenu = new javax.swing.JMenuBar();
        fileMenu = new javax.swing.JMenu();
        fileMenu_Exit = new javax.swing.JMenuItem();
        actionsMenu = new javax.swing.JMenu();
        actionsMenu_ServerMocks = new javax.swing.JMenuItem();
        actionsMenu_Cryptography = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("AjacMan");

        mainPanel.setLayout(new javax.swing.BoxLayout(mainPanel, javax.swing.BoxLayout.LINE_AXIS));
        mainUiManager.initManinPanel(mainPanel);

        fileMenu.setText("File");

        fileMenu_Exit.setText("Exit");
        fileMenu_Exit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                fileMenu_ExitActionPerformed(evt);
            }
        });
        fileMenu.add(fileMenu_Exit);

        barMenu.add(fileMenu);

        actionsMenu.setText("Actions");

        actionsMenu_ServerMocks.setText("Server mocks");
        actionsMenu_ServerMocks.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                actionsMenu_ServerMocksActionPerformed(evt);
            }
        });
        actionsMenu.add(actionsMenu_ServerMocks);

        actionsMenu_Cryptography.setText("Cryptography");
        actionsMenu_Cryptography.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                actionsMenu_CryptographyActionPerformed(evt);
            }
        });
        actionsMenu.add(actionsMenu_Cryptography);

        barMenu.add(actionsMenu);

        setJMenuBar(barMenu);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(mainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 417, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(mainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 314, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void fileMenu_ExitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_fileMenu_ExitActionPerformed
        System.exit(0);        // TODO add your handling code here:
    }//GEN-LAST:event_fileMenu_ExitActionPerformed

    private void actionsMenu_ServerMocksActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_actionsMenu_ServerMocksActionPerformed
        mainUiManager.switchPanel(serverMockPanel);
    }//GEN-LAST:event_actionsMenu_ServerMocksActionPerformed

    private void actionsMenu_CryptographyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_actionsMenu_CryptographyActionPerformed
        mainUiManager.switchPanel(cryptographyPanel);
    }//GEN-LAST:event_actionsMenu_CryptographyActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenu actionsMenu;
    private javax.swing.JMenuItem actionsMenu_Cryptography;
    private javax.swing.JMenuItem actionsMenu_ServerMocks;
    private javax.swing.JMenuBar barMenu;
    private javax.swing.JMenu fileMenu;
    private javax.swing.JMenuItem fileMenu_Exit;
    private javax.swing.JPanel mainPanel;
    // End of variables declaration//GEN-END:variables
}
