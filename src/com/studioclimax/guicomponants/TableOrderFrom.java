/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.studioclimax.guicomponants;

import com.studioclimax.AutoCompleteCombo;
import com.studioclimax.IDGenerator;
import com.studioclimax.SetBill;
import com.studioclimax.Validation;
import com.studioclimax.controller.CustomerController;
import com.studioclimax.controller.ItemCategoryController;
import com.studioclimax.controller.ItemController;
import com.studioclimax.controller.OrderController;
import com.studioclimax.controller.PackageCategoryController;
import com.studioclimax.controller.PackageController;
import com.studioclimax.model.Customer;
import com.studioclimax.model.ExtraOrderDetail;
import com.studioclimax.model.Item;
import com.studioclimax.model.ItemCategory;
import com.studioclimax.model.OrderDetail;
import com.studioclimax.model.Orders;
import com.studioclimax.model.PackageCategory;
import com.studioclimax.model.PackageDetail;
import com.studioclimax.model.Packages;
import com.studioclimax.model.PhotographyOrder;
import com.studioclimax.model.VideographyOrder;
import com.studioclimax.view.AddCustomerDetails;
import com.studioclimax.view.AddOrderForm;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.sql.SQLException;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Vector;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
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
public class TableOrderFrom extends javax.swing.JFrame {

    public static DefaultTableModel pdtm;

    private JTextField itemCategoryTxt;
    public JTextField packageCategoryTxt;
    private JTextField itemTxt;

    private HashMap<String, String> pCategoryMap;
    private HashMap<String, String> itemCategoryMap;
    private HashMap<String, String> itemMap;
    private HashMap<String, String> packageNameIdMap;
    private static HashMap<String, String> pCategoryIdMap;

    public static HashMap<String, String> itemNameIdmapP;

    private ArrayList<PackageCategory> packageCategoryList;
    private String selectedType;
    private ArrayList<ItemCategory> itemCategoryList;
    private ArrayList<Item> selectedItemNameList;
    private final JTextField pPackageNameTxt;

    private String x;
    private boolean y;
    private String z;

    private String allA;
    private String allB;
    private String allC;
    private boolean vY;

    static NumberFormat format = NumberFormat.getInstance();

    private final ArrayList<ExtraOrderDetail> extraODList;
    public static HashMap<String, String> exItemNameIdmapP;
    private Object priceOb;
    private JTextField priceCellTxt;
    private double selectedAmount;

    public TableOrderFrom() {

        initComponents();
        photoRemoveBtn.setUI(new BEButtonUI().setNormalColor(BEButtonUI.NormalColor.red));

        saveBtn.setUI(new BEButtonUI().setNormalColor(BEButtonUI.NormalColor.red));
        printBtn.setUI(new BEButtonUI().setNormalColor(BEButtonUI.NormalColor.red));
        allSaveBtn.setUI(new BEButtonUI().setNormalColor(BEButtonUI.NormalColor.red));
        allPrintBtn.setUI(new BEButtonUI().setNormalColor(BEButtonUI.NormalColor.red));

        pdtm = (DefaultTableModel) photoTable.getModel();

        // for 
        extraODList = new ArrayList<>();

        format.setGroupingUsed(true);

        // for getItem Ids
        itemNameIdmapP = new HashMap<>();

        // for get Extra Item
        exItemNameIdmapP = new HashMap<>();

        packageNameIdMap = new HashMap<>();

        itemMap = new HashMap<>();

        // for get Package type
        pCategoryMap = new HashMap<>();

        //for get package Id
        pCategoryIdMap = new HashMap<>();

        itemCategoryMap = new HashMap<>();

        itemCategoryTxt = (JTextField) itemCategoryCombo.getEditor().getEditorComponent();
        packageCategoryTxt = (JTextField) packageCategoryCombo.getEditor().getEditorComponent();
        itemTxt = (JTextField) itemCombo.getEditor().getEditorComponent();
        pPackageNameTxt = (JTextField) packageNameCombo.getEditor().getEditorComponent();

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

        pPackageNameTxt.addKeyListener(new KeyAdapter() {

            @Override
            public void keyReleased(KeyEvent e) {
                super.keyReleased(e);
                if (e.getKeyCode() == e.VK_ENTER && (!pPackageNameTxt.getText().trim().isEmpty())) { // && (!itemCategoryTxt.getText().trim().isEmpty())
                    loadPackageDetailsIntoTable();
                }
            }

        });

        loadPackageCategoryNames();

        priceCellTxt = (JTextField) photoTable.getCellEditor(photoTable.getSelectedRow(), 2).getTableCellEditorComponent(photoTable, priceOb, false, 5, 2);

        photoTable.addKeyListener(new KeyAdapter() {

            @Override
            public void keyReleased(KeyEvent e) {
                super.keyReleased(e);
                if (e.getKeyCode() == e.VK_ENTER) {
                    int selectedRow = photoTable.getSelectedRow();
                    int selectedColoum = photoTable.getSelectedColumn();
                    if (selectedRow != -1) {

                        if ((selectedColoum == 2) && (pdtm.getValueAt(selectedRow, 2) != null)) {

                            if (selectedAmount != 0) {

                                if (!priceCellTxt.getText().equals("")) {
                                    double totAmount = Double.parseDouble(totalAmountTxt.getText()) + Double.parseDouble(priceCellTxt.getText());
                                    totalAmountTxt.setText(totAmount + "");
                                    netAmountLbl.setText(totAmount - Double.parseDouble(discountTxt.getText()) + "");
                                    priceCellTxt.setText("0");
                                }
//                                
                            } else {

                                if (!priceCellTxt.getText().equals("")) {
                                    double totAmount = Double.parseDouble(totalAmountTxt.getText()) + Double.parseDouble(priceCellTxt.getText());
                                    totalAmountTxt.setText(totAmount + "");
                                    netAmountLbl.setText(totAmount - Double.parseDouble(discountTxt.getText()) + "");
                                    priceCellTxt.setText("0");
                                }
                            }
                        } else {
                            e.consume();
                            selectedAmount = 0;
                            priceCellTxt.setText("0");
                        }

                    }
                }

                selectedAmount = 0;

            }

        });

        priceCellTxt.addKeyListener(new KeyAdapter() {

            @Override
            public void keyReleased(KeyEvent e) {
                super.keyReleased(e);

                if (e.getKeyCode() == e.VK_BACK_SPACE || e.getKeyCode() == e.VK_DELETE) {
                    if (selectedAmount != 0) {

                        double totAmount = Double.parseDouble(totalAmountTxt.getText()) - selectedAmount;
                        totalAmountTxt.setText(totAmount + "");
                    }
                }

                selectedAmount = 0;
            }

        });

    }

