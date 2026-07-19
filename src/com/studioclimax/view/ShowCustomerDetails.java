/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.studioclimax.view;

import com.studioclimax.IDGenerator;
import com.studioclimax.Validation;
import com.studioclimax.controller.CustomerController;
import com.studioclimax.model.Customer;
import java.io.IOException;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

/**
 *
 * @author Vibhath
 */
public class ShowCustomerDetails extends javax.swing.JDialog {

    private String selectedDate = " ";
    private String hselectedDate = " ";

    private String x;
    private String y;
    private String z;
    private String a;
    private String l;
    private String hL;
    private String date;
    private String hDate;

    public static Customer customer1;

    /**
     * Creates new form AddCustomerDetails
     */
    public ShowCustomerDetails(java.awt.Frame parent, boolean modal,String formType) {
        super(parent, modal);
        initComponents();
        setLocationRelativeTo(null);

//        Validation.validateChar(custNameTxt);
//        Validation.validateChar(cityTxt);
//        Validation.validateInt(contactNo1Txt);
//        Validation.validateInt(contactNo2Txt);
//        Validation.validatelength(contactNo1Txt, 10);
//        Validation.validatelength(contactNo2Txt, 10);

        //String text = (String) AdvancePaymentForm.orderCombo.getSelectedItem();
        if(formType.equalsIgnoreCase("add")){
            String id = AdvancePaymentForm.orderIdLbl.getText();
            setCustomerDetails(id);
        }else{
            String id = UpdateAdvanceForm.orderIdLblAd.getText();
            setCustomerDetails(id);
        }
        //enableBtns();

    }

    

    private void enableBtns() {

        x = custNameTxt.getText().trim();
        y = contactNo1Txt.getText().trim();
        z = addressLine1Txt.getText().trim();
        a = cityTxt.getText().trim();
        l = locationTxt.getText().trim();
        date = selectedDate;
        hDate = hselectedDate;
        hL = hCLocationTxt.getText();

        if ((!x.isEmpty()) && (!y.isEmpty()) && (!z.isEmpty()) && (!a.isEmpty()) && (!l.isEmpty() || (!hL.isEmpty())) && (date != " " || hDate != " ")) {
            customerUpdateBtn.setEnabled(true);
        } else {
            customerUpdateBtn.setEnabled(false);
        }
    }

    public void setCustomerDetails(String orderId) {

        DateFormat formatDate1 = new SimpleDateFormat("yyyy-MM-dd");
        String weddingDate = null;
        String hComingDate = null;
        try {
            Customer c = CustomerController.getAllCustomerData(orderId);

            cusIdLbl.setText(c.getCustomerId());
            custNameTxt.setText(c.getCustomerName());
            contactNo1Txt.setText(c.getContactNo1() + "");
            contactNo2Txt.setText(c.getContactNo2() + "");
            emailTxt.setText(c.getEmail());
            locationTxt.setText(c.getWeddingLocation());
            weddingDate = c.getWeddingDate().trim();

            if (!(weddingDate.equals("null")) && !(weddingDate.equals(""))) {

                functionDateCombo.setDate(formatDate1.parse(weddingDate));
                selectedDate = weddingDate;
            }else{
                functionDateCombo.setDate(null); 
            }
            otherDetailTArea.setText(c.getOtherDetails());
            addressLine1Txt.setText(c.getAddressLine1());
            addressLine2Txt.setText(c.getAddressLine2());
            cityTxt.setText(c.getCity());

            hComingDate = c.gethComingDate().trim();

            if (!(hComingDate.equals("null")) && !(hComingDate.equals(""))) {
                HCDateCombo.setDate(formatDate1.parse(hComingDate));
                hselectedDate = hComingDate;
            }else{
                HCDateCombo.setDate(null); 
            }
            hCLocationTxt.setText(c.gethComingLocation());

        } catch (ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(ShowCustomerDetails.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(ShowCustomerDetails.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ParseException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(ShowCustomerDetails.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        cusIdLbl = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        contactNo1Txt = new javax.swing.JTextField();
        emailTxt = new javax.swing.JTextField();
        custNameTxt = new javax.swing.JTextField();
        locationTxt = new javax.swing.JTextField();
        addressLine1Txt = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        addressLine2Txt = new javax.swing.JTextField();
        customerUpdateBtn = new javax.swing.JButton();
        jLabel11 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        otherDetailTArea = new javax.swing.JTextArea();
        jLabel12 = new javax.swing.JLabel();
        contactNo2Txt = new javax.swing.JTextField();
        jLabel13 = new javax.swing.JLabel();
        cityTxt = new javax.swing.JTextField();
        functionDateCombo = new org.freixas.jcalendar.JCalendarCombo();
        personCombo = new javax.swing.JComboBox();
        jLabel14 = new javax.swing.JLabel();
        HCDateCombo = new org.freixas.jcalendar.JCalendarCombo();
        jLabel15 = new javax.swing.JLabel();
        hCLocationTxt = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Exo 2.0", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 102, 102));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Customer Details");
        jPanel1.add(jLabel1);

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(51, 0, 0));
        jLabel2.setText("Customer Id :");

        cusIdLbl.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        cusIdLbl.setForeground(new java.awt.Color(51, 0, 0));
        cusIdLbl.setText("C001");

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(51, 0, 0));
        jLabel4.setText("Customer Name :");

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(51, 0, 0));
        jLabel5.setText("Contact No 1 :");

        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(51, 0, 0));
        jLabel6.setText("Address Line 1:");

