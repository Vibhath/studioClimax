/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.studioclimax.view;

import com.studioclimax.controller.PackageCategoryController;
import com.studioclimax.model.PackageCategory;
import java.io.IOException;
import java.sql.SQLException;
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
public class AddPackageCategory extends javax.swing.JDialog {

    /**
     * Creates new form AddPackageCategory
     */
    private final DefaultTableModel dtm;
    private int b = 0;
    private final DefaultTableModel loadDtm;
    private String cId;
    
    private final JTextField typeTxt;
    private final JTextField updateTypeTxt;
    
    private String type;

    public AddPackageCategory(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        this.setUndecorated(true);
        initComponents();
        setLocationRelativeTo(null);
        this.setOpacity(0.85f);

        dtm = (DefaultTableModel) categoryTable.getModel();
        loadDtm = (DefaultTableModel) loadCategoryTable.getModel();
        
        loadPackageCategories();
        
        
        typeTxt = (JTextField) typeCombo.getEditor().getEditorComponent();
        updateTypeTxt = (JTextField) updateTypeCombo.getEditor().getEditorComponent();
        
        typeCombo.addItem("Videography");
        typeCombo.addItem("Photography");
        
        updateTypeCombo.addItem("Videography");
        updateTypeCombo.addItem("Photography");

    }

    private void loadPackageCategories() {
        try {
            ArrayList<PackageCategory> packageCategoryList = PackageCategoryController.getPackageCategories();
            for (PackageCategory ic : packageCategoryList) {
                Object row[] = {ic.getPackageCID(), ic.getCategoryName(),ic.getType()};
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
        jLabel5 = new javax.swing.JLabel();
        editCategoryTxt = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        typeCombo = new javax.swing.JComboBox();
        jLabel8 = new javax.swing.JLabel();
        updateTypeCombo = new javax.swing.JComboBox();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Exo 2.0", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(204, 0, 51));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Add Package Category");
        jPanel3.add(jLabel1);

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(51, 0, 0));
        jLabel4.setText("Category name :");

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
                java.lang.Object.class, java.lang.String.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        categoryTable.setRowHeight(17);
        jScrollPane2.setViewportView(categoryTable);
        if (categoryTable.getColumnModel().getColumnCount() > 0) {
            categoryTable.getColumnModel().getColumn(0).setMinWidth(30);
            categoryTable.getColumnModel().getColumn(0).setMaxWidth(40);
            categoryTable.getColumnModel().getColumn(2).setMinWidth(60);
            categoryTable.getColumnModel().getColumn(2).setMaxWidth(70);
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
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 586, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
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
            loadCategoryTable.getColumnModel().getColumn(2).setMinWidth(60);
            loadCategoryTable.getColumnModel().getColumn(2).setMaxWidth(70);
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

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(51, 0, 0));
        jLabel5.setText("Selected Category  :");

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

        jLabel7.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(51, 0, 0));
        jLabel7.setText("Select the Type :");

        typeCombo.setEditable(true);
        typeCombo.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N

        jLabel8.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(51, 0, 0));
        jLabel8.setText("Select the Type :");

        updateTypeCombo.setEditable(true);
        updateTypeCombo.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, 1260, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(saveBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(updateBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jPanel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel5)
                                    .addComponent(jLabel8))
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(editCategoryTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 409, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(updateTypeCombo, javax.swing.GroupLayout.PREFERRED_SIZE, 168, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addContainerGap())))))
            .addGroup(layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel4)
                    .addComponent(jLabel7))
                .addGap(22, 22, 22)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(categoryTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 401, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(addtableBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(typeCombo, javax.swing.GroupLayout.PREFERRED_SIZE, 168, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(typeCombo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(categoryTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(addtableBtn)
                    .addComponent(jLabel4))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(saveBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel8)
                            .addComponent(editCategoryTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(7, 7, 7)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(updateTypeCombo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel5))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(updateBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())))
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
        if (dtm.getRowCount() == 0) {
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
        ArrayList<PackageCategory> categoryList = new ArrayList<>();
        for (int i = 0; i < dtm.getRowCount(); i++) {

            String categoryName = dtm.getValueAt(i, 1).toString().trim();
            String ty =  dtm.getValueAt(i, 2).toString().trim();

            PackageCategory category = new PackageCategory();
            category.setCategoryName(categoryName);
            category.setType(ty); 
            categoryList.add(category);
        }

        PackageCategory allCategory = new PackageCategory();
        allCategory.setCategoryList(categoryList);

        try {
            boolean isAdded = PackageCategoryController.addCategory(allCategory);

            if (isAdded) {
                JOptionPane.showMessageDialog(this, "Added Successful", "Information", 1);
                loadDtm.setRowCount(0);
                loadPackageCategories();
                dtm.setRowCount(0); 

            } else {
                JOptionPane.showMessageDialog(this, "Added Fail", "ERROR", 0);
            }
        } catch (ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(AddPackageCategory.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(AddPackageCategory.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(AddPackageCategory.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        saveBtn.setEnabled(false); 
        
    }//GEN-LAST:event_saveBtnActionPerformed

    private void photoRemoveBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_photoRemoveBtnActionPerformed
        int selectedRow = categoryTable.getSelectedRow();
        if (selectedRow != -1) {
            dtm.removeRow(selectedRow);

            b--;

            if (dtm.getRowCount() == 0) {
                saveBtn.setEnabled(false);
            }
        }
    }//GEN-LAST:event_photoRemoveBtnActionPerformed

    private void loadCategoryTableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_loadCategoryTableMouseClicked
        
        int selectedRow = loadCategoryTable.getSelectedRow();
        if (selectedRow != -1) {
            updateBtn.setEnabled(true);
            //deleteBtn.setEnabled(true);

            String cName = (String) loadCategoryTable.getValueAt(loadCategoryTable.getSelectedRow(), 1);
            cId = (String) loadCategoryTable.getValueAt(loadCategoryTable.getSelectedRow(), 0);
            type = (String) loadCategoryTable.getValueAt(loadCategoryTable.getSelectedRow(), 2); 
            
            editCategoryTxt.setText(cName);
            updateTypeTxt.setText(type); 

        }else{
            updateBtn.setEnabled(false);
            //deleteBtn.setEnabled(false);
        }
    }//GEN-LAST:event_loadCategoryTableMouseClicked

    private void updateBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_updateBtnActionPerformed
        PackageCategory packageCategory = new PackageCategory(cId, editCategoryTxt.getText().trim(),updateTypeTxt.getText());
        try {
            boolean isUpdate = PackageCategoryController.updateItemCategory(packageCategory);

            if (isUpdate) {
                JOptionPane.showMessageDialog(this, "Update Successful", "Information", 1);
                loadDtm.setRowCount(0);
                loadPackageCategories();
                editCategoryTxt.setText("");

            } else {
                JOptionPane.showMessageDialog(this, "Update Fail", "ERROR", 0);
            }
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(AddItemCategory.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(AddItemCategory.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        updateBtn.setEnabled(false);
    }//GEN-LAST:event_updateBtnActionPerformed

    private void editCategoryTxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_editCategoryTxtActionPerformed
        updateBtn.doClick();
    }//GEN-LAST:event_editCategoryTxtActionPerformed

    private void editCategoryTxtKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_editCategoryTxtKeyReleased
        // TODO add your handling code here:
    }//GEN-LAST:event_editCategoryTxtKeyReleased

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
            java.util.logging.Logger.getLogger(AddPackageCategory.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(AddPackageCategory.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(AddPackageCategory.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(AddPackageCategory.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                AddPackageCategory dialog = new AddPackageCategory(new javax.swing.JFrame(), true);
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
