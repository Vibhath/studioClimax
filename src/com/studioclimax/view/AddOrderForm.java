/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.studioclimax.view;

import com.studioclimax.IDGenerator;
import com.studioclimax.guicomponants.TableOrderFrom;
import com.studioclimax.guicomponants.VideoTableFrom;
import java.io.IOException;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.ButtonGroup;

public class AddOrderForm extends javax.swing.JInternalFrame  {

    private final TableOrderFrom tableOrder;

    private final VideoTableFrom vtf;

    private int type;


    public AddOrderForm() {

        initComponents();
        
        tableOrder = new TableOrderFrom();

        vtf = new VideoTableFrom();

        ButtonGroup typeGroup = new ButtonGroup();
        typeGroup.add(videographyRadio);
        typeGroup.add(photographyRadio);
        typeGroup.add(bothRadio);

        photographyRadio.setSelected(true);
        clickingRadioBtns();

        loadLastId();

    }

    public static void loadLastId() {

        try {
            String nextid = IDGenerator.getNextid("O", "orders", "orderId");
            lblInvoice.setText(nextid);
        } catch (ClassNotFoundException ex) {

            Logger.getLogger(AddOrderForm.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(AddOrderForm.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(AddOrderForm.class.getName()).log(Level.SEVERE, null, ex);
        }

    }

    private void clickingRadioBtns() {
        if (photographyRadio.isSelected()) {
            TableOrderFrom.extraItemChechBox.setEnabled(true); 
            type = 1;
            loadTables(type);
        } else if (bothRadio.isSelected()) {
            TableOrderFrom.extraItemChechBox.setEnabled(false); 
            type = 3;
            loadTables(type);
        } else if (videographyRadio.isSelected()) {
            type = 2;
            loadTables(type);
        }
    }

    private void loadTables(int b) {
        // load both photography panel & videography
        if (b == 3) {
            // load videography panel  876, 124
            videoLoadPanel.removeAll();
            videoLoadPanel.add(vtf.videographyPanel);

            // load photography Panel                     
            commonLoadPanel.removeAll();
            commonLoadPanel.add(tableOrder.photogarphyPanel);

            //load both video & photo amount panel
            loadAmountPanel.removeAll();
            loadAmountPanel.add(tableOrder.photoVideoAmountPanel);                  //tables.photoVideoAmountPanel

            //laod both video & photo Button Panel
            loadPVBtnPanel.removeAll();
            loadPVBtnPanel.add(tableOrder.photoVideoBtnPanel);                           //tables.photoVideoBtnPanel

        } else if (b == 1) {
            //load photography panel
            commonLoadPanel.removeAll();
            commonLoadPanel.add(tableOrder.photogarphyPanel);    //tables.photographyPanel

            //load button  panel
            videoLoadPanel.removeAll();
            videoLoadPanel.setSize(tableOrder.btnPanel.getWidth(), videoLoadPanel.getWidth());
            videoLoadPanel.add(tableOrder.btnPanel);           //tables.btnPanel

            //load amount panel
            loadAmountPanel.removeAll();
            loadAmountPanel.add(tableOrder.amountPanel);                  //tables.amountPanel

            loadPVBtnPanel.removeAll();
        } else if (b == 2) {
            //load videography panel
            commonLoadPanel.removeAll();
            commonLoadPanel.add(vtf.videographyPanel);                          //tables.videographyPanel

            // load button panel
            videoLoadPanel.removeAll();
            videoLoadPanel.setSize(tableOrder.btnPanel.getWidth(), videoLoadPanel.getWidth());
            videoLoadPanel.add(vtf.btnPanel);                       //tables.btnPanel

            // load amount panel
            loadAmountPanel.removeAll();
            loadAmountPanel.add(vtf.amountPanel);                          //tables.amountPanel

            loadPVBtnPanel.removeAll();
        }

        videoLoadPanel.updateUI();
        commonLoadPanel.updateUI();
        loadAmountPanel.updateUI();
        loadPVBtnPanel.updateUI();

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        componentPanel = new javax.swing.JPanel();
        addCustomerDetailBtn = new javax.swing.JButton();
        commonLoadPanel = new javax.swing.JPanel();
        loadAmountPanel = new javax.swing.JPanel();
        photographyRadio = new javax.swing.JRadioButton();
        videographyRadio = new javax.swing.JRadioButton();
        bothRadio = new javax.swing.JRadioButton();
        loadPVBtnPanel = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        lblInvoice = new javax.swing.JLabel();
        lblTime1 = new javax.swing.JLabel();
        timeLabel1 = new javax.swing.JLabel();
        invoiceLabel1 = new javax.swing.JLabel();
        invoiceDateLabel1 = new javax.swing.JLabel();
        lblDate1 = new javax.swing.JLabel();
        videoLoadPanel = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();

        setResizable(true);
        setName("orderframe"); // NOI18N
        setPreferredSize(new java.awt.Dimension(1127, 670));

        addCustomerDetailBtn.setText("Add Customer Details");
        addCustomerDetailBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addCustomerDetailBtnActionPerformed(evt);
            }
        });

        commonLoadPanel.setMinimumSize(new java.awt.Dimension(83, 33));

