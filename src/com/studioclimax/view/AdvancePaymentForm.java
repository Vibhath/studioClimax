/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.studioclimax.view;

import com.studioclimax.AutoCompleteCombo;
import com.studioclimax.IDGenerator;
import com.studioclimax.controller.InstalmentContoller;
import com.studioclimax.controller.OrderController;
import com.studioclimax.controller.SettingsController;
import com.studioclimax.guicomponants.AdvancePhotoT;
import com.studioclimax.guicomponants.AdvanceVideoT;
import com.studioclimax.model.Customer;
import com.studioclimax.model.OrderDetail;
import com.studioclimax.model.Orders;
import java.awt.Color;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.sql.SQLException;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

/**
 *
 * @author Vibhath
 */
public class AdvancePaymentForm extends javax.swing.JInternalFrame {

    private AdvancePhotoT advanceP = new AdvancePhotoT();

    private AdvanceVideoT advanceV = new AdvanceVideoT();

    public static HashMap<String, String> advanceOrderMap;

    private int DFrate;

    private JTextField advanceOrderTxt;
    
    private NumberFormat priceFormat = NumberFormat.getInstance();

    public AdvancePaymentForm() {
        initComponents();

        DFrate = 80;
        
        priceFormat.setGroupingUsed(true);

        advanceOrderTxt = (JTextField) orderCombo.getEditor().getEditorComponent();

        //load photography panel
        commonLoadPanel.removeAll();
        commonLoadPanel.add(advanceP.photoPanel);

        //load button  panel
        videoLoadPanel.removeAll();
        videoLoadPanel.setSize(advanceP.btnPanel.getWidth(), videoLoadPanel.getWidth());
        videoLoadPanel.add(advanceP.btnPanel);

        //load amount panel
        loadAmountPanel.removeAll();
        loadAmountPanel.add(advanceP.advancePanel);

        loadPVBtnPanel.removeAll();
        loadLastId();

        loadOrdersIntoCombo();

        advanceOrderTxt.addKeyListener(new KeyAdapter() {

            @Override
            public void keyReleased(KeyEvent e) {
                super.keyReleased(e);
                if (e.getKeyCode() == e.VK_ENTER && (!advanceOrderTxt.getText().trim().isEmpty())) { // && (!itemCategoryTxt.getText().trim().isEmpty())
                    String text = advanceOrderTxt.getText();
                    String id = null;
                    if (text.contains("-")) {
                        String[] split = text.split("-");
                        if(split.length>=1){
                            id = split[1];
                        }
                    }

                    orderIdLbl.setText(id);
                    if (id != null) {
                        CheckOrderType(id);

                    } else {
                        JOptionPane.showMessageDialog(AdvancePaymentForm.this, "No Such a Result Found..", "Warring", JOptionPane.WARNING_MESSAGE);

                    }
                    addCustomerDetailBtn.setEnabled(true);
                } else {
                    addCustomerDetailBtn.setEnabled(false);
                }
            }

        });

    }

