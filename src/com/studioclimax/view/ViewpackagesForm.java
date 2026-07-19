/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.studioclimax.view;

import com.studioclimax.guicomponants.PhotographyView;
import com.studioclimax.guicomponants.VideographyView;
import javax.swing.ButtonGroup;

/**
 *
 * @author Vibhath
 */
public class ViewpackagesForm extends javax.swing.JInternalFrame {

    private final PhotographyView pv = new PhotographyView();
    private final VideographyView vv = new VideographyView();
    private int type;

    public ViewpackagesForm() {
        initComponents();

        ButtonGroup typeGroup = new ButtonGroup();
        typeGroup.add(pRadio);
        typeGroup.add(vRadio);

        pRadio.setSelected(true);
        clickingRadioBtns();
    }

    private void clickingRadioBtns() {
        if (pRadio.isSelected()) {
            type = 1;
            loadTables(type);
        } else if (vRadio.isSelected()) {
            
            type = 2;
            loadTables(type);
        }
        
    }

    private void loadTables(int b) {
        // load both photography panel & videography
        if (b == 1) {
            // load videography panel  876, 124
            loadPanel.removeAll();
            loadPanel.add(pv.photogarphyPanel);
            
            loadBtnPanel.removeAll();
            loadBtnPanel.add(pv.btnPanel);

        } else if (b == 2) {
            
            loadPanel.removeAll();
            loadPanel.add(vv.videographyPanel);
            
            loadBtnPanel.removeAll();
            loadBtnPanel.add(vv.btnPanel);

        }
        loadPanel.updateUI();
        loadBtnPanel.updateUI();

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel3 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        loadPanel = new javax.swing.JPanel();
        pRadio = new javax.swing.JRadioButton();
        vRadio = new javax.swing.JRadioButton();
        loadBtnPanel = new javax.swing.JPanel();

        jLabel1.setFont(new java.awt.Font("Exo 2.0", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(204, 0, 51));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("View Packages");
        jPanel3.add(jLabel1);

        javax.swing.GroupLayout loadPanelLayout = new javax.swing.GroupLayout(loadPanel);
        loadPanel.setLayout(loadPanelLayout);
        loadPanelLayout.setHorizontalGroup(
            loadPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 865, Short.MAX_VALUE)
        );
        loadPanelLayout.setVerticalGroup(
            loadPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 577, Short.MAX_VALUE)
        );

        pRadio.setFont(new java.awt.Font("Lucida Sans Typewriter", 1, 18)); // NOI18N
        pRadio.setForeground(new java.awt.Color(204, 0, 0));
        pRadio.setText("Photography [F1]");
        pRadio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                photographyRadioActionPerformed(evt);
            }
        });

        vRadio.setFont(new java.awt.Font("Lucida Sans Typewriter", 1, 18)); // NOI18N
        vRadio.setForeground(new java.awt.Color(102, 102, 102));
        vRadio.setText("Videography [F2]");
        vRadio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                vRadioActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(pRadio)
                        .addGap(40, 40, 40)
                        .addComponent(vRadio)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(loadPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(loadBtnPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 231, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(pRadio)
                    .addComponent(vRadio))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(loadPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(loadBtnPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void vRadioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_vRadioActionPerformed
        clickingRadioBtns();
    }//GEN-LAST:event_vRadioActionPerformed

    private void photographyRadioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_photographyRadioActionPerformed
        clickingRadioBtns();
    }//GEN-LAST:event_photographyRadioActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel loadBtnPanel;
    javax.swing.JPanel loadPanel;
    private javax.swing.JRadioButton pRadio;
    private javax.swing.JRadioButton vRadio;
    // End of variables declaration//GEN-END:variables
}