        jLabel7.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(51, 0, 0));
        jLabel7.setText("E-mail :");

        jLabel8.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(51, 0, 0));
        jLabel8.setText("Wedding Date :");

        jLabel9.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(51, 0, 0));
        jLabel9.setText("Wedding Location :");

        contactNo1Txt.setEditable(false);
        contactNo1Txt.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        contactNo1Txt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                contactNo1TxtActionPerformed(evt);
            }
        });
        contactNo1Txt.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                contactNo1TxtKeyReleased(evt);
            }
        });

        emailTxt.setEditable(false);
        emailTxt.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        emailTxt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                emailTxtActionPerformed(evt);
            }
        });

        custNameTxt.setEditable(false);
        custNameTxt.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        custNameTxt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                custNameTxtActionPerformed(evt);
            }
        });
        custNameTxt.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                custNameTxtKeyReleased(evt);
            }
        });

        locationTxt.setEditable(false);
        locationTxt.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        locationTxt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                locationTxtActionPerformed(evt);
            }
        });
        locationTxt.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                locationTxtKeyReleased(evt);
            }
        });

        addressLine1Txt.setEditable(false);
        addressLine1Txt.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        addressLine1Txt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addressLine1TxtActionPerformed(evt);
            }
        });
        addressLine1Txt.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                addressLine1TxtKeyReleased(evt);
            }
        });

        jLabel10.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(51, 0, 0));
        jLabel10.setText("Address Line 2:");

        addressLine2Txt.setEditable(false);
        addressLine2Txt.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        addressLine2Txt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addressLine2TxtActionPerformed(evt);
            }
        });

        customerUpdateBtn.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        customerUpdateBtn.setText("OK");
        customerUpdateBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                customerUpdateBtnActionPerformed(evt);
            }
        });

        jLabel11.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(51, 0, 0));
        jLabel11.setText("Other Details:");

        otherDetailTArea.setEditable(false);
        otherDetailTArea.setColumns(20);
        otherDetailTArea.setFont(new java.awt.Font("Monospaced", 1, 13)); // NOI18N
        otherDetailTArea.setRows(5);
        jScrollPane1.setViewportView(otherDetailTArea);

        jLabel12.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(51, 0, 0));
        jLabel12.setText("Contact No 2 :");

        contactNo2Txt.setEditable(false);
        contactNo2Txt.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        contactNo2Txt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                contactNo2TxtActionPerformed(evt);
            }
        });

        jLabel13.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(51, 0, 0));
        jLabel13.setText("City :");

        cityTxt.setEditable(false);
        cityTxt.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        cityTxt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cityTxtActionPerformed(evt);
            }
        });
        cityTxt.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                cityTxtKeyReleased(evt);
            }
        });

        functionDateCombo.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        functionDateCombo.setEditable(true);
        functionDateCombo.setDayFont(new java.awt.Font("0KDBOLIDDA", 1, 12)); // NOI18N
        functionDateCombo.setDebugGraphicsOptions(javax.swing.DebugGraphics.NONE_OPTION);
        functionDateCombo.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        functionDateCombo.addDateListener(new org.freixas.jcalendar.DateListener() {
            public void dateChanged(org.freixas.jcalendar.DateEvent evt) {
                functionDateComboDateChanged(evt);
            }
        });
        functionDateCombo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                functionDateComboActionPerformed(evt);
            }
        });

        personCombo.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        personCombo.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Mr", "Ms", "Mrs", "Miss" }));

        jLabel14.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(51, 0, 0));
        jLabel14.setText("Home coming Date :");

        HCDateCombo.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        HCDateCombo.setEditable(true);
        HCDateCombo.setDayFont(new java.awt.Font("0KDBOLIDDA", 1, 12)); // NOI18N
        HCDateCombo.setDebugGraphicsOptions(javax.swing.DebugGraphics.NONE_OPTION);
        HCDateCombo.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        HCDateCombo.addDateListener(new org.freixas.jcalendar.DateListener() {
            public void dateChanged(org.freixas.jcalendar.DateEvent evt) {
                HCDateComboDateChanged(evt);
            }
        });
        HCDateCombo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                HCDateComboActionPerformed(evt);
            }
        });

        jLabel15.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(51, 0, 0));
        jLabel15.setText("Home Coming Location :");

        hCLocationTxt.setEditable(false);
        hCLocationTxt.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        hCLocationTxt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                hCLocationTxtActionPerformed(evt);
            }
        });
        hCLocationTxt.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                hCLocationTxtKeyReleased(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel12)
                                    .addComponent(jLabel8)
                                    .addComponent(jLabel9)
                                    .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel15)
                                    .addComponent(jLabel5)
                                    .addComponent(jLabel6)
                                    .addComponent(jLabel7)
                                    .addComponent(jLabel10)
                                    .addComponent(jLabel14))
                                .addGap(15, 15, 15))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel4))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(cusIdLbl)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(personCombo, 0, 50, Short.MAX_VALUE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)))))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(custNameTxt)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jScrollPane1)
                                .addGap(18, 18, 18)
                                .addComponent(customerUpdateBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(HCDateCombo, javax.swing.GroupLayout.PREFERRED_SIZE, 279, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cityTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 174, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(contactNo1Txt, javax.swing.GroupLayout.PREFERRED_SIZE, 174, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(addressLine2Txt, javax.swing.GroupLayout.PREFERRED_SIZE, 476, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(emailTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 174, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(addressLine1Txt, javax.swing.GroupLayout.PREFERRED_SIZE, 476, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(contactNo2Txt, javax.swing.GroupLayout.PREFERRED_SIZE, 174, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                        .addComponent(functionDateCombo, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(locationTxt, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 281, Short.MAX_VALUE)
                                        .addComponent(hCLocationTxt, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 281, Short.MAX_VALUE)))
                                .addGap(0, 40, Short.MAX_VALUE)))))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(cusIdLbl))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(custNameTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(personCombo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(contactNo1Txt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel12)
                    .addComponent(contactNo2Txt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(addressLine1Txt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10)
                    .addComponent(addressLine2Txt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(cityTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel13))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel7)
                            .addComponent(emailTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(functionDateCombo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel8))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel14)
                            .addComponent(HCDateCombo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(locationTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(hCLocationTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(5, 5, 5))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel15, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel11)
                                .addGap(51, 51, 51))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(customerUpdateBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void locationTxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_locationTxtActionPerformed
        otherDetailTArea.requestFocus();
    }//GEN-LAST:event_locationTxtActionPerformed

    private void contactNo1TxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_contactNo1TxtActionPerformed
        contactNo2Txt.requestFocus();
    }//GEN-LAST:event_contactNo1TxtActionPerformed

    private void customerUpdateBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_customerUpdateBtnActionPerformed

        if (contactNo2Txt.getText().trim().isEmpty()) {
            contactNo2Txt.setText(0 + "");
        }
        Customer customer = new Customer();

        customer.setCustomerId(cusIdLbl.getText());
        customer.setCustomerName(custNameTxt.getText());
        customer.setContactNo1(Long.parseLong(contactNo1Txt.getText()));
        customer.setContactNo2(Long.parseLong(contactNo2Txt.getText()));
        customer.setEmail(emailTxt.getText());
        customer.setWeddingLocation(locationTxt.getText());
        customer.setWeddingDate(selectedDate);
        customer.setOtherDetails(otherDetailTArea.getText());
        customer.setAddressLine1(addressLine1Txt.getText());
        customer.setAddressLine2(addressLine2Txt.getText());
        customer.setCity(cityTxt.getText());
        customer.sethComingDate(hselectedDate);
        customer.sethComingLocation(hCLocationTxt.getText());

        customer.setPerson(personCombo.getSelectedItem().toString());

        customer1 = customer;

//        try {
//            boolean isAdded = CustomerController.addCustomer(customer);
//            if (isAdded) {
//                JOptionPane.showMessageDialog(this, "Added Successful", "Information", 1);
//                this.dispose();
////                AddOrderForm.loadCustomersIntoCombo();
//            } else {
//                JOptionPane.showMessageDialog(this, "Added Fail", "ERROR", 0);
//            }
//        } catch (ClassNotFoundException ex) {
//            Logger.getLogger(AddCustomerDetails.class.getName()).log(Level.SEVERE, null, ex);
//        } catch (SQLException ex) {
//            Logger.getLogger(AddCustomerDetails.class.getName()).log(Level.SEVERE, null, ex);
//        }
        this.dispose();
    }//GEN-LAST:event_customerUpdateBtnActionPerformed

    private void functionDateComboDateChanged(org.freixas.jcalendar.DateEvent evt) {//GEN-FIRST:event_functionDateComboDateChanged
        DateFormat formatDate = new SimpleDateFormat("yyyy-MM-dd");
        selectedDate = formatDate.format(functionDateCombo.getDate());

        //enableBtns();

    }//GEN-LAST:event_functionDateComboDateChanged

    private void custNameTxtKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_custNameTxtKeyReleased
        //enableBtns();
    }//GEN-LAST:event_custNameTxtKeyReleased

    private void contactNo1TxtKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_contactNo1TxtKeyReleased
        //enableBtns();
    }//GEN-LAST:event_contactNo1TxtKeyReleased

    private void addressLine1TxtKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_addressLine1TxtKeyReleased
        //enableBtns();
    }//GEN-LAST:event_addressLine1TxtKeyReleased

    private void cityTxtKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_cityTxtKeyReleased
        //enableBtns();
    }//GEN-LAST:event_cityTxtKeyReleased

    private void locationTxtKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_locationTxtKeyReleased
        //enableBtns();
    }//GEN-LAST:event_locationTxtKeyReleased

    private void custNameTxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_custNameTxtActionPerformed
        contactNo1Txt.requestFocus();
    }//GEN-LAST:event_custNameTxtActionPerformed

    private void contactNo2TxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_contactNo2TxtActionPerformed
        addressLine1Txt.requestFocus();
    }//GEN-LAST:event_contactNo2TxtActionPerformed

    private void addressLine1TxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addressLine1TxtActionPerformed
        addressLine2Txt.requestFocus();
    }//GEN-LAST:event_addressLine1TxtActionPerformed

    private void addressLine2TxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addressLine2TxtActionPerformed
        cityTxt.requestFocus();
    }//GEN-LAST:event_addressLine2TxtActionPerformed

    private void cityTxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cityTxtActionPerformed
        emailTxt.requestFocus();
    }//GEN-LAST:event_cityTxtActionPerformed

    private void emailTxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_emailTxtActionPerformed
        functionDateCombo.requestFocus();
    }//GEN-LAST:event_emailTxtActionPerformed

    private void functionDateComboActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_functionDateComboActionPerformed
        locationTxt.requestFocus();
    }//GEN-LAST:event_functionDateComboActionPerformed

    private void HCDateComboDateChanged(org.freixas.jcalendar.DateEvent evt) {//GEN-FIRST:event_HCDateComboDateChanged
        DateFormat formatDate = new SimpleDateFormat("yyyy-MM-dd");
        hselectedDate = formatDate.format(functionDateCombo.getDate());

        
    }//GEN-LAST:event_HCDateComboDateChanged

    private void HCDateComboActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_HCDateComboActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_HCDateComboActionPerformed

    private void hCLocationTxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_hCLocationTxtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_hCLocationTxtActionPerformed

    private void hCLocationTxtKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_hCLocationTxtKeyReleased
       
    }//GEN-LAST:event_hCLocationTxtKeyReleased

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
//            java.util.logging.Logger.getLogger(ShowCustomerDetails.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
//        } catch (InstantiationException ex) {
//            java.util.logging.Logger.getLogger(ShowCustomerDetails.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
//        } catch (IllegalAccessException ex) {
//            java.util.logging.Logger.getLogger(ShowCustomerDetails.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
//        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
//            java.util.logging.Logger.getLogger(ShowCustomerDetails.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
//        }
//        //</editor-fold>
//
//        /* Create and display the dialog */
//        java.awt.EventQueue.invokeLater(new Runnable() {
//            public void run() {
//                ShowCustomerDetails dialog = new ShowCustomerDetails(new javax.swing.JFrame(), true);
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
    private org.freixas.jcalendar.JCalendarCombo HCDateCombo;
    private javax.swing.JTextField addressLine1Txt;
    private javax.swing.JTextField addressLine2Txt;
    private javax.swing.JTextField cityTxt;
    private javax.swing.JTextField contactNo1Txt;
    private javax.swing.JTextField contactNo2Txt;
    private javax.swing.JLabel cusIdLbl;
    private javax.swing.JTextField custNameTxt;
    private javax.swing.JButton customerUpdateBtn;
    private javax.swing.JTextField emailTxt;
    private org.freixas.jcalendar.JCalendarCombo functionDateCombo;
    private javax.swing.JTextField hCLocationTxt;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField locationTxt;
    private javax.swing.JTextArea otherDetailTArea;
    private javax.swing.JComboBox personCombo;
    // End of variables declaration//GEN-END:variables
}
