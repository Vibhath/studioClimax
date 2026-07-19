/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.studioclimax.guicomponants;

import com.studioclimax.SetBill;
import com.studioclimax.Validation;
import com.studioclimax.controller.CustomerController;
import com.studioclimax.controller.InstalmentContoller;
import com.studioclimax.controller.OrderController;
import com.studioclimax.model.Customer;
import com.studioclimax.model.ExtraOrderDetail;
import com.studioclimax.model.Instalments;
import com.studioclimax.model.OrderDetail;
import com.studioclimax.view.AdvancePaymentForm;
import com.studioclimax.view.ShowCustomerDetails;
import com.studioclimax.view.UpdateAdvanceForm;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.sql.SQLException;
import java.text.NumberFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Vector;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRTableModelDataSource;
import net.sf.jasperreports.view.JasperViewer;
import org.jb2011.lnf.beautyeye.ch3_button.BEButtonUI;

/**
 *
 * @author Vibhath
 */
public class AdvanceVideoT extends javax.swing.JFrame {

    public static DefaultTableModel advanceVideoDTM;

    private String x;
    private boolean y;

    NumberFormat format = NumberFormat.getInstance();
    private String upInsId;
    private double selectedAmount;

    static NumberFormat priceFormat = NumberFormat.getInstance();
    private double insamount;
    private double due;
    private double tot;
    private String totAmount;
    private String totUpdateAmount;

    public AdvanceVideoT() {
        initComponents();

        advanceVideoDTM = (DefaultTableModel) videoTable.getModel();

        printBtn.setUI(new BEButtonUI().setNormalColor(BEButtonUI.NormalColor.red));
        saveBtn.setUI(new BEButtonUI().setNormalColor(BEButtonUI.NormalColor.red));

        printUpdateBtn.setUI(new BEButtonUI().setNormalColor(BEButtonUI.NormalColor.red));
        updateBtn.setUI(new BEButtonUI().setNormalColor(BEButtonUI.NormalColor.red));

        priceFormat.setGroupingUsed(true);

    }

    public static void setVideoOrderData(ArrayList<OrderDetail> orderDetailList, double tAmount, double dAmount, int form, String orderId) {
        try {
            advanceVideoDTM.setRowCount(0);

            for (OrderDetail od : orderDetailList) {
                String itemName = od.getOrderId();
                int qty = od.getQty();

                Object row[] = {itemName, qty};
                advanceVideoDTM.addRow(row);
            }

            //Load Extra Items..
            ArrayList<ExtraOrderDetail> extraOrderDetailsList = OrderController.getExtraOrderDetails(orderId);

            if (!extraOrderDetailsList.isEmpty()) {
                boolean added2 = true;

                for (int i = 0; i < advanceVideoDTM.getRowCount(); i++) {
                    String extraItem = (String) advanceVideoDTM.getValueAt(i, 0);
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
                        advanceVideoDTM.addRow(defaultRow);

                        Object extraItemRows[] = {itemName, qty, price};
                        advanceVideoDTM.addRow(extraItemRows);
                        added2 = true;
                    } else {
                        Object extraItemRows[] = {itemName, qty, price};
                        advanceVideoDTM.addRow(extraItemRows);
                        added2 = true;
                    }

//                String itemId = extraOrderDetailsList.get(j).getOrderId(); //this is Item Id
//                exItemNameIdmapP.put(itemName, itemId);
                }
            }

            if (form == 1) {
                String tFormated = priceFormat.format(tAmount);
                String dFormated = priceFormat.format(dAmount);
                totalAmountAddLbl.setText(tFormated);
                dueAmountLbl.setText(dFormated);
            } else {
                String tFormated = priceFormat.format(tAmount);
                String dFormated = priceFormat.format(dAmount);
                totalAmountUpdateLbl.setText(tFormated);
                dueAmountLbl1.setText(dFormated);
            }
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(AdvanceVideoT.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(AdvanceVideoT.class.getName()).log(Level.SEVERE, null, ex);
        }

    }

