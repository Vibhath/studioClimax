/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.studioclimax.view;

import com.studioclimax.AutoCompleteCombo;
import com.studioclimax.IDGenerator;
import com.studioclimax.Validation;
import com.studioclimax.controller.ItemCategoryController;
import com.studioclimax.controller.ItemController;
import com.studioclimax.controller.PackageCategoryController;
import com.studioclimax.controller.PackageController;
import com.studioclimax.model.Item;
import com.studioclimax.model.ItemCategory;
import com.studioclimax.model.PackageCategory;
import com.studioclimax.model.PackageDetail;
import com.studioclimax.model.Packages;
import java.awt.Component;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import org.jb2011.lnf.beautyeye.ch3_button.BEButtonUI;

/**
 *
 * @author Vibhath
 */
public class AddNewPackageForm extends javax.swing.JInternalFrame {

    private ArrayList<PackageCategory> categoryList;
    private ArrayList<ItemCategory> itemCategoryList;

    private JTextField packageCategoryTxt;
    private JTextField itemCategoryTxt;

    private HashMap<String, String> categoryMap;
    private HashMap<String, String> itemMap;
    private static HashMap<String, String> pCategoryIdMap;

    private final JTextField itemTxt;
    private final DefaultTableModel dtm;

    private String x;
    private boolean y;
    private String z;
    private String selectedType;

    public AddNewPackageForm() {
        initComponents();

        backroundPanel.setOpaque(false);

        itemMap = new HashMap<>();

        // for get Package type
        categoryMap = new HashMap<>();

        //for get package Id
        pCategoryIdMap = new HashMap<>();

        dtm = (DefaultTableModel) packageTable.getModel();

        saveBtn.setUI(new BEButtonUI().setNormalColor(BEButtonUI.NormalColor.red));
        printBtn.setUI(new BEButtonUI().setNormalColor(BEButtonUI.NormalColor.red));
        photoRemoveBtn.setUI(new BEButtonUI().setNormalColor(BEButtonUI.NormalColor.red));

        packageCategoryTxt = (JTextField) categoryCombo.getEditor().getEditorComponent();

        itemCategoryTxt = (JTextField) itemCategoryCombo.getEditor().getEditorComponent();

        itemTxt = (JTextField) itemCombo.getEditor().getEditorComponent();

        Validation.validateInt(priceTxt);

        packageCategoryTxt.addKeyListener(new KeyAdapter() {

            @Override
            public void keyReleased(KeyEvent e) {
                super.keyReleased(e);
                if (e.getKeyCode() == e.VK_ENTER) {
                    loadItemCatgories();
                    itemCategoryCombo.requestFocus();
                }
            }

        });

        itemCategoryTxt.addKeyListener(new KeyAdapter() {

            @Override
            public void keyReleased(KeyEvent e) {
                super.keyReleased(e);
                if (e.getKeyCode() == e.VK_ENTER && (!itemCategoryTxt.getText().trim().isEmpty())) { // && (!itemCategoryTxt.getText().trim().isEmpty())
                    loadItems();
                    itemCombo.requestFocus();
                }
            }

        });

        itemTxt.addKeyListener(new KeyAdapter() {

            @Override
            public void keyReleased(KeyEvent e) {
                super.keyReleased(e);
                if (!(itemTxt.getText().trim().isEmpty())) {
                    addTableBtn.setEnabled(true);
                    if (e.getKeyCode() == e.VK_ENTER) {
                        addTableBtn.doClick();
                    }
                } else {
                    addTableBtn.setEnabled(false);
                }
            }

        });

        loadCategoryNames();

    }