    public void loadPackageCategoryNames() {

        pCategoryMap.clear();

        try {
            packageCategoryList = PackageCategoryController.getSelectedPackageCategories("Photography");

        } catch (ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(TableOrderFrom.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(TableOrderFrom.class.getName()).log(Level.SEVERE, null, ex);
        }

        packageCategoryCombo.removeAllItems();
        for (int i = 0; i < packageCategoryList.size(); i++) {
            packageCategoryCombo.addItem(packageCategoryList.get(i).getCategoryName());

            pCategoryMap.put(packageCategoryList.get(i).getCategoryName(), packageCategoryList.get(i).getType());

            //add a category name & category Id for get sepecify Id below..
            pCategoryIdMap.put(packageCategoryList.get(i).getCategoryName(), packageCategoryList.get(i).getPackageCID());
        }
    }

    private void loadItemCatgories() {
        itemCategoryCombo.removeAllItems();
        try {
            itemCategoryList = ItemCategoryController.getSelectedItemCategories("Photography");
        } catch (ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(TableOrderFrom.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(TableOrderFrom.class.getName()).log(Level.SEVERE, null, ex);
        }

        for (ItemCategory ic : itemCategoryList) {
            itemCategoryCombo.addItem(ic.getItemCName());

            itemCategoryMap.put(ic.getItemCName(), ic.getItemCID());
        }
    }

    private void loadItems() {
        String itemCategoryId = itemCategoryMap.get(itemCategoryTxt.getText());

        try {
            selectedItemNameList = ItemController.getSelectedItemNames(itemCategoryId);

        } catch (ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(TableOrderFrom.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(TableOrderFrom.class.getName()).log(Level.SEVERE, null, ex);
        }

        itemCombo.removeAllItems();
        for (int i = 0; i < selectedItemNameList.size(); i++) {
            itemCombo.addItem(selectedItemNameList.get(i).getItemName());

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

        pdtm.setRowCount(0);

        String packaegId = packageNameIdMap.get(pPackageNameTxt.getText());

        try {

            ArrayList<PackageDetail> packageItemList = PackageController.loadPackageItems(packaegId);
            for (PackageDetail pd : packageItemList) {

                String itemName = pd.getPackageId();
                int qty = pd.getQuantity();

                Object row[] = {itemName, qty};
                pdtm.addRow(row);
                String formated = format.format(pd.getPrice());
                priceLbl.setText(formated);

                String itemId = pd.getItemId();
                itemNameIdmapP.put(itemName, itemId);

                EnableButns();
                if (AddOrderForm.bothRadio.isSelected()) {
                    photoAmountTxt.setText(pd.getPrice() + "");
                    AllPVEnableBtn();
                    calculatePVNetAmount(1);
                }
            }

        } catch (ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(TableOrderFrom.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(TableOrderFrom.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private void calculateNetAmount() {
        if (totalAmountTxt.getText().trim().length() == 0) {
            return;
        }
        double amount = Double.parseDouble(totalAmountTxt.getText());
        if (discountTxt.getText().trim().length() == 0) {
            discountTxt.setText("0");
            discountTxt.setSelectionStart(0);
            discountTxt.setSelectionEnd(discountTxt.getText().length());
        }
        if (amount > 0) {
            double netAmount = amount - Double.parseDouble(discountTxt.getText());
            if (netAmount <= 0) {
                discountTxt.setSelectionStart(0);
                discountTxt.setSelectionEnd(discountTxt.getText().length());
                discountTxt.setText("0");
            } else {
                String format1 = format.format(netAmount);
                netAmountLbl.setText(netAmount + "");

            }
        }
    }

    public static void calculatePVNetAmount(int no) {
        if (no == 1) {
            if ((photoAmountTxt.getText().trim().length() == 0)) {

                photoAmountTxt.setText("0");
                photoAmountTxt.setSelectionStart(0);
                photoAmountTxt.setSelectionEnd(discountTxt.getText().length());
            } else if (videoAmountTxt.getText().trim().length() == 0) {
                videoAmountTxt.setText("0");
                videoAmountTxt.setSelectionStart(0);
                videoAmountTxt.setSelectionEnd(discountTxt.getText().length());

            }

            double pAmount = Double.parseDouble(photoAmountTxt.getText());
            double vAmount = Double.parseDouble(videoAmountTxt.getText());
            if (pAmount >= 0 && vAmount >= 0) {
                double netAmount = pAmount + vAmount;

                netAmountPVLbl.setText(netAmount + "");
                totalPVAmountTxt.setText(netAmount + "");

            }
        } else {
            if (totalPVAmountTxt.getText().trim().length() == 0) {
                return;
            }
            double amount = Double.parseDouble(totalPVAmountTxt.getText());
            if (discountPVTxt.getText().trim().length() == 0) {
                discountPVTxt.setText("0");
                discountPVTxt.setSelectionStart(0);
                discountPVTxt.setSelectionEnd(discountPVTxt.getText().length());
            }
            if (amount > 0) {
                double netAmount = amount - Double.parseDouble(discountPVTxt.getText());
                if (netAmount <= 0) {
                    discountPVTxt.setSelectionStart(0);
                    discountPVTxt.setSelectionEnd(discountTxt.getText().length());
                    discountPVTxt.setText("0");
                } else {
                    String format1 = format.format(netAmount);
                    netAmountPVLbl.setText(netAmount + "");

                }
            }
        }
    }

    private void EnableButns() {
        x = totalAmountTxt.getText().trim();
        y = pdtm.getRowCount() > 0;
        z = advanceTxt.getText().trim();

        if ((!x.isEmpty()) && y && (!z.isEmpty())) {
            saveBtn.setEnabled(true);
            printBtn.setEnabled(true);
        } else {
            saveBtn.setEnabled(false);
            printBtn.setEnabled(false);
        }
    }

    public void AllPVEnableBtn() {
        allA = photoAmountTxt.getText().trim();
        allB = videoAmountTxt.getText().trim();
        allC = allAdvanceTxt.getText().trim();
        y = pdtm.getRowCount() > 0;
        vY = VideoTableFrom.vdtm.getRowCount() > 0;

        if ((!allA.isEmpty()) && (!allB.isEmpty()) && (!allC.isEmpty()) && y && vY) {
            allSaveBtn.setEnabled(true);
            allPrintBtn.setEnabled(true);
        } else {
            allSaveBtn.setEnabled(false);
            allPrintBtn.setEnabled(false);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        photogarphyPanel = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        photoTable = new javax.swing.JTable();
        photoRemoveBtn = new javax.swing.JButton();
        priceLbl = new javax.swing.JLabel();
        packageLbl2 = new javax.swing.JLabel();
        packageNameCombo = new AutoCompleteCombo();
        jLabel6 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        packageCategoryCombo = new AutoCompleteCombo();
        jLabel4 = new javax.swing.JLabel();
        itemCategoryCombo = new AutoCompleteCombo();
        addTableBtn = new javax.swing.JButton();
        itemCombo = new AutoCompleteCombo();
        jLabel7 = new javax.swing.JLabel();
        extraItemChechBox = new javax.swing.JCheckBox();
        photoVideoBtnPanel = new javax.swing.JPanel();
        allPrintBtn = new javax.swing.JButton();
        allSaveBtn = new javax.swing.JButton();
        btnPanel = new javax.swing.JPanel();
        printBtn = new javax.swing.JButton();
        saveBtn = new javax.swing.JButton();
        photoVideoAmountPanel = new javax.swing.JPanel();
        netAmountLabel1 = new javax.swing.JLabel();
        netAmountPVLbl = new javax.swing.JLabel();
        dicountLabel1 = new javax.swing.JLabel();
        discountPVTxt = new javax.swing.JTextField();
        ffff1 = new javax.swing.JLabel();
        videoAmountTxt = new javax.swing.JTextField();
        ffff2 = new javax.swing.JLabel();
        photoAmountTxt = new javax.swing.JTextField();
        ffff3 = new javax.swing.JLabel();
        totalPVAmountTxt = new javax.swing.JTextField();
        netAmountLabel5 = new javax.swing.JLabel();
        allAdvanceTxt = new javax.swing.JTextField();
        amountPanel = new javax.swing.JPanel();
        netAmountLabel2 = new javax.swing.JLabel();
        netAmountLbl = new javax.swing.JLabel();
        dicountLabel2 = new javax.swing.JLabel();
        discountTxt = new javax.swing.JTextField();
        ffff4 = new javax.swing.JLabel();
        totalAmountTxt = new javax.swing.JTextField();
        netAmountLabel3 = new javax.swing.JLabel();
        advanceTxt = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel5.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Photography Items", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 1, 16), new java.awt.Color(255, 255, 255))); // NOI18N

        photoTable.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        photoTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "item_Description", "Quantity", "Price"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Object.class, java.lang.Integer.class, java.lang.Double.class
            };
            boolean[] canEdit = new boolean [] {
                false, true, true
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        photoTable.setRowHeight(17);
        photoTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                photoTableMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(photoTable);
        if (photoTable.getColumnModel().getColumnCount() > 0) {
            photoTable.getColumnModel().getColumn(1).setMinWidth(70);
            photoTable.getColumnModel().getColumn(1).setMaxWidth(80);
            photoTable.getColumnModel().getColumn(2).setMinWidth(90);
            photoTable.getColumnModel().getColumn(2).setMaxWidth(100);
        }

        photoRemoveBtn.setText("Remove");
        photoRemoveBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                photoRemoveBtnActionPerformed(evt);
            }
        });

        priceLbl.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        priceLbl.setForeground(new java.awt.Color(204, 0, 0));
        priceLbl.setText("00,000");

        packageLbl2.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        packageLbl2.setText("Price");

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 738, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addComponent(photoRemoveBtn)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(packageLbl2, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(priceLbl, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 335, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGap(2, 2, 2)
                        .addComponent(photoRemoveBtn)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGap(11, 11, 11)
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(priceLbl)
                            .addComponent(packageLbl2))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );

        packageNameCombo.setEditable(true);
        packageNameCombo.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        packageNameCombo.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                packageNameComboItemStateChanged(evt);
            }
        });
        packageNameCombo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                packageNameComboActionPerformed(evt);
            }
        });
        packageNameCombo.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                packageNameComboKeyReleased(evt);
            }
        });

        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel6.setText("Choose Packages :");

        jPanel4.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel2.setText("Select Package Category :");

        packageCategoryCombo.setEditable(true);
        packageCategoryCombo.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        packageCategoryCombo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                packageCategoryComboActionPerformed(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel4.setText("Item Category :");

        itemCategoryCombo.setEditable(true);
        itemCategoryCombo.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        itemCategoryCombo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itemCategoryComboActionPerformed(evt);
            }
        });

        addTableBtn.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        addTableBtn.setText("Add");
        addTableBtn.setEnabled(false);
        addTableBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addTableBtnActionPerformed(evt);
            }
        });

        itemCombo.setEditable(true);
        itemCombo.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N

        jLabel7.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel7.setText("Choose Items :");

        extraItemChechBox.setFont(new java.awt.Font("Meiryo UI", 1, 12)); // NOI18N
        extraItemChechBox.setForeground(new java.awt.Color(204, 0, 51));
        extraItemChechBox.setText("Add as Extra Item");
        extraItemChechBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                extraItemChechBoxActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(jLabel4, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 119, Short.MAX_VALUE)
                        .addComponent(jLabel7, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(itemCategoryCombo, javax.swing.GroupLayout.PREFERRED_SIZE, 249, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(extraItemChechBox))
                            .addComponent(packageCategoryCombo, javax.swing.GroupLayout.PREFERRED_SIZE, 438, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(112, Short.MAX_VALUE))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(itemCombo, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(addTableBtn))))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(packageCategoryCombo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(itemCategoryCombo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(extraItemChechBox))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 7, Short.MAX_VALUE)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(itemCombo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7)
                    .addComponent(addTableBtn))
                .addContainerGap())
        );

        javax.swing.GroupLayout photogarphyPanelLayout = new javax.swing.GroupLayout(photogarphyPanel);
        photogarphyPanel.setLayout(photogarphyPanelLayout);
        photogarphyPanelLayout.setHorizontalGroup(
            photogarphyPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(photogarphyPanelLayout.createSequentialGroup()
                .addGroup(photogarphyPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(photogarphyPanelLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(packageNameCombo, javax.swing.GroupLayout.PREFERRED_SIZE, 616, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        photogarphyPanelLayout.setVerticalGroup(
            photogarphyPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(photogarphyPanelLayout.createSequentialGroup()
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(11, 11, 11)
                .addGroup(photogarphyPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(packageNameCombo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, 401, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0))
        );

        allPrintBtn.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        allPrintBtn.setText("Print All");
        allPrintBtn.setEnabled(false);
        allPrintBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                allPrintBtnActionPerformed(evt);
            }
        });

        allSaveBtn.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        allSaveBtn.setText("Save All");
        allSaveBtn.setEnabled(false);
        allSaveBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                allSaveBtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout photoVideoBtnPanelLayout = new javax.swing.GroupLayout(photoVideoBtnPanel);
        photoVideoBtnPanel.setLayout(photoVideoBtnPanelLayout);
        photoVideoBtnPanelLayout.setHorizontalGroup(
            photoVideoBtnPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(photoVideoBtnPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(allPrintBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(allSaveBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 134, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        photoVideoBtnPanelLayout.setVerticalGroup(
            photoVideoBtnPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(photoVideoBtnPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(photoVideoBtnPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(allPrintBtn, javax.swing.GroupLayout.DEFAULT_SIZE, 87, Short.MAX_VALUE)
                    .addComponent(allSaveBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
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

        netAmountLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        netAmountLabel1.setText("Net Amount :");

        netAmountPVLbl.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        netAmountPVLbl.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        netAmountPVLbl.setText("0.00");

        dicountLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        dicountLabel1.setText("Discount :");

        discountPVTxt.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        discountPVTxt.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        discountPVTxt.setText("0");
        discountPVTxt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                discountPVTxtActionPerformed(evt);
            }
        });
        discountPVTxt.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                discountPVTxtKeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                discountPVTxtKeyReleased(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                discountPVTxtKeyTyped(evt);
            }
        });

        ffff1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        ffff1.setText("Photography Amount :");

        videoAmountTxt.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        videoAmountTxt.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        videoAmountTxt.setText("0");
        videoAmountTxt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                videoAmountTxtActionPerformed(evt);
            }
        });
        videoAmountTxt.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                videoAmountTxtKeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                videoAmountTxtKeyReleased(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                videoAmountTxtKeyTyped(evt);
            }
        });

        ffff2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        ffff2.setText("Videography Amount :");

        photoAmountTxt.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        photoAmountTxt.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        photoAmountTxt.setText("0");
        photoAmountTxt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                photoAmountTxtActionPerformed(evt);
            }
        });
        photoAmountTxt.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                photoAmountTxtKeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                photoAmountTxtKeyReleased(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                photoAmountTxtKeyTyped(evt);
            }
        });

        ffff3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        ffff3.setText("Total Amount :");

        totalPVAmountTxt.setEditable(false);
        totalPVAmountTxt.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        totalPVAmountTxt.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        totalPVAmountTxt.setText("0");
        totalPVAmountTxt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                totalPVAmountTxtActionPerformed(evt);
            }
        });
        totalPVAmountTxt.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                totalPVAmountTxtKeyReleased(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                totalPVAmountTxtKeyTyped(evt);
            }
        });

        netAmountLabel5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        netAmountLabel5.setText("Advance :");

        allAdvanceTxt.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        allAdvanceTxt.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        allAdvanceTxt.setText("0");
        allAdvanceTxt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                allAdvanceTxtActionPerformed(evt);
            }
        });
        allAdvanceTxt.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                allAdvanceTxtKeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                allAdvanceTxtKeyReleased(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                allAdvanceTxtKeyTyped(evt);
            }
        });

        javax.swing.GroupLayout photoVideoAmountPanelLayout = new javax.swing.GroupLayout(photoVideoAmountPanel);
        photoVideoAmountPanel.setLayout(photoVideoAmountPanelLayout);
        photoVideoAmountPanelLayout.setHorizontalGroup(
            photoVideoAmountPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(photoVideoAmountPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(photoVideoAmountPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(ffff1)
                    .addComponent(dicountLabel1)
                    .addComponent(netAmountLabel1)
                    .addComponent(ffff3)
                    .addComponent(ffff2)
                    .addComponent(netAmountLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 89, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(4, 4, 4)
                .addGroup(photoVideoAmountPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(allAdvanceTxt, javax.swing.GroupLayout.DEFAULT_SIZE, 112, Short.MAX_VALUE)
                    .addGroup(photoVideoAmountPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(videoAmountTxt, javax.swing.GroupLayout.DEFAULT_SIZE, 112, Short.MAX_VALUE)
                        .addComponent(totalPVAmountTxt, javax.swing.GroupLayout.DEFAULT_SIZE, 112, Short.MAX_VALUE)
                        .addComponent(netAmountPVLbl, javax.swing.GroupLayout.DEFAULT_SIZE, 112, Short.MAX_VALUE)
                        .addComponent(discountPVTxt, javax.swing.GroupLayout.DEFAULT_SIZE, 112, Short.MAX_VALUE)
                        .addComponent(photoAmountTxt)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        photoVideoAmountPanelLayout.setVerticalGroup(
            photoVideoAmountPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(photoVideoAmountPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(photoVideoAmountPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(ffff1)
                    .addComponent(photoAmountTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(photoVideoAmountPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(ffff2)
                    .addComponent(videoAmountTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(photoVideoAmountPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(ffff3)
                    .addComponent(totalPVAmountTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(photoVideoAmountPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(dicountLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(discountPVTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(photoVideoAmountPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(netAmountLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(netAmountPVLbl, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(photoVideoAmountPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(photoVideoAmountPanelLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(netAmountLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(photoVideoAmountPanelLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(allAdvanceTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );

        netAmountLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        netAmountLabel2.setText("Net Amount :");

        netAmountLbl.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        netAmountLbl.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        netAmountLbl.setText("0.00");

        dicountLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        dicountLabel2.setText("Discount :");

        discountTxt.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        discountTxt.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        discountTxt.setText("0");
        discountTxt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                discountTxtActionPerformed(evt);
            }
        });
        discountTxt.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                discountTxtKeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                discountTxtKeyReleased(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                discountTxtKeyTyped(evt);
            }
        });

        ffff4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        ffff4.setText("Total Amount :");

        totalAmountTxt.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        totalAmountTxt.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        totalAmountTxt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                totalAmountTxtActionPerformed(evt);
            }
        });
        totalAmountTxt.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                totalAmountTxtKeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                totalAmountTxtKeyReleased(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                totalAmountTxtKeyTyped(evt);
            }
        });

        netAmountLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        netAmountLabel3.setText("Advance :");

        advanceTxt.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        advanceTxt.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        advanceTxt.setText("0");
        advanceTxt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                advanceTxtActionPerformed(evt);
            }
        });
        advanceTxt.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                advanceTxtKeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                advanceTxtKeyReleased(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                advanceTxtKeyTyped(evt);
            }
        });

        javax.swing.GroupLayout amountPanelLayout = new javax.swing.GroupLayout(amountPanel);
        amountPanel.setLayout(amountPanelLayout);
        amountPanelLayout.setHorizontalGroup(
            amountPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(amountPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(amountPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(amountPanelLayout.createSequentialGroup()
                        .addGroup(amountPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(ffff4)
                            .addComponent(dicountLabel2)
                            .addComponent(netAmountLabel2))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(amountPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(discountTxt, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(totalAmountTxt, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 112, Short.MAX_VALUE)
                            .addComponent(netAmountLbl, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(amountPanelLayout.createSequentialGroup()
                        .addComponent(netAmountLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(advanceTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        amountPanelLayout.setVerticalGroup(
            amountPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(amountPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(amountPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(ffff4)
                    .addComponent(totalAmountTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(amountPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(dicountLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(discountTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(amountPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(netAmountLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(netAmountLbl, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(amountPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(netAmountLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(advanceTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(photogarphyPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(photoVideoBtnPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(10, 10, 10)
                                .addComponent(photoVideoAmountPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(329, 329, 329)
                                .addComponent(btnPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(28, 28, 28)
                                .addComponent(amountPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(photogarphyPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(photoVideoBtnPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(photoVideoAmountPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addComponent(amountPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(69, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void photoRemoveBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_photoRemoveBtnActionPerformed
        int rowNo = -2;
        int selectedRow = photoTable.getSelectedRow();//9

        if (selectedRow != -1) {
            String iName = (String) pdtm.getValueAt(selectedRow, 0); //
            if (itemNameIdmapP.containsKey(iName) && (exItemNameIdmapP.containsKey(iName))) {
                for (int i = 0; i < pdtm.getRowCount(); i++) {
                    if (iName.equalsIgnoreCase((String) pdtm.getValueAt(i, 0))) {
                        rowNo = i;//2
                        break;
                    }
                }

                if (selectedRow > rowNo) {
                    //remove extra Item
                    exItemNameIdmapP.remove(iName);
                } else if (selectedRow == rowNo) {
                    //remove package Item
                    itemNameIdmapP.remove(iName);
                }

            } else if (itemNameIdmapP.containsKey(iName)) {
                itemNameIdmapP.remove(iName);
            } else {
                exItemNameIdmapP.remove(iName);
            }

            pdtm.removeRow(selectedRow);
            itemCategoryCombo.requestFocus();

            if (pdtm.getRowCount() == 0) {
                saveBtn.setEnabled(false);
                printBtn.setEnabled(false);
            }

            if (AddOrderForm.bothRadio.isSelected()) {
                AllPVEnableBtn();
            }
        }
    }//GEN-LAST:event_photoRemoveBtnActionPerformed

    private void packageNameComboActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_packageNameComboActionPerformed

    }//GEN-LAST:event_packageNameComboActionPerformed

    private void packageCategoryComboActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_packageCategoryComboActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_packageCategoryComboActionPerformed

    private void itemCategoryComboActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemCategoryComboActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_itemCategoryComboActionPerformed

    private void allPrintBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_allPrintBtnActionPerformed
        Customer customers = AddCustomerDetails.customer1;
        if (customers != null) {
            try {
                File compiledJasperDesignFile = new File("./src/com/studioclimax/reports/DoubleOrderFrom.report");
                File uncompiledJasperDesignFile = new File("./src/com/studioclimax/reports/DoubleOrderFrom.jrxml");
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

                for (int i = 0; i < pdtm.getRowCount(); i++) {

                    String item = (String) pdtm.getValueAt(i, 0);

                    Object qty1 = pdtm.getValueAt(i, 1);
                    String qty = null;
                    if (qty1.equals(0)) {
                        qty = "";
                    } else {
                        qty = format.format(qty1);
                    }

                    Object price1 = pdtm.getValueAt(i, 2);
                    String price = null;

                    if (price1 == null) {
                        price = "";
                    } else {

                        price = format.format(price1);
                    }

                    TableData tb = new TableData(item, qty, price);
                    photoTableDataList.add(tb);
                }

                ArrayList<TableData> videoTableDataList = new ArrayList<>();

                for (int i = 0; i < VideoTableFrom.vdtm.getRowCount(); i++) {

                    String item = (String) VideoTableFrom.vdtm.getValueAt(i, 0);

                    Object qty1 = VideoTableFrom.vdtm.getValueAt(i, 1);
                    String qty = null;
                    if (qty1.equals(0)) {
                        qty = "";
                    } else {
                        qty = format.format(qty1);
                    }

                    Object price1 = VideoTableFrom.vdtm.getValueAt(i, 2);
                    String price = null;

                    if (price1 == null) {
                        price = "";
                    } else {
                        price = format.format(price1);
                    }

                    TableData tb = new TableData(item, qty, price);
                    videoTableDataList.add(tb);
                }

                String full = SetBill.forSetExtraCostPhoto(VideoTableFrom.vdtm, netAmountPVLbl.getText());
                if (full != null) {

                    TableData tb = new TableData(full, "", "");
                    videoTableDataList.add(tb);
                }

                Customer customer = AddCustomerDetails.customer1;

                map.put("invoiceNo", AddOrderForm.lblInvoice.getText());
                map.put("cusName", customer.getCustomerName());
                map.put("cusAddress", customer.getCity());
                map.put("cusPhoneNo", customer.getContactNo1());
                //map.put("cusEmail", customer.getEmail());
                map.put("receivedDates", customer.getWeddingDate());
                map.put("receivedDate2", customer.gethComingDate());
                map.put("person", customer.getPerson());

                map.put("total", format.format(Double.parseDouble(totalPVAmountTxt.getText())));
                map.put("discount", format.format(Double.parseDouble(discountPVTxt.getText())));
                map.put("totalAmount", format.format(Double.parseDouble(netAmountPVLbl.getText())));

                double due = Double.parseDouble(netAmountPVLbl.getText()) - Double.parseDouble(allAdvanceTxt.getText());
                map.put("dueAmount", format.format(due));

                map.put("advance", format.format(Double.parseDouble(allAdvanceTxt.getText())));

                Vector data = new Vector();
                for (TableData ptd : photoTableDataList) {
                    Vector rowData = new Vector<Object>();

                    rowData.add(ptd.itemDes);
                    rowData.add(ptd.qty);
                    rowData.add(ptd.price);

                    data.add(rowData);

                }
                Vector rowData1 = new Vector<Object>();
                rowData1.add("                                                   Videography Items ");
                rowData1.add("-");
                rowData1.add("-");
                data.add(rowData1);

                for (TableData td : videoTableDataList) {
                    Vector rowData = new Vector<Object>();

                    rowData.add(td.itemDes);
                    rowData.add(td.qty);
                    rowData.add(td.price);

                    data.add(rowData);

                }

                Vector cols = new Vector();
                cols.add("item_Description");
                cols.add("Quantity");
                cols.add("Price");

                DefaultTableModel defaultTableModel = new DefaultTableModel(data, cols); //create table model
                JRTableModelDataSource jrTableModelDataSource = new JRTableModelDataSource(defaultTableModel);  //create table model data sourse

                JasperPrint jp = JasperFillManager.fillReport(report, map, jrTableModelDataSource);// fill report by providing data

                JasperViewer.viewReport(jp, false); // view report

            } catch (JRException ex) {
                JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
                Logger.getLogger(TableOrderFrom.class.getName()).log(Level.SEVERE, null, ex);
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
                Logger.getLogger(TableOrderFrom.class.getName()).log(Level.SEVERE, null, ex);
            } catch (ClassNotFoundException ex) {
                JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
                Logger.getLogger(TableOrderFrom.class.getName()).log(Level.SEVERE, null, ex);
            }

        } else {
            JOptionPane.showMessageDialog(this, "Customer Details are not Added.. Please Enter Customer Details", "ERROR", 0);
        }
    }//GEN-LAST:event_allPrintBtnActionPerformed

    private void printBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_printBtnActionPerformed
        Customer customers = AddCustomerDetails.customer1;
        if (customers != null) {
            try {
                File compiledJasperDesignFile = new File("./src/com/studioclimax/reports/SingleOrderFrom.report");
                File uncompiledJasperDesignFile = new File("./src/com/studioclimax/reports/SingleOrderFrom.jrxml");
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
                for (int i = 0; i < pdtm.getRowCount(); i++) {

                    String item = (String) pdtm.getValueAt(i, 0);

                    Object qty1 = pdtm.getValueAt(i, 1);
                    String qty = null;
                    if (qty1.equals(0)) {
                        qty = "";
                    } else {
                        qty = format.format(qty1);
                    }

                    Object price1 = pdtm.getValueAt(i, 2);
                    String price = null;

                    if (price1 == null) {
                        price = "";
                    } else {

                        price = format.format(price1);
                    }

                    TableData tb = new TableData(item, qty, price);
                    photoTableDataList.add(tb);
                }

                String full = SetBill.forSetExtraCostPhoto(pdtm, netAmountLbl.getText());
                if (full != null) {

                    TableData tb = new TableData(full, "", "");
                    photoTableDataList.add(tb);
                }

                Customer customer = AddCustomerDetails.customer1;

                map.put("invoiceNo", AddOrderForm.lblInvoice.getText());
                map.put("cusName", customer.getCustomerName());
                map.put("cusAddress", customer.getCity());
                map.put("cusPhoneNo", customer.getContactNo1());
                //map.put("cusEmail", customer.getEmail());
                map.put("person", customer.getPerson());
                map.put("receivedDates", customer.getWeddingDate());
                map.put("receivedDate2", customer.gethComingDate());

                map.put("total", format.format(Double.parseDouble(totalAmountTxt.getText())));
                map.put("discount", format.format(Double.parseDouble(discountTxt.getText())));
                map.put("grandTotal", format.format(Double.parseDouble(netAmountLbl.getText())));

                double dueAmount = Double.parseDouble(netAmountLbl.getText()) - Double.parseDouble(advanceTxt.getText());

                map.put("dueAmount", format.format(dueAmount));

                map.put("advance", format.format(Double.parseDouble(advanceTxt.getText())));

                Vector data = new Vector();
                for (TableData td : photoTableDataList) {
                    Vector rowData = new Vector<Object>();

                    rowData.add(td.itemDes);
                    rowData.add(td.qty);
                    rowData.add(td.price);

                    data.add(rowData);

                }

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
                Logger.getLogger(TableOrderFrom.class.getName()).log(Level.SEVERE, null, ex);
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
                Logger.getLogger(TableOrderFrom.class.getName()).log(Level.SEVERE, null, ex);
            } catch (ClassNotFoundException ex) {
                JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
                Logger.getLogger(TableOrderFrom.class.getName()).log(Level.SEVERE, null, ex);
            }

        } else {
            JOptionPane.showMessageDialog(this, "Customer Details are not Added.. Please Enter Customer Details", "ERROR", 0);
        }
    }//GEN-LAST:event_printBtnActionPerformed

    private void videoAmountTxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_videoAmountTxtActionPerformed
        discountPVTxt.requestFocus();
    }//GEN-LAST:event_videoAmountTxtActionPerformed

    private void videoAmountTxtKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_videoAmountTxtKeyReleased
        calculatePVNetAmount(1);

        AllPVEnableBtn();
    }//GEN-LAST:event_videoAmountTxtKeyReleased

    private void videoAmountTxtKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_videoAmountTxtKeyTyped

    }//GEN-LAST:event_videoAmountTxtKeyTyped

    private void photoAmountTxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_photoAmountTxtActionPerformed
        videoAmountTxt.requestFocus();
    }//GEN-LAST:event_photoAmountTxtActionPerformed

    private void photoAmountTxtKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_photoAmountTxtKeyReleased
        calculatePVNetAmount(1);

        AllPVEnableBtn();

    }//GEN-LAST:event_photoAmountTxtKeyReleased

    private void photoAmountTxtKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_photoAmountTxtKeyTyped

    }//GEN-LAST:event_photoAmountTxtKeyTyped

    private void totalPVAmountTxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_totalPVAmountTxtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_totalPVAmountTxtActionPerformed

    private void totalPVAmountTxtKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_totalPVAmountTxtKeyReleased
        // TODO add your handling code here:
    }//GEN-LAST:event_totalPVAmountTxtKeyReleased

    private void totalPVAmountTxtKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_totalPVAmountTxtKeyTyped
        // TODO add your handling code here:
    }//GEN-LAST:event_totalPVAmountTxtKeyTyped

    private void totalAmountTxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_totalAmountTxtActionPerformed
        discountTxt.requestFocus();
    }//GEN-LAST:event_totalAmountTxtActionPerformed

    private void totalAmountTxtKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_totalAmountTxtKeyReleased
        EnableButns();
        netAmountLbl.setText(totalAmountTxt.getText());
    }//GEN-LAST:event_totalAmountTxtKeyReleased

    private void totalAmountTxtKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_totalAmountTxtKeyTyped


    }//GEN-LAST:event_totalAmountTxtKeyTyped

    private void addTableBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addTableBtnActionPerformed
        boolean added = false;
        String text = itemTxt.getText();

        
        itemNameIdmapP.put(text, itemMap.get(text));          //

        if (pdtm.getRowCount() > 0) {
            if (!extraItemChechBox.isSelected()) {

                for (int i = 0; i < pdtm.getRowCount(); i++) {
                    String item = (String) pdtm.getValueAt(i, 0);
                    if ((item.equalsIgnoreCase("                                                                 EXTRA Items"))) {
                        JOptionPane.showMessageDialog(this, "You can't add this item as Extra Item without putting a tick to the check box ");
                        added = true;
                        break;
                    }
                    if (item.equals(text)) {
                        JOptionPane.showMessageDialog(this, "This Item has been already Added");
                        added = true;
                        break;
                    } else {
                        added = false;

                    }
                }

                if (added == false) {
                    Object row[] = {text, 1};
                    pdtm.addRow(row);
                    added = true;
                }
            } else {
                exItemNameIdmapP.put(text, itemMap.get(text));

                boolean added2 = true;
                boolean isExistItem = false;
                for (int j = 0; j < pdtm.getRowCount(); j++) {
                    String extraItem = (String) pdtm.getValueAt(j, 0);

                    if ((extraItem.equalsIgnoreCase("                                                                 EXTRA Items"))) {
                        j++;
                        for (int k = j; k < pdtm.getRowCount(); k++) {
                            String extraItem2 = (String) pdtm.getValueAt(k, 0);
                            if (extraItem2.equals(text)) {
                                JOptionPane.showMessageDialog(this, "This Item has been already Added as Extra Item");
                                isExistItem = true;
                                break;

                            }
                        }
                        added2 = true;
                        break;
                    } else {
                        added2 = false;
                    }

                }

                if (!isExistItem) {
                    if (added2 == false) {
                        Object rowDefault[] = {"                                                                 EXTRA Items", 0};
                        pdtm.addRow(rowDefault);
                        Object row[] = {text, 1};
                        pdtm.addRow(row);
                        added2 = true;
                    } else {
                        Object row[] = {text, 1};
                        pdtm.addRow(row);
                        added2 = true;
                    }
                }
            }
        } else {

            Object row[] = {text, 1};
            pdtm.addRow(row);
        }
        itemCategoryTxt.setText("");
        itemTxt.setText("");
        addTableBtn.setEnabled(false);
        itemCategoryCombo.requestFocus();

        EnableButns();

        if (AddOrderForm.bothRadio.isSelected()) {
            AllPVEnableBtn();
        }
    }//GEN-LAST:event_addTableBtnActionPerformed

    private void packageNameComboItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_packageNameComboItemStateChanged

    }//GEN-LAST:event_packageNameComboItemStateChanged

    private void packageNameComboKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_packageNameComboKeyReleased

    }//GEN-LAST:event_packageNameComboKeyReleased

    private void discountTxtKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_discountTxtKeyReleased
        calculateNetAmount();
    }//GEN-LAST:event_discountTxtKeyReleased

    private void saveBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_saveBtnActionPerformed
        try {
            Customer customer = AddCustomerDetails.customer1;
            if (customer != null) {
                printBtn.doClick();
                Date date = new Date();
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

                SimpleDateFormat abc = new SimpleDateFormat("kk:mm:ss");
                String oId = AddOrderForm.lblInvoice.getText();
                boolean isAdded = CustomerController.addCustomer(customer);
                if (isAdded) {
                    Orders orders = new Orders();
                    orders.setOrderId(oId);
                    orders.setCustomerId(customer.getCustomerId());
                    orders.setDate(sdf.format(date));
                    orders.setTime(abc.format(date));
                    orders.setType("Photo");
                    orders.setAdvance(Double.parseDouble(advanceTxt.getText()));
                    orders.setDiscount(Double.parseDouble(discountTxt.getText()));
                    orders.setTotalAmount(Double.parseDouble(netAmountLbl.getText()));

                    double d = Double.parseDouble(netAmountLbl.getText()) - Double.parseDouble(advanceTxt.getText());

                    if (d != 0.0) {
                        orders.setIsOrderClosed(false);
                    } else {
                        orders.setIsOrderClosed(true);
                    }

                    PhotographyOrder po = new PhotographyOrder(IDGenerator.getNextid("PO", "photographyorder", "POID"), oId, Double.parseDouble(netAmountLbl.getText()), pPackageNameTxt.getText());
                    orders.setPhotographyOrder(po);

                    ArrayList<OrderDetail> orderDetailList = new ArrayList<>();
                    f1:
                    for (int i = 0; i < pdtm.getRowCount(); i++) {
                        //
                        String item = (String) pdtm.getValueAt(i, 0);
                        if (item.equalsIgnoreCase("                                                                 EXTRA Items")) {

                            i++;

                            f2:
                            for (int j = i; j < pdtm.getRowCount(); j++) {

                                String exItem = (String) pdtm.getValueAt(j, 0);
                                Object price1 = pdtm.getValueAt(j, 2);
                                double price = 0;
                                if (price1 == null) {
                                    price = 0;
                                } else {
                                    price = (double) price1;
                                }
                                if (exItemNameIdmapP.get(exItem) != null) {
                                    ExtraOrderDetail eod = new ExtraOrderDetail(oId, exItemNameIdmapP.get(exItem), (int) pdtm.getValueAt(j, 1), price, false);
                                    extraODList.add(eod);

                                }
                            }
                            break f1;

                        }
                        //String itemName = pdtm.getValueAt(i, 0).toString();

                        OrderDetail orderDetail = new OrderDetail(oId, itemNameIdmapP.get(item), (int) pdtm.getValueAt(i, 1), false);
                        orderDetailList.add(orderDetail);

                    }
                    orders.setOrderDetailList(orderDetailList);
                    boolean isAdd = OrderController.addPhotographyOrder(orders);
                    boolean isAddedEXItems = false;
                    if (isAdd) {
                        if ((extraODList.isEmpty())) {
                            JOptionPane.showMessageDialog(this, "Added Successful", "Information", 1);
                            AddCustomerDetails.customer1 = null;

                            pdtm.setRowCount(0);
                            advanceTxt.setText("");
                            discountTxt.setText("0");
                            netAmountLbl.setText("0.00");
                            pPackageNameTxt.setText("");
                            totalAmountTxt.setText("");
                            itemCategoryTxt.setText("");
                            packageCategoryTxt.setText("");
                            itemTxt.setText("");

                            AddOrderForm.loadLastId();
                            printBtn.setEnabled(false);
                            saveBtn.setEnabled(false);
                        } else {
                            isAddedEXItems = OrderController.addExtraOrderDetails(extraODList);
                            if (isAddedEXItems) {
                                JOptionPane.showMessageDialog(this, "Added Successful", "Information", 1);
                                AddCustomerDetails.customer1 = null;

                                pdtm.setRowCount(0);
                                advanceTxt.setText("");
                                discountTxt.setText("0");
                                netAmountLbl.setText("0.00");
                                pPackageNameTxt.setText("");
                                totalAmountTxt.setText("");
                                itemCategoryTxt.setText("");
                                packageCategoryTxt.setText("");
                                itemTxt.setText("");

                                AddOrderForm.loadLastId();
                                printBtn.setEnabled(false);
                                saveBtn.setEnabled(false);
                            } else {
                                JOptionPane.showMessageDialog(this, "Added Fail", "ERROR", 0);
                                AddCustomerDetails.customer1 = null;
                            }
                        }

                    } else {
                        JOptionPane.showMessageDialog(this, "Added Fail", "ERROR", 0);
                        AddCustomerDetails.customer1 = null;
                    }
                } else {
                    JOptionPane.showMessageDialog(this, " Customer Added Fail", "ERROR", 0);
                    AddCustomerDetails.customer1 = null;
                }
            } else {
                JOptionPane.showMessageDialog(this, "Customer Details are not Added.. Please Enter Customer Details", "ERROR", 0);
            }
            AddCustomerDetails.customer1 = null;
        } catch (ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(TableOrderFrom.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(TableOrderFrom.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(TableOrderFrom.class.getName()).log(Level.SEVERE, null, ex);
        }


    }//GEN-LAST:event_saveBtnActionPerformed

    private void advanceTxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_advanceTxtActionPerformed
        saveBtn.doClick();
    }//GEN-LAST:event_advanceTxtActionPerformed

    private void advanceTxtKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_advanceTxtKeyReleased
        if (advanceTxt.getText().trim().length() == 0) {
            advanceTxt.setText("0");
            advanceTxt.setSelectionStart(0);
            advanceTxt.setSelectionEnd(advanceTxt.getText().length());
        }
        EnableButns();
    }//GEN-LAST:event_advanceTxtKeyReleased

    private void advanceTxtKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_advanceTxtKeyTyped

    }//GEN-LAST:event_advanceTxtKeyTyped

    private void allAdvanceTxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_allAdvanceTxtActionPerformed
        allSaveBtn.doClick();
    }//GEN-LAST:event_allAdvanceTxtActionPerformed

    private void allAdvanceTxtKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_allAdvanceTxtKeyReleased
        if (allAdvanceTxt.getText().trim().length() == 0) {
            allAdvanceTxt.setText("0");
            allAdvanceTxt.setSelectionStart(0);
            allAdvanceTxt.setSelectionEnd(allAdvanceTxt.getText().length());
        }
        AllPVEnableBtn();
    }//GEN-LAST:event_allAdvanceTxtKeyReleased

    private void allAdvanceTxtKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_allAdvanceTxtKeyTyped

    }//GEN-LAST:event_allAdvanceTxtKeyTyped

    private void allSaveBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_allSaveBtnActionPerformed
        try {
            Customer customer = AddCustomerDetails.customer1;
            if (customer != null) {
                allPrintBtn.doClick();
                Date date = new Date();
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

                SimpleDateFormat abc = new SimpleDateFormat("kk:mm:ss");
                String oId = AddOrderForm.lblInvoice.getText();
                boolean isAdded = CustomerController.addCustomer(customer);
                if (isAdded) {
                    Orders orders = new Orders();
                    orders.setOrderId(oId);
                    orders.setCustomerId(customer.getCustomerId());
                    orders.setDate(sdf.format(date));
                    orders.setTime(abc.format(date));
                    orders.setType("Photo/Video");
                    orders.setAdvance(Double.parseDouble(allAdvanceTxt.getText()));
                    orders.setDiscount(Double.parseDouble(discountPVTxt.getText()));
                    orders.setTotalAmount(Double.parseDouble(netAmountPVLbl.getText()));

                    double d = Double.parseDouble(netAmountPVLbl.getText()) - Double.parseDouble(allAdvanceTxt.getText());

                    if (d != 0.0) {
                        orders.setIsOrderClosed(false);
                    } else {
                        orders.setIsOrderClosed(true);
                    }

                    PhotographyOrder po = new PhotographyOrder(IDGenerator.getNextid("PO", "photographyorder", "POID"), oId, Double.parseDouble(photoAmountTxt.getText()), pPackageNameTxt.getText());
                    orders.setPhotographyOrder(po);

                    VideographyOrder vo = new VideographyOrder(IDGenerator.getNextid("VO", "videographyorder", "VOID"), oId, Double.parseDouble(videoAmountTxt.getText()), VideoTableFrom.vPackageNameTxt.getText());
                    orders.setVideographyOrder(vo);

                    ArrayList<OrderDetail> orderDetailList = new ArrayList<>();
                    for (int i = 0; i < pdtm.getRowCount(); i++) {
                        String pItems = pdtm.getValueAt(i, 0).toString().trim();
                        OrderDetail orderDetail = new OrderDetail(oId, itemNameIdmapP.get(pItems), (int) pdtm.getValueAt(i, 1), false);
                        orderDetailList.add(orderDetail);
                    }
                    f1:
                    for (int j = 0; j < VideoTableFrom.vdtm.getRowCount(); j++) {
                        String item = (String) VideoTableFrom.vdtm.getValueAt(j, 0);
                        if (item.equalsIgnoreCase("                                                                 EXTRA Items")) {

                            j++;

                            f2:
                            for (int k = j; k < VideoTableFrom.vdtm.getRowCount(); k++) {

                                String exItem = (String) VideoTableFrom.vdtm.getValueAt(k, 0);
                                Object price1 = VideoTableFrom.vdtm.getValueAt(k, 2);
                                double price = 0;
                                if (price1 == null) {
                                    price = 0;
                                } else {
                                    price = (double) price1;
                                }
                                if (exItemNameIdmapP.get(exItem) != null) {
                                    ExtraOrderDetail eod = new ExtraOrderDetail(oId, exItemNameIdmapP.get(exItem), (int) VideoTableFrom.vdtm.getValueAt(j, 1), price, false);
                                    extraODList.add(eod);

                                }
                            }
                            break f1;

                        }

                        //String vItems = VideoTableFrom.vdtm.getValueAt(j, 0).toString().trim();
                        OrderDetail orderDetail = new OrderDetail(oId, itemNameIdmapP.get(item), (int) VideoTableFrom.vdtm.getValueAt(j, 1), false);
                        orderDetailList.add(orderDetail);
                    }

                    orders.setOrderDetailList(orderDetailList);
                    boolean isAdd = OrderController.addPhotoVideoOrder(orders);
                    boolean isAddedEXItems = false;
                    if (isAdd) {
                        if ((extraODList.isEmpty())) {
                            JOptionPane.showMessageDialog(this, "Added Successful", "Information", 1);
                            AddCustomerDetails.customer1 = null;
                            setTheForm();
                        } else {
                            isAddedEXItems = OrderController.addExtraOrderDetails(extraODList);
                            if (isAddedEXItems) {
                                JOptionPane.showMessageDialog(this, "Added Successful", "Information", 1);
                                AddCustomerDetails.customer1 = null;
                                setTheForm();
                            } else {
                                JOptionPane.showMessageDialog(this, "Added Fail", "ERROR", 0);
                                AddCustomerDetails.customer1 = null;
                            }
                        }
                    } else {
                        JOptionPane.showMessageDialog(this, "Added Fail", "ERROR", 0);
                        AddCustomerDetails.customer1 = null;
                    }

                } else {
                    JOptionPane.showMessageDialog(this, "Added Fail", "ERROR", 0);
                    AddCustomerDetails.customer1 = null;
                }
            } else {
                JOptionPane.showMessageDialog(this, "Customer Details are not Added.. Please Enter Customer Details", "ERROR", 0);
            }
            AddCustomerDetails.customer1 = null;
        } catch (ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(TableOrderFrom.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(TableOrderFrom.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(TableOrderFrom.class.getName()).log(Level.SEVERE, null, ex);
        }


    }//GEN-LAST:event_allSaveBtnActionPerformed
    private void setTheForm() {
        pdtm.setRowCount(0);
        allAdvanceTxt.setText("");
        discountPVTxt.setText("0");
        netAmountPVLbl.setText("0.00");
        photoAmountTxt.setText("0");
        videoAmountTxt.setText("0");
        totalPVAmountTxt.setText("0");
        priceLbl.setText("00,000");

        pPackageNameTxt.setText("");
        itemCategoryTxt.setText("");
        packageCategoryTxt.setText("");
        itemTxt.setText("");

        VideoTableFrom.vdtm.setRowCount(0);
        VideoTableFrom.itemCategoryTxt.setText("");
        VideoTableFrom.packageCategoryTxt.setText("");
        VideoTableFrom.itemTxt.setText("");
        VideoTableFrom.vPackageNameTxt.setText("");
        VideoTableFrom.priceLbl.setText("00,000");

        AddOrderForm.loadLastId();
        allPrintBtn.setEnabled(false);
        allSaveBtn.setEnabled(false);
    }
    private void discountTxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_discountTxtActionPerformed
        advanceTxt.requestFocus();
    }//GEN-LAST:event_discountTxtActionPerformed

    private void discountPVTxtKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_discountPVTxtKeyReleased
        calculatePVNetAmount(2);
    }//GEN-LAST:event_discountPVTxtKeyReleased

    private void discountPVTxtKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_discountPVTxtKeyTyped

    }//GEN-LAST:event_discountPVTxtKeyTyped

    private void discountTxtKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_discountTxtKeyTyped

    }//GEN-LAST:event_discountTxtKeyTyped

    private void totalAmountTxtKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_totalAmountTxtKeyPressed
        Validation.validateInt(totalAmountTxt);
    }//GEN-LAST:event_totalAmountTxtKeyPressed

    private void discountTxtKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_discountTxtKeyPressed
        Validation.validateInt(discountTxt);
    }//GEN-LAST:event_discountTxtKeyPressed

    private void advanceTxtKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_advanceTxtKeyPressed
        Validation.validateInt(advanceTxt);
    }//GEN-LAST:event_advanceTxtKeyPressed

    private void photoAmountTxtKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_photoAmountTxtKeyPressed
        Validation.validateInt(photoAmountTxt);
    }//GEN-LAST:event_photoAmountTxtKeyPressed

    private void videoAmountTxtKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_videoAmountTxtKeyPressed
        Validation.validateInt(videoAmountTxt);
    }//GEN-LAST:event_videoAmountTxtKeyPressed

    private void discountPVTxtKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_discountPVTxtKeyPressed
        Validation.validateInt(discountPVTxt);
    }//GEN-LAST:event_discountPVTxtKeyPressed

    private void allAdvanceTxtKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_allAdvanceTxtKeyPressed
        Validation.validateInt(allAdvanceTxt);
    }//GEN-LAST:event_allAdvanceTxtKeyPressed

    private void discountPVTxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_discountPVTxtActionPerformed
        allAdvanceTxt.requestFocus();
    }//GEN-LAST:event_discountPVTxtActionPerformed

    private void extraItemChechBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_extraItemChechBoxActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_extraItemChechBoxActionPerformed

    private void photoTableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_photoTableMouseClicked
        int row = photoTable.rowAtPoint(evt.getPoint());
        int col = photoTable.columnAtPoint(evt.getPoint());
        if (row >= 0 && col == 2) {
            priceOb = pdtm.getValueAt(row, col);
            pdtm.setValueAt(null, row, col);
            priceCellTxt = (JTextField) photoTable.getCellEditor(photoTable.getSelectedRow(), 2).getTableCellEditorComponent(photoTable, priceOb, false, photoTable.getSelectedRow(), 2);

            if (priceOb != null) {
                selectedAmount = Double.parseDouble(priceOb.toString());
                double totAmount = Double.parseDouble(totalAmountTxt.getText()) - selectedAmount;
                totalAmountTxt.setText(totAmount + "");
                netAmountLbl.setText(totAmount - Double.parseDouble(discountTxt.getText()) + "");

            } else {
                selectedAmount = 0;
            }

        } else {
            evt.consume();
        }
    }//GEN-LAST:event_photoTableMouseClicked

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
    private javax.swing.JButton addTableBtn;
    public javax.swing.JTextField advanceTxt;
    public javax.swing.JTextField allAdvanceTxt;
    javax.swing.JButton allPrintBtn;
    private javax.swing.JButton allSaveBtn;
    public javax.swing.JPanel amountPanel;
    public javax.swing.JPanel btnPanel;
    private javax.swing.JLabel dicountLabel1;
    private javax.swing.JLabel dicountLabel2;
    public static javax.swing.JTextField discountPVTxt;
    private static javax.swing.JTextField discountTxt;
    public static javax.swing.JCheckBox extraItemChechBox;
    private javax.swing.JLabel ffff1;
    private javax.swing.JLabel ffff2;
    private javax.swing.JLabel ffff3;
    private javax.swing.JLabel ffff4;
    public static javax.swing.JComboBox itemCategoryCombo;
    private javax.swing.JComboBox itemCombo;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel netAmountLabel1;
    private javax.swing.JLabel netAmountLabel2;
    private javax.swing.JLabel netAmountLabel3;
    private javax.swing.JLabel netAmountLabel5;
    private javax.swing.JLabel netAmountLbl;
    public static javax.swing.JLabel netAmountPVLbl;
    public static javax.swing.JComboBox packageCategoryCombo;
    private javax.swing.JLabel packageLbl2;
    private javax.swing.JComboBox packageNameCombo;
    public static javax.swing.JTextField photoAmountTxt;
    private javax.swing.JButton photoRemoveBtn;
    private javax.swing.JTable photoTable;
    public javax.swing.JPanel photoVideoAmountPanel;
    public javax.swing.JPanel photoVideoBtnPanel;
    public static javax.swing.JPanel photogarphyPanel;
    private javax.swing.JLabel priceLbl;
    javax.swing.JButton printBtn;
    private javax.swing.JButton saveBtn;
    public javax.swing.JTextField totalAmountTxt;
    public static javax.swing.JTextField totalPVAmountTxt;
    public static javax.swing.JTextField videoAmountTxt;
    // End of variables declaration//GEN-END:variables
}
