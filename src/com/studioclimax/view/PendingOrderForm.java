/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.studioclimax.view;

import com.studioclimax.controller.InstalmentContoller;
import com.studioclimax.controller.OrderController;
import com.studioclimax.model.Customer;
import com.studioclimax.model.Instalments;
import com.studioclimax.model.Orders;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.sql.SQLException;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.ButtonGroup;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Vibhath
 */
public class PendingOrderForm extends javax.swing.JInternalFrame {

    DefaultTableModel detailDTM;

    private final DefaultTableModel cusDTM;
    private final DefaultTableModel insDTM;

    NumberFormat format = NumberFormat.getInstance();
    private String orderId;
    private String customerId;

    public PendingOrderForm() {
        initComponents();

        detailDTM = (DefaultTableModel) detailTable.getModel();
        cusDTM = (DefaultTableModel) customerTable.getModel();
        insDTM = (DefaultTableModel) insTable.getModel();

        ButtonGroup typeGroup = new ButtonGroup();
        typeGroup.add(allRadioBtn);
        typeGroup.add(notPaidRadioBtn);
        allRadioBtn.setSelected(true);
        detailTable.requestFocusInWindow();

        detailTable.addKeyListener(new KeyAdapter() {

            @Override
            public void keyPressed(KeyEvent e) {
                super.keyPressed(e);

                if (e.getKeyCode() == e.VK_F1) {
                    allRadioBtn.doClick();
                } else if (e.getKeyCode() == e.VK_F2) {
                    notPaidRadioBtn.doClick();
                }
            }

        });

        getOrders();

    }