    private void loadCategoryNames() {

        categoryMap.clear();
        try {
            categoryList = PackageCategoryController.getPackageCategories();

        } catch (ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(AddNewPackageForm.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(AddNewPackageForm.class.getName()).log(Level.SEVERE, null, ex);
        }

        categoryCombo.removeAllItems();
        for (int i = 0; i < categoryList.size(); i++) {
            categoryCombo.addItem(categoryList.get(i).getCategoryName());

            categoryMap.put(categoryList.get(i).getCategoryName(), categoryList.get(i).getType());

            //add a category name & category Id for get sepecify Id below.. (For Add Buttton Action)
            pCategoryIdMap.put(categoryList.get(i).getCategoryName(), categoryList.get(i).getPackageCID());
        }
    }

    private void loadItemCatgories() {

        //get selected package category type...  
        String text = packageCategoryTxt.getText();

        selectedType = categoryMap.get(text);

        try {
            itemCategoryList = ItemCategoryController.getSelectedItemCategories(selectedType);
        } catch (ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(AddNewPackageForm.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(AddNewPackageForm.class.getName()).log(Level.SEVERE, null, ex);
        }

        itemCategoryCombo.removeAllItems();

        for (ItemCategory ic : itemCategoryList) {
            itemCategoryCombo.addItem(ic.getItemCName() + "-" + ic.getItemCID());

        }
    }

    private void loadItems() {
        ArrayList<Item> selectedItemNames = null;
        String text = itemCategoryTxt.getText();
        String itemCId = null;
        if (text.contains("-")) {
            String[] split = text.split("-");
            if (split.length >= 1) {
                itemCId = split[1];
            }
        }

        if (itemCId != null) {
            try {
                selectedItemNames = ItemController.getSelectedItemNames(itemCId);
            } catch (ClassNotFoundException ex) {
                JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
                Logger.getLogger(AddNewPackageForm.class.getName()).log(Level.SEVERE, null, ex);
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
                Logger.getLogger(AddNewPackageForm.class.getName()).log(Level.SEVERE, null, ex);
            }

            itemCombo.removeAllItems();
            for (int i = 0; i < selectedItemNames.size(); i++) {
                itemCombo.addItem(selectedItemNames.get(i).getItemName());

                itemMap.put(selectedItemNames.get(i).getItemName(), selectedItemNames.get(i).getItemId());
            }

        } else {
            JOptionPane.showMessageDialog(AddNewPackageForm.this, "No Such a Result Found..", "Warring", JOptionPane.WARNING_MESSAGE);

        }

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        backroundPanel = new javax.swing.JPanel();
        jLabel10 = new javax.swing.JLabel();
        commonLoadPanel = new javax.swing.JPanel();
        jPanel7 = new javax.swing.JPanel();
        jScrollPane4 = new javax.swing.JScrollPane();
        packageTable = new javax.swing.JTable();
        photoRemoveBtn = new javax.swing.JButton();
        jLabel9 = new javax.swing.JLabel();
        packageLbl1 = new javax.swing.JLabel();
        priceTxt = new javax.swing.JTextField();
        packageNameTxt = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        addTableBtn = new javax.swing.JButton();
        itemCategoryCombo = new AutoCompleteCombo();
        categoryCombo = new AutoCompleteCombo();
        jPanel3 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        btnPanel1 = new javax.swing.JPanel();
        saveBtn = new javax.swing.JButton();
        printBtn = new javax.swing.JButton();
        itemCombo = new AutoCompleteCombo();
        jLabel8 = new javax.swing.JLabel();

        jLabel10.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel10.setText("Choose Item Category :");

        commonLoadPanel.setMinimumSize(new java.awt.Dimension(83, 33));

        jPanel7.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Package Items", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 1, 16), new java.awt.Color(78, 2, 21))); // NOI18N

        packageTable.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        packageTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Package Items", "Quantity"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Object.class, java.lang.Integer.class
            };
            boolean[] canEdit = new boolean [] {
                false, true
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        packageTable.setRowHeight(17);
        packageTable.getTableHeader().setReorderingAllowed(false);
        jScrollPane4.setViewportView(packageTable);
        if (packageTable.getColumnModel().getColumnCount() > 0) {
            packageTable.getColumnModel().getColumn(1).setMinWidth(100);
            packageTable.getColumnModel().getColumn(1).setMaxWidth(110);
        }

        photoRemoveBtn.setText("Remove");
        photoRemoveBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                photoRemoveBtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(photoRemoveBtn)
                    .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 803, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20))
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addComponent(jScrollPane4, javax.swing.GroupLayout.DEFAULT_SIZE, 324, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(photoRemoveBtn))
        );

