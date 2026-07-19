/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.studioclimax.view;

import com.studioclimax.controller.OrderController;
import com.studioclimax.guicomponants.AdvanceVideoT;
import com.studioclimax.model.ExtraOrderDetail;
import com.studioclimax.model.OrderDetail;
import java.sql.SQLException;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

/**
 *
 * @author Vibhath
 */
public class OrderFunctionDetails extends javax.swing.JDialog {

    private final OrderDetailsTables odt = new OrderDetailsTables();

    private NumberFormat priceFormat = NumberFormat.getInstance();

    public OrderFunctionDetails(java.awt.Frame parent, boolean modal, String id, String type, String cusName) {
        super(parent, modal);
        initComponents();
        setLocationRelativeTo(null);

        priceFormat.setGroupingUsed(true);

        cusNameTxt.setText(cusName);

        getOrderDetail(id, type);
    }

    private void getOrderDetail(String id, String type) {

        double pAmount = 0;
        String pNamePhoto = "";

        double vAmount = 0;
        String pNameVideo = "";

        try {
            if (type.equals("Photo")) {
                commonLoadPanel.add(odt.photographyPanel);
                ArrayList<OrderDetail> photoOrderList = OrderController.getPhotographyItemsInOrder(id);
                for (OrderDetail od : photoOrderList) {
                    String itemName = od.getItemId();
                    int qty = od.getQty();

                    Object row[] = {itemName, qty};
                    OrderDetailsTables.photoDTM.addRow(row);

                    pAmount = od.getpAmount();
                    pNamePhoto = od.getPackageName();

                }

                //Load Extra Items..
                ArrayList<ExtraOrderDetail> extraOrderDetailsList = OrderController.getExtraOrderDetails(id);

                if (!extraOrderDetailsList.isEmpty()) {
                    boolean added2 = true;

                    for (int i = 0; i < OrderDetailsTables.photoDTM.getRowCount(); i++) {
                        String extraItem = (String) OrderDetailsTables.photoDTM.getValueAt(i, 0);
                        if (extraItem.equalsIgnoreCase("                                                                 EXTRA Items")) {
                            added2 = true;
                            break;
                        } else {
                            added2 = false;
                            break;
                        }
                    }
                    for (int j = 0; j < extraOrderDetailsList.size(); j++) {

                        String itemName = extraOrderDetailsList.get(j).getItemId();
                        int qty = extraOrderDetailsList.get(j).getQty();
                        double price = extraOrderDetailsList.get(j).getPrice();

                        if (added2 == false) {
                            Object defaultRow[] = {"                                                                 EXTRA Items", 0};
                            OrderDetailsTables.photoDTM.addRow(defaultRow);

                            Object extraItemRows[] = {itemName, qty, price};
                            OrderDetailsTables.photoDTM.addRow(extraItemRows);
                            added2 = true;
                        } else {
                            Object extraItemRows[] = {itemName, qty, price};
                            OrderDetailsTables.photoDTM.addRow(extraItemRows);
                            added2 = true;
                        }

                    }
                }

                String amountFormat = priceFormat.format(pAmount);
                OrderDetailsTables.priceLblPh.setText(amountFormat);

                OrderDetailsTables.packageNamePh.setText(pNamePhoto);

            } else if (type.equals("Video")) {
                commonLoadPanel.add(odt.videographyPanel);
                ArrayList<OrderDetail> vODList = OrderController.getVideographyItemsInOrder(id);
                for (OrderDetail odV : vODList) {
                    String itemName = odV.getItemId();
                    int qty = odV.getQty();

                    Object row[] = {itemName, qty};
                    OrderDetailsTables.videoDTM.addRow(row);

                    vAmount = odV.getpAmount();
                    pNameVideo = odV.getPackageName();
                }

                //Load Extra Items..
                ArrayList<ExtraOrderDetail> extraOrderDetailsList = OrderController.getExtraOrderDetails(id);

                if (!extraOrderDetailsList.isEmpty()) {

                    boolean added2 = true;

                    for (int i = 0; i < OrderDetailsTables.videoDTM.getRowCount(); i++) {
                        String extraItem = (String) OrderDetailsTables.videoDTM.getValueAt(i, 0);
                        if (extraItem.equalsIgnoreCase("                                                                 EXTRA Items")) {
                            added2 = true;
                            break;
                        } else {
                            added2 = false;
                            break;
                        }
                    }

                    for (ExtraOrderDetail eod : extraOrderDetailsList) {
                        String itemName = eod.getItemId();
                        int qty = eod.getQty();
                        double price = eod.getPrice();

                        if (added2 == false) {
                            Object defaultRow[] = {"                                                                 EXTRA Items", 0};
                            OrderDetailsTables.videoDTM.addRow(defaultRow);

                            Object extraItemRows[] = {itemName, qty, price};
                            OrderDetailsTables.videoDTM.addRow(extraItemRows);
                            added2 = true;
                        } else {
                            Object extraItemRows[] = {itemName, qty, price};
                            OrderDetailsTables.videoDTM.addRow(extraItemRows);
                            added2 = true;
                        }

                    }
                }

                String amountFormat = priceFormat.format(vAmount);
                OrderDetailsTables.priceLblVd.setText(amountFormat);

                OrderDetailsTables.packageNameVd.setText(pNameVideo);

            } else {
                commonLoadPanel.add(odt.photographyPanel);
                videoLoadPanel.add(odt.videographyPanel);
                ArrayList<OrderDetail> photoOrderList = OrderController.getPhotographyItemsInOrder(id);
                for (OrderDetail od : photoOrderList) {
                    String itemName = od.getItemId();
                    int qty = od.getQty();

                    Object row[] = {itemName, qty};
                    OrderDetailsTables.photoDTM.addRow(row);

                    pAmount = od.getpAmount();
                    pNamePhoto = od.getPackageName();

                }

                String pAmountFormat = priceFormat.format(pAmount);
                OrderDetailsTables.priceLblPh.setText(pAmountFormat);

                OrderDetailsTables.packageNamePh.setText(pNamePhoto);

                ArrayList<OrderDetail> vODList = OrderController.getVideographyItemsInOrder(id);
                for (OrderDetail odV : vODList) {
                    String itemName = odV.getItemId();
                    int qty = odV.getQty();

                    Object row[] = {itemName, qty};
                    OrderDetailsTables.videoDTM.addRow(row);

                    vAmount = odV.getpAmount();
                    pNameVideo = odV.getPackageName();
                }

                //Load Extra Items..
                ArrayList<ExtraOrderDetail> extraOrderDetailsList = OrderController.getExtraOrderDetails(id);

                if (!extraOrderDetailsList.isEmpty()) {

                    boolean added2 = true;

                    for (int i = 0; i < OrderDetailsTables.videoDTM.getRowCount(); i++) {
                        String extraItem = (String) OrderDetailsTables.videoDTM.getValueAt(i, 0);
                        if (extraItem.equalsIgnoreCase("                                                                 EXTRA Items")) {
                            added2 = true;
                            break;
                        } else {
                            added2 = false;
                            break;
                        }
                    }

                    for (ExtraOrderDetail eod : extraOrderDetailsList) {
                        String itemName = eod.getItemId();
                        int qty = eod.getQty();
                        double price = eod.getPrice();

                        if (added2 == false) {
                            Object defaultRow[] = {"                                                                 EXTRA Items", 0};
                            OrderDetailsTables.videoDTM.addRow(defaultRow);

                            Object extraItemRows[] = {itemName, qty, price};
                            OrderDetailsTables.videoDTM.addRow(extraItemRows);
                            added2 = true;
                        } else {
                            Object extraItemRows[] = {itemName, qty, price};
                            OrderDetailsTables.videoDTM.addRow(extraItemRows);
                            added2 = true;
                        }

                    }
                }

                String vAmountFormat = priceFormat.format(vAmount);
                OrderDetailsTables.priceLblVd.setText(vAmountFormat);

                OrderDetailsTables.packageNameVd.setText(pNameVideo);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(OrderFunctionDetails.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(OrderFunctionDetails.class.getName()).log(Level.SEVERE, null, ex);
        }

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        componentPanel = new javax.swing.JPanel();
        commonLoadPanel = new javax.swing.JPanel();
        videoLoadPanel = new javax.swing.JPanel();
        cusNameTxt = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        commonLoadPanel.setMinimumSize(new java.awt.Dimension(83, 33));

        cusNameTxt.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        cusNameTxt.setForeground(new java.awt.Color(102, 102, 102));
        cusNameTxt.setText("Mr Suneth Jayawardana");

        javax.swing.GroupLayout componentPanelLayout = new javax.swing.GroupLayout(componentPanel);
        componentPanel.setLayout(componentPanelLayout);
        componentPanelLayout.setHorizontalGroup(
            componentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(componentPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(componentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(commonLoadPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 876, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(videoLoadPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 876, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(componentPanelLayout.createSequentialGroup()
                        .addGap(28, 28, 28)
                        .addComponent(cusNameTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 204, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(0, 265, Short.MAX_VALUE))
        );
        componentPanelLayout.setVerticalGroup(
            componentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(componentPanelLayout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(cusNameTxt)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(commonLoadPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 441, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(videoLoadPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 187, Short.MAX_VALUE))
        );

        jScrollPane1.setViewportView(componentPanel);

        jLabel1.setFont(new java.awt.Font("Exo 2.0", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(204, 0, 51));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Selected Order Functions");
        jPanel3.add(jLabel1);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 1170, Short.MAX_VALUE)
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 562, Short.MAX_VALUE)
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

    /**
     * @param args the command line arguments
     */
//    public static void main(String args[]) {
//        /* Set the Nimbus look and feel */
//        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
//        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
//         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
//         */
//        try {
//            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
//                if ("Nimbus".equals(info.getName())) {
//                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
//                    break;
//                }
//            }
//        } catch (ClassNotFoundException ex) {
//            java.util.logging.Logger.getLogger(OrderFunctionDetails.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
//        } catch (InstantiationException ex) {
//            java.util.logging.Logger.getLogger(OrderFunctionDetails.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
//        } catch (IllegalAccessException ex) {
//            java.util.logging.Logger.getLogger(OrderFunctionDetails.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
//        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
//            java.util.logging.Logger.getLogger(OrderFunctionDetails.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
//        }
//        //</editor-fold>
//
//        /* Create and display the dialog */
//        java.awt.EventQueue.invokeLater(new Runnable() {
//            public void run() {
//                OrderFunctionDetails dialog = new OrderFunctionDetails(new javax.swing.JFrame(), true);
//                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
//                    @Override
//                    public void windowClosing(java.awt.event.WindowEvent e) {
//                        System.exit(0);
//                    }
//                });
//                dialog.setVisible(true);
//            }
//        });
//    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel commonLoadPanel;
    private javax.swing.JPanel componentPanel;
    private javax.swing.JLabel cusNameTxt;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel videoLoadPanel;
    // End of variables declaration//GEN-END:variables
}