        photographyRadio.setFont(new java.awt.Font("Lucida Sans Typewriter", 1, 18)); // NOI18N
        photographyRadio.setForeground(new java.awt.Color(204, 0, 0));
        photographyRadio.setText("Photography [F1]");
        photographyRadio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                photographyRadioActionPerformed(evt);
            }
        });

        videographyRadio.setFont(new java.awt.Font("Lucida Sans Typewriter", 1, 18)); // NOI18N
        videographyRadio.setForeground(new java.awt.Color(102, 102, 102));
        videographyRadio.setText("Videography [F2]");
        videographyRadio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                videographyRadioActionPerformed(evt);
            }
        });

        bothRadio.setFont(new java.awt.Font("Lucida Sans Typewriter", 1, 18)); // NOI18N
        bothRadio.setText("Both [F3]");
        bothRadio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bothRadioActionPerformed(evt);
            }
        });

        lblInvoice.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblInvoice.setText("jLabel2");

        lblTime1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblTime1.setText("00");

        timeLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        timeLabel1.setText("Time");

        invoiceLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        invoiceLabel1.setText("Invoice #");

        invoiceDateLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        invoiceDateLabel1.setText("Invoice Date");

        lblDate1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblDate1.setText("00");

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(invoiceLabel1)
                    .addComponent(invoiceDateLabel1)
                    .addComponent(timeLabel1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblInvoice)
                    .addComponent(lblDate1)
                    .addComponent(lblTime1))
                .addContainerGap())
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(invoiceLabel1)
                    .addComponent(lblInvoice))
                .addGap(18, 18, 18)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(invoiceDateLabel1)
                    .addComponent(lblDate1))
                .addGap(18, 18, 18)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(timeLabel1)
                    .addComponent(lblTime1))
                .addContainerGap())
        );

        javax.swing.GroupLayout componentPanelLayout = new javax.swing.GroupLayout(componentPanel);
        componentPanel.setLayout(componentPanelLayout);
        componentPanelLayout.setHorizontalGroup(
            componentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(componentPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(componentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(componentPanelLayout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addComponent(photographyRadio)
                        .addGap(40, 40, 40)
                        .addComponent(videographyRadio)
                        .addGap(37, 37, 37)
                        .addComponent(bothRadio)
                        .addGap(34, 34, 34)
                        .addComponent(addCustomerDetailBtn)
                        .addGap(32, 32, 32)
                        .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(componentPanelLayout.createSequentialGroup()
                        .addGroup(componentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(videoLoadPanel, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 764, Short.MAX_VALUE)
                            .addComponent(commonLoadPanel, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(componentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(loadAmountPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 223, Short.MAX_VALUE)
                            .addComponent(loadPVBtnPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addGap(4, 4, 4))
        );
        componentPanelLayout.setVerticalGroup(
            componentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, componentPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(componentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(componentPanelLayout.createSequentialGroup()
                        .addGroup(componentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(photographyRadio)
                            .addComponent(videographyRadio)
                            .addComponent(bothRadio)
                            .addComponent(addCustomerDetailBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(commonLoadPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(componentPanelLayout.createSequentialGroup()
                        .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(284, 284, 284)
                        .addComponent(loadAmountPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 230, Short.MAX_VALUE)
                        .addGap(8, 8, 8)))
                .addGap(0, 0, 0)
                .addGroup(componentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(componentPanelLayout.createSequentialGroup()
                        .addComponent(videoLoadPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 121, Short.MAX_VALUE)
                        .addContainerGap())
                    .addComponent(loadPVBtnPanel, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );

        jScrollPane1.setViewportView(componentPanel);

        jLabel1.setFont(new java.awt.Font("Exo 2.0", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(204, 0, 51));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Add Photography/Videography Order");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(328, 328, 328))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(jLabel1))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 1013, Short.MAX_VALUE)
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 736, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void addCustomerDetailBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addCustomerDetailBtnActionPerformed
        new AddCustomerDetails(null, true).setVisible(true);
    }//GEN-LAST:event_addCustomerDetailBtnActionPerformed

    private void photographyRadioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_photographyRadioActionPerformed
        clickingRadioBtns();
    }//GEN-LAST:event_photographyRadioActionPerformed

    private void videographyRadioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_videographyRadioActionPerformed
        clickingRadioBtns();
    }//GEN-LAST:event_videographyRadioActionPerformed

    private void bothRadioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bothRadioActionPerformed
        clickingRadioBtns();
        
    }//GEN-LAST:event_bothRadioActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton addCustomerDetailBtn;
    public static javax.swing.JRadioButton bothRadio;
    private javax.swing.JPanel commonLoadPanel;
    private javax.swing.JPanel componentPanel;
    private javax.swing.JLabel invoiceDateLabel1;
    private javax.swing.JLabel invoiceLabel1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblDate1;
    public static javax.swing.JLabel lblInvoice;
    private javax.swing.JLabel lblTime1;
    private javax.swing.JPanel loadAmountPanel;
    private javax.swing.JPanel loadPVBtnPanel;
    public static javax.swing.JRadioButton photographyRadio;
    private javax.swing.JLabel timeLabel1;
    private javax.swing.JPanel videoLoadPanel;
    public static javax.swing.JRadioButton videographyRadio;
    // End of variables declaration//GEN-END:variables

    
}