    private void EnableButns() {
        //System.out.println("BBBBBBBBBBBBB");
        x = insAmountTxt.getText().trim();
        y = advanceVideoDTM.getRowCount() > 0;

        if ((!x.isEmpty()) && y) {
            saveBtn.setEnabled(true);
            printBtn.setEnabled(true);
        } else {
            saveBtn.setEnabled(false);
            printBtn.setEnabled(false);
        }
    }

    private void EnableUpdateButns() {
        //System.out.println("BBBBBBBBBBBBB");
        x = insAmountUpdateTxt.getText().trim();
        y = advanceVideoDTM.getRowCount() > 0;

        if ((!x.isEmpty()) && y) {
            updateBtn.setEnabled(true);
            printUpdateBtn.setEnabled(true);
        } else {
            updateBtn.setEnabled(false);
            printUpdateBtn.setEnabled(false);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        advancePanel = new javax.swing.JPanel();
        dicountLabel4 = new javax.swing.JLabel();
        insAmountTxt = new javax.swing.JTextField();
        ffff6 = new javax.swing.JLabel();
        dueAmountLbl = new javax.swing.JLabel();
        netAmountLabel4 = new javax.swing.JLabel();
        totalAmountAddLbl = new javax.swing.JLabel();
        btnPanel = new javax.swing.JPanel();
        printBtn = new javax.swing.JButton();
        saveBtn = new javax.swing.JButton();
        videoPanel = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        videoTable = new javax.swing.JTable();
        packageLbl2 = new javax.swing.JLabel();
        VPriceLbl = new javax.swing.JLabel();
        pNLabelVideo = new javax.swing.JLabel();
        updateBtnPanel = new javax.swing.JPanel();
        printUpdateBtn = new javax.swing.JButton();
        updateBtn = new javax.swing.JButton();
        updateAdvancePanel = new javax.swing.JPanel();
        dicountLabel5 = new javax.swing.JLabel();
        insAmountUpdateTxt = new javax.swing.JTextField();
        ffff7 = new javax.swing.JLabel();
        dueAmountLbl1 = new javax.swing.JLabel();
        netAmountLabel5 = new javax.swing.JLabel();
        totalAmountUpdateLbl = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        dicountLabel4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        dicountLabel4.setText("Instalment Amount :");

        insAmountTxt.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        insAmountTxt.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        insAmountTxt.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                insAmountTxtKeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                insAmountTxtKeyReleased(evt);
            }
        });

        ffff6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        ffff6.setText("Due Amount :");

        dueAmountLbl.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        dueAmountLbl.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        dueAmountLbl.setText("65 000");

        netAmountLabel4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        netAmountLabel4.setText("Total Amount :");

        totalAmountAddLbl.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        totalAmountAddLbl.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        totalAmountAddLbl.setText("75 000");

        javax.swing.GroupLayout advancePanelLayout = new javax.swing.GroupLayout(advancePanel);
        advancePanel.setLayout(advancePanelLayout);
        advancePanelLayout.setHorizontalGroup(
            advancePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(advancePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(advancePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(advancePanelLayout.createSequentialGroup()
                        .addGroup(advancePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(ffff6)
                            .addComponent(dicountLabel4))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(advancePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(insAmountTxt, javax.swing.GroupLayout.DEFAULT_SIZE, 114, Short.MAX_VALUE)
                            .addComponent(dueAmountLbl, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(advancePanelLayout.createSequentialGroup()
                        .addComponent(netAmountLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(totalAmountAddLbl, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        advancePanelLayout.setVerticalGroup(
            advancePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(advancePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(advancePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(netAmountLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(totalAmountAddLbl, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(advancePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(ffff6)
                    .addComponent(dueAmountLbl, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(advancePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(dicountLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(insAmountTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        printBtn.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        printBtn.setText("Print");
        printBtn.setEnabled(false);
        printBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                printBtnActionPerformed(evt);
            }
        });

        saveBtn.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        saveBtn.setText("Save");
        saveBtn.setEnabled(false);
        saveBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                saveBtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout btnPanelLayout = new javax.swing.GroupLayout(btnPanel);
        btnPanel.setLayout(btnPanelLayout);
        btnPanelLayout.setHorizontalGroup(
            btnPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(btnPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(printBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(saveBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 134, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        btnPanelLayout.setVerticalGroup(
            btnPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(btnPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(btnPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(printBtn, javax.swing.GroupLayout.DEFAULT_SIZE, 87, Short.MAX_VALUE)
                    .addComponent(saveBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        videoPanel.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Videography Items", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 1, 16), new java.awt.Color(102, 102, 102))); // NOI18N

        videoTable.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        videoTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Videography Items", "Quantity", "Price"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Object.class, java.lang.Integer.class, java.lang.Double.class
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
        videoTable.setRowHeight(17);
        videoTable.addContainerListener(new java.awt.event.ContainerAdapter() {
            public void componentAdded(java.awt.event.ContainerEvent evt) {
                videoTableComponentAdded(evt);
            }
        });
        videoTable.addAncestorListener(new javax.swing.event.AncestorListener() {
            public void ancestorMoved(javax.swing.event.AncestorEvent evt) {
            }
            public void ancestorAdded(javax.swing.event.AncestorEvent evt) {
                videoTableAncestorAdded(evt);
            }
            public void ancestorRemoved(javax.swing.event.AncestorEvent evt) {
            }
        });
        videoTable.addPropertyChangeListener(new java.beans.PropertyChangeListener() {
            public void propertyChange(java.beans.PropertyChangeEvent evt) {
                videoTablePropertyChange(evt);
            }
        });
        videoTable.addVetoableChangeListener(new java.beans.VetoableChangeListener() {
            public void vetoableChange(java.beans.PropertyChangeEvent evt)throws java.beans.PropertyVetoException {
                videoTableVetoableChange(evt);
            }
        });
        jScrollPane1.setViewportView(videoTable);
        if (videoTable.getColumnModel().getColumnCount() > 0) {
            videoTable.getColumnModel().getColumn(1).setMinWidth(70);
            videoTable.getColumnModel().getColumn(1).setMaxWidth(80);
            videoTable.getColumnModel().getColumn(2).setMinWidth(80);
            videoTable.getColumnModel().getColumn(2).setMaxWidth(90);
        }

        packageLbl2.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        packageLbl2.setText("Price");

        VPriceLbl.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        VPriceLbl.setForeground(new java.awt.Color(204, 0, 0));
        VPriceLbl.setText("00,000");

        pNLabelVideo.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        pNLabelVideo.setForeground(new java.awt.Color(204, 0, 0));
        pNLabelVideo.setText(" ");

        javax.swing.GroupLayout videoPanelLayout = new javax.swing.GroupLayout(videoPanel);
        videoPanel.setLayout(videoPanelLayout);
        videoPanelLayout.setHorizontalGroup(
            videoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(videoPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(videoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(videoPanelLayout.createSequentialGroup()
                        .addComponent(packageLbl2, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(VPriceLbl, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(13, 13, 13))
                    .addGroup(videoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 738, Short.MAX_VALUE)
                        .addComponent(pNLabelVideo, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap())
        );
        videoPanelLayout.setVerticalGroup(
            videoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(videoPanelLayout.createSequentialGroup()
                .addGap(2, 2, 2)
                .addComponent(pNLabelVideo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 333, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addGroup(videoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(VPriceLbl)
                    .addComponent(packageLbl2)))
        );

        printUpdateBtn.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        printUpdateBtn.setText("Print");
        printUpdateBtn.setEnabled(false);
        printUpdateBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                printUpdateBtnActionPerformed(evt);
            }
        });

        updateBtn.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        updateBtn.setText("Update");
        updateBtn.setEnabled(false);
        updateBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                updateBtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout updateBtnPanelLayout = new javax.swing.GroupLayout(updateBtnPanel);
        updateBtnPanel.setLayout(updateBtnPanelLayout);
        updateBtnPanelLayout.setHorizontalGroup(
            updateBtnPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(updateBtnPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(printUpdateBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(updateBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 134, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        updateBtnPanelLayout.setVerticalGroup(
            updateBtnPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(updateBtnPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(updateBtnPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(printUpdateBtn, javax.swing.GroupLayout.DEFAULT_SIZE, 87, Short.MAX_VALUE)
                    .addComponent(updateBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        dicountLabel5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        dicountLabel5.setText("Instalment Amount :");

        insAmountUpdateTxt.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        insAmountUpdateTxt.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        insAmountUpdateTxt.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                insAmountUpdateTxtKeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                insAmountUpdateTxtKeyReleased(evt);
            }
        });

        ffff7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        ffff7.setText("Due Amount :");

        dueAmountLbl1.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        dueAmountLbl1.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        dueAmountLbl1.setText("65 000");

        netAmountLabel5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        netAmountLabel5.setText("Total Amount :");

        totalAmountUpdateLbl.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        totalAmountUpdateLbl.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        totalAmountUpdateLbl.setText("75 000");

        javax.swing.GroupLayout updateAdvancePanelLayout = new javax.swing.GroupLayout(updateAdvancePanel);
        updateAdvancePanel.setLayout(updateAdvancePanelLayout);
        updateAdvancePanelLayout.setHorizontalGroup(
            updateAdvancePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(updateAdvancePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(updateAdvancePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(updateAdvancePanelLayout.createSequentialGroup()
                        .addGroup(updateAdvancePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(ffff7)
                            .addComponent(dicountLabel5))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(updateAdvancePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(insAmountUpdateTxt, javax.swing.GroupLayout.DEFAULT_SIZE, 114, Short.MAX_VALUE)
                            .addComponent(dueAmountLbl1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(updateAdvancePanelLayout.createSequentialGroup()
                        .addComponent(netAmountLabel5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(totalAmountUpdateLbl, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        updateAdvancePanelLayout.setVerticalGroup(
            updateAdvancePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(updateAdvancePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(updateAdvancePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(netAmountLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(totalAmountUpdateLbl, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(updateAdvancePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(ffff7)
                    .addComponent(dueAmountLbl1, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(updateAdvancePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(dicountLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(insAmountUpdateTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(videoPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(advancePanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(49, 49, 49)
                        .addComponent(btnPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(updateBtnPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(updateAdvancePanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(80, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(updateBtnPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(videoPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(advancePanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(updateAdvancePanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(61, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void printBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_printBtnActionPerformed
        addTxtSets();
        try {

            Customer customer = ShowCustomerDetails.customer1;
            if (customer == null) {

                customer = CustomerController.getAllCustomerData(AdvancePaymentForm.orderIdLbl.getText());
                customer.setPerson((String) AdvancePaymentForm.personComboIns.getSelectedItem());

            }

            File compiledJasperDesignFile = new File("./src/com/studioclimax/reports/InstalmentSingleForm.report");
            File uncompiledJasperDesignFile = new File("./src/com/studioclimax/reports/InstalmentSingleForm.jrxml");
            JasperReport report = loadReport(compiledJasperDesignFile, uncompiledJasperDesignFile);

            class TableData {

                String itemDes;
                String qty;
                String price;

                public TableData(String itemDes, String qty, String price) {
                    this.itemDes = itemDes;
                    this.qty = qty;
                    this.price = price;
                }
            }
            HashMap<String, Object> map = new HashMap<String, Object>();
            ArrayList<TableData> photoTableDataList = new ArrayList<>();
            for (int i = 0; i < advanceVideoDTM.getRowCount(); i++) {

                String item = (String) advanceVideoDTM.getValueAt(i, 0);

                Object qty1 = advanceVideoDTM.getValueAt(i, 1);
                String qty = null;
                if (qty1.equals(0)) {
                    qty = "";
                } else {
                    qty = format.format(qty1);
                }

                Object price1 = advanceVideoDTM.getValueAt(i, 2);
                String price = null;

                if (price1 == null) {
                    price = "";
                } else {
                    price = format.format(price1);
                }

                TableData tb = new TableData(item, qty, price);
                photoTableDataList.add(tb);
            }
            
            String full = SetBill.forSetExtraCostPhoto(advanceVideoDTM, totAmount);
            if (full != null) {

                TableData tb = new TableData(full, "", "");
                photoTableDataList.add(tb);
            }

            map.put("invoiceNo", AdvancePaymentForm.orderIdLbl.getText());
            map.put("cusName", customer.getCustomerName());
            map.put("cusAddress", customer.getCity());
            map.put("cusPhoneNo", customer.getContactNo1());
            //map.put("cusEmail", customer.getEmail());
            map.put("person", customer.getPerson());
            map.put("receivedDates", customer.getWeddingDate());
            map.put("receivedDate2", customer.gethComingDate());

            double newDue = due - insamount;

            map.put("total", format.format(tot));
            map.put("due", format.format(newDue));
            map.put("ins", format.format(insamount));

            Vector data = new Vector();
            for (TableData td : photoTableDataList) {
                Vector rowData = new Vector<Object>();

                rowData.add(td.itemDes);
                rowData.add(td.qty);
                rowData.add(td.price);

                data.add(rowData);

            }
            System.out.println("NNNNN " + data.size());
            Vector cols = new Vector();
            cols.add("item_Description");
            cols.add("Quantity");
            cols.add("Price");

            DefaultTableModel defaultTableModel = new DefaultTableModel(data, cols);
            JRTableModelDataSource jrTableModelDataSource = new JRTableModelDataSource(defaultTableModel);  //defaultTableModel

            JasperPrint jp = JasperFillManager.fillReport(report, map, jrTableModelDataSource);

            JasperViewer.viewReport(jp, false);

        } catch (JRException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(AdvancePhotoT.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(AdvancePhotoT.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(AdvancePhotoT.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(AdvancePhotoT.class.getName()).log(Level.SEVERE, null, ex);
        }

        ShowCustomerDetails.customer1 = null;

    }//GEN-LAST:event_printBtnActionPerformed

    private void saveBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_saveBtnActionPerformed
        try {
            Customer customer = ShowCustomerDetails.customer1;
            if (customer == null) {

                customer = CustomerController.getAllCustomerData(AdvancePaymentForm.orderIdLbl.getText());

            }
            addTxtSets();
            printBtn.doClick();
            Date date = new Date();
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

            String insId = AdvancePaymentForm.lblInvoiceIns.getText();

            Instalments instalments = new Instalments(insId, customer.getCustomerId(), AdvancePaymentForm.orderIdLbl.getText(), sdf.format(date), insamount);

            boolean isAdded = InstalmentContoller.addInstalments(instalments);
            if (isAdded) {

                if (due - insamount == 0.0) {
                    boolean isSet = OrderController.setOrderClose(AdvancePaymentForm.orderIdLbl.getText(), true);

                    if (isSet) {
                        JOptionPane.showMessageDialog(this, "Added Successful", "Information", 1);

                        AdvancePaymentForm.loadLastId();
                        advanceVideoDTM.setRowCount(0);
                        totalAmountAddLbl.setText("0.0");
                        dueAmountLbl.setText("0.0");
                        insAmountTxt.setText("0.0");

                        AdvancePaymentForm.paidUpAmLbl.setText("0.0");
                        AdvancePaymentForm.dueAmountLbl.setText("0.0");
                        AdvancePaymentForm.totalAmountLbl.setText("0.0");

                    } else {
                        JOptionPane.showMessageDialog(this, "Added Fail", "ERROR", 0);
                    }
                } else {
                    JOptionPane.showMessageDialog(this, "Added Successful", "Information", 1);
                    AdvancePaymentForm.loadLastId();
                    advanceVideoDTM.setRowCount(0);
                    totalAmountAddLbl.setText("0.0");
                    dueAmountLbl.setText("0.0");
                    insAmountTxt.setText("0.0");

                    AdvancePaymentForm.paidUpAmLbl.setText("0.0");
                    AdvancePaymentForm.dueAmountLbl.setText("0.0");
                    AdvancePaymentForm.totalAmountLbl.setText("0.0");
                    EnableButns();
                }

            } else {
                JOptionPane.showMessageDialog(this, "Added Fail", "ERROR", 0);
            }

        } catch (ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(AdvanceVideoT.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(AdvanceVideoT.class.getName()).log(Level.SEVERE, null, ex);
        }

    }//GEN-LAST:event_saveBtnActionPerformed

    private void addTxtSets() {

        try {
            Object totOb = format.parseObject(totalAmountAddLbl.getText());
            totAmount = totOb.toString();
            tot = Double.parseDouble(totAmount);

            Object insOb = format.parseObject(insAmountTxt.getText());
            String insAmount = insOb.toString();
            insamount = Double.parseDouble(insAmount);

            Object dueOb = format.parseObject(dueAmountLbl.getText());
            String dueAmount = dueOb.toString();
            due = Double.parseDouble(dueAmount);
        } catch (ParseException ex) {
            Logger.getLogger(AdvancePhotoT.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    private void videoTableComponentAdded(java.awt.event.ContainerEvent evt) {//GEN-FIRST:event_videoTableComponentAdded

    }//GEN-LAST:event_videoTableComponentAdded

    private void videoTableAncestorAdded(javax.swing.event.AncestorEvent evt) {//GEN-FIRST:event_videoTableAncestorAdded

    }//GEN-LAST:event_videoTableAncestorAdded

    private void videoTablePropertyChange(java.beans.PropertyChangeEvent evt) {//GEN-FIRST:event_videoTablePropertyChange

    }//GEN-LAST:event_videoTablePropertyChange

    private void videoTableVetoableChange(java.beans.PropertyChangeEvent evt)throws java.beans.PropertyVetoException {//GEN-FIRST:event_videoTableVetoableChange

    }//GEN-LAST:event_videoTableVetoableChange

    private void insAmountTxtKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_insAmountTxtKeyPressed
        Validation.validateInt(insAmountTxt);
    }//GEN-LAST:event_insAmountTxtKeyPressed

    private void insAmountTxtKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_insAmountTxtKeyReleased
        EnableButns();
    }//GEN-LAST:event_insAmountTxtKeyReleased

    private void printUpdateBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_printUpdateBtnActionPerformed

        updateTxtSets();
        try {

            int selectedRow = UpdateAdvanceForm.insTable.getSelectedRow();
            upInsId = (String) UpdateAdvanceForm.insDTM.getValueAt(selectedRow, 0);
            
            Customer customer = ShowCustomerDetails.customer1;
            if (customer == null) {

                customer = CustomerController.getAllCustomerData(UpdateAdvanceForm.orderIdLblAd.getText());
                customer.setPerson((String) UpdateAdvanceForm.personComboIns.getSelectedItem());

            }

            File compiledJasperDesignFile = new File("./src/com/studioclimax/reports/InstalmentSingleForm.report");
            File uncompiledJasperDesignFile = new File("./src/com/studioclimax/reports/InstalmentSingleForm.jrxml");
            JasperReport report = loadReport(compiledJasperDesignFile, uncompiledJasperDesignFile);

            class TableData {

                String itemDes;
                String qty;
                String price;

                public TableData(String itemDes, String qty, String price) {
                    this.itemDes = itemDes;
                    this.qty = qty;
                    this.price = price;
                }
            }
            HashMap<String, Object> map = new HashMap<String, Object>();
            ArrayList<TableData> photoTableDataList = new ArrayList<>();
            for (int i = 0; i < advanceVideoDTM.getRowCount(); i++) {

                String item = (String) advanceVideoDTM.getValueAt(i, 0);

                Object qty1 = advanceVideoDTM.getValueAt(i, 1);
                String qty = null;
                if (qty1.equals(0)) {
                    qty = "";
                } else {
                    qty = format.format(qty1);
                }

                Object price1 = advanceVideoDTM.getValueAt(i, 2);
                String price = null;

                if (price1 == null) {
                    price = "";
                } else {
                    price = format.format(price1);
                }

                TableData tb = new TableData(item, qty, price);
                photoTableDataList.add(tb);
            }
            
            String full = SetBill.forSetExtraCostPhoto(advanceVideoDTM, totUpdateAmount);
            if (full != null) {

                TableData tb = new TableData(full, "", "");
                photoTableDataList.add(tb);
            }

            map.put("invoiceNo", UpdateAdvanceForm.orderIdLblAd.getText());
            map.put("cusName", customer.getCustomerName());
            map.put("cusAddress", customer.getCity());
            map.put("cusPhoneNo", customer.getContactNo1());
            //map.put("cusEmail", customer.getEmail());
            map.put("person", customer.getPerson());
            map.put("receivedDates", customer.getWeddingDate());
            map.put("receivedDate2", customer.gethComingDate());

            double newDue = due + selectedAmount - insamount;

            map.put("total", format.format(tot));
            map.put("due", format.format(newDue));
            map.put("ins", format.format(insamount));

            Vector data = new Vector();
            for (TableData td : photoTableDataList) {
                Vector rowData = new Vector<Object>();

                rowData.add(td.itemDes);
                rowData.add(td.qty);
                rowData.add(td.price);

                data.add(rowData);

            }
            System.out.println("NNNNN " + data.size());
            Vector cols = new Vector();
            cols.add("item_Description");
            cols.add("Quantity");
            cols.add("Price");

            DefaultTableModel defaultTableModel = new DefaultTableModel(data, cols);
            JRTableModelDataSource jrTableModelDataSource = new JRTableModelDataSource(defaultTableModel);  //defaultTableModel

            JasperPrint jp = JasperFillManager.fillReport(report, map, jrTableModelDataSource);

            JasperViewer.viewReport(jp, false);

        } catch (JRException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(AdvanceVideoT.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(AdvanceVideoT.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(AdvanceVideoT.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(AdvanceVideoT.class.getName()).log(Level.SEVERE, null, ex);
        }

        ShowCustomerDetails.customer1 = null;

    }//GEN-LAST:event_printUpdateBtnActionPerformed

    private void updateBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_updateBtnActionPerformed
        try {
            Customer customer = ShowCustomerDetails.customer1;
            if (customer == null) {

                customer = CustomerController.getAllCustomerData(UpdateAdvanceForm.orderIdLblAd.getText());

            }
            int selectedRow = UpdateAdvanceForm.insTable.getSelectedRow();
            upInsId = (String) UpdateAdvanceForm.insDTM.getValueAt(selectedRow, 0);
            selectedAmount = (double) UpdateAdvanceForm.insDTM.getValueAt(selectedRow, 2);
            updateTxtSets();

            printUpdateBtn.doClick();

            boolean isAdded = InstalmentContoller.updateInstalments(upInsId, insamount);
            if (isAdded) {

                if (due - insamount == 0.0) {
                    boolean isSet = OrderController.setOrderClose(AdvancePaymentForm.orderIdLbl.getText(), true);

                    if (isSet) {
                        JOptionPane.showMessageDialog(this, "Successfully Updated", "Information", 1);

                        AdvancePaymentForm.loadLastId();
                        advanceVideoDTM.setRowCount(0);
                        totalAmountAddLbl.setText("0.0");
                        dueAmountLbl.setText("0.0");
                        insAmountUpdateTxt.setText("");

                        UpdateAdvanceForm.paidUpAmLbl.setText("0.0");
                        UpdateAdvanceForm.dueAmountLbl.setText("0.0");
                        UpdateAdvanceForm.totalAmountLbl.setText("0.0");

                    } else {
                        JOptionPane.showMessageDialog(this, "Update Failed", "ERROR", 0);
                    }
                } else {
                    JOptionPane.showMessageDialog(this, "Successfully Updated", "Information", 1);

                    advanceVideoDTM.setRowCount(0);
                    UpdateAdvanceForm.insDTM.setRowCount(0);
                    totalAmountAddLbl.setText("0.0");
                    dueAmountLbl.setText("0.0");
                    insAmountUpdateTxt.setText("0.0");

                    UpdateAdvanceForm.paidUpAmLbl.setText("0.0");
                    UpdateAdvanceForm.dueAmountLbl.setText("0.0");
                    UpdateAdvanceForm.totalAmountLbl.setText("0.0");
                    EnableUpdateButns();
                }

            } else {
                JOptionPane.showMessageDialog(this, "Update Failed", "ERROR", 0);
            }

        } catch (ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(AdvanceVideoT.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(AdvanceVideoT.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_updateBtnActionPerformed

    private void updateTxtSets() {
        try {
            Object totOb = format.parseObject(totalAmountUpdateLbl.getText());
            totUpdateAmount = totOb.toString();
            tot = Double.parseDouble(totUpdateAmount);

            Object insOb = format.parseObject(insAmountUpdateTxt.getText());
            String insAmount = insOb.toString();
            insamount = Double.parseDouble(insAmount);

            Object dueOb = format.parseObject(dueAmountLbl1.getText());
            String dueAmount = dueOb.toString();
            due = Double.parseDouble(dueAmount);
        } catch (ParseException ex) {
            Logger.getLogger(AdvancePhotoT.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private void insAmountUpdateTxtKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_insAmountUpdateTxtKeyPressed
        Validation.validateInt(insAmountUpdateTxt);
    }//GEN-LAST:event_insAmountUpdateTxtKeyPressed

    private void insAmountUpdateTxtKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_insAmountUpdateTxtKeyReleased
        EnableUpdateButns();

    }//GEN-LAST:event_insAmountUpdateTxtKeyReleased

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
//            java.util.logging.Logger.getLogger(AdvanceVideoT.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
//        } catch (InstantiationException ex) {
//            java.util.logging.Logger.getLogger(AdvanceVideoT.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
//        } catch (IllegalAccessException ex) {
//            java.util.logging.Logger.getLogger(AdvanceVideoT.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
//        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
//            java.util.logging.Logger.getLogger(AdvanceVideoT.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
//        }
//        //</editor-fold>
//
//        /* Create and display the form */
//        java.awt.EventQueue.invokeLater(new Runnable() {
//            public void run() {
//                new AdvanceVideoT().setVisible(true);
//            }
//        });
//    }
    private static JasperReport loadReport(File compiledJasperDesignFile, File uncompiledJasperDesignFile) throws FileNotFoundException, JRException, IOException, ClassNotFoundException {
        if (!compiledJasperDesignFile.exists()) {
            //compiledJasperDesignFile.mkdirs();
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(compiledJasperDesignFile));
            JasperCompileManager.compileReportToStream(new FileInputStream(uncompiledJasperDesignFile), bufferedOutputStream);
        }
        FileInputStream fileInputStream = new FileInputStream(compiledJasperDesignFile);
        ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);
        return (JasperReport) objectInputStream.readObject();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public static javax.swing.JLabel VPriceLbl;
    public javax.swing.JPanel advancePanel;
    public javax.swing.JPanel btnPanel;
    private javax.swing.JLabel dicountLabel4;
    private javax.swing.JLabel dicountLabel5;
    private static javax.swing.JLabel dueAmountLbl;
    private static javax.swing.JLabel dueAmountLbl1;
    private javax.swing.JLabel ffff6;
    private javax.swing.JLabel ffff7;
    public static javax.swing.JTextField insAmountTxt;
    public static javax.swing.JTextField insAmountUpdateTxt;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel netAmountLabel4;
    private javax.swing.JLabel netAmountLabel5;
    public static javax.swing.JLabel pNLabelVideo;
    private javax.swing.JLabel packageLbl2;
    javax.swing.JButton printBtn;
    javax.swing.JButton printUpdateBtn;
    private javax.swing.JButton saveBtn;
    private static javax.swing.JLabel totalAmountAddLbl;
    private static javax.swing.JLabel totalAmountUpdateLbl;
    public javax.swing.JPanel updateAdvancePanel;
    private javax.swing.JButton updateBtn;
    public javax.swing.JPanel updateBtnPanel;
    public static javax.swing.JPanel videoPanel;
    private javax.swing.JTable videoTable;
    // End of variables declaration//GEN-END:variables
}
