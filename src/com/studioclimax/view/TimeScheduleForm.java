/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.studioclimax.view;

import com.studioclimax.controller.CustomerController;
import com.studioclimax.controller.InstalmentContoller;
import com.studioclimax.controller.OrderController;
import com.studioclimax.model.Customer;
import com.studioclimax.model.Instalments;
import com.studioclimax.model.Orders;
import java.sql.SQLException;
import java.text.NumberFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Vibhath
 */
public class TimeScheduleForm extends javax.swing.JInternalFrame {

    DefaultTableModel detailDTM;

    private String type;

    private JTextField cityTxt;
    private final DefaultTableModel cusDTM;
    private final DefaultTableModel insDTM;

    NumberFormat format = NumberFormat.getInstance();

    int month;
    int getMonth;
    int realMonth;
    int year;
    String status;

    String date1;
    String date2;
    private final DefaultTableModel dateDTM;
    private String formatMonth;
    private String orderId;

    public TimeScheduleForm() {

        initComponents();

        getMonth = monthChooser.getMonth();
        format.setMinimumIntegerDigits(2);

        realMonth = getMonth + 1;
        formatMonth = format.format(realMonth);

        year = yearChooser.getYear();

        detailDTM = (DefaultTableModel) detailTable.getModel();
        cusDTM = (DefaultTableModel) customerTable.getModel();
        insDTM = (DefaultTableModel) insTable.getModel();
        dateDTM = (DefaultTableModel) dateTable.getModel();

    }

    private String getFullDate(String date) {
        String fulldate = "";
        try {
            SimpleDateFormat newDateFormat = new SimpleDateFormat("yyyy-MM-dd");
            Date MyDate1 = newDateFormat.parse(date);
            newDateFormat.applyPattern("EEEE d MMMMM yyyy");
            fulldate = newDateFormat.format(MyDate1);

        } catch (ParseException ex) {
            Logger.getLogger(TimeScheduleForm.class.getName()).log(Level.SEVERE, null, ex);
        }
        return fulldate;
    }

    private String getNormalDate(String date) {
        String normaldate = "";
        try {
            SimpleDateFormat newDateFormat = new SimpleDateFormat("EEEE d MMMMM yyyy");
            Date MyDate1 = newDateFormat.parse(date);
            newDateFormat.applyPattern("yyyy-MM-dd");
            normaldate = newDateFormat.format(MyDate1);

        } catch (ParseException ex) {
            Logger.getLogger(TimeScheduleForm.class.getName()).log(Level.SEVERE, null, ex);
        }
        return normaldate;
    }

