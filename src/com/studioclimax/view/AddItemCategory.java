/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.studioclimax.view;

import com.studioclimax.IDGenerator;
import com.studioclimax.controller.ItemCategoryController;
import com.studioclimax.model.ItemCategory;
import java.io.IOException;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Vibhath
 */
public class AddItemCategory extends javax.swing.JDialog {

    /**
     * Creates new form AddCategory
     */
    private final DefaultTableModel dtm;
    private final DefaultTableModel loadDtm;
    private String nextId = null;
    private int b = 0;
    private String cId;
    private String cName;
    
    private String type;
    
    NumberFormat format;

    private final JTextField typeTxt;
    private final JTextField updateTypeTxt;
    
    public AddItemCategory(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        this.setUndecorated(true);
        initComponents();
        setLocationRelativeTo(null);
        this.setOpacity(0.85f);

        dtm = (DefaultTableModel) categoryTable.getModel();
        loadDtm = (DefaultTableModel) loadCategoryTable.getModel();

        format = NumberFormat.getInstance();
        format.setMinimumIntegerDigits(5);
        format.setGroupingUsed(false);
        loadCategories();
        
        typeTxt = (JTextField) typeCombo.getEditor().getEditorComponent();
        updateTypeTxt = (JTextField) updateTypeCombo.getEditor().getEditorComponent();
        
        typeCombo.addItem("Videography");
        typeCombo.addItem("Photography");
        typeCombo.addItem("All");
        
        updateTypeCombo.addItem("Videography");
        updateTypeCombo.addItem("Photography");
        updateTypeCombo.addItem("All");
        
        
        

    }