    private void getOrders() {
        detailDTM.setRowCount(0);

        try {
            ArrayList<Orders> allOrders = OrderController.getPendingOrders();

            if (!allOrders.isEmpty()) {
                for (Orders o : allOrders) {
                    String orderId = o.getOrderId();
                    String customerId = o.getCustomerId(); // customer Name
                    String date = o.getDate();
                    String hComingdate = o.getTime();      // home coming date
                    String type = o.getType();
                    double totalAmount = o.getTotalAmount();
                    double advance = o.getAdvance();
                    double discount = o.getDiscount();

                    double dueAmount = InstalmentContoller.GetDueAmount(orderId);

                    Object row[] = {orderId, customerId, date,hComingdate, type, totalAmount, dueAmount, advance, discount};

                    detailDTM.addRow(row);
                }
            } else {
                JOptionPane.showMessageDialog(PendingOrderForm.this, "No Such a Result Found..", "Warring", JOptionPane.WARNING_MESSAGE);
            }

        } catch (ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(PendingOrderForm.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(PendingOrderForm.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private void getNotPaidOrders() {
        detailDTM.setRowCount(0);

        try {
            ArrayList<Orders> allOrders = OrderController.getPendingNotPaidOrders();

            if (!allOrders.isEmpty()) {
                for (Orders o : allOrders) {
                    String orderId = o.getOrderId();
                    String customerId = o.getCustomerId();
                    String date = o.getDate();
                    String type = o.getType();
                    double totalAmount = o.getTotalAmount();
                    double advance = o.getAdvance();
                    double discount = o.getDiscount();

                    double dueAmount = InstalmentContoller.GetDueAmount(orderId);

                    Object row[] = {orderId, customerId, date, type, totalAmount, dueAmount, advance, discount};

                    detailDTM.addRow(row);
                }
                
            } else {
                JOptionPane.showMessageDialog(PendingOrderForm.this, "No Such a Result Found..", "Warring", JOptionPane.WARNING_MESSAGE);
            }

        } catch (ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(PendingOrderForm.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(PendingOrderForm.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        componentPanel = new javax.swing.JPanel();
        commonLoadPanel = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        detailTable = new javax.swing.JTable();
        CustomerDetailBtn = new javax.swing.JButton();
        closeOrderBtn = new javax.swing.JButton();
        deleteOrderBtn = new javax.swing.JButton();
        insPanel = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        insTable = new javax.swing.JTable();
        jLabel5 = new javax.swing.JLabel();
        dueAmountLbl = new javax.swing.JLabel();
        customerPanel = new javax.swing.JPanel();
        jScrollPane4 = new javax.swing.JScrollPane();
        customerTable = new javax.swing.JTable();
        notPaidRadioBtn = new javax.swing.JRadioButton();
        allRadioBtn = new javax.swing.JRadioButton();
        jPanel3 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();

        setName("orderframe"); // NOI18N
        setPreferredSize(new java.awt.Dimension(1127, 670));

        commonLoadPanel.setMinimumSize(new java.awt.Dimension(83, 33));

        jPanel5.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Order Details", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 1, 16), new java.awt.Color(78, 2, 21))); // NOI18N

        detailTable.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        detailTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Order Id", "Customer Name", "Wedding Date", "HomeComingDate", "Category", "Total Amount", "Due Amount", "Advance", "Discount"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Object.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Double.class, java.lang.Double.class, java.lang.Double.class, java.lang.Double.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        detailTable.setRowHeight(17);
        detailTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                detailTableMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(detailTable);
        if (detailTable.getColumnModel().getColumnCount() > 0) {
            detailTable.getColumnModel().getColumn(0).setMinWidth(60);
            detailTable.getColumnModel().getColumn(0).setMaxWidth(80);
            detailTable.getColumnModel().getColumn(1).setMinWidth(190);
            detailTable.getColumnModel().getColumn(1).setMaxWidth(210);
            detailTable.getColumnModel().getColumn(2).setMinWidth(90);
            detailTable.getColumnModel().getColumn(2).setMaxWidth(100);
            detailTable.getColumnModel().getColumn(3).setMinWidth(90);
            detailTable.getColumnModel().getColumn(3).setMaxWidth(100);
            detailTable.getColumnModel().getColumn(4).setMinWidth(80);
            detailTable.getColumnModel().getColumn(4).setMaxWidth(90);
            detailTable.getColumnModel().getColumn(5).setMinWidth(60);
            detailTable.getColumnModel().getColumn(5).setMaxWidth(80);
            detailTable.getColumnModel().getColumn(6).setMinWidth(60);
            detailTable.getColumnModel().getColumn(6).setMaxWidth(80);
            detailTable.getColumnModel().getColumn(7).setMinWidth(60);
            detailTable.getColumnModel().getColumn(7).setMaxWidth(80);
            detailTable.getColumnModel().getColumn(8).setMinWidth(60);
            detailTable.getColumnModel().getColumn(8).setMaxWidth(80);
        }

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 879, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 353, Short.MAX_VALUE)
                .addContainerGap())
        );

        CustomerDetailBtn.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        CustomerDetailBtn.setText("Customer more  Details");
        CustomerDetailBtn.setEnabled(false);
        CustomerDetailBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CustomerDetailBtnActionPerformed(evt);
            }
        });

        closeOrderBtn.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        closeOrderBtn.setText("Close Selected Order");
        closeOrderBtn.setEnabled(false);
        closeOrderBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                closeOrderBtnActionPerformed(evt);
            }
        });

        deleteOrderBtn.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        deleteOrderBtn.setForeground(new java.awt.Color(204, 0, 0));
        deleteOrderBtn.setText("Delete Selected Order");
        deleteOrderBtn.setEnabled(false);
        deleteOrderBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteOrderBtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout commonLoadPanelLayout = new javax.swing.GroupLayout(commonLoadPanel);
        commonLoadPanel.setLayout(commonLoadPanelLayout);
        commonLoadPanelLayout.setHorizontalGroup(
            commonLoadPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, commonLoadPanelLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(commonLoadPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(CustomerDetailBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(closeOrderBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(deleteOrderBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        commonLoadPanelLayout.setVerticalGroup(
            commonLoadPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGroup(commonLoadPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(CustomerDetailBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(114, 114, 114)
                .addComponent(closeOrderBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(deleteOrderBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        insPanel.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Installment Details", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 1, 14), new java.awt.Color(204, 0, 0))); // NOI18N

        insTable.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        insTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Installment Id", "Paid Date", "Customer Name", "Amount"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Double.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        insTable.setRowHeight(15);
        jScrollPane3.setViewportView(insTable);
        if (insTable.getColumnModel().getColumnCount() > 0) {
            insTable.getColumnModel().getColumn(0).setMinWidth(200);
            insTable.getColumnModel().getColumn(0).setMaxWidth(250);
            insTable.getColumnModel().getColumn(3).setMinWidth(100);
            insTable.getColumnModel().getColumn(3).setMaxWidth(110);
        }

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel5.setText("Due Amount :");

        dueAmountLbl.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        dueAmountLbl.setForeground(new java.awt.Color(204, 0, 0));
        dueAmountLbl.setText("00.000");

        javax.swing.GroupLayout insPanelLayout = new javax.swing.GroupLayout(insPanel);
        insPanel.setLayout(insPanelLayout);
        insPanelLayout.setHorizontalGroup(
            insPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(insPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(insPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 1037, Short.MAX_VALUE)
                    .addGroup(insPanelLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(jLabel5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(dueAmountLbl, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        insPanelLayout.setVerticalGroup(
            insPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(insPanelLayout.createSequentialGroup()
                .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 119, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(insPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(dueAmountLbl)))
        );

        customerPanel.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Customer Details", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 1, 14), new java.awt.Color(102, 102, 102))); // NOI18N

        customerTable.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        customerTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Customer Name", "Address", "telephone Number", "Email", "Wedding Date", "Wedding Location", "HomeComing Date", "HComing Location"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.Long.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Object.class, java.lang.Object.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        customerTable.setRowHeight(15);
        jScrollPane4.setViewportView(customerTable);
        if (customerTable.getColumnModel().getColumnCount() > 0) {
            customerTable.getColumnModel().getColumn(0).setMinWidth(180);
            customerTable.getColumnModel().getColumn(0).setMaxWidth(200);
            customerTable.getColumnModel().getColumn(1).setMinWidth(250);
            customerTable.getColumnModel().getColumn(1).setMaxWidth(270);
            customerTable.getColumnModel().getColumn(2).setMinWidth(100);
            customerTable.getColumnModel().getColumn(2).setMaxWidth(120);
            customerTable.getColumnModel().getColumn(3).setMinWidth(100);
            customerTable.getColumnModel().getColumn(3).setMaxWidth(110);
            customerTable.getColumnModel().getColumn(4).setMinWidth(90);
            customerTable.getColumnModel().getColumn(4).setMaxWidth(100);
            customerTable.getColumnModel().getColumn(5).setMinWidth(120);
            customerTable.getColumnModel().getColumn(5).setMaxWidth(130);
            customerTable.getColumnModel().getColumn(6).setMinWidth(90);
            customerTable.getColumnModel().getColumn(6).setMaxWidth(100);
            customerTable.getColumnModel().getColumn(7).setMinWidth(120);
            customerTable.getColumnModel().getColumn(7).setMaxWidth(130);
        }

        javax.swing.GroupLayout customerPanelLayout = new javax.swing.GroupLayout(customerPanel);
        customerPanel.setLayout(customerPanelLayout);
        customerPanelLayout.setHorizontalGroup(
            customerPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, customerPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane4, javax.swing.GroupLayout.DEFAULT_SIZE, 1081, Short.MAX_VALUE)
                .addContainerGap())
        );
        customerPanelLayout.setVerticalGroup(
            customerPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(customerPanelLayout.createSequentialGroup()
                .addComponent(jScrollPane4, javax.swing.GroupLayout.DEFAULT_SIZE, 91, Short.MAX_VALUE)
                .addContainerGap())
        );

        notPaidRadioBtn.setFont(new java.awt.Font("Lucida Sans", 1, 18)); // NOI18N
        notPaidRadioBtn.setForeground(new java.awt.Color(204, 0, 0));
        notPaidRadioBtn.setText("Not Paid [F2]");
        notPaidRadioBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                notPaidRadioBtnActionPerformed(evt);
            }
        });

        allRadioBtn.setFont(new java.awt.Font("Lucida Sans", 1, 18)); // NOI18N
        allRadioBtn.setText("All [F1]");
        allRadioBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                allRadioBtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout componentPanelLayout = new javax.swing.GroupLayout(componentPanel);
        componentPanel.setLayout(componentPanelLayout);
        componentPanelLayout.setHorizontalGroup(
            componentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(componentPanelLayout.createSequentialGroup()
                .addGroup(componentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(componentPanelLayout.createSequentialGroup()
                        .addGap(3, 3, 3)
                        .addGroup(componentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(commonLoadPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(insPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(customerPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(componentPanelLayout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addComponent(allRadioBtn)
                        .addGap(28, 28, 28)
                        .addComponent(notPaidRadioBtn)))
                .addContainerGap(15, Short.MAX_VALUE))
        );
        componentPanelLayout.setVerticalGroup(
            componentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(componentPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(componentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(allRadioBtn)
                    .addComponent(notPaidRadioBtn))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(commonLoadPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(insPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(customerPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jScrollPane1.setViewportView(componentPanel);

        jLabel1.setFont(new java.awt.Font("Exo 2.0", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(204, 0, 51));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Pending Orders");
        jPanel3.add(jLabel1);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 1111, Short.MAX_VALUE)
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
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

    private void detailTableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_detailTableMouseClicked
        insDTM.setRowCount(0);
        cusDTM.setRowCount(0);

        if (detailDTM.getRowCount() > 0) {
            int selectedRow = detailTable.getSelectedRow();
            orderId = (String) detailTable.getValueAt(selectedRow, 0);
            CustomerDetailBtn.setEnabled(true);
            closeOrderBtn.setEnabled(true);
            deleteOrderBtn.setEnabled(true);

            try {
                ArrayList<Customer> cusList = OrderController.getCustomerANDInsDetails(orderId);
                for (Customer c : cusList) {

                    String customerName = c.getCustomerName();
                    customerId = c.getCustomerId();

                    String addressLine1 = c.getAddressLine1();
                    String addressLine2 = c.getAddressLine2();
                    long contactNo1 = c.getContactNo1();
                    long contactNo2 = c.getContactNo2();
                    String email = c.getEmail();
                    String weddingDate = c.getWeddingDate();
                    String weddingLocation = c.getWeddingLocation();
                    String hComingDate = c.gethComingDate();
                    String hComingLocation = c.gethComingLocation();

                    Object row[] = {customerName, addressLine1 + addressLine2, contactNo1, email, weddingDate, weddingLocation, hComingDate, hComingLocation};
                    cusDTM.addRow(row);

                }
                ArrayList<Instalments> insList = InstalmentContoller.getInsDetailInOrder(orderId);

                if (!insList.isEmpty()) {
                    for (Instalments i : insList) {
                        String insId = i.getInsId();
                        String paidDate = i.getPaidDate();
                        String customerId = i.getCustomerId();
                        double amount = i.getAmount();

                        Object row2[] = {insId, paidDate, customerId, amount};

                        insDTM.addRow(row2);
                    }

                } else if (insList.isEmpty()) {

                    Object row2[] = {"Not Paid", "Not Paid", "Not Paid", 00};
                    insDTM.addRow(row2);
                }

                double dueAmount = InstalmentContoller.GetDueAmount(orderId);
                dueAmountLbl.setText(format.format(dueAmount));

                if (evt.getClickCount() == 2) {

                    String type1 = (String) detailTable.getValueAt(selectedRow, 3);
                    String cusName = (String) detailTable.getValueAt(selectedRow, 1);

                    if (type1.equals("Photo")) {
                        new OrderFunctionDetails(null, true, orderId, type1, cusName).setVisible(true);
                    } else if (type1.equals("Video")) {
                        new OrderFunctionDetails(null, true, orderId, type1, cusName).setVisible(true);
                    } else {
                        new OrderFunctionDetails(null, true, orderId, type1, cusName).setVisible(true);
                    }

                }

            } catch (ClassNotFoundException ex) {
                JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
                Logger.getLogger(PendingOrderForm.class.getName()).log(Level.SEVERE, null, ex);
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
                Logger.getLogger(PendingOrderForm.class.getName()).log(Level.SEVERE, null, ex);
            }

        } else {
            CustomerDetailBtn.setEnabled(false);
        }


    }//GEN-LAST:event_detailTableMouseClicked

    private void CustomerDetailBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CustomerDetailBtnActionPerformed
        ViewCustomerDetails cd = new ViewCustomerDetails(null, true, orderId); //.setVisible(true);
        cd.setVisible(true);
    }//GEN-LAST:event_CustomerDetailBtnActionPerformed

    private void allRadioBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_allRadioBtnActionPerformed
        getOrders();
        deleteOrderBtn.setEnabled(false);
        closeOrderBtn.setEnabled(false);
        CustomerDetailBtn.setEnabled(false);
        
        insDTM.setRowCount(0);
        cusDTM.setRowCount(0);

    }//GEN-LAST:event_allRadioBtnActionPerformed

    private void notPaidRadioBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_notPaidRadioBtnActionPerformed
        getNotPaidOrders();
        deleteOrderBtn.setEnabled(false);
        closeOrderBtn.setEnabled(false);
        CustomerDetailBtn.setEnabled(false);
        
        insDTM.setRowCount(0);
        cusDTM.setRowCount(0);
    }//GEN-LAST:event_notPaidRadioBtnActionPerformed

    private void closeOrderBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_closeOrderBtnActionPerformed
        int showConfirmDialog = JOptionPane.showConfirmDialog(this, "Are you Sure? Do you Want to Close this Order", "Information", JOptionPane.YES_NO_OPTION);
        if (showConfirmDialog == 0) {

            if (detailDTM.getRowCount() > 0) {
                int selectedRow = detailTable.getSelectedRow();
                orderId = (String) detailTable.getValueAt(selectedRow, 0);

            }
            try {

                boolean isSet = OrderController.setOrderClose(orderId, true);

                boolean isSet2 = OrderController.setFunctionDateZero(customerId);

                if (isSet && isSet2) {
                    JOptionPane.showMessageDialog(this, "Successfully Updated...", "Information", 1);
                    if (allRadioBtn.isSelected()) {
                        getOrders();
                    } else {
                        getNotPaidOrders();
                    }
                    CustomerDetailBtn.setEnabled(false);
                    closeOrderBtn.setEnabled(false);
                    deleteOrderBtn.setEnabled(false);
                    cusDTM.setRowCount(0);
                    insDTM.setRowCount(0);

                } else {
                    JOptionPane.showMessageDialog(this, "update Failed...", "ERROR", 0);
                }

            } catch (ClassNotFoundException ex) {
                Logger.getLogger(PendingOrderForm.class.getName()).log(Level.SEVERE, null, ex);
            } catch (SQLException ex) {
                Logger.getLogger(PendingOrderForm.class.getName()).log(Level.SEVERE, null, ex);
            }

        }
    }//GEN-LAST:event_closeOrderBtnActionPerformed

    private void deleteOrderBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteOrderBtnActionPerformed
        int showConfirmDialog = JOptionPane.showConfirmDialog(this, "Are you Sure? Do you Want to Delete this Order", "Information", JOptionPane.YES_NO_OPTION);
        if (showConfirmDialog == 0) {

            if (detailDTM.getRowCount() > 0) {
                int selectedRow = detailTable.getSelectedRow();
                orderId = (String) detailTable.getValueAt(selectedRow, 0);

            }
            try {

                boolean isSet = OrderController.deleteOrder(orderId);

                boolean isSet2 = OrderController.deleteCustomer(customerId);

                if (isSet && isSet2) {
                    JOptionPane.showMessageDialog(this, "Successfully Deleted...", "Information", 1);
                    if (allRadioBtn.isSelected()) {
                        getOrders();
                    } else {
                        getNotPaidOrders();
                    }
                    CustomerDetailBtn.setEnabled(false);
                    closeOrderBtn.setEnabled(false);
                    deleteOrderBtn.setEnabled(false);
                    cusDTM.setRowCount(0);
                    insDTM.setRowCount(0);

                } else {
                    JOptionPane.showMessageDialog(this, "Delete Failed...", "ERROR", 0);
                }

            } catch (ClassNotFoundException ex) {
                Logger.getLogger(PendingOrderForm.class.getName()).log(Level.SEVERE, null, ex);
            } catch (SQLException ex) {
                Logger.getLogger(PendingOrderForm.class.getName()).log(Level.SEVERE, null, ex);
            }

        }
    }//GEN-LAST:event_deleteOrderBtnActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton CustomerDetailBtn;
    private javax.swing.JRadioButton allRadioBtn;
    private javax.swing.JButton closeOrderBtn;
    private javax.swing.JPanel commonLoadPanel;
    private javax.swing.JPanel componentPanel;
    private javax.swing.JPanel customerPanel;
    private javax.swing.JTable customerTable;
    private javax.swing.JButton deleteOrderBtn;
    private javax.swing.JTable detailTable;
    private javax.swing.JLabel dueAmountLbl;
    private javax.swing.JPanel insPanel;
    private javax.swing.JTable insTable;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JRadioButton notPaidRadioBtn;
    // End of variables declaration//GEN-END:variables
}
