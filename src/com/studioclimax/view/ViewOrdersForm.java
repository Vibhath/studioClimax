/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.studioclimax.view;

import com.studioclimax.AutoCompleteCombo;
import com.studioclimax.controller.InstalmentContoller;
import com.studioclimax.controller.OrderController;
import com.studioclimax.model.Customer;
import com.studioclimax.model.Instalments;
import com.studioclimax.model.Orders;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.ButtonGroup;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Vibhath
 */
public class ViewOrdersForm extends javax.swing.JInternalFrame {

    DefaultTableModel detailDTM;

    private String firstDate = null;
    private String secondDate = null;
    private String type;
    private String city;
    private JTextField cityTxt;
    private final DefaultTableModel cusDTM;
    private final DefaultTableModel insDTM;

    NumberFormat format = NumberFormat.getInstance();
    private String orderId;
    private int year;
    private int getMonth;
    private int realMonth;
    private String formatMonth;
    private final JTextField orderTxt;

    public ViewOrdersForm() {

        initComponents();

        detailDTM = (DefaultTableModel) detailTable.getModel();
        cusDTM = (DefaultTableModel) customerTable.getModel();
        insDTM = (DefaultTableModel) insTable.getModel();

        ButtonGroup typeGroup = new ButtonGroup();
        typeGroup.add(videographyRadio);
        typeGroup.add(photographyRadio);
        typeGroup.add(bothRadio);
        
        //type="all";
        loadOrdersIntoCombo();

        cityTxt = (JTextField) cityCombo.getEditor().getEditorComponent();
        
        orderTxt = (JTextField) orderCombo.getEditor().getEditorComponent();

        cityTxt.addKeyListener(new KeyAdapter() {

            @Override
            public void keyPressed(KeyEvent e) {
                super.keyPressed(e); //To change body of generated methods, choose Tools | Templates.

                if ((e.getKeyCode() == e.VK_ENTER) && !(cityTxt.getText().trim().isEmpty())) {
                    String city1 = cityTxt.getText();
                    city = city1;
                    if ((firstDate != null) && (secondDate != null)) {
                        
                        getOrders(type, 1);
                        

                    }else{
                        getOrdersByMonth(type, 1);
                    }
                }
            }

        });
        
        orderTxt.addKeyListener(new KeyAdapter() {

            @Override
            public void keyReleased(KeyEvent e) {
                super.keyReleased(e); 
                if (e.getKeyCode() == e.VK_ENTER && (!orderTxt.getText().trim().isEmpty())) { // && (!itemCategoryTxt.getText().trim().isEmpty())
                    String text = orderTxt.getText();
                    String id = null;
                    if (text.contains("-")) {
                        String[] split = text.split("-");
                        if(split.length>=1){
                            id = split[1];
                        }
                    }

                    //orderIdLbl.setText(id);
                    if (id != null) {
                        getOrderByName(id); 

                    } else {
                        JOptionPane.showMessageDialog(ViewOrdersForm.this, "No Such a Result Found..", "Warring", JOptionPane.WARNING_MESSAGE);

                    }
                    //addCustomerDetailBtn.setEnabled(true);
                } else {
                    //addCustomerDetailBtn.setEnabled(false);
                }
            }
            
        }); 

        //allCheckBox.setSelected(true);
        categoryAllCheckBox.setSelected(true); 
        getCity();

    }
    
