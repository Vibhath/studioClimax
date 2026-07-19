/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.studioclimax.guicomponants;

import com.studioclimax.view.*;
import com.studioclimax.AutoCompleteCombo;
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
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.sql.SQLException;
import java.text.NumberFormat;
import java.text.ParseException;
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
public class VideographyView extends javax.swing.JFrame {

    public static DefaultTableModel vdtm;

    public static JTextField itemCategoryTxt;
    public static JTextField packageCategoryTxt;
    public static JTextField itemTxt;

    private HashMap<String, String> pCategoryMap;
    private HashMap<String, String> itemCategoryMap;
    private HashMap<String, String> itemMap;
    private HashMap<String, String> packageNameIdMap;
    private static HashMap<String, String> pCategoryIdMap;

    private ArrayList<PackageCategory> packageCategoryList;
    private String selectedType;
    private ArrayList<ItemCategory> itemCategoryList;
    private ArrayList<Item> selectedItemNameList;
    public static JTextField vPackageNameTxt;

    NumberFormat format = NumberFormat.getInstance();
    private final HashMap<String, String> itemNameIdmap;
    
    private String x;
    private boolean y;
    private String z;

    public VideographyView() {
        initComponents();
        
        videoRemoveBtn.setUI(new BEButtonUI().setNormalColor(BEButtonUI.NormalColor.red));
        saveBtn.setUI(new BEButtonUI().setNormalColor(BEButtonUI.NormalColor.red));
        deleteBtn.setUI(new BEButtonUI().setNormalColor(BEButtonUI.NormalColor.red));
        vdtm = (DefaultTableModel) videoTable.getModel();

        format.setGroupingUsed(true);
        packageNameIdMap = new HashMap<>();

        // for getItem Ids
        itemNameIdmap = new HashMap<>();

        itemMap = new HashMap<>();

        // for get Package type
        pCategoryMap = new HashMap<>();

        //for get package Id
        pCategoryIdMap = new HashMap<>();

        itemCategoryMap = new HashMap<>();

        itemCategoryTxt = (JTextField) itemCategoryComboV.getEditor().getEditorComponent();
        packageCategoryTxt = (JTextField) packageCategoryComboV.getEditor().getEditorComponent();
        itemTxt = (JTextField) itemComboV.getEditor().getEditorComponent();
        vPackageNameTxt = (JTextField) packageNameCombo.getEditor().getEditorComponent();

        packageCategoryTxt.requestFocusInWindow();

        packageCategoryTxt.addKeyListener(new KeyAdapter() {

            @Override
            public void keyPressed(KeyEvent e) {
                super.keyPressed(e);

                if (e.getKeyCode() == e.VK_F1) {
                    AddOrderForm.photographyRadio.doClick();
                } else if (e.getKeyCode() == e.VK_F2) {
                    AddOrderForm.videographyRadio.doClick();
                } else if (e.getKeyCode() == e.VK_F3) {
                    AddOrderForm.bothRadio.doClick();
                } else if (e.getKeyCode() == e.VK_ENTER && (!packageCategoryTxt.getText().trim().isEmpty())) {
                    loadItemCatgories();
                    loadPackageNames();
                    packageNameCombo.requestFocus();
                }
            }

        });

        itemCategoryTxt.addKeyListener(new KeyAdapter() {

            @Override
            public void keyReleased(KeyEvent e) {
                super.keyReleased(e);
                if (e.getKeyCode() == e.VK_ENTER && (!itemCategoryTxt.getText().trim().isEmpty())) { // && (!itemCategoryTxt.getText().trim().isEmpty())
                    loadItems();
                    itemComboV.requestFocus();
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

        vPackageNameTxt.addKeyListener(new KeyAdapter() {

            @Override
            public void keyReleased(KeyEvent e) {
                super.keyReleased(e);
                if (e.getKeyCode() == e.VK_ENTER && (!vPackageNameTxt.getText().trim().isEmpty())) { // && (!itemCategoryTxt.getText().trim().isEmpty())
                    loadPackageDetailsIntoTable();
                }
            }

        });

        loadCategoryNames();

    }

    private void loadCategoryNames() {

        pCategoryMap.clear();

        try {
            packageCategoryList = PackageCategoryController.getSelectedPackageCategories("Videography");
        } catch (ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(VideographyView.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(VideographyView.class.getName()).log(Level.SEVERE, null, ex);
        }

        packageCategoryComboV.removeAllItems();
        for (int i = 0; i < packageCategoryList.size(); i++) {
            packageCategoryComboV.addItem(packageCategoryList.get(i).getCategoryName());

            pCategoryMap.put(packageCategoryList.get(i).getCategoryName(), packageCategoryList.get(i).getType());

            //add a category name & category Id for get sepecify Id below..
            pCategoryIdMap.put(packageCategoryList.get(i).getCategoryName(), packageCategoryList.get(i).getPackageCID());
        }
    }

    private void loadItemCatgories() {
        try {
            itemCategoryList = ItemCategoryController.getSelectedItemCategories("Videography");
        } catch (ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(VideographyView.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(VideographyView.class.getName()).log(Level.SEVERE, null, ex);
        }

        for (ItemCategory ic : itemCategoryList) {
            itemCategoryComboV.addItem(ic.getItemCName());

            itemCategoryMap.put(ic.getItemCName(), ic.getItemCID());
        }
    }

    private void loadItems() {
        String itemCategoryId = itemCategoryMap.get(itemCategoryTxt.getText());
        System.out.println("IDDD " + itemCategoryId);
        try {
            selectedItemNameList = ItemController.getSelectedItemNames(itemCategoryId);
        } catch (ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(TableOrderFrom.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(TableOrderFrom.class.getName()).log(Level.SEVERE, null, ex);
        }

        itemComboV.removeAllItems();
        for (int i = 0; i < selectedItemNameList.size(); i++) {
            itemComboV.addItem(selectedItemNameList.get(i).getItemName());

            itemMap.put(selectedItemNameList.get(i).getItemName(), selectedItemNameList.get(i).getItemId());
        }
    }

    private void loadPackageNames() {
        packageNameCombo.removeAllItems();
        String pCId = pCategoryIdMap.get(packageCategoryTxt.getText().trim());

        try {
            ArrayList<Packages> packageNameList = PackageController.loadPackageNames(pCId);
            for (Packages names : packageNameList) {
                packageNameCombo.addItem(names.getPackageName());

                packageNameIdMap.put(names.getPackageName(), names.getPackageId());
            }
        } catch (ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(TableOrderFrom.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(TableOrderFrom.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private void loadPackageDetailsIntoTable() {

        vdtm.setRowCount(0);

        String packaegId = packageNameIdMap.get(vPackageNameTxt.getText());
        pNameTxt.setText(vPackageNameTxt.getText());

        try {

            ArrayList<PackageDetail> packageItemList = PackageController.loadPackageItems(packaegId);
            for (PackageDetail pd : packageItemList) {

                String itemName = pd.getPackageId();
                int qty = pd.getQuantity();

                Object row[] = {itemName, qty};
                vdtm.addRow(row);
                String formated = format.format(pd.getPrice());
                priceTxt.setText(formated);

                String itemId = pd.getItemId();
                itemNameIdmap.put(itemName, itemId);
                
                EnableButns();

            }

        } catch (ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(TableOrderFrom.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(TableOrderFrom.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private void EnableButns() {
        x = pNameTxt.getText().trim();
        y = vdtm.getRowCount() > 0;
        z = priceTxt.getText().trim();

        if ((!x.isEmpty()) && y && (!z.isEmpty())) {
            saveBtn.setEnabled(true);
            deleteBtn.setEnabled(true);
        } else {
            saveBtn.setEnabled(false);
            deleteBtn.setEnabled(false);
        }
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        videographyPanel = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        videoTable = new javax.swing.JTable();
        videoRemoveBtn = new javax.swing.JButton();
        packageLbl5 = new javax.swing.JLabel();
        priceTxt = new javax.swing.JTextField();
        pNameTxt = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        packageNameCombo = new AutoCompleteCombo();
        jPanel2 = new javax.swing.JPanel();
        jLabel14 = new javax.swing.JLabel();
        addTableBtn = new javax.swing.JButton();
        packageCategoryComboV = new AutoCompleteCombo();
        jLabel12 = new javax.swing.JLabel();
        itemCategoryComboV = new AutoCompleteCombo();
        itemComboV = new AutoCompleteCombo();
        jLabel13 = new javax.swing.JLabel();
        btnPanel = new javax.swing.JPanel();
        saveBtn = new javax.swing.JButton();
        deleteBtn = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel3.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Videography Items", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 1, 16))); // NOI18N

        videoTable.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        videoTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Videography Items", "Quantity"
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
            videoTable.getColumnModel().getColumn(1).setMinWidth(100);
            videoTable.getColumnModel().getColumn(1).setMaxWidth(110);
        }

        videoRemoveBtn.setText("Remove");
        videoRemoveBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                videoRemoveBtnActionPerformed(evt);
            }
        });

        packageLbl5.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        packageLbl5.setText("Price");

        priceTxt.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        priceTxt.setForeground(new java.awt.Color(204, 0, 0));
        priceTxt.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                priceTxtKeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                priceTxtKeyReleased(evt);
            }
        });

        pNameTxt.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        pNameTxt.setForeground(new java.awt.Color(204, 0, 0));
        pNameTxt.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                pNameTxtKeyReleased(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(videoRemoveBtn)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(packageLbl5, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(priceTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(11, 11, 11))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 807, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(pNameTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 600, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addComponent(pNameTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 333, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(priceTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(packageLbl5, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(videoRemoveBtn))))
        );

        jLabel10.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel10.setText("Choose Packages :");

        packageNameCombo.setEditable(true);
        packageNameCombo.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        packageNameCombo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                packageNameComboActionPerformed(evt);
            }
        });

        jPanel2.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));

        jLabel14.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel14.setText("Select Package Category :");

        addTableBtn.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        addTableBtn.setText("Add");
        addTableBtn.setEnabled(false);
        addTableBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addTableBtnActionPerformed(evt);
            }
        });

        packageCategoryComboV.setEditable(true);
        packageCategoryComboV.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        packageCategoryComboV.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                packageCategoryComboVActionPerformed(evt);
            }
        });

