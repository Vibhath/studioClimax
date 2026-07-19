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
public class VideoTableFrom extends javax.swing.JFrame {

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

    private ArrayList<ItemCategory> itemCategoryList;
    private ArrayList<Item> selectedItemNameList;
    public static JTextField vPackageNameTxt;

    private String x;
    private boolean y;
    private String z;

    NumberFormat format = NumberFormat.getInstance();
    private final HashMap<String, String> itemNameIdmap;
    public static HashMap<String, String> exItemNameIdmapV;
    private final ArrayList<ExtraOrderDetail> extraODList;
    private Object priceOb;
    private JTextField priceCellTxt;
    private double selectedAmount;

    public VideoTableFrom() {
        initComponents();

        videoRemoveBtn.setUI(new BEButtonUI().setNormalColor(BEButtonUI.NormalColor.red));

        saveBtn.setUI(new BEButtonUI().setNormalColor(BEButtonUI.NormalColor.red));
        printBtn.setUI(new BEButtonUI().setNormalColor(BEButtonUI.NormalColor.red));

        vdtm = (DefaultTableModel) videoTable.getModel();

        //For Add Extra Items
        extraODList = new ArrayList<>();

        format.setGroupingUsed(true);
        packageNameIdMap = new HashMap<>();

        //for get Extra Item..
        exItemNameIdmapV = new HashMap<>();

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
        
        priceCellTxt = (JTextField) videoTable.getCellEditor(videoTable.getSelectedRow(), 2).getTableCellEditorComponent(videoTable, priceOb, false, 5, 2);

        videoTable.addKeyListener(new KeyAdapter() {

            @Override
            public void keyReleased(KeyEvent e) {
                super.keyReleased(e);
                
                if (e.getKeyCode() == e.VK_ENTER) {
                    int selectedRow = videoTable.getSelectedRow();
                    int selectedColoum = videoTable.getSelectedColumn();
                    if (selectedRow != -1) {

                        if ((selectedColoum == 2) && (vdtm.getValueAt(selectedRow, 2) != null)) {

                            if (selectedAmount != 0) {

                                if (!priceCellTxt.getText().equals("")) {
                                    //double totAmount = Double.parseDouble(totalAmountTxt.getText()) + Double.parseDouble(priceCellTxt.getText());
                                    double totAmount = AddOrderForm.bothRadio.isSelected() ? Double.parseDouble(TableOrderFrom.totalPVAmountTxt.getText()) + Double.parseDouble(priceCellTxt.getText()) : Double.parseDouble(totalAmountTxt.getText()) + Double.parseDouble(priceCellTxt.getText());
                                    if (AddOrderForm.bothRadio.isSelected()) {
                                        TableOrderFrom.totalPVAmountTxt.setText(totAmount + "");
                                        TableOrderFrom.netAmountPVLbl.setText(totAmount-Double.parseDouble(TableOrderFrom.discountPVTxt.getText())+"");
                                    }
                                    totalAmountTxt.setText(totAmount + "");
                                    netAmountLbl.setText(totAmount- Double.parseDouble(discountTxt.getText())+"");
                                    priceCellTxt.setText("0");
                                }
//                                
                            } else {

                                if (!priceCellTxt.getText().equals("")) {
                                    double totAmount = AddOrderForm.bothRadio.isSelected() ? Double.parseDouble(TableOrderFrom.totalPVAmountTxt.getText()) + Double.parseDouble(priceCellTxt.getText()) : Double.parseDouble(totalAmountTxt.getText()) + Double.parseDouble(priceCellTxt.getText());
//                                    double totAmount = Double.parseDouble(totalAmountTxt.getText()) + Double.parseDouble(priceCellTxt.getText());
                                    if (AddOrderForm.bothRadio.isSelected()) {
                                        TableOrderFrom.totalPVAmountTxt.setText(totAmount + "");
                                        TableOrderFrom.netAmountPVLbl.setText(totAmount-Double.parseDouble(TableOrderFrom.discountPVTxt.getText())+"");
                                    }
                                    totalAmountTxt.setText(totAmount + "");
                                    netAmountLbl.setText(totAmount- Double.parseDouble(discountTxt.getText())+"");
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

    private void loadCategoryNames() {

        pCategoryMap.clear();

        try {
            packageCategoryList = PackageCategoryController.getSelectedPackageCategories("Videography");
        } catch (ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(VideoTableFrom.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(VideoTableFrom.class.getName()).log(Level.SEVERE, null, ex);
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
        itemCategoryComboV.removeAllItems();
        try {
            itemCategoryList = ItemCategoryController.getSelectedItemCategories("Videography");
        } catch (ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(VideoTableFrom.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(VideoTableFrom.class.getName()).log(Level.SEVERE, null, ex);
        }

        for (ItemCategory ic : itemCategoryList) {
            itemCategoryComboV.addItem(ic.getItemCName());

            itemCategoryMap.put(ic.getItemCName(), ic.getItemCID());
        }
    }

    private void loadAllItemCatgories() {
        itemCategoryComboV.removeAllItems();
        try {
            itemCategoryList = ItemCategoryController.getAllItemCategories();
        } catch (ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(VideoTableFrom.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(VideoTableFrom.class.getName()).log(Level.SEVERE, null, ex);
        }

        for (ItemCategory ic : itemCategoryList) {
            itemCategoryComboV.addItem(ic.getItemCName());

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

        try {

            ArrayList<PackageDetail> packageItemList = PackageController.loadPackageItems(packaegId);
            for (PackageDetail pd : packageItemList) {

                String itemName = pd.getPackageId();
                int qty = pd.getQuantity();

                Object row[] = {itemName, qty};
                vdtm.addRow(row);
                String formated = format.format(pd.getPrice());
                priceLbl.setText(formated);

                String itemId = pd.getItemId();
                itemNameIdmap.put(itemName, itemId);

                if (AddOrderForm.bothRadio.isSelected()) {
                    TableOrderFrom.itemNameIdmapP.put(itemName, itemId);
                    TableOrderFrom.videoAmountTxt.setText(pd.getPrice() + "");
                    TableOrderFrom.calculatePVNetAmount(1);
                }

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

    private void EnableButns() {
        x = totalAmountTxt.getText().trim();
        y = vdtm.getRowCount() > 0;
        z = advanceTxt.getText().trim();

        if ((!x.isEmpty()) && y && (!z.isEmpty())) {
            saveBtn.setEnabled(true);
            printBtn.setEnabled(true);
        } else {
            saveBtn.setEnabled(false);
            printBtn.setEnabled(false);
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnPanel = new javax.swing.JPanel();
        printBtn = new javax.swing.JButton();
        saveBtn = new javax.swing.JButton();
        amountPanel = new javax.swing.JPanel();
        netAmountLabel2 = new javax.swing.JLabel();
        netAmountLbl = new javax.swing.JLabel();
        dicountLabel2 = new javax.swing.JLabel();
        discountTxt = new javax.swing.JTextField();
        ffff4 = new javax.swing.JLabel();
        totalAmountTxt = new javax.swing.JTextField();
        netAmountLabel3 = new javax.swing.JLabel();
        advanceTxt = new javax.swing.JTextField();
        videographyPanel = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        videoTable = new javax.swing.JTable();
        videoRemoveBtn = new javax.swing.JButton();
        priceLbl = new javax.swing.JLabel();
        packageLbl5 = new javax.swing.JLabel();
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
        extraItemChechBox = new javax.swing.JCheckBox();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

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

        netAmountLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        netAmountLabel2.setText("Net Amount :");

        netAmountLbl.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        netAmountLbl.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        netAmountLbl.setText("0.00");

        dicountLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        dicountLabel2.setText("Discount :");

        discountTxt.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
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

        totalAmountTxt.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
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

        advanceTxt.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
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
                        .addComponent(netAmountLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 89, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(advanceTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE))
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
                        .addGap(0, 0, Short.MAX_VALUE)))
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
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(amountPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(netAmountLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(netAmountLbl, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(amountPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(advanceTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(netAmountLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        jPanel3.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Videography Items", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 1, 16))); // NOI18N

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
                false, true, true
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
        videoTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                videoTableMouseClicked(evt);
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
            videoTable.getColumnModel().getColumn(2).setMinWidth(90);
            videoTable.getColumnModel().getColumn(2).setMaxWidth(100);
        }

        videoRemoveBtn.setText("Remove");
        videoRemoveBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                videoRemoveBtnActionPerformed(evt);
            }
        });

        priceLbl.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        priceLbl.setForeground(new java.awt.Color(204, 0, 0));
        priceLbl.setText("00,000");

        packageLbl5.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        packageLbl5.setText("Price");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 728, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(videoRemoveBtn)
                        .addGap(467, 467, 467)
                        .addComponent(packageLbl5, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(priceLbl, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(89, 89, 89))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 333, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(priceLbl)
                        .addComponent(packageLbl5))
                    .addComponent(videoRemoveBtn))
                .addContainerGap())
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

        extraItemChechBox.setFont(new java.awt.Font("Meiryo UI", 1, 12)); // NOI18N
        extraItemChechBox.setForeground(new java.awt.Color(204, 0, 51));
        extraItemChechBox.setText("Add as Extra Item");
        extraItemChechBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                extraItemChechBoxActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(jLabel13, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 119, Short.MAX_VALUE)
                        .addComponent(jLabel12, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(itemCategoryComboV, javax.swing.GroupLayout.PREFERRED_SIZE, 249, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(extraItemChechBox))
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
                    .addComponent(itemCategoryComboV, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(extraItemChechBox))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 7, Short.MAX_VALUE)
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
                .addGroup(videographyPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, 760, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(videographyPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(videographyPanelLayout.createSequentialGroup()
                            .addContainerGap()
                            .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 143, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(packageNameCombo, javax.swing.GroupLayout.PREFERRED_SIZE, 603, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(9, 9, 9))
        );
        videographyPanelLayout.setVerticalGroup(
            videographyPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(videographyPanelLayout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(videographyPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(packageNameCombo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel10))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(videographyPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(634, 634, 634)
                        .addComponent(btnPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(333, 333, 333)
                        .addComponent(amountPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(videographyPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(btnPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15)
                .addComponent(amountPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(142, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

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
                ArrayList<TableData> tabledataList = new ArrayList<>();
                for (int i = 0; i < vdtm.getRowCount(); i++) {

                    String item = (String) vdtm.getValueAt(i, 0);

                    Object qty1 = vdtm.getValueAt(i, 1);
                    String qty = null;
                    if (qty1.equals(0)) {
                        qty = "";
                    } else {
                        qty = format.format(qty1);
                    }

                    Object price1 = vdtm.getValueAt(i, 2);
                    String price = null;

                    if (price1 == null) {
                        price = "";
                    } else {
                        price = format.format(price1);
                    }

                    TableData tb = new TableData(item, qty, price);
                    tabledataList.add(tb);
                }
                
                String full = SetBill.forSetExtraCostPhoto(vdtm, netAmountLbl.getText());
                if (full != null) {

                    TableData tb = new TableData(full, "", "");
                    tabledataList.add(tb);
                }

                Customer customer = AddCustomerDetails.customer1;

                map.put("invoiceNo", AddOrderForm.lblInvoice.getText());
                map.put("cusName", customer.getCustomerName());
                map.put("cusAddress", customer.getCity());
                map.put("cusPhoneNo", customer.getContactNo1());
                map.put("person", customer.getPerson());
                map.put("receivedDates", customer.getWeddingDate());
                map.put("receivedDate2", customer.gethComingDate());

                double dueAmount = Double.parseDouble(netAmountLbl.getText()) - Double.parseDouble(advanceTxt.getText());

                map.put("dueAmount", format.format(dueAmount));
                map.put("total", format.format(Double.parseDouble(totalAmountTxt.getText())));
                map.put("discount", format.format(Double.parseDouble(discountTxt.getText())));
                map.put("grandTotal", format.format(Double.parseDouble(netAmountLbl.getText())));

                map.put("advance", format.format(Double.parseDouble(advanceTxt.getText())));

                Vector data = new Vector();
                for (TableData td : tabledataList) {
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
                Logger.getLogger(VideoTableFrom.class.getName()).log(Level.SEVERE, null, ex);
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
                Logger.getLogger(VideoTableFrom.class.getName()).log(Level.SEVERE, null, ex);
            } catch (ClassNotFoundException ex) {
                JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
                Logger.getLogger(VideoTableFrom.class.getName()).log(Level.SEVERE, null, ex);
            }

        } else {
            JOptionPane.showMessageDialog(this, "Customer Details are not Added.. Please Enter Customer Details", "ERROR", 0);
        }

    }//GEN-LAST:event_printBtnActionPerformed

    private void totalAmountTxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_totalAmountTxtActionPerformed
        discountTxt.requestFocus();
    }//GEN-LAST:event_totalAmountTxtActionPerformed

    private void totalAmountTxtKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_totalAmountTxtKeyReleased
        EnableButns();
        netAmountLbl.setText(totalAmountTxt.getText());
    }//GEN-LAST:event_totalAmountTxtKeyReleased

    private void totalAmountTxtKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_totalAmountTxtKeyTyped


    }//GEN-LAST:event_totalAmountTxtKeyTyped

    private void videoRemoveBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_videoRemoveBtnActionPerformed
        int rowNo = -2;
        int selectedRow = videoTable.getSelectedRow();//9

        if (selectedRow != -1) {
            String iName = (String) vdtm.getValueAt(selectedRow, 0); //

            if (AddOrderForm.bothRadio.isSelected()) {
                //TableOrderFrom.itemNameIdmapP.remove(iName);

                if (TableOrderFrom.itemNameIdmapP.containsKey(iName) && (TableOrderFrom.exItemNameIdmapP.containsKey(iName))) {
                    for (int i = 0; i < vdtm.getRowCount(); i++) {
                        if (iName.equalsIgnoreCase((String) vdtm.getValueAt(i, 0))) {
                            rowNo = i;//2
                            break;
                        }
                    }

                    if (selectedRow > rowNo) {
                    } else if (selectedRow == rowNo) {
                        
                        boolean isAvalable = false;
                        for (int i = 0; i < TableOrderFrom.pdtm.getRowCount(); i++) {
                            if (iName.equalsIgnoreCase((String) TableOrderFrom.pdtm.getValueAt(i, 0))) {
                                isAvalable = true;
                                break;
                            }
                        }

                        if (isAvalable) {
                            
                            //remove extra Item
                            TableOrderFrom.exItemNameIdmapP.remove(iName);
                        } else {
                            
                            //remove package Item
                            TableOrderFrom.itemNameIdmapP.remove(iName);
                        }
                    }

                } else if (TableOrderFrom.itemNameIdmapP.containsKey(iName)) {
                    TableOrderFrom.itemNameIdmapP.remove(iName);
                } else {
                    TableOrderFrom.exItemNameIdmapP.remove(iName);
                }
            } else {

                if (itemNameIdmap.containsKey(iName) && (exItemNameIdmapV.containsKey(iName))) {
                    for (int i = 0; i < vdtm.getRowCount(); i++) {
                        if (iName.equalsIgnoreCase((String) vdtm.getValueAt(i, 0))) {
                            rowNo = i;//2
                            break;
                        }
                    }

                    if (selectedRow > rowNo) {
                        //remove extra Item
                        exItemNameIdmapV.remove(iName);
                    } else if (selectedRow == rowNo) {
                        //remove package Item
                        itemNameIdmap.remove(iName);
                    }

                } else if (itemNameIdmap.containsKey(iName)) {
                    itemNameIdmap.remove(iName);
                } else {
                    exItemNameIdmapV.remove(iName);
                }
            }
            vdtm.removeRow(selectedRow);
            itemCategoryComboV.requestFocus();

            if (vdtm.getRowCount() == 0) {
                saveBtn.setEnabled(false);
                printBtn.setEnabled(false);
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

        itemNameIdmap.put(text, itemMap.get(text));          //

        if (AddOrderForm.bothRadio.isSelected()) {
            TableOrderFrom.itemNameIdmapP.put(text, itemMap.get(text));
        }

        if (vdtm.getRowCount() > 0) {
            if (!extraItemChechBox.isSelected()) {
                for (int i = 0; i < vdtm.getRowCount(); i++) {
                    String item = (String) vdtm.getValueAt(i, 0);
                    if ((item.equalsIgnoreCase("                                                                 EXTRA Items"))) {
                        JOptionPane.showMessageDialog(this, "You can't add this item as Extra Item without putting a tick to the check box ");
                        added = true;
                        break;
                    }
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

                if (AddOrderForm.bothRadio.isSelected()) {
                    TableOrderFrom.exItemNameIdmapP.put(text, itemMap.get(text));
                } else if (AddOrderForm.videographyRadio.isSelected()) {
                    exItemNameIdmapV.put(text, itemMap.get(text));
                }
                boolean added2 = true;
                boolean isExistItem = false;
                for (int j = 0; j < vdtm.getRowCount(); j++) {
                    String extraItem = (String) vdtm.getValueAt(j, 0);

                    if ((extraItem.equalsIgnoreCase("                                                                 EXTRA Items"))) {
                        j++;
                        for (int k = j; k < vdtm.getRowCount(); k++) {
                            String extraItem2 = (String) vdtm.getValueAt(k, 0);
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
                        vdtm.addRow(rowDefault);
                        Object row[] = {text, 0};
                        vdtm.addRow(row);
                        added2 = true;
                    } else {
                        Object row[] = {text, 0};
                        vdtm.addRow(row);
                        added2 = true;
                    }
                }
            }
        } else {
            Object row[] = {text, 0};
            vdtm.addRow(row);
        }
        itemCategoryTxt.setText("");
        itemTxt.setText("");
        addTableBtn.setEnabled(false);
        itemCategoryComboV.requestFocus();

        EnableButns();
    }//GEN-LAST:event_addTableBtnActionPerformed

    private void discountTxtKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_discountTxtKeyReleased
        calculateNetAmount();
    }//GEN-LAST:event_discountTxtKeyReleased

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
        Validation.validateInt(advanceTxt);
    }//GEN-LAST:event_advanceTxtKeyTyped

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
                    orders.setType("Video");
                    orders.setAdvance(Double.parseDouble(advanceTxt.getText()));
                    orders.setDiscount(Double.parseDouble(discountTxt.getText()));
                    orders.setTotalAmount(Double.parseDouble(netAmountLbl.getText()));

                    double d = Double.parseDouble(netAmountLbl.getText()) - Double.parseDouble(advanceTxt.getText());
                    
                    if (d != 0.0) {
                        orders.setIsOrderClosed(false);
                    } else {
                        orders.setIsOrderClosed(true);
                    }

                    VideographyOrder vo = new VideographyOrder(IDGenerator.getNextid("VO", "videographyorder", "VOID"), oId, Double.parseDouble(netAmountLbl.getText()), vPackageNameTxt.getText());
                    orders.setVideographyOrder(vo);

                    ArrayList<OrderDetail> orderDetailList = new ArrayList<>();
                    f1:
                    for (int i = 0; i < vdtm.getRowCount(); i++) {
                        //
                        String item = (String) vdtm.getValueAt(i, 0);
                        if (item.equalsIgnoreCase("                                                                 EXTRA Items")) {
                            
                            i++;

                            f2:
                            for (int j = i; j < vdtm.getRowCount(); j++) {

                                String exItem = (String) vdtm.getValueAt(j, 0);
                                Object price1 = vdtm.getValueAt(j, 2);
                                double price = 0;
                                if (price1 == null) {
                                    price = 0;
                                } else {
                                    price = (double) price1;
                                }
                                if (exItemNameIdmapV.get(exItem) != null) {
                                    ExtraOrderDetail eod = new ExtraOrderDetail(oId, exItemNameIdmapV.get(exItem), (int) vdtm.getValueAt(j, 1), price, false);
                                    extraODList.add(eod);

                                    

                                }
                            }
                            break f1;

                        }
                        //String itemName = vdtm.getValueAt(i, 0).toString().trim();
                        OrderDetail orderDetail = new OrderDetail(oId, itemNameIdmap.get(item), (int) vdtm.getValueAt(i, 1), false);
                        orderDetailList.add(orderDetail);
                    }

                    orders.setOrderDetailList(orderDetailList);
                    boolean isAdd = OrderController.addVideographyOrder(orders);
                    boolean isAddedEXItems = false;
                    if (isAdd) {
                        if ((extraODList.isEmpty())) {
                            JOptionPane.showMessageDialog(this, "Added Successful", "Information", 1);
                            AddCustomerDetails.customer1 = null;

                            vdtm.setRowCount(0);
                            advanceTxt.setText("");
                            discountTxt.setText("0");
                            netAmountLbl.setText("0.00");
                            vPackageNameTxt.setText("");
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

                                vdtm.setRowCount(0);
                                advanceTxt.setText("");
                                discountTxt.setText("0");
                                netAmountLbl.setText("0.00");
                                vPackageNameTxt.setText("");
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
                    JOptionPane.showMessageDialog(this, "Added Fail", "ERROR", 0);
                    AddCustomerDetails.customer1 = null;
                }
            } else {
                JOptionPane.showMessageDialog(this, "Customer Details are not Added.. Please Enter Customer Details", "ERROR", 0);
            }
            AddCustomerDetails.customer1 = null;
        } catch (ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(VideoTableFrom.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(VideoTableFrom.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(VideoTableFrom.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_saveBtnActionPerformed

    private void discountTxtKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_discountTxtKeyTyped

    }//GEN-LAST:event_discountTxtKeyTyped

    private void videoTablePropertyChange(java.beans.PropertyChangeEvent evt) {//GEN-FIRST:event_videoTablePropertyChange

    }//GEN-LAST:event_videoTablePropertyChange

    private void videoTableAncestorAdded(javax.swing.event.AncestorEvent evt) {//GEN-FIRST:event_videoTableAncestorAdded

    }//GEN-LAST:event_videoTableAncestorAdded

    private void videoTableComponentAdded(java.awt.event.ContainerEvent evt) {//GEN-FIRST:event_videoTableComponentAdded

    }//GEN-LAST:event_videoTableComponentAdded

    private void videoTableVetoableChange(java.beans.PropertyChangeEvent evt)throws java.beans.PropertyVetoException {//GEN-FIRST:event_videoTableVetoableChange

    }//GEN-LAST:event_videoTableVetoableChange

    private void totalAmountTxtKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_totalAmountTxtKeyPressed
        Validation.validateInt(totalAmountTxt);
    }//GEN-LAST:event_totalAmountTxtKeyPressed

    private void discountTxtKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_discountTxtKeyPressed
        Validation.validateInt(discountTxt);
    }//GEN-LAST:event_discountTxtKeyPressed

    private void advanceTxtKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_advanceTxtKeyPressed
        Validation.validateInt(advanceTxt);
    }//GEN-LAST:event_advanceTxtKeyPressed

    private void discountTxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_discountTxtActionPerformed
        advanceTxt.requestFocus();
    }//GEN-LAST:event_discountTxtActionPerformed

    private void extraItemChechBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_extraItemChechBoxActionPerformed
        if (AddOrderForm.bothRadio.isSelected()) {
            loadAllItemCatgories();
        } else if (AddOrderForm.videographyRadio.isSelected()) {
            loadItemCatgories();
        }
    }//GEN-LAST:event_extraItemChechBoxActionPerformed

    private void videoTableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_videoTableMouseClicked
        int row = videoTable.rowAtPoint(evt.getPoint());
        int col = videoTable.columnAtPoint(evt.getPoint());
        if (row >= 0 && col == 2) {
            priceOb = vdtm.getValueAt(row, col);
            vdtm.setValueAt(null, row, col);
            priceCellTxt = (JTextField) videoTable.getCellEditor(videoTable.getSelectedRow(), 2).getTableCellEditorComponent(videoTable, priceOb, false, videoTable.getSelectedRow(), 2);
            if (priceOb != null) {
                selectedAmount = Double.parseDouble(priceOb.toString());
                double totAmount = AddOrderForm.bothRadio.isSelected() ? Double.parseDouble(TableOrderFrom.totalPVAmountTxt.getText()) - selectedAmount : Double.parseDouble(totalAmountTxt.getText()) - selectedAmount;
                if (AddOrderForm.bothRadio.isSelected()) {
                    TableOrderFrom.totalPVAmountTxt.setText(totAmount + "");
                    TableOrderFrom.netAmountPVLbl.setText(totAmount-Double.parseDouble(TableOrderFrom.discountPVTxt.getText())+"");
                }
                totalAmountTxt.setText(totAmount + "");
                netAmountLbl.setText(totAmount- Double.parseDouble(discountTxt.getText())+"");

            } else {
                selectedAmount = 0;
            }

        } else {
            evt.consume();
        }
    }//GEN-LAST:event_videoTableMouseClicked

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
    public javax.swing.JPanel amountPanel;
    public javax.swing.JPanel btnPanel;
    private javax.swing.JLabel dicountLabel2;
    private javax.swing.JTextField discountTxt;
    private javax.swing.JCheckBox extraItemChechBox;
    private javax.swing.JLabel ffff4;
    public static javax.swing.JComboBox itemCategoryComboV;
    private javax.swing.JComboBox itemComboV;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel netAmountLabel2;
    private javax.swing.JLabel netAmountLabel3;
    private javax.swing.JLabel netAmountLbl;
    public static javax.swing.JComboBox packageCategoryComboV;
    private javax.swing.JLabel packageLbl5;
    private javax.swing.JComboBox packageNameCombo;
    static javax.swing.JLabel priceLbl;
    javax.swing.JButton printBtn;
    private javax.swing.JButton saveBtn;
    public javax.swing.JTextField totalAmountTxt;
    private javax.swing.JButton videoRemoveBtn;
    private javax.swing.JTable videoTable;
    public javax.swing.JPanel videographyPanel;
    // End of variables declaration//GEN-END:variables
}