    public static void loadOrdersIntoCombo() {

        try {
            ArrayList<Customer> orderList = OrderController.getAllOrders();
            for (Customer c : orderList) {
                orderCombo.addItem(c.getCustomerName() + "-" + c.getCustomerId() + "-" + c.getContactNo1());

            }

        } catch (ClassNotFoundException ex) {

            Logger.getLogger(UpdateOrderForm.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(UpdateOrderForm.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private void getOrders(String ty, int val) {
        detailDTM.setRowCount(0);

        try {
            if (val == 0) {
                ArrayList<Orders> allOrders = OrderController.getAllOrders(type, firstDate, secondDate, val, "");

                if (!allOrders.isEmpty()) {
                    for (Orders o : allOrders) {
                        String orderId = o.getOrderId();
                        String customerId = o.getCustomerId();
                        String date = o.getDate();
                        String hComingDate = o.gethComingDate();
                        String type = o.getType();
                        double totalAmount = o.getTotalAmount();
                        double advance = o.getAdvance();
                        double discount = o.getDiscount();
                        boolean isOrderClosed = o.isIsOrderClosed();

                        Object row[] = {orderId, customerId, date, hComingDate, type, totalAmount, advance, discount, isOrderClosed};

                        detailDTM.addRow(row);

                    }
                } else {
                    JOptionPane.showMessageDialog(ViewOrdersForm.this, "No Such a Result Found..", "Warring", JOptionPane.WARNING_MESSAGE);
                }

            } else {

                ArrayList<Orders> allOrders = OrderController.getAllOrders(type, firstDate, secondDate, val, city);

                if (!allOrders.isEmpty()) {
                    for (Orders o : allOrders) {
                        String orderId = o.getOrderId();
                        String customerId = o.getCustomerId();
                        String date = o.getDate();
                        String hComingDate = o.gethComingDate();
                        String type = o.getType();
                        double totalAmount = o.getTotalAmount();
                        double advance = o.getAdvance();
                        double discount = o.getDiscount();
                        boolean isOrderClosed = o.isIsOrderClosed();

                        Object row[] = {orderId, customerId, date, hComingDate, type, totalAmount, advance, discount, isOrderClosed};

                        detailDTM.addRow(row);
                    }
                } else {
                    JOptionPane.showMessageDialog(ViewOrdersForm.this, "No Such a Result Found..", "Warring", JOptionPane.WARNING_MESSAGE);
                }

            }
        } catch (ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(ViewOrdersForm.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(ViewOrdersForm.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private void getOrdersByMonth(String ty, int val) {
        detailDTM.setRowCount(0);

        try {
            if (val == 0) {
                ArrayList<Orders> allOrders = OrderController.getAllOrdersByMonth(type, year, formatMonth, val, "");
                
                
                if (!allOrders.isEmpty()) {
                    for (Orders o : allOrders) {
                        String orderId = o.getOrderId();
                        String customerId = o.getCustomerId();
                        String date = o.getDate();
                        String hComingDate = o.gethComingDate();
                        String type = o.getType();
                        double totalAmount = o.getTotalAmount();
                        double advance = o.getAdvance();
                        double discount = o.getDiscount();
                        boolean isOrderClosed = o.isIsOrderClosed();

                        Object row[] = {orderId, customerId, date, hComingDate, type, totalAmount, advance, discount, isOrderClosed};

                        detailDTM.addRow(row);

                    }
                } else {
                    //Object row[] = {"No data", "No data", "No data", "No data", "No data", 0.0, 0.0, 0.0, null};

                    //detailDTM.addRow(row);
                    JOptionPane.showMessageDialog(ViewOrdersForm.this, "No Such a Result Found..", "Warring", JOptionPane.WARNING_MESSAGE);
                    
                }

            } else {
                
                
                
                
                ArrayList<Orders> allOrders = OrderController.getAllOrdersByMonth(type, year, formatMonth, val, city);

                if (!allOrders.isEmpty()) {
                    for (Orders o : allOrders) {
                        String orderId = o.getOrderId();
                        String customerId = o.getCustomerId();
                        String date = o.getDate();
                        String hComingDate = o.gethComingDate();
                        String type = o.getType();
                        double totalAmount = o.getTotalAmount();
                        double advance = o.getAdvance();
                        double discount = o.getDiscount();
                        boolean isOrderClosed = o.isIsOrderClosed();

                        Object row[] = {orderId, customerId, date, hComingDate, type, totalAmount, advance, discount, isOrderClosed};

                        detailDTM.addRow(row);
                    }
                } else {
                    JOptionPane.showMessageDialog(ViewOrdersForm.this, "No Such a Result Found..", "Warring", JOptionPane.WARNING_MESSAGE);
                }

            }
        } catch (ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(ViewOrdersForm.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(ViewOrdersForm.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    private void getOrderByName(String selectedOrderId){
        detailDTM.setRowCount(0);
        try {
            ArrayList<Orders> allOrders = OrderController.getAllOrdersByName(selectedOrderId);
            
            
            if (!allOrders.isEmpty()) {
                for (Orders o : allOrders) {
                    String orderId = o.getOrderId();
                    String customerId = o.getCustomerId();
                    String date = o.getDate();
                    String hComingDate = o.gethComingDate();
                    String type = o.getType();
                    double totalAmount = o.getTotalAmount();
                    double advance = o.getAdvance();
                    double discount = o.getDiscount();
                    boolean isOrderClosed = o.isIsOrderClosed();
                    
                    Object row[] = {orderId, customerId, date, hComingDate, type, totalAmount, advance, discount, isOrderClosed};
                    
                    detailDTM.addRow(row);
                    
                }
            }
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(ViewOrdersForm.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(ViewOrdersForm.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private void clickingRadioBtns() {
        if ((firstDate != null) && (secondDate != null)) {
            
            if ((photographyRadio.isSelected()) && (photographyRadio.isEnabled())) {
                type = "Photo";
                getOrders("Photo", 0);                
            } else if ((videographyRadio.isSelected()) && (videographyRadio.isEnabled())) {
                type = "Video";
                getOrders("Video", 0);                
            } else if ((bothRadio.isSelected()) && (bothRadio.isEnabled())) {
                type = "Photo/Video";
                getOrders("Photo/Video", 0);               
            } else if (categoryAllCheckBox.isSelected()) {
                type = "all";
                getOrders("all", 0);                
            }
        }else{
            if ((photographyRadio.isSelected()) && (photographyRadio.isEnabled())) {
                type = "Photo";
                
                getOrdersByMonth(type, 0);
            } else if ((videographyRadio.isSelected()) && (videographyRadio.isEnabled())) {
                type = "Video";
                
                getOrdersByMonth(type, 0);
            } else if ((bothRadio.isSelected()) && (bothRadio.isEnabled())) {
                type = "Photo/Video";
                
                getOrdersByMonth(type, 0);
            } else if (categoryAllCheckBox.isSelected()) {
                type = "all";
                
                getOrdersByMonth(type, 0);
            }
        }
    }

    private void getCity() {
        try {
            ArrayList<String> orderCityes = OrderController.getOrderCityes();
            for (String s : orderCityes) {
                cityCombo.addItem(s);
            }
        } catch (ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(ViewOrdersForm.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(ViewOrdersForm.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        componentPanel = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        orderCombo = new AutoCompleteCombo();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        cityCombo = new AutoCompleteCombo();
        commonLoadPanel = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        detailTable = new javax.swing.JTable();
        insPanel = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        insTable = new javax.swing.JTable();
        jLabel5 = new javax.swing.JLabel();
        dueAmountLbl = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        videographyRadio = new javax.swing.JRadioButton();
        photographyRadio = new javax.swing.JRadioButton();
        bothRadio = new javax.swing.JRadioButton();
        categoryAllCheckBox = new javax.swing.JCheckBox();
        customerPanel = new javax.swing.JPanel();
        jScrollPane4 = new javax.swing.JScrollPane();
        customerTable = new javax.swing.JTable();
        addCustomerDetailBtn = new javax.swing.JButton();
        jPanel6 = new javax.swing.JPanel();
        secondCombo = new org.freixas.jcalendar.JCalendarCombo();
        firstCombo = new org.freixas.jcalendar.JCalendarCombo();
        yearChooser = new com.toedter.calendar.JYearChooser();
        monthChooser = new com.toedter.calendar.JMonthChooser();
        jPanel3 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();

        setName("orderframe"); // NOI18N
        setPreferredSize(new java.awt.Dimension(1127, 670));

        jPanel4.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        orderCombo.setEditable(true);
        orderCombo.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        orderCombo.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(51, 51, 51)));
        orderCombo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                orderComboActionPerformed(evt);
            }
        });

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(51, 51, 51));
        jLabel2.setText("Select Customer Name :");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addGap(8, 8, 8)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(orderCombo, javax.swing.GroupLayout.PREFERRED_SIZE, 556, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(orderCombo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel3.setText("By City");

        cityCombo.setEditable(true);
        cityCombo.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        cityCombo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cityComboActionPerformed(evt);
            }
        });

        commonLoadPanel.setMinimumSize(new java.awt.Dimension(83, 33));

        jPanel5.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Order Details", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 1, 16), new java.awt.Color(78, 2, 21))); // NOI18N

        detailTable.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        detailTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Order Id", "Customer Name", "Wedding Date", "HomeComing Date", "Category", "Total Amount", "Advance", "Discount", "Is Order Closed"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Object.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Double.class, java.lang.Double.class, java.lang.Double.class, java.lang.Boolean.class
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
            detailTable.getColumnModel().getColumn(1).setMinWidth(180);
            detailTable.getColumnModel().getColumn(1).setMaxWidth(200);
            detailTable.getColumnModel().getColumn(2).setMinWidth(100);
            detailTable.getColumnModel().getColumn(2).setMaxWidth(110);
            detailTable.getColumnModel().getColumn(3).setMinWidth(100);
            detailTable.getColumnModel().getColumn(3).setMaxWidth(110);
            detailTable.getColumnModel().getColumn(4).setMinWidth(90);
            detailTable.getColumnModel().getColumn(4).setMaxWidth(100);
            detailTable.getColumnModel().getColumn(5).setMinWidth(100);
            detailTable.getColumnModel().getColumn(5).setMaxWidth(110);
            detailTable.getColumnModel().getColumn(6).setMinWidth(100);
            detailTable.getColumnModel().getColumn(6).setMaxWidth(110);
            detailTable.getColumnModel().getColumn(7).setMinWidth(100);
            detailTable.getColumnModel().getColumn(7).setMaxWidth(110);
            detailTable.getColumnModel().getColumn(8).setMinWidth(70);
            detailTable.getColumnModel().getColumn(8).setMaxWidth(80);
        }

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 1010, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 335, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        javax.swing.GroupLayout commonLoadPanelLayout = new javax.swing.GroupLayout(commonLoadPanel);
        commonLoadPanel.setLayout(commonLoadPanelLayout);
        commonLoadPanelLayout.setHorizontalGroup(
            commonLoadPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(commonLoadPanelLayout.createSequentialGroup()
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        commonLoadPanelLayout.setVerticalGroup(
            commonLoadPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, commonLoadPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, 382, javax.swing.GroupLayout.PREFERRED_SIZE))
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
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(insPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(dueAmountLbl)))
        );

        jPanel2.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel4.setText("Select Category :");

        videographyRadio.setFont(new java.awt.Font("Lucida Sans Typewriter", 1, 18)); // NOI18N
        videographyRadio.setForeground(new java.awt.Color(102, 102, 102));
        videographyRadio.setText("Videography [F2]");
        videographyRadio.setEnabled(false);
        videographyRadio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                videographyRadioActionPerformed(evt);
            }
        });

        photographyRadio.setFont(new java.awt.Font("Lucida Sans Typewriter", 1, 18)); // NOI18N
        photographyRadio.setForeground(new java.awt.Color(204, 0, 0));
        photographyRadio.setText("Photography [F1]");
        photographyRadio.setEnabled(false);
        photographyRadio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                photographyRadioActionPerformed(evt);
            }
        });

        bothRadio.setFont(new java.awt.Font("Lucida Sans Typewriter", 1, 18)); // NOI18N
        bothRadio.setText("Both [F3]");
        bothRadio.setEnabled(false);
        bothRadio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bothRadioActionPerformed(evt);
            }
        });

        categoryAllCheckBox.setFont(new java.awt.Font("Meiryo UI", 1, 14)); // NOI18N
        categoryAllCheckBox.setForeground(new java.awt.Color(204, 0, 51));
        categoryAllCheckBox.setText("All");
        categoryAllCheckBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                categoryAllCheckBoxActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(categoryAllCheckBox)
                .addGap(12, 12, 12)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(photographyRadio)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(videographyRadio)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(bothRadio, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(22, 22, 22))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(photographyRadio)
                    .addComponent(videographyRadio)
                    .addComponent(bothRadio)
                    .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(categoryAllCheckBox))
                .addContainerGap(11, Short.MAX_VALUE))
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
                .addComponent(jScrollPane4, javax.swing.GroupLayout.DEFAULT_SIZE, 27, Short.MAX_VALUE)
                .addContainerGap())
        );

        addCustomerDetailBtn.setText("Customer more  Details");
        addCustomerDetailBtn.setEnabled(false);
        addCustomerDetailBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addCustomerDetailBtnActionPerformed(evt);
            }
        });

        jPanel6.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        secondCombo.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 0, 0), 1, true));
        secondCombo.setDayFont(new java.awt.Font("0KDBOLIDDA", 1, 14)); // NOI18N
        secondCombo.setEnabled(false);
        secondCombo.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        secondCombo.addDateListener(new org.freixas.jcalendar.DateListener() {
            public void dateChanged(org.freixas.jcalendar.DateEvent evt) {
                secondComboDateChanged(evt);
            }
        });
        secondCombo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                secondComboActionPerformed(evt);
            }
        });

        firstCombo.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 0, 0), 1, true));
        firstCombo.setDayFont(new java.awt.Font("0KDBOLIDDA", 1, 14)); // NOI18N
        firstCombo.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        firstCombo.addDateListener(new org.freixas.jcalendar.DateListener() {
            public void dateChanged(org.freixas.jcalendar.DateEvent evt) {
                firstComboDateChanged(evt);
            }
        });
        firstCombo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                firstComboActionPerformed(evt);
            }
        });

        yearChooser.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 0, 51), 2));
        yearChooser.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        yearChooser.addPropertyChangeListener(new java.beans.PropertyChangeListener() {
            public void propertyChange(java.beans.PropertyChangeEvent evt) {
                yearChooserPropertyChange(evt);
            }
        });

        monthChooser.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 0, 51), 2));
        monthChooser.setForeground(new java.awt.Color(204, 0, 51));
        monthChooser.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        monthChooser.addPropertyChangeListener(new java.beans.PropertyChangeListener() {
            public void propertyChange(java.beans.PropertyChangeEvent evt) {
                monthChooserPropertyChange(evt);
            }
        });

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(yearChooser, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(monthChooser, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(firstCombo, javax.swing.GroupLayout.PREFERRED_SIZE, 218, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(secondCombo, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(firstCombo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(yearChooser, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(monthChooser, javax.swing.GroupLayout.DEFAULT_SIZE, 32, Short.MAX_VALUE)
                    .addComponent(secondCombo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        javax.swing.GroupLayout componentPanelLayout = new javax.swing.GroupLayout(componentPanel);
        componentPanel.setLayout(componentPanelLayout);
        componentPanelLayout.setHorizontalGroup(
            componentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(componentPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(componentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(commonLoadPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(componentPanelLayout.createSequentialGroup()
                        .addGroup(componentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(insPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(customerPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(componentPanelLayout.createSequentialGroup()
                                .addGap(8, 8, 8)
                                .addGroup(componentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addGroup(componentPanelLayout.createSequentialGroup()
                                        .addComponent(jLabel3)
                                        .addGap(18, 18, 18)
                                        .addComponent(cityCombo, javax.swing.GroupLayout.PREFERRED_SIZE, 237, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(addCustomerDetailBtn))
                                    .addComponent(jPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                        .addGap(0, 13, Short.MAX_VALUE)))
                .addContainerGap())
        );
        componentPanelLayout.setVerticalGroup(
            componentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(componentPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(componentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(cityCombo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(addCustomerDetailBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(commonLoadPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(insPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(customerPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(5, 5, 5))
        );

        jScrollPane1.setViewportView(componentPanel);

        jLabel1.setFont(new java.awt.Font("Exo 2.0", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(204, 0, 51));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("View Orders");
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

    private void firstComboDateChanged(org.freixas.jcalendar.DateEvent evt) {//GEN-FIRST:event_firstComboDateChanged
        DateFormat formatDate = new SimpleDateFormat("yyyy-MM-dd");
        firstDate = formatDate.format(firstCombo.getDate());

    }//GEN-LAST:event_firstComboDateChanged

    private void firstComboActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_firstComboActionPerformed
        if (firstDate != null) {
            secondCombo.setEnabled(true);
        } else {
            secondCombo.setEnabled(false);
        }
    }//GEN-LAST:event_firstComboActionPerformed

    private void secondComboDateChanged(org.freixas.jcalendar.DateEvent evt) {//GEN-FIRST:event_secondComboDateChanged
        DateFormat formatDate = new SimpleDateFormat("yyyy-MM-dd");
        secondDate = formatDate.format(secondCombo.getDate());
        if (photographyRadio.isSelected()&& (photographyRadio.isEnabled())) {
            type = "Photo";
            getOrders("Photo", 0);
        } else if (videographyRadio.isSelected() && (videographyRadio.isEnabled())) {
            type = "Video";
            getOrders("Video", 0);
        } else if (bothRadio.isSelected()&& (bothRadio.isEnabled())) {
            type = "Photo/Video";
            getOrders("Photo/Video", 0);
        } else if (categoryAllCheckBox.isSelected()) {
            type = "all";
            getOrders("all", 0);
        }
    }//GEN-LAST:event_secondComboDateChanged

    private void secondComboActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_secondComboActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_secondComboActionPerformed

    private void cityComboActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cityComboActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cityComboActionPerformed

    private void orderComboActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_orderComboActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_orderComboActionPerformed

    private void videographyRadioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_videographyRadioActionPerformed
        clickingRadioBtns();
    }//GEN-LAST:event_videographyRadioActionPerformed

    private void photographyRadioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_photographyRadioActionPerformed
        clickingRadioBtns();
    }//GEN-LAST:event_photographyRadioActionPerformed

    private void bothRadioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bothRadioActionPerformed
        clickingRadioBtns();
    }//GEN-LAST:event_bothRadioActionPerformed

    private void categoryAllCheckBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_categoryAllCheckBoxActionPerformed
        if (categoryAllCheckBox.isSelected()) {
            photographyRadio.setSelected(false);

            photographyRadio.setEnabled(false);
            videographyRadio.setEnabled(false);
            bothRadio.setEnabled(false);
            clickingRadioBtns();
        } else {
            photographyRadio.setEnabled(true);
            videographyRadio.setEnabled(true);
            bothRadio.setEnabled(true);
            photographyRadio.setSelected(true);
            clickingRadioBtns();
        }
    }//GEN-LAST:event_categoryAllCheckBoxActionPerformed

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

                    String type1 = (String) detailTable.getValueAt(selectedRow, 4);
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
                Logger.getLogger(ViewOrdersForm.class.getName()).log(Level.SEVERE, null, ex);
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
                Logger.getLogger(ViewOrdersForm.class.getName()).log(Level.SEVERE, null, ex);
            }

        } else {
            addCustomerDetailBtn.setEnabled(false);
        }


    }//GEN-LAST:event_detailTableMouseClicked

    private void addCustomerDetailBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addCustomerDetailBtnActionPerformed
        ViewCustomerDetails cd = new ViewCustomerDetails(null, true, orderId); //.setVisible(true);
        cd.setVisible(true);
        //cd.setCustomerDetails(orderId); 
    }//GEN-LAST:event_addCustomerDetailBtnActionPerformed

    private void yearChooserPropertyChange(java.beans.PropertyChangeEvent evt) {//GEN-FIRST:event_yearChooserPropertyChange
        
        year = yearChooser.getYear();
        getMonth = monthChooser.getMonth();
        realMonth = getMonth + 1;
        formatMonth = format.format(realMonth);
        
        if (photographyRadio.isSelected() && (photographyRadio.isEnabled())) {
            type = "Photo";
            getOrdersByMonth("Photo", 0);
        } else if (videographyRadio.isSelected() && (videographyRadio.isEnabled())) {
            type = "Video";
            getOrdersByMonth("Video", 0);
        } else if (bothRadio.isSelected() && (bothRadio.isEnabled())) {
            type = "Photo/Video";
            getOrdersByMonth("Photo/Video", 0);
        } else if (categoryAllCheckBox.isSelected()) {
            
            type = "all";
            getOrdersByMonth("all", 0);
        }

    }//GEN-LAST:event_yearChooserPropertyChange

    private void monthChooserPropertyChange(java.beans.PropertyChangeEvent evt) {//GEN-FIRST:event_monthChooserPropertyChange

        getMonth = monthChooser.getMonth();
        realMonth = getMonth + 1;
        formatMonth = format.format(realMonth);
        
        if (photographyRadio.isSelected() && (photographyRadio.isEnabled())) {
        
            type = "Photo";
            getOrdersByMonth("Photo", 0);
        } else if (videographyRadio.isSelected() && (videographyRadio.isEnabled())) {
        
            type = "Video";
            getOrdersByMonth("Video", 0);
        } else if (bothRadio.isSelected() && (bothRadio.isEnabled())) {
            
            type = "Photo/Video";
            getOrdersByMonth("Photo/Video", 0);
        } else if (categoryAllCheckBox.isSelected()) {
            
            type = "all";
            getOrdersByMonth("all", 0);
        }
    }//GEN-LAST:event_monthChooserPropertyChange


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton addCustomerDetailBtn;
    public static javax.swing.JRadioButton bothRadio;
    private javax.swing.JCheckBox categoryAllCheckBox;
    public static javax.swing.JComboBox cityCombo;
    private javax.swing.JPanel commonLoadPanel;
    private javax.swing.JPanel componentPanel;
    private javax.swing.JPanel customerPanel;
    private javax.swing.JTable customerTable;
    private javax.swing.JTable detailTable;
    private javax.swing.JLabel dueAmountLbl;
    private org.freixas.jcalendar.JCalendarCombo firstCombo;
    private javax.swing.JPanel insPanel;
    private javax.swing.JTable insTable;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private com.toedter.calendar.JMonthChooser monthChooser;
    public static javax.swing.JComboBox orderCombo;
    public static javax.swing.JRadioButton photographyRadio;
    private org.freixas.jcalendar.JCalendarCombo secondCombo;
    public static javax.swing.JRadioButton videographyRadio;
    private com.toedter.calendar.JYearChooser yearChooser;
    // End of variables declaration//GEN-END:variables
}