        jLabel12.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel12.setText("Choose Items :");

        itemCategoryComboV.setEditable(true);
        itemCategoryComboV.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        itemCategoryComboV.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itemCategoryComboVActionPerformed(evt);
            }
        });

        itemComboV.setEditable(true);
        itemComboV.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N

        jLabel13.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel13.setText("Item Category :");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel13)
                    .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 107, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(itemCategoryComboV, javax.swing.GroupLayout.PREFERRED_SIZE, 249, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(packageCategoryComboV, javax.swing.GroupLayout.PREFERRED_SIZE, 438, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(itemComboV, javax.swing.GroupLayout.PREFERRED_SIZE, 471, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(addTableBtn)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel14)
                    .addComponent(packageCategoryComboV, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel13)
                    .addComponent(itemCategoryComboV, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(itemComboV, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel12)
                    .addComponent(addTableBtn))
                .addContainerGap())
        );

        javax.swing.GroupLayout videographyPanelLayout = new javax.swing.GroupLayout(videographyPanel);
        videographyPanel.setLayout(videographyPanelLayout);
        videographyPanelLayout.setHorizontalGroup(
            videographyPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(videographyPanelLayout.createSequentialGroup()
                .addGroup(videographyPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(videographyPanelLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(packageNameCombo, javax.swing.GroupLayout.PREFERRED_SIZE, 616, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(80, 80, 80))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, videographyPanelLayout.createSequentialGroup()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        videographyPanelLayout.setVerticalGroup(
            videographyPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(videographyPanelLayout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(videographyPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(packageNameCombo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel10))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        saveBtn.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        saveBtn.setText("SAVE");
        saveBtn.setEnabled(false);
        saveBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                saveBtnActionPerformed(evt);
            }
        });

        deleteBtn.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        deleteBtn.setText("DELETE");
        deleteBtn.setEnabled(false);
        deleteBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteBtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout btnPanelLayout = new javax.swing.GroupLayout(btnPanel);
        btnPanel.setLayout(btnPanelLayout);
        btnPanelLayout.setHorizontalGroup(
            btnPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(btnPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(saveBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(deleteBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        btnPanelLayout.setVerticalGroup(
            btnPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(btnPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(btnPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(deleteBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(saveBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(videographyPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(100, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(videographyPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void videoRemoveBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_videoRemoveBtnActionPerformed
        int selectedRow = videoTable.getSelectedRow();
        if (selectedRow != -1) {

            String iName = (String) vdtm.getValueAt(selectedRow, 0); //
            itemNameIdmap.remove(iName);                            //

            vdtm.removeRow(selectedRow);
            itemCategoryComboV.requestFocus();
            
            if (vdtm.getRowCount() == 0) {
                saveBtn.setEnabled(false);
                deleteBtn.setEnabled(false);
            }

        }
    }//GEN-LAST:event_videoRemoveBtnActionPerformed

    private void packageNameComboActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_packageNameComboActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_packageNameComboActionPerformed

    private void packageCategoryComboVActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_packageCategoryComboVActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_packageCategoryComboVActionPerformed

    private void itemCategoryComboVActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemCategoryComboVActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_itemCategoryComboVActionPerformed

    private void addTableBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addTableBtnActionPerformed
        boolean added = false;
        String text = itemTxt.getText();

        System.out.println("DDDDDDDDDD " + itemMap.get(text)); //
        itemNameIdmap.put(text, itemMap.get(text));          //

        if (vdtm.getRowCount() > 0) {
            for (int i = 0; i < vdtm.getRowCount(); i++) {
                String item = (String) vdtm.getValueAt(i, 0);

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
                vdtm.addRow(row);
                added = true;
            }
        } else {
            Object row[] = {text, 0};
            vdtm.addRow(row);
        }
        itemCategoryTxt.setText("");
        itemTxt.setText("");
        addTableBtn.setEnabled(false);
        EnableButns();


    }//GEN-LAST:event_addTableBtnActionPerformed

    private void videoTablePropertyChange(java.beans.PropertyChangeEvent evt) {//GEN-FIRST:event_videoTablePropertyChange

    }//GEN-LAST:event_videoTablePropertyChange

    private void videoTableAncestorAdded(javax.swing.event.AncestorEvent evt) {//GEN-FIRST:event_videoTableAncestorAdded

    }//GEN-LAST:event_videoTableAncestorAdded

    private void videoTableComponentAdded(java.awt.event.ContainerEvent evt) {//GEN-FIRST:event_videoTableComponentAdded

    }//GEN-LAST:event_videoTableComponentAdded

    private void videoTableVetoableChange(java.beans.PropertyChangeEvent evt)throws java.beans.PropertyVetoException {//GEN-FIRST:event_videoTableVetoableChange

    }//GEN-LAST:event_videoTableVetoableChange

    private void saveBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_saveBtnActionPerformed
        try {
            ArrayList<PackageDetail> packageDetailList = new ArrayList<>();

            String packageId = packageNameIdMap.get(vPackageNameTxt.getText().trim());

            selectedType = pCategoryMap.get(packageCategoryTxt.getText().trim());

            for (int i = 0; i < vdtm.getRowCount(); i++) {
                String item = (String) vdtm.getValueAt(i, 0);
                int qty = (int) vdtm.getValueAt(i, 1);

                String id = itemNameIdmap.get(item.trim());
                

                PackageDetail packageDetail = new PackageDetail();
                packageDetail.setItemId(id);
                packageDetail.setQuantity(qty);
                packageDetail.setPackageId(packageId);

                packageDetailList.add(packageDetail);

            }
            Object ob = format.parseObject(priceTxt.getText());
            String price = ob.toString();  
            // get selected package Category Id
            String pCID = pCategoryIdMap.get(packageCategoryTxt.getText().trim());

            Packages packages = new Packages(packageId, pNameTxt.getText(), selectedType, Double.parseDouble(price), pCID);
            packages.setPackageDetailList(packageDetailList);

            boolean isAdded = PackageController.editPackage(packages);
            if (isAdded) {
                JOptionPane.showMessageDialog(this, "Successfully Saved", "Information", 1);
                vdtm.setRowCount(0);
                pNameTxt.setText(""); 
                vPackageNameTxt.setText("");
                priceTxt.setText("");

            } else {
                JOptionPane.showMessageDialog(this, "Operation Fail", "ERROR", 0);
            }
        } catch (ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(VideographyView.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(VideographyView.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ParseException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(VideographyView.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_saveBtnActionPerformed

    private void priceTxtKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_priceTxtKeyPressed
        Validation.validateInt(priceTxt);
    }//GEN-LAST:event_priceTxtKeyPressed

    private void deleteBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteBtnActionPerformed
        String packageId = packageNameIdMap.get(vPackageNameTxt.getText().trim());
        
        try {
            boolean isDeleted = PackageController.deletePackage(packageId);
            
            
            if (isDeleted) {
                JOptionPane.showMessageDialog(this, "Successfully Deleted", "Information", 1);
                vdtm.setRowCount(0);
                pNameTxt.setText(""); 
                vPackageNameTxt.setText("");
                priceTxt.setText("");

            } else {
                JOptionPane.showMessageDialog(this, "Operation Fail", "ERROR", 0);
            }
            
        } catch (ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(VideographyView.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(VideographyView.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_deleteBtnActionPerformed

    private void pNameTxtKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_pNameTxtKeyReleased
        EnableButns();
    }//GEN-LAST:event_pNameTxtKeyReleased

    private void priceTxtKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_priceTxtKeyReleased
        EnableButns();
    }//GEN-LAST:event_priceTxtKeyReleased

    /**
     * @param args the command line arguments
     */
    //public static void main(String args[]) {
        /* Set the Nimbus look and feel */
    //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
     * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
     */
//        try {
//            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
//                if ("Nimbus".equals(info.getName())) {
//                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
//                    break;
//                }
//            }
//        } catch (ClassNotFoundException ex) {
//            java.util.logging.Logger.getLogger(TableOrderFrom.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
//        } catch (InstantiationException ex) {
//            java.util.logging.Logger.getLogger(TableOrderFrom.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
//        } catch (IllegalAccessException ex) {
//            java.util.logging.Logger.getLogger(TableOrderFrom.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
//        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
//            java.util.logging.Logger.getLogger(TableOrderFrom.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
//        }
    //</editor-fold>
//        /* Create and display the form */
//        java.awt.EventQueue.invokeLater(new Runnable() {
//            public void run() {
//                new TableOrderFrom().setVisible(true);
//            }
//        });
    //}
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton addTableBtn;
    public javax.swing.JPanel btnPanel;
    private javax.swing.JButton deleteBtn;
    public static javax.swing.JComboBox itemCategoryComboV;
    private javax.swing.JComboBox itemComboV;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField pNameTxt;
    public static javax.swing.JComboBox packageCategoryComboV;
    private javax.swing.JLabel packageLbl5;
    private javax.swing.JComboBox packageNameCombo;
    private javax.swing.JTextField priceTxt;
    private javax.swing.JButton saveBtn;
    private javax.swing.JButton videoRemoveBtn;
    private javax.swing.JTable videoTable;
    public javax.swing.JPanel videographyPanel;
    // End of variables declaration//GEN-END:variables
}