    private void loadCategories() {
        try {
            ArrayList<ItemCategory> itemCategoryList = ItemCategoryController.getItemCategories();
            for (ItemCategory ic : itemCategoryList) {
                Object row[] = {ic.getItemCID(), ic.getItemCName(),ic.getType()};
                loadDtm.addRow(row);

            }
        } catch (ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(AddItemCategory.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(AddItemCategory.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel3 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        categoryTxt = new javax.swing.JTextField();
        addtableBtn = new javax.swing.JButton();
        saveBtn = new javax.swing.JButton();
        jPanel5 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        categoryTable = new javax.swing.JTable();
        photoRemoveBtn = new javax.swing.JButton();
        jPanel7 = new javax.swing.JPanel();
        jScrollPane4 = new javax.swing.JScrollPane();
        loadCategoryTable = new javax.swing.JTable();
        updateBtn = new javax.swing.JButton();
        deleteBtn = new javax.swing.JButton();
        editCategoryTxt = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        typeCombo = new javax.swing.JComboBox();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        updateTypeCombo = new javax.swing.JComboBox();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Exo 2.0", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(204, 0, 51));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Add Item Category");
        jPanel3.add(jLabel1);

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(51, 0, 0));
        jLabel4.setText("Selected Category  :");

        categoryTxt.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        categoryTxt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                categoryTxtActionPerformed(evt);
            }
        });
        categoryTxt.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                categoryTxtKeyReleased(evt);
            }
        });

        addtableBtn.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        addtableBtn.setForeground(new java.awt.Color(255, 153, 51));
        addtableBtn.setText("Add");
        addtableBtn.setEnabled(false);
        addtableBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addtableBtnActionPerformed(evt);
            }
        });

        saveBtn.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        saveBtn.setForeground(new java.awt.Color(0, 102, 204));
        saveBtn.setText("Save");
        saveBtn.setEnabled(false);
        saveBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                saveBtnActionPerformed(evt);
            }
        });

        jPanel5.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Categories", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 1, 16), new java.awt.Color(78, 2, 21))); // NOI18N

        categoryTable.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        categoryTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "No", "Category Name", "Type"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        categoryTable.setRowHeight(17);
        jScrollPane2.setViewportView(categoryTable);
        if (categoryTable.getColumnModel().getColumnCount() > 0) {
            categoryTable.getColumnModel().getColumn(0).setMinWidth(70);
            categoryTable.getColumnModel().getColumn(0).setMaxWidth(80);
            categoryTable.getColumnModel().getColumn(2).setMinWidth(70);
            categoryTable.getColumnModel().getColumn(2).setMaxWidth(80);
        }

        photoRemoveBtn.setText("Remove");
        photoRemoveBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                photoRemoveBtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(photoRemoveBtn)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 550, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 335, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(photoRemoveBtn))
        );

        jPanel7.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Already Added Categories", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 1, 16), new java.awt.Color(0, 51, 102))); // NOI18N

        loadCategoryTable.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        loadCategoryTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "No", "Category Name", "Type"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        loadCategoryTable.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        loadCategoryTable.setRowHeight(17);
        loadCategoryTable.getTableHeader().setReorderingAllowed(false);
        loadCategoryTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                loadCategoryTableMouseClicked(evt);
            }
        });
        jScrollPane4.setViewportView(loadCategoryTable);
        if (loadCategoryTable.getColumnModel().getColumnCount() > 0) {
            loadCategoryTable.getColumnModel().getColumn(0).setMinWidth(70);
            loadCategoryTable.getColumnModel().getColumn(0).setMaxWidth(80);
            loadCategoryTable.getColumnModel().getColumn(2).setMinWidth(70);
            loadCategoryTable.getColumnModel().getColumn(2).setMaxWidth(80);
        }

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane4)
                .addContainerGap())
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 335, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        updateBtn.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        updateBtn.setForeground(new java.awt.Color(0, 102, 204));
        updateBtn.setText("Update");
        updateBtn.setEnabled(false);
        updateBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                updateBtnActionPerformed(evt);
            }
        });

        deleteBtn.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        deleteBtn.setForeground(new java.awt.Color(0, 102, 204));
        deleteBtn.setText("Delete");
        deleteBtn.setEnabled(false);
        deleteBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteBtnActionPerformed(evt);
            }
        });

        editCategoryTxt.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        editCategoryTxt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                editCategoryTxtActionPerformed(evt);
            }
        });
        editCategoryTxt.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                editCategoryTxtKeyReleased(evt);
            }
        });

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(51, 0, 0));
        jLabel5.setText("Category name :");

        typeCombo.setEditable(true);
        typeCombo.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N

        jLabel7.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(51, 0, 0));
        jLabel7.setText("Select the Type :");

        jLabel8.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(51, 0, 0));
        jLabel8.setText("Selected Type :");

        updateTypeCombo.setEditable(true);
        updateTypeCombo.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel5)
                        .addGap(12, 12, 12)
                        .addComponent(categoryTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 409, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(addtableBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(23, 628, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(saveBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(41, 41, 41)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jPanel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel4)
                                            .addComponent(jLabel8))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(updateTypeCombo, javax.swing.GroupLayout.PREFERRED_SIZE, 168, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(editCategoryTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 409, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(updateBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(deleteBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addContainerGap())
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel7)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(typeCombo, javax.swing.GroupLayout.PREFERRED_SIZE, 168, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(5, 5, 5)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(typeCombo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(categoryTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel5))
                    .addComponent(addtableBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(saveBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(editCategoryTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4))
                        .addGap(10, 10, 10)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(updateTypeCombo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel8))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(updateBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(deleteBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void categoryTxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_categoryTxtActionPerformed
        addtableBtn.doClick();
    }//GEN-LAST:event_categoryTxtActionPerformed

    private void categoryTxtKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_categoryTxtKeyReleased
        String c = categoryTxt.getText().trim();

        if (!c.isEmpty()) {
            addtableBtn.setEnabled(true);
        } else {
            addtableBtn.setEnabled(false);
        }
    }//GEN-LAST:event_categoryTxtKeyReleased

    private void addtableBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addtableBtnActionPerformed
        if ((dtm.getRowCount() == 0)) {
            b = 0;
        } else {

            b++;

        }

        String category = categoryTxt.getText();
        String ty = typeTxt.getText();

        Object row[] = {b, category,ty};

        dtm.addRow(row);

        saveBtn.setEnabled(true);
        categoryTxt.setText("");

    }//GEN-LAST:event_addtableBtnActionPerformed

    private void saveBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_saveBtnActionPerformed
        ArrayList<ItemCategory> categoryList = new ArrayList<>();
        for (int i = 0; i < dtm.getRowCount(); i++) {

            String categoryName =  dtm.getValueAt(i, 1).toString().trim();
            String ty =  dtm.getValueAt(i, 2).toString().trim();

            ItemCategory category = new ItemCategory();
            category.setItemCName(categoryName);
            category.setType(ty); 
            categoryList.add(category);
        }

        ItemCategory allCategory = new ItemCategory();
        allCategory.setCategoryList(categoryList);

        try {
            boolean isAdded = ItemCategoryController.addItemCategory(allCategory);

            if (isAdded) {
                JOptionPane.showMessageDialog(this, "Added Successful", "Information", 1);
                loadDtm.setRowCount(0); 
                loadCategories();
                dtm.setRowCount(0); 

            } else {
                JOptionPane.showMessageDialog(this, "Added Fail", "ERROR", 0);
            }
        } catch (ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(AddItemCategory.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(AddItemCategory.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(AddItemCategory.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        saveBtn.setEnabled(false); 
    }//GEN-LAST:event_saveBtnActionPerformed

    private void photoRemoveBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_photoRemoveBtnActionPerformed

        int selectedRow = categoryTable.getSelectedRow();
        if (selectedRow != -1) {
            dtm.removeRow(selectedRow);
            categoryTxt.requestFocus();
            b--;

            if (dtm.getRowCount() == 0) {
                saveBtn.setEnabled(false);
            }
        }
    }//GEN-LAST:event_photoRemoveBtnActionPerformed

    private void updateBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_updateBtnActionPerformed
        ItemCategory itemCategory = new ItemCategory(cId, editCategoryTxt.getText().trim(),updateTypeTxt.getText());
        try {
            boolean isUpdate = ItemCategoryController.updateItemCategory(itemCategory);
            
            if (isUpdate) {
                JOptionPane.showMessageDialog(this, "Update Successful", "Information", 1);
                loadDtm.setRowCount(0); 
                loadCategories();
                editCategoryTxt.setText(""); 
                
            } else {
                JOptionPane.showMessageDialog(this, "Update Fail", "ERROR", 0);
            }
        } catch (ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(AddItemCategory.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(AddItemCategory.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        updateBtn.setEnabled(false);
        deleteBtn.setEnabled(false);
    }//GEN-LAST:event_updateBtnActionPerformed

    private void deleteBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteBtnActionPerformed
        
        try {
            boolean isDeleted = ItemCategoryController.deleteItemCategory(cId);
            
            if (isDeleted) {
                JOptionPane.showMessageDialog(this, "Delete Successful", "Information", 1);
                loadDtm.setRowCount(0); 
                loadCategories();
                editCategoryTxt.setText(""); 
                
            } else {
                JOptionPane.showMessageDialog(this, "Delete Fail", "ERROR", 0);
            }
        } catch (ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(AddItemCategory.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(AddItemCategory.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        updateBtn.setEnabled(false);
        deleteBtn.setEnabled(false);
    }//GEN-LAST:event_deleteBtnActionPerformed

    private void editCategoryTxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_editCategoryTxtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_editCategoryTxtActionPerformed

    private void editCategoryTxtKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_editCategoryTxtKeyReleased
        // TODO add your handling code here:
    }//GEN-LAST:event_editCategoryTxtKeyReleased

    private void loadCategoryTableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_loadCategoryTableMouseClicked
        
        int selectedRow = loadCategoryTable.getSelectedRow();
        if (selectedRow != -1) {
            updateBtn.setEnabled(true);
            deleteBtn.setEnabled(true);
            
            cName = (String) loadCategoryTable.getValueAt(loadCategoryTable.getSelectedRow(), 1); 
            cId = (String) loadCategoryTable.getValueAt(loadCategoryTable.getSelectedRow(), 0); 
            type = (String) loadCategoryTable.getValueAt(loadCategoryTable.getSelectedRow(), 2); 
            editCategoryTxt.setText(cName); 
            updateTypeTxt.setText(type); 
            
        }else{
            updateBtn.setEnabled(false);
            deleteBtn.setEnabled(false);
        }
    }//GEN-LAST:event_loadCategoryTableMouseClicked

    /**
         * @param args the command line arguments
         */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(AddItemCategory.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(AddItemCategory.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(AddItemCategory.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(AddItemCategory.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                AddItemCategory dialog = new AddItemCategory(new javax.swing.JFrame(), true);
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton addtableBtn;
    private javax.swing.JTable categoryTable;
    private javax.swing.JTextField categoryTxt;
    private javax.swing.JButton deleteBtn;
    private javax.swing.JTextField editCategoryTxt;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JTable loadCategoryTable;
    private javax.swing.JButton photoRemoveBtn;
    private javax.swing.JButton saveBtn;
    private javax.swing.JComboBox typeCombo;
    private javax.swing.JButton updateBtn;
    private javax.swing.JComboBox updateTypeCombo;
    // End of variables declaration//GEN-END:variables
}
