/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.studioclimax.view;

import com.studioclimax.guicomponants.UpdateVideoTableFrom;
import com.studioclimax.guicomponants.UpdateTableOrderFrom;
import com.studioclimax.AutoCompleteCombo;
import com.studioclimax.controller.OrderController;
import com.studioclimax.model.Customer;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.ButtonGroup;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

/**
 *
 * @author Vibhath
 */
public class UpdateOrderForm extends javax.swing.JInternalFrame {

    private final UpdateTableOrderFrom tableOrder = new UpdateTableOrderFrom();

    private final UpdateVideoTableFrom vtf = new UpdateVideoTableFrom();

    private int type;
    public static String orderType;
    private final JTextField orderTxt;

    public static HashMap<String, String> orderMap;

    public UpdateOrderForm() {

        initComponents();

        ButtonGroup typeGroup = new ButtonGroup();
        typeGroup.add(videographyRadio);
        typeGroup.add(photographyRadio);
        typeGroup.add(bothRadio);

        orderTxt = (JTextField) orderCombo.getEditor().getEditorComponent();

        photographyRadio.setSelected(true);

        loadOrdersIntoCombo();

        orderTxt.addKeyListener(new KeyAdapter() {

            @Override
            public void keyReleased(KeyEvent e) {
                super.keyReleased(e);
                if (e.getKeyCode() == e.VK_ENTER && (!orderTxt.getText().trim().isEmpty())) { // && (!itemCategoryTxt.getText().trim().isEmpty())
                    String text = orderTxt.getText();
                    String id = null;
                    if (text.contains("-")) {
                        String[] split = text.split("-");
                        if (split.length >= 1) {
                            id = split[1];
                        }
                    }

                    //String id = orderMap.get(text);
                    orderIdLbl.setText(id);
                    if (id != null) {
                        CheckOrderType(id);

                        if (photographyRadio.isSelected()) {
                            tableOrder.loadOrderData(id);
                        } else if (videographyRadio.isSelected()) {
                            vtf.loadOrderData(id);

                        } else if (bothRadio.isSelected()) {
                            tableOrder.loadVPAllOrderDate(id);

                        }
                    } else {
                        JOptionPane.showMessageDialog(UpdateOrderForm.this, "No Such a Result Found..", "Warring", JOptionPane.WARNING_MESSAGE);

                    }
                    addCustomerDetailBtn.setEnabled(true);
                } else {
                    addCustomerDetailBtn.setEnabled(false);
                }
            }

        });

        clickingRadioBtns();

    }