        jLabel9.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel9.setText("Package  Name :");

        packageLbl1.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        packageLbl1.setText("Price");

        priceTxt.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        priceTxt.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                priceTxtKeyReleased(evt);
            }
        });

        packageNameTxt.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        packageNameTxt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                packageNameTxtActionPerformed(evt);
            }
        });
        packageNameTxt.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                packageNameTxtKeyReleased(evt);
            }
        });

        javax.swing.GroupLayout commonLoadPanelLayout = new javax.swing.GroupLayout(commonLoadPanel);
        commonLoadPanel.setLayout(commonLoadPanelLayout);
        commonLoadPanelLayout.setHorizontalGroup(
            commonLoadPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
            .addGroup(commonLoadPanelLayout.createSequentialGroup()
                .addGroup(commonLoadPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(commonLoadPanelLayout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(jLabel9)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(packageNameTxt))
                    .addGroup(commonLoadPanelLayout.createSequentialGroup()
                        .addGap(5, 10, Short.MAX_VALUE)
                        .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, commonLoadPanelLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(packageLbl1, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(priceTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 137, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        commonLoadPanelLayout.setVerticalGroup(
            commonLoadPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, commonLoadPanelLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(commonLoadPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(packageNameTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(commonLoadPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(packageLbl1, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(priceTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        jLabel7.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel7.setText("Choose Package Category :");

        addTableBtn.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        addTableBtn.setText("Add ");
        addTableBtn.setEnabled(false);
        addTableBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addTableBtnActionPerformed(evt);
            }
        });

        itemCategoryCombo.setEditable(true);
        itemCategoryCombo.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N

        categoryCombo.setEditable(true);
        categoryCombo.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        categoryCombo.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                categoryComboItemStateChanged(evt);
            }
        });
        categoryCombo.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                categoryComboMouseClicked(evt);
            }
        });
        categoryCombo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                categoryComboActionPerformed(evt);
            }
        });
        categoryCombo.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                categoryComboKeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                categoryComboKeyReleased(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                categoryComboKeyTyped(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Exo 2.0", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(204, 0, 51));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Add New Package");
        jPanel3.add(jLabel1);

        saveBtn.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        saveBtn.setText("Save");
        saveBtn.setEnabled(false);
        saveBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                saveBtnActionPerformed(evt);
            }
        });

        printBtn.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        printBtn.setText("Print");
        printBtn.setEnabled(false);
        printBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                printBtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout btnPanel1Layout = new javax.swing.GroupLayout(btnPanel1);
        btnPanel1.setLayout(btnPanel1Layout);
        btnPanel1Layout.setHorizontalGroup(
            btnPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(btnPanel1Layout.createSequentialGroup()
                .addGap(6, 6, 6)
                .addComponent(saveBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(printBtn, javax.swing.GroupLayout.DEFAULT_SIZE, 101, Short.MAX_VALUE)
                .addGap(4, 4, 4))
        );
        btnPanel1Layout.setVerticalGroup(
            btnPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(btnPanel1Layout.createSequentialGroup()
                .addGap(1, 1, 1)
                .addGroup(btnPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(saveBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(printBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        btnPanel1Layout.linkSize(javax.swing.SwingConstants.VERTICAL, new java.awt.Component[] {printBtn, saveBtn});

        itemCombo.setEditable(true);
        itemCombo.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        itemCombo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itemComboActionPerformed(evt);
            }
        });

        jLabel8.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel8.setText("Choose Items :");

        javax.swing.GroupLayout backroundPanelLayout = new javax.swing.GroupLayout(backroundPanel);
        backroundPanel.setLayout(backroundPanelLayout);
        backroundPanelLayout.setHorizontalGroup(
            backroundPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(backroundPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(backroundPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(backroundPanelLayout.createSequentialGroup()
                        .addGroup(backroundPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 179, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 203, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(backroundPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(backroundPanelLayout.createSequentialGroup()
                                .addComponent(itemCombo, javax.swing.GroupLayout.PREFERRED_SIZE, 566, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(addTableBtn))
                            .addGroup(backroundPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(itemCategoryCombo, 0, 395, Short.MAX_VALUE)
                                .addComponent(categoryCombo, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(backroundPanelLayout.createSequentialGroup()
                        .addComponent(commonLoadPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 28, Short.MAX_VALUE)
                        .addComponent(btnPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        backroundPanelLayout.setVerticalGroup(
            backroundPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(backroundPanelLayout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(backroundPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(backroundPanelLayout.createSequentialGroup()
                        .addGroup(backroundPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel7)
                            .addComponent(categoryCombo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(backroundPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel10)
                            .addComponent(itemCategoryCombo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(backroundPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(itemCombo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel8)
                            .addComponent(addTableBtn))
                        .addGap(18, 18, 18)
                        .addComponent(commonLoadPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, backroundPanelLayout.createSequentialGroup()
                        .addComponent(btnPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(23, 23, 23)))
                .addContainerGap())
        );

        backroundPanelLayout.linkSize(javax.swing.SwingConstants.VERTICAL, new java.awt.Component[] {categoryCombo, itemCategoryCombo, itemCombo});

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(backroundPanel, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(backroundPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void categoryComboKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_categoryComboKeyTyped

    }//GEN-LAST:event_categoryComboKeyTyped

    private void categoryComboActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_categoryComboActionPerformed

    }//GEN-LAST:event_categoryComboActionPerformed

    private void categoryComboKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_categoryComboKeyReleased

    }//GEN-LAST:event_categoryComboKeyReleased

    private void categoryComboKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_categoryComboKeyPressed

    }//GEN-LAST:event_categoryComboKeyPressed

    private void itemComboActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemComboActionPerformed

    }//GEN-LAST:event_itemComboActionPerformed

    private void addTableBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addTableBtnActionPerformed

        boolean added = false;
        String text = itemTxt.getText();
        if (dtm.getRowCount() > 0) {
            for (int i = 0; i < dtm.getRowCount(); i++) {
                String item = (String) dtm.getValueAt(i, 0);

                if (item.equals(text)) {
                    JOptionPane.showMessageDialog(this, "This Item is already Added");
                    added = true;
                    break;
                } else {
                    added = false;

                }
            }

            if (added == false) {
                Object row[] = {text, 0};
                dtm.addRow(row);
                added = true;
            }
        } else {
            Object row[] = {text, 0};
            dtm.addRow(row);
        }
        itemCategoryTxt.setText("");
        itemTxt.setText("");
        addTableBtn.setEnabled(false);
        itemCategoryCombo.requestFocus();

        x = packageNameTxt.getText().trim();
        y = dtm.getRowCount() > 0;
        z = priceTxt.getText().trim();

        if ((!x.isEmpty()) && y && (!z.isEmpty())) {
            saveBtn.setEnabled(true);
            printBtn.setEnabled(true);
        } else {
            saveBtn.setEnabled(false);
            printBtn.setEnabled(false);
        }
    }//GEN-LAST:event_addTableBtnActionPerformed

    private void packageNameTxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_packageNameTxtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_packageNameTxtActionPerformed

    private void categoryComboMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_categoryComboMouseClicked

    }//GEN-LAST:event_categoryComboMouseClicked

    private void photoRemoveBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_photoRemoveBtnActionPerformed
        int selectedRow = packageTable.getSelectedRow();
        if (selectedRow != -1) {
            dtm.removeRow(selectedRow);
            itemCategoryCombo.requestFocus();

            if (dtm.getRowCount() == 0) {
                saveBtn.setEnabled(false);
                printBtn.setEnabled(false);
            }
        }
    }//GEN-LAST:event_photoRemoveBtnActionPerformed

    private void priceTxtKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_priceTxtKeyReleased
        x = packageNameTxt.getText().trim();
        y = dtm.getRowCount() > 0;
        z = priceTxt.getText().trim();

        if ((!x.isEmpty()) && y && (!z.isEmpty())) {
            saveBtn.setEnabled(true);
            printBtn.setEnabled(true);
        } else {
            saveBtn.setEnabled(false);
            printBtn.setEnabled(false);
        }
    }//GEN-LAST:event_priceTxtKeyReleased

    private void packageNameTxtKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_packageNameTxtKeyReleased
        x = packageNameTxt.getText().trim();
        y = dtm.getRowCount() > 0;
        z = priceTxt.getText().trim();

        if ((!x.isEmpty()) && y && (!z.isEmpty())) {
            saveBtn.setEnabled(true);
            printBtn.setEnabled(true);
        } else {
            saveBtn.setEnabled(false);
            printBtn.setEnabled(false);
        }
    }//GEN-LAST:event_packageNameTxtKeyReleased

    private void saveBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_saveBtnActionPerformed
        try {
            ArrayList<PackageDetail> packageDetailList = new ArrayList<>();

            String nextid = IDGenerator.getNextid("PK", "package", "packageId");

            for (int i = 0; i < dtm.getRowCount(); i++) {
                String item = (String) dtm.getValueAt(i, 0);
                int qty =  (int) dtm.getValueAt(i, 1);

                String id = itemMap.get(item.trim());
                System.out.println("LLLLLL " + id);

                PackageDetail packageDetail = new PackageDetail();
                packageDetail.setItemId(id);
                packageDetail.setQuantity(qty); 
                packageDetail.setPackageId(nextid);

                packageDetailList.add(packageDetail);

            }

            // get selected package Category Id
            String pCID = pCategoryIdMap.get(packageCategoryTxt.getText().trim());

            System.out.println("NAMEEEE " + packageCategoryTxt.getText().trim());
            System.out.println("IDDDDDDDDDDD " + pCID);
            System.out.println("Object " + pCategoryIdMap);

            Packages packages = new Packages(nextid, packageNameTxt.getText().trim(), selectedType, Double.parseDouble(priceTxt.getText()), pCID);
            packages.setPackageDetailList(packageDetailList);

            boolean isAdded = PackageController.addPackage(packages);
            if (isAdded) {
                JOptionPane.showMessageDialog(this, "Added Successful", "Information", 1);
                dtm.setRowCount(0);
                packageCategoryTxt.setText("");
                itemCategoryTxt.setText("");
                itemTxt.setText("");
                packageNameTxt.setText("");
                priceTxt.setText("");
                saveBtn.setEnabled(false);
                printBtn.setEnabled(false);
                itemMap.clear();
                pCategoryIdMap.clear();
                loadCategoryNames();

            } else {
                JOptionPane.showMessageDialog(this, "Added Fail", "ERROR", 0);
            }

        } catch (ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(AddNewPackageForm.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(AddNewPackageForm.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(AddNewPackageForm.class.getName()).log(Level.SEVERE, null, ex);
        }


    }//GEN-LAST:event_saveBtnActionPerformed

    private void categoryComboItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_categoryComboItemStateChanged

    }//GEN-LAST:event_categoryComboItemStateChanged

    private void printBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_printBtnActionPerformed
        JOptionPane.showMessageDialog(this, "This Button doesn't Work...", "Information", 1);
    }//GEN-LAST:event_printBtnActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton addTableBtn;
    private javax.swing.JPanel backroundPanel;
    javax.swing.JPanel btnPanel1;
    private javax.swing.JComboBox categoryCombo;
    private javax.swing.JPanel commonLoadPanel;
    private javax.swing.JComboBox itemCategoryCombo;
    private javax.swing.JComboBox itemCombo;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JLabel packageLbl1;
    private javax.swing.JTextField packageNameTxt;
    private javax.swing.JTable packageTable;
    private javax.swing.JButton photoRemoveBtn;
    private javax.swing.JTextField priceTxt;
    private javax.swing.JButton printBtn;
    private javax.swing.JButton saveBtn;
    // End of variables declaration//GEN-END:variables
}