    private void getOrders(String Sdate) {
        detailDTM.setRowCount(0);

        try {

            ArrayList<Orders> allOrders = OrderController.getSelectedWeddingDates(Sdate);
            ArrayList<Orders> allOrders2 = OrderController.getSelectedHCDates(Sdate);

            if (!allOrders.isEmpty()) {
                for (Orders o : allOrders) {
                    String orderId = o.getOrderId();
                    String customerId = o.getCustomerId();
                    String date = o.getDate();
                    String type = o.getType();
                    double totalAmount = o.getTotalAmount();
                    double advance = o.getAdvance();
                    double discount = o.getDiscount();
                    boolean isOrderClosed = o.isIsOrderClosed();

                    Object row[] = {orderId, customerId, type, totalAmount, advance, discount};

                    detailDTM.addRow(row);
                }

            } else if (!allOrders2.isEmpty()) {
                for (Orders o : allOrders2) {
                    String orderId = o.getOrderId();
                    String customerId = o.getCustomerId();
                    String date = o.getDate();
                    String type = o.getType();
                    double totalAmount = o.getTotalAmount();
                    double advance = o.getAdvance();
                    double discount = o.getDiscount();
                    boolean isOrderClosed = o.isIsOrderClosed();

                    Object row2[] = {orderId, customerId, type, totalAmount, advance, discount};

                    detailDTM.addRow(row2);
                }
            }else {
                JOptionPane.showMessageDialog(TimeScheduleForm.this, "No Such a Result Found..", "Warring", JOptionPane.WARNING_MESSAGE);
            }

            
        } catch (ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(TimeScheduleForm.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(TimeScheduleForm.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private void getScheduleDates() {
        dateDTM.setRowCount(0);

        try {
            ArrayList<String> weddingDateList = CustomerController.getWeddingFuntionDates(year, formatMonth);

            for (int i = 0; i < weddingDateList.size(); i++) {
                String wDates = weddingDateList.get(i);
                String fullDate = getFullDate(wDates);
                Object row[] = {fullDate};

                dateDTM.addRow(row);
            }

        } catch (ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(TimeScheduleForm.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(TimeScheduleForm.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        componentPanel = new javax.swing.JPanel();
        commonLoadPanel = new javax.swing.JPanel();
        insPanel = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        insTable = new javax.swing.JTable();
        jLabel5 = new javax.swing.JLabel();
        dueAmountLbl = new javax.swing.JLabel();
        customerPanel = new javax.swing.JPanel();
        jScrollPane4 = new javax.swing.JScrollPane();
        customerTable = new javax.swing.JTable();
        addCustomerDetailBtn = new javax.swing.JButton();
        jPanel5 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        detailTable = new javax.swing.JTable();
        jScrollPane5 = new javax.swing.JScrollPane();
        dateTable = new javax.swing.JTable();
        monthChooser = new com.toedter.calendar.JMonthChooser();
        yearChooser = new com.toedter.calendar.JYearChooser();
        jPanel3 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();

        setName("orderframe"); // NOI18N
        setPreferredSize(new java.awt.Dimension(1127, 670));

        commonLoadPanel.setMinimumSize(new java.awt.Dimension(83, 33));

        insPanel.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Installment Details", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 1, 14), new java.awt.Color(204, 0, 0))); // NOI18N

        insTable.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        insTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Installment Id", "Paid Date", "Amount"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.Double.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false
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
            insTable.getColumnModel().getColumn(1).setMinWidth(80);
            insTable.getColumnModel().getColumn(1).setMaxWidth(90);
            insTable.getColumnModel().getColumn(2).setMinWidth(100);
            insTable.getColumnModel().getColumn(2).setMaxWidth(110);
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
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(dueAmountLbl, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
            .addGroup(insPanelLayout.createSequentialGroup()
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 11, Short.MAX_VALUE))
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
                "Customer Name", "Address", "telephone Number", "WeddingLocation", "HCLocation"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.Integer.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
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
            customerTable.getColumnModel().getColumn(0).setMinWidth(200);
            customerTable.getColumnModel().getColumn(0).setMaxWidth(250);
            customerTable.getColumnModel().getColumn(1).setMinWidth(250);
            customerTable.getColumnModel().getColumn(1).setMaxWidth(270);
            customerTable.getColumnModel().getColumn(2).setMinWidth(100);
            customerTable.getColumnModel().getColumn(2).setMaxWidth(110);
            customerTable.getColumnModel().getColumn(3).setMinWidth(120);
            customerTable.getColumnModel().getColumn(3).setMaxWidth(130);
            customerTable.getColumnModel().getColumn(4).setMinWidth(120);
            customerTable.getColumnModel().getColumn(4).setMaxWidth(130);
        }

        javax.swing.GroupLayout customerPanelLayout = new javax.swing.GroupLayout(customerPanel);
        customerPanel.setLayout(customerPanelLayout);
        customerPanelLayout.setHorizontalGroup(
            customerPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(customerPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 771, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        customerPanelLayout.setVerticalGroup(
            customerPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(customerPanelLayout.createSequentialGroup()
                .addComponent(jScrollPane4, javax.swing.GroupLayout.DEFAULT_SIZE, 116, Short.MAX_VALUE)
                .addContainerGap())
        );

        addCustomerDetailBtn.setText("Customer more  Details");
        addCustomerDetailBtn.setEnabled(false);
        addCustomerDetailBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addCustomerDetailBtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout commonLoadPanelLayout = new javax.swing.GroupLayout(commonLoadPanel);
        commonLoadPanel.setLayout(commonLoadPanelLayout);
        commonLoadPanelLayout.setHorizontalGroup(
            commonLoadPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(commonLoadPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(commonLoadPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(commonLoadPanelLayout.createSequentialGroup()
                        .addComponent(customerPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(commonLoadPanelLayout.createSequentialGroup()
                        .addComponent(insPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(addCustomerDetailBtn)
                        .addGap(21, 21, 21))))
        );
        commonLoadPanelLayout.setVerticalGroup(
            commonLoadPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(commonLoadPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(commonLoadPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(insPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(addCustomerDetailBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(customerPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(22, Short.MAX_VALUE))
        );

        jPanel5.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Order Details", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 1, 16), new java.awt.Color(78, 2, 21))); // NOI18N

        detailTable.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        detailTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Order Id", "Customer Name", "Category", "Total Amount", "Advance", "Discount"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Object.class, java.lang.String.class, java.lang.String.class, java.lang.Double.class, java.lang.Double.class, java.lang.Double.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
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
            detailTable.getColumnModel().getColumn(1).setMinWidth(180);
            detailTable.getColumnModel().getColumn(1).setMaxWidth(200);
            detailTable.getColumnModel().getColumn(2).setMinWidth(140);
            detailTable.getColumnModel().getColumn(2).setMaxWidth(160);
            detailTable.getColumnModel().getColumn(3).setMinWidth(100);
            detailTable.getColumnModel().getColumn(3).setMaxWidth(110);
            detailTable.getColumnModel().getColumn(4).setMinWidth(100);
            detailTable.getColumnModel().getColumn(4).setMaxWidth(110);
            detailTable.getColumnModel().getColumn(5).setMinWidth(100);
            detailTable.getColumnModel().getColumn(5).setMaxWidth(110);
        }

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 776, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 247, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 18, Short.MAX_VALUE))
        );

        dateTable.setBackground(new java.awt.Color(51, 51, 51));
        dateTable.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        dateTable.setForeground(new java.awt.Color(255, 255, 255));
        dateTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Date"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        dateTable.setAlignmentX(10.0F);
        dateTable.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        dateTable.setRowHeight(60);
        dateTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                dateTableMouseClicked(evt);
            }
        });
        jScrollPane5.setViewportView(dateTable);

        monthChooser.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 0, 51), 2));
        monthChooser.setForeground(new java.awt.Color(204, 0, 51));
        monthChooser.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        monthChooser.addPropertyChangeListener(new java.beans.PropertyChangeListener() {
            public void propertyChange(java.beans.PropertyChangeEvent evt) {
                monthChooserPropertyChange(evt);
            }
        });

        yearChooser.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 0, 51), 2));
        yearChooser.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        yearChooser.addPropertyChangeListener(new java.beans.PropertyChangeListener() {
            public void propertyChange(java.beans.PropertyChangeEvent evt) {
                yearChooserPropertyChange(evt);
            }
        });

        javax.swing.GroupLayout componentPanelLayout = new javax.swing.GroupLayout(componentPanel);
        componentPanel.setLayout(componentPanelLayout);
        componentPanelLayout.setHorizontalGroup(
            componentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(componentPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(componentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(componentPanelLayout.createSequentialGroup()
                        .addComponent(yearChooser, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(monthChooser, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 309, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(componentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(commonLoadPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(22, Short.MAX_VALUE))
        );
        componentPanelLayout.setVerticalGroup(
            componentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(componentPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(componentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(yearChooser, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(monthChooser, javax.swing.GroupLayout.PREFERRED_SIZE, 40, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(componentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(componentPanelLayout.createSequentialGroup()
                        .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(commonLoadPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(jScrollPane5))
                .addContainerGap())
        );

        jScrollPane1.setViewportView(componentPanel);

        jLabel1.setFont(new java.awt.Font("Exo 2.0", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(204, 0, 51));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("My Time Schedule");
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
            addCustomerDetailBtn.setEnabled(true);

            try {
                ArrayList<Customer> cusList = OrderController.getCustomerANDInsDetails(orderId);
                for (Customer c : cusList) {

                    String customerName = c.getCustomerName();
                    String addressLine1 = c.getAddressLine1();
                    String addressLine2 = c.getAddressLine2();
                    long contactNo1 = c.getContactNo1();
                    long contactNo2 = c.getContactNo2();
                    String email = c.getEmail();
                    String weddingDate = c.getWeddingDate();
                    String weddingLocation = c.getWeddingLocation();
                    String hComingDate = c.gethComingDate();
                    String hComingLocation = c.gethComingLocation();

                    Object row[] = {customerName, addressLine1 + addressLine2, contactNo1, weddingLocation, hComingLocation};
                    cusDTM.addRow(row);

                }
                ArrayList<Instalments> insList = InstalmentContoller.getInsDetailInOrder(orderId);

                if (!insList.isEmpty()) {
                    for (Instalments i : insList) {
                        String insId = i.getInsId();
                        String paidDate = i.getPaidDate();
                        String customerId = i.getCustomerId();
                        double amount = i.getAmount();

                        Object row2[] = {insId, paidDate, amount};

                        insDTM.addRow(row2);
                    }

                } else if (insList.isEmpty()) {

                    Object row2[] = {"Not Paid", "Not Paid", 00};
                    insDTM.addRow(row2);
                }

                double dueAmount = InstalmentContoller.GetDueAmount(orderId);
                dueAmountLbl.setText(format.format(dueAmount));

                if (evt.getClickCount() == 2) {

                    String type1 = (String) detailTable.getValueAt(selectedRow, 2);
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
                Logger.getLogger(TimeScheduleForm.class.getName()).log(Level.SEVERE, null, ex);
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
                Logger.getLogger(TimeScheduleForm.class.getName()).log(Level.SEVERE, null, ex);
            }

        } else {
            addCustomerDetailBtn.setEnabled(false);
        }


    }//GEN-LAST:event_detailTableMouseClicked

    private void yearChooserPropertyChange(java.beans.PropertyChangeEvent evt) {//GEN-FIRST:event_yearChooserPropertyChange

        year = yearChooser.getYear();
        getMonth=monthChooser.getMonth();
        realMonth = getMonth + 1;
        formatMonth = format.format(realMonth);
        
        getScheduleDates();
        
       
    }//GEN-LAST:event_yearChooserPropertyChange

    private void monthChooserPropertyChange(java.beans.PropertyChangeEvent evt) {//GEN-FIRST:event_monthChooserPropertyChange

        getMonth = monthChooser.getMonth();
        realMonth = getMonth + 1;
        formatMonth = format.format(realMonth);

        getScheduleDates();
    }//GEN-LAST:event_monthChooserPropertyChange

    private void dateTableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_dateTableMouseClicked
        if (dateDTM.getRowCount() > 0) {
            int selectedRow = dateTable.getSelectedRow();
            String date = (String) dateTable.getValueAt(selectedRow, 0);

            String normalDate = getNormalDate(date);           
            getOrders(normalDate);
            
            cusDTM.setRowCount(0);
            insDTM.setRowCount(0);
        }
    }//GEN-LAST:event_dateTableMouseClicked

    private void addCustomerDetailBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addCustomerDetailBtnActionPerformed
        ViewCustomerDetails cd = new ViewCustomerDetails(null, true, orderId); //.setVisible(true);
        cd.setVisible(true);
    }//GEN-LAST:event_addCustomerDetailBtnActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton addCustomerDetailBtn;
    private javax.swing.JPanel commonLoadPanel;
    private javax.swing.JPanel componentPanel;
    private javax.swing.JPanel customerPanel;
    private javax.swing.JTable customerTable;
    private javax.swing.JTable dateTable;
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
    private javax.swing.JScrollPane jScrollPane5;
    private com.toedter.calendar.JMonthChooser monthChooser;
    private com.toedter.calendar.JYearChooser yearChooser;
    // End of variables declaration//GEN-END:variables
}