    public static void loadOrdersIntoCombo() {
        orderCombo.removeAllItems();
        try {
            ArrayList<Customer> orderList = OrderController.getOrder();
            for (Customer c : orderList) {
                orderCombo.addItem(c.getCustomerName() + "-" + c.getCustomerId() + "-" + c.getContactNo1());

            }
        } catch (ClassNotFoundException ex) {

            Logger.getLogger(UpdateOrderForm.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(UpdateOrderForm.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public static void loadAllOrdersIntoCombo() {

        try {
            ArrayList<Customer> orderList = OrderController.getAllOrders();
            for (Customer c : orderList) {
                orderCombo.addItem(c.getCustomerName() + "-" + c.getCustomerId());

            }
        } catch (ClassNotFoundException ex) {

            Logger.getLogger(UpdateOrderForm.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(UpdateOrderForm.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private void CheckOrderType(String id) {
        try {
            String type = OrderController.CheckOrderTypeC(id);
            if (type != null) {
                if (type.equals("Photo")) {
                    photographyRadio.doClick();
                    videographyRadio.setEnabled(false);
                    UpdateTableOrderFrom.extraItemChechBox.setEnabled(true);
                    orderType = "p";
                } else if (type.equals("Video")) {
                    videographyRadio.doClick();
                    photographyRadio.setEnabled(false);
                    orderType = "v";
                } else {
                    bothRadio.doClick();
                    UpdateTableOrderFrom.extraItemChechBox.setEnabled(false);
                    orderType = "b";
                }
            } else {
                JOptionPane.showMessageDialog(UpdateOrderForm.this, "No Such a Result Found..", "Warring", JOptionPane.WARNING_MESSAGE);
            }

        } catch (ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(UpdateOrderForm.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(UpdateOrderForm.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private void clickingRadioBtns() {
        if (photographyRadio.isSelected()) {
            type = 1;
            loadTables(type);
        } else if (bothRadio.isSelected()) {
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
            loadPVBtnPanel.add(tableOrder.updatePhotoVideoBtnPanel);                           //tables.photoVideoBtnPanel

        } else if (b == 1) {
            //load photography panel
            commonLoadPanel.removeAll();
            commonLoadPanel.add(tableOrder.photogarphyPanel);    //tables.photographyPanel

            //load button  panel
            videoLoadPanel.removeAll();
            videoLoadPanel.setSize(tableOrder.updateBtnPanel.getWidth(), videoLoadPanel.getWidth());
            videoLoadPanel.add(tableOrder.updateBtnPanel);           //tables.btnPanel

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
            videoLoadPanel.setSize(tableOrder.updateBtnPanel.getWidth(), videoLoadPanel.getWidth());
            videoLoadPanel.add(vtf.updateBtnPanel);                       //tables.btnPanel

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
        videoLoadPanel = new javax.swing.JPanel();
        loadAmountPanel = new javax.swing.JPanel();
        photographyRadio = new javax.swing.JRadioButton();
        videographyRadio = new javax.swing.JRadioButton();
        bothRadio = new javax.swing.JRadioButton();
        loadPVBtnPanel = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        orderCombo = new AutoCompleteCombo();
        jPanel6 = new javax.swing.JPanel();
        lblInvoice = new javax.swing.JLabel();
        lblTime1 = new javax.swing.JLabel();
        timeLabel1 = new javax.swing.JLabel();
        invoiceLabel1 = new javax.swing.JLabel();
        invoiceDateLabel1 = new javax.swing.JLabel();
        lblDate1 = new javax.swing.JLabel();
        orderIdLbl = new javax.swing.JLabel();
        personComboIns = new javax.swing.JComboBox();
        orderCheckBox = new javax.swing.JCheckBox();
        jPanel3 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();

        setName("orderframe"); // NOI18N
        setPreferredSize(new java.awt.Dimension(1127, 670));

        addCustomerDetailBtn.setText("Update Customer Details");
        addCustomerDetailBtn.setEnabled(false);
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

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel4.setText("Select  Order :");

        orderCombo.setEditable(true);
        orderCombo.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N

        lblInvoice.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblInvoice.setText("jLabel2");

        lblTime1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblTime1.setText("00");

        timeLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        timeLabel1.setText("Time");

        invoiceLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        invoiceLabel1.setText("Invoice #");

        invoiceDateLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        invoiceDateLabel1.setText("Invoice Date");

        lblDate1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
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

        orderIdLbl.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        orderIdLbl.setText("0");

        personComboIns.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        personComboIns.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Mr", "Ms", "Mrs", "Miss" }));

        orderCheckBox.setFont(new java.awt.Font("Meiryo UI", 1, 12)); // NOI18N
        orderCheckBox.setForeground(new java.awt.Color(204, 0, 51));
        orderCheckBox.setText("All");
        orderCheckBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                orderCheckBoxActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout componentPanelLayout = new javax.swing.GroupLayout(componentPanel);
        componentPanel.setLayout(componentPanelLayout);
        componentPanelLayout.setHorizontalGroup(
            componentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(componentPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(componentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(commonLoadPanel, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 771, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, componentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(componentPanelLayout.createSequentialGroup()
                            .addComponent(photographyRadio)
                            .addGap(40, 40, 40)
                            .addComponent(videographyRadio)
                            .addGap(37, 37, 37)
                            .addComponent(bothRadio)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(addCustomerDetailBtn))
                        .addGroup(componentPanelLayout.createSequentialGroup()
                            .addComponent(orderCheckBox, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(jLabel4)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(personComboIns, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(orderCombo, javax.swing.GroupLayout.PREFERRED_SIZE, 440, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(orderIdLbl, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(videoLoadPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(componentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(componentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(loadAmountPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 197, Short.MAX_VALUE)
                        .addComponent(loadPVBtnPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(3, 3, 3))
        );
        componentPanelLayout.setVerticalGroup(
            componentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(componentPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(componentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(componentPanelLayout.createSequentialGroup()
                        .addComponent(jPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(324, 324, 324)
                        .addComponent(loadAmountPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 224, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(loadPVBtnPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(componentPanelLayout.createSequentialGroup()
                        .addGroup(componentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(orderCombo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(orderIdLbl, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(personComboIns, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(orderCheckBox, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(componentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(photographyRadio)
                            .addComponent(videographyRadio)
                            .addComponent(bothRadio)
                            .addComponent(addCustomerDetailBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(commonLoadPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 571, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(videoLoadPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap())
        );

        jScrollPane1.setViewportView(componentPanel);

        jLabel1.setFont(new java.awt.Font("Exo 2.0", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(204, 0, 51));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Update Photography/Videography Order");
        jPanel3.add(jLabel1);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING)
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 589, Short.MAX_VALUE)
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
        new UpdateCustomerDetails(null, true).setVisible(true);
    }//GEN-LAST:event_addCustomerDetailBtnActionPerformed

    private void photographyRadioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_photographyRadioActionPerformed
        clickingRadioBtns();
    }//GEN-LAST:event_photographyRadioActionPerformed

    private void videographyRadioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_videographyRadioActionPerformed
        clickingRadioBtns();
    }//GEN-LAST:event_videographyRadioActionPerformed

    private void bothRadioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bothRadioActionPerformed
        clickingRadioBtns();
        if (orderType != null) {
            if (orderType.equals("p")) {
                UpdateTableOrderFrom.photoAmountTxt.setText(UpdateTableOrderFrom.totalAmountTxt.getText());
                UpdateTableOrderFrom.allAdvanceTxt.setText(UpdateTableOrderFrom.advanceTxt.getText());
            } else if (orderType.equals("v")) {
                UpdateTableOrderFrom.videoAmountTxt.setText(UpdateVideoTableFrom.totalAmountTxt.getText());
                UpdateTableOrderFrom.allAdvanceTxt.setText(UpdateVideoTableFrom.advanceTxt.getText());

            }

        }
    }//GEN-LAST:event_bothRadioActionPerformed

    private void orderCheckBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_orderCheckBoxActionPerformed
        orderCombo.removeAllItems();
        orderCombo.requestFocus();
        if (orderCheckBox.isSelected()) {
            loadAllOrdersIntoCombo();
        } else {
            loadOrdersIntoCombo();
        }
    }//GEN-LAST:event_orderCheckBoxActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton addCustomerDetailBtn;
    public static javax.swing.JRadioButton bothRadio;
    private javax.swing.JPanel commonLoadPanel;
    private javax.swing.JPanel componentPanel;
    private javax.swing.JLabel invoiceDateLabel1;
    private javax.swing.JLabel invoiceLabel1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblDate1;
    public static javax.swing.JLabel lblInvoice;
    private javax.swing.JLabel lblTime1;
    private javax.swing.JPanel loadAmountPanel;
    private javax.swing.JPanel loadPVBtnPanel;
    private javax.swing.JCheckBox orderCheckBox;
    public static javax.swing.JComboBox orderCombo;
    private javax.swing.JLabel orderIdLbl;
    public static javax.swing.JComboBox personComboIns;
    public static javax.swing.JRadioButton photographyRadio;
    private javax.swing.JLabel timeLabel1;
    private javax.swing.JPanel videoLoadPanel;
    public static javax.swing.JRadioButton videographyRadio;
    // End of variables declaration//GEN-END:variables
}