    public static void loadOrdersIntoCombo() {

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

    private void CheckOrderType(String id) {
        try {
            String type = OrderController.CheckOrderTypeC(id);

            if (type != null) {
                if (type.equals("Photo")) {
                    loadTables(1);
                    getOrderDetails(id, type);
                } else if (type.equals("Video")) {
                    loadTables(2);
                    getOrderDetails(id, type);
                } else {
                    loadTables(3);
                    getOrderDetails(id, type);
                }
            } else {
                JOptionPane.showMessageDialog(AdvancePaymentForm.this, "No Such a Result Found..", "Warring", JOptionPane.WARNING_MESSAGE);
            }

        } catch (ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(UpdateOrderForm.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(UpdateOrderForm.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private void getOrderDetails(String id, String type) {
        String table = "";
        String coloum = "";

        if (type.equals("Photo")) {
            table = "photographyorder";
            coloum = "pAmount";
        } else if (type.equals("Video")) {
            table = "videographyorder";
            coloum = "vAmount";
        } else {
            table = "photographyorder";
            coloum = "pAmount";
        }

        try {
            double advance = 0;
            double totalAmount = 0;
            double dueAmount = 0;
            double pAmount = 0;
            String pName = "";

            ArrayList<Orders> advanceList = InstalmentContoller.GetAdvanceDetails(id, type, table, coloum);

            ArrayList<OrderDetail> orderDetailList = null;
            for (Orders o : advanceList) {
                advance = o.getAdvance();
                totalAmount = o.getTotalAmount();
                dueAmount = o.getDiscount();

                String advanceFormat = priceFormat.format(advance);
                paidUpAmLbl.setText(advanceFormat);
                
                String dueAmountFormat = priceFormat.format(dueAmount);
                dueAmountLbl.setText(dueAmountFormat);
                
                String totalAmountFormat = priceFormat.format(totalAmount);
                totalAmountLbl.setText(totalAmountFormat);

                pAmount = o.getpAmount();
                pName = o.getTime();

                orderDetailList = o.getOrderDetailList();

            }

            DFrate = SettingsController.getDateFixRate();

            double pp = (advance / totalAmount) * 100;
            String format = String.format("%.2f", pp);
            paidUpPrasentageLbl.setText(format + "%");

            boolean b = (advance / totalAmount) * 100 < DFrate;

            if (b) {
                double hh = ((DFrate / 100d) * totalAmount) - advance;//
                String hhFormat = priceFormat.format(hh);
                duePTxt.setText("The Amount which should be given for " + DFrate + "% : " + hhFormat);
            } else {
                duePTxt.setText("");
            }
            if (pp >= DFrate) {

                pgb.setForeground(Color.GREEN);
                pgb.setValue((int) pp);
            } else {
                pgb.setForeground(Color.red);
                pgb.setValue((int) pp);
            }

            if (type.equals("Photo")) {
                AdvancePhotoT.setPhotoOrderData(orderDetailList, totalAmount, dueAmount,1,id);
                AdvancePhotoT.pNLabelphoto.setText(pName);
                
                String formated = priceFormat.format(pAmount);
                AdvancePhotoT.pPriceLbl.setText(formated);
                
            } else if (type.equals("Video")) {
                AdvanceVideoT.setVideoOrderData(orderDetailList, totalAmount, dueAmount,1,id);
                AdvanceVideoT.pNLabelVideo.setText(pName);
                
                String formated = priceFormat.format(pAmount);
                AdvanceVideoT.VPriceLbl.setText(formated);
                
            } else {
                AdvancePhotoT.setPVOrderDetails(id, totalAmount, dueAmount,1);
            }
        } catch (ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(AdvancePaymentForm.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(AdvancePaymentForm.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public static void loadLastId() {

        try {
            String nextid = IDGenerator.getNextid("IS", "instalments", "insId");
            lblInvoiceIns.setText(nextid);
        } catch (ClassNotFoundException ex) {

            Logger.getLogger(AddOrderForm.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(AddOrderForm.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(AddOrderForm.class.getName()).log(Level.SEVERE, null, ex);
        }

    }

    private void loadTables(int b) {
        // load both photography panel & videography
        if (b == 3) {
            // load videography panel  876, 124
            videoLoadPanel.removeAll();
            videoLoadPanel.add(advanceV.videoPanel);

            // load photography Panel                     
            commonLoadPanel.removeAll();
            commonLoadPanel.add(advanceP.photoPanel);

            //load both video & photo amount panel
            loadAmountPanel.removeAll();
            loadAmountPanel.add(advanceP.advancePanel);

            //laod both video & photo Button Panel
            loadPVBtnPanel.removeAll();
            loadPVBtnPanel.add(advanceP.photoVideoBtnPanel);
        } else if (b == 1) {
            //load photography panel
            commonLoadPanel.removeAll();
            commonLoadPanel.add(advanceP.photoPanel);

            //load button  panel
            videoLoadPanel.removeAll();
            videoLoadPanel.setSize(advanceP.btnPanel.getWidth(), videoLoadPanel.getWidth());
            videoLoadPanel.add(advanceP.btnPanel);

            //load amount panel
            loadAmountPanel.removeAll();
            loadAmountPanel.add(advanceP.advancePanel);

            loadPVBtnPanel.removeAll();
        } else if (b == 2) {
            //load videography panel
            commonLoadPanel.removeAll();
            commonLoadPanel.add(advanceV.videoPanel);

            // load button panel
            videoLoadPanel.removeAll();
            videoLoadPanel.setSize(advanceV.btnPanel.getWidth(), videoLoadPanel.getWidth());
            videoLoadPanel.add(advanceV.btnPanel);

            // load amount panel
            loadAmountPanel.removeAll();
            loadAmountPanel.add(advanceV.advancePanel);

            loadPVBtnPanel.removeAll();
        }

        videoLoadPanel.updateUI();
        commonLoadPanel.updateUI();
        loadAmountPanel.updateUI();
        loadPVBtnPanel.updateUI();

//        timer = new Timer(90, new ActionListener() {
//
//            @Override
//            public void actionPerformed(ActionEvent e) {
//                System.out.println("GHGHGH");
//                if(b==3){
//                    
//                    if(videoLoadPanel.getComponents().length==0){
//                    timer.stop();
//                    return;
//                    }
//
//
//                    videoLoadPanel.setSize(videoLoadPanel.getWidth(), 670+109); 
//                    loadAmountPanel.setSize(300, 205);
//                    componentPanel.setSize(componentPanel.getWidth(), componentPanel.getHeight()+450); //865, 459
//                    if(videoLoadPanel.getHeight()>= videoLoadPanel.getComponent(0).getHeight()){
//                        timer.stop();
//                    }
//                }
//                
//            }
//        });
//        timer.start();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        componentPanel = new javax.swing.JPanel();
        commonLoadPanel = new javax.swing.JPanel();
        videoLoadPanel = new javax.swing.JPanel();
        loadAmountPanel = new javax.swing.JPanel();
        loadPVBtnPanel = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        orderCombo = new AutoCompleteCombo();
        jLabel7 = new javax.swing.JLabel();
        duePTxt = new javax.swing.JLabel();
        dueAmountLbl = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        paidUpAmLbl = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        totalAmountLbl = new javax.swing.JLabel();
        paidUpPrasentageLbl = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        pgb = new javax.swing.JProgressBar();
        jPanel7 = new javax.swing.JPanel();
        lblInvoiceIns = new javax.swing.JLabel();
        invoiceLabel2 = new javax.swing.JLabel();
        orderIdLbl = new javax.swing.JLabel();
        addCustomerDetailBtn = new javax.swing.JButton();
        personComboIns = new javax.swing.JComboBox();
        jPanel3 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();

        setName("orderframe"); // NOI18N
        setPreferredSize(new java.awt.Dimension(1127, 670));

        commonLoadPanel.setMinimumSize(new java.awt.Dimension(83, 33));

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel4.setText("Select Order :");

        orderCombo.setEditable(true);
        orderCombo.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        orderCombo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                orderComboActionPerformed(evt);
            }
        });

        jLabel7.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel7.setText("Due Amount :");

        duePTxt.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        duePTxt.setText("The Amount which should be given :  00.00");

        dueAmountLbl.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        dueAmountLbl.setText("00. 000");

        jLabel10.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel10.setText("Paid up Amount :");

        paidUpAmLbl.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        paidUpAmLbl.setText("00. 000");

        jLabel12.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel12.setText("Total Amount :");

        totalAmountLbl.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        totalAmountLbl.setText("00. 000");

        paidUpPrasentageLbl.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        paidUpPrasentageLbl.setText("00.00%");

        jLabel15.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel15.setText("Progress Of paid up amount :");

        pgb.setBackground(new java.awt.Color(204, 204, 204));
        pgb.setForeground(new java.awt.Color(204, 0, 0));
        pgb.setToolTipText("");

        lblInvoiceIns.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblInvoiceIns.setText("jLabel2");

        invoiceLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        invoiceLabel2.setText("Invoice #");

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(invoiceLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblInvoiceIns)
                .addContainerGap())
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(invoiceLabel2)
                    .addComponent(lblInvoiceIns))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        orderIdLbl.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        orderIdLbl.setText("0");

        addCustomerDetailBtn.setText("Customer Details");
        addCustomerDetailBtn.setEnabled(false);
        addCustomerDetailBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addCustomerDetailBtnActionPerformed(evt);
            }
        });

        personComboIns.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        personComboIns.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Mr", "Ms", "Mrs", "Miss" }));

        javax.swing.GroupLayout componentPanelLayout = new javax.swing.GroupLayout(componentPanel);
        componentPanel.setLayout(componentPanelLayout);
        componentPanelLayout.setHorizontalGroup(
            componentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(componentPanelLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addGroup(componentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(componentPanelLayout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addGroup(componentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(componentPanelLayout.createSequentialGroup()
                                .addGroup(componentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel12)
                                    .addComponent(jLabel10))
                                .addGap(32, 32, 32)
                                .addGroup(componentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addGroup(componentPanelLayout.createSequentialGroup()
                                        .addComponent(paidUpAmLbl, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(paidUpPrasentageLbl, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(componentPanelLayout.createSequentialGroup()
                                        .addComponent(dueAmountLbl, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(duePTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 441, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(componentPanelLayout.createSequentialGroup()
                                        .addComponent(totalAmountLbl, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jLabel15)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(pgb, javax.swing.GroupLayout.PREFERRED_SIZE, 369, javax.swing.GroupLayout.PREFERRED_SIZE))))
                            .addGroup(componentPanelLayout.createSequentialGroup()
                                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(personComboIns, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(orderCombo, javax.swing.GroupLayout.PREFERRED_SIZE, 438, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(14, 14, 14)
                                .addComponent(orderIdLbl, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(addCustomerDetailBtn)))
                        .addGap(9, 9, 9)
                        .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(componentPanelLayout.createSequentialGroup()
                        .addGroup(componentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(commonLoadPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 790, Short.MAX_VALUE)
                            .addComponent(videoLoadPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(componentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(loadAmountPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 213, Short.MAX_VALUE)
                            .addComponent(loadPVBtnPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addGap(0, 0, 0))
        );
        componentPanelLayout.setVerticalGroup(
            componentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(componentPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(componentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(componentPanelLayout.createSequentialGroup()
                        .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(loadAmountPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(loadPVBtnPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(componentPanelLayout.createSequentialGroup()
                        .addGroup(componentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(orderCombo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(orderIdLbl, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(addCustomerDetailBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(personComboIns, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(componentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel10)
                            .addComponent(paidUpAmLbl)
                            .addComponent(paidUpPrasentageLbl))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(componentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel7)
                            .addComponent(dueAmountLbl)
                            .addComponent(duePTxt))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(componentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(componentPanelLayout.createSequentialGroup()
                                .addGroup(componentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel12)
                                    .addComponent(totalAmountLbl))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 34, Short.MAX_VALUE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, componentPanelLayout.createSequentialGroup()
                                .addGroup(componentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(pgb, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel15))
                                .addGap(18, 18, 18)))
                        .addComponent(commonLoadPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 460, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(videoLoadPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 208, Short.MAX_VALUE))))
        );

        jScrollPane1.setViewportView(componentPanel);

        jLabel1.setFont(new java.awt.Font("Exo 2.0", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(204, 0, 51));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Pay Instalments");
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

    private void addCustomerDetailBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addCustomerDetailBtnActionPerformed
        new ShowCustomerDetails(null, true,"add").setVisible(true);
    }//GEN-LAST:event_addCustomerDetailBtnActionPerformed

    private void orderComboActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_orderComboActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_orderComboActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton addCustomerDetailBtn;
    private javax.swing.JPanel commonLoadPanel;
    private javax.swing.JPanel componentPanel;
    public static javax.swing.JLabel dueAmountLbl;
    private javax.swing.JLabel duePTxt;
    private javax.swing.JLabel invoiceLabel2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JScrollPane jScrollPane1;
    public static javax.swing.JLabel lblInvoiceIns;
    private javax.swing.JPanel loadAmountPanel;
    private javax.swing.JPanel loadPVBtnPanel;
    public static javax.swing.JComboBox orderCombo;
    public static javax.swing.JLabel orderIdLbl;
    public static javax.swing.JLabel paidUpAmLbl;
    private javax.swing.JLabel paidUpPrasentageLbl;
    public static javax.swing.JComboBox personComboIns;
    private javax.swing.JProgressBar pgb;
    public static javax.swing.JLabel totalAmountLbl;
    private javax.swing.JPanel videoLoadPanel;
    // End of variables declaration//GEN-END:variables
}
