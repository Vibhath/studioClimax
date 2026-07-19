/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.studioclimax;

import com.studioclimax.controller.BackupRestore;
import com.studioclimax.view.About;
import com.studioclimax.view.AddItemCategory;
import com.studioclimax.view.AddItems;
import com.studioclimax.view.AddNewPackageForm;
import com.studioclimax.view.AddOrderForm;
import com.studioclimax.view.AddPackageCategory;
import com.studioclimax.view.AdvancePaymentForm;
import com.studioclimax.view.CreateUserAccount;
import com.studioclimax.view.MonthlyIncomeForm;
import com.studioclimax.view.PendingOrderForm;
import com.studioclimax.view.QuotationForm;
import com.studioclimax.view.SettingsForm;
import com.studioclimax.view.TimeScheduleForm;
import com.studioclimax.view.UpdateAdminAccount;
import com.studioclimax.view.UpdateAdvanceForm;
import com.studioclimax.view.UpdateOrderForm;
import com.studioclimax.view.UpdateUserAccount;
import com.studioclimax.view.ViewOrdersForm;
import com.studioclimax.view.ViewpackagesForm;
import java.awt.HeadlessException;
import java.awt.Image;
import java.awt.Toolkit;
import java.beans.PropertyVetoException;
import java.io.File;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JFileChooser;
import javax.swing.JInternalFrame;
import javax.swing.JOptionPane;

/**
 *
 * @author Vibhath
 */
public class climaxMainFrame extends javax.swing.JFrame {

    /**
     * Creates new form climaxMainFrame
     */
    private JInternalFrame currentFrame;
    private boolean b;

    public climaxMainFrame() {

        initComponents();

        Image image = Toolkit.getDefaultToolkit().getImage(getClass().getResource("/com/studioclimax/extra/Icon.png"));
        setIconImage(image);

        b = false;

        this.setSize(Toolkit.getDefaultToolkit().getScreenSize());
        this.setAutoRequestFocus(true);
        this.setLocationRelativeTo(null);

    }

    public void setOptionsAsUser(boolean isAdmin) {
        if (!isAdmin) {
            viewOrderBtn.setEnabled(false);
            ordersMenu.setEnabled(false);
            configMenu.setEnabled(false);
            incomeMenu.setEnabled(false);
            changeAdminMI.setEnabled(false);
            optionMenu.setEnabled(false);

            b = false;

        } else {
            b = true;
        }

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainpanel = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        mainNavigaterPanel2 = new javax.swing.JPanel();
        scheduleBtn = new GradientButton("", scheduleBtn);
        viewPackageBtn = new GradientButton("", viewPackageBtn);
        viewOrderBtn = new GradientButton("", viewOrderBtn);
        addOrderBtn = new GradientButton("Add Photography Order", addOrderBtn);
        advanceBtn = new GradientButton("", advanceBtn);
        quotationBtn = new GradientButton("", scheduleBtn);
        panelOfDesktopPanel = new javax.swing.JPanel();
        desktopPane = new javax.swing.JDesktopPane();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu2 = new javax.swing.JMenu();
        videoOrderUpdate = new javax.swing.JMenuItem();
        ordersMenu = new javax.swing.JMenu();
        orderUpdateMI = new javax.swing.JMenuItem();
        pendingOrderMI = new javax.swing.JMenuItem();
        updateInsMI = new javax.swing.JMenuItem();
        jMenu4 = new javax.swing.JMenu();
        addPackagesMitem = new javax.swing.JMenuItem();
        jMenu5 = new javax.swing.JMenu();
        addCategoriesMItem = new javax.swing.JMenuItem();
        jMenu6 = new javax.swing.JMenu();
        addCategoriesMItem1 = new javax.swing.JMenuItem();
        jMenu7 = new javax.swing.JMenu();
        addItemsMItem = new javax.swing.JMenuItem();
        configMenu = new javax.swing.JMenu();
        changeSettingsMI = new javax.swing.JMenuItem();
        incomeMenu = new javax.swing.JMenu();
        incomeMI = new javax.swing.JMenuItem();
        jMenu10 = new javax.swing.JMenu();
        changeAdminMI = new javax.swing.JMenuItem();
        addUserMI = new javax.swing.JMenuItem();
        changeUserMI = new javax.swing.JMenuItem();
        optionMenu = new javax.swing.JMenu();
        backUpMI = new javax.swing.JMenuItem();
        restoreMI = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Times New Roman", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 51));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/studioclimax/extra/new header.jpg"))); // NOI18N

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, 1467, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(0, 0, 0))
        );

        mainNavigaterPanel2.setBackground(new java.awt.Color(204, 0, 255));
        mainNavigaterPanel2.setOpaque(false);

        scheduleBtn.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        scheduleBtn.setForeground(new java.awt.Color(255, 255, 255));
        scheduleBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/studioclimax/extra/timeShedule.png"))); // NOI18N
        scheduleBtn.setText("My Time Schedule");
        scheduleBtn.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        scheduleBtn.setRequestFocusEnabled(false);
        scheduleBtn.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        scheduleBtn.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        scheduleBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                scheduleBtnActionPerformed(evt);
            }
        });

        viewPackageBtn.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        viewPackageBtn.setForeground(new java.awt.Color(255, 255, 255));
        viewPackageBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/studioclimax/extra/searchPackages.png"))); // NOI18N
        viewPackageBtn.setText("View Packages");
        viewPackageBtn.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        viewPackageBtn.setRequestFocusEnabled(false);
        viewPackageBtn.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        viewPackageBtn.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        viewPackageBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                viewPackageBtnActionPerformed(evt);
            }
        });

        viewOrderBtn.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        viewOrderBtn.setForeground(new java.awt.Color(255, 255, 255));
        viewOrderBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/studioclimax/extra/searchOrders.png"))); // NOI18N
        viewOrderBtn.setText("View Orders");
        viewOrderBtn.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        viewOrderBtn.setRequestFocusEnabled(false);
        viewOrderBtn.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        viewOrderBtn.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        viewOrderBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                viewOrderBtnActionPerformed(evt);
            }
        });

        addOrderBtn.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        addOrderBtn.setForeground(new java.awt.Color(255, 255, 255));
        addOrderBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/studioclimax/extra/addOrder.png"))); // NOI18N
        addOrderBtn.setText("Add Order");
        addOrderBtn.setActionCommand("Make Ordrers");
        addOrderBtn.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        addOrderBtn.setRequestFocusEnabled(false);
        addOrderBtn.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        addOrderBtn.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        addOrderBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addOrderBtnActionPerformed(evt);
            }
        });

        advanceBtn.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        advanceBtn.setForeground(new java.awt.Color(255, 255, 255));
        advanceBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/studioclimax/extra/getAdvanced.png"))); // NOI18N
        advanceBtn.setText("Get Instalments");
        advanceBtn.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        advanceBtn.setRequestFocusEnabled(false);
        advanceBtn.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        advanceBtn.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        advanceBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                advanceBtnActionPerformed(evt);
            }
        });

        quotationBtn.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        quotationBtn.setForeground(new java.awt.Color(255, 255, 255));
        quotationBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/studioclimax/extra/quotation.png"))); // NOI18N
        quotationBtn.setText("Get Quotation");
        quotationBtn.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        quotationBtn.setRequestFocusEnabled(false);
        quotationBtn.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        quotationBtn.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        quotationBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                quotationBtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout mainNavigaterPanel2Layout = new javax.swing.GroupLayout(mainNavigaterPanel2);
        mainNavigaterPanel2.setLayout(mainNavigaterPanel2Layout);
        mainNavigaterPanel2Layout.setHorizontalGroup(
            mainNavigaterPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(viewOrderBtn, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(addOrderBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(viewPackageBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(advanceBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(scheduleBtn, javax.swing.GroupLayout.DEFAULT_SIZE, 196, Short.MAX_VALUE)
            .addComponent(quotationBtn, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        mainNavigaterPanel2Layout.setVerticalGroup(
            mainNavigaterPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mainNavigaterPanel2Layout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(addOrderBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(viewOrderBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(viewPackageBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(advanceBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(quotationBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(scheduleBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        mainNavigaterPanel2Layout.linkSize(javax.swing.SwingConstants.VERTICAL, new java.awt.Component[] {addOrderBtn, advanceBtn, scheduleBtn, viewOrderBtn, viewPackageBtn});

        desktopPane.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1000, 100, 200, new javax.swing.ImageIcon(getClass().getResource("/com/studioclimax/extra/background1.jpg")))); // NOI18N

        javax.swing.GroupLayout desktopPaneLayout = new javax.swing.GroupLayout(desktopPane);
        desktopPane.setLayout(desktopPaneLayout);
        desktopPaneLayout.setHorizontalGroup(
            desktopPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        desktopPaneLayout.setVerticalGroup(
            desktopPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 669, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout panelOfDesktopPanelLayout = new javax.swing.GroupLayout(panelOfDesktopPanel);
        panelOfDesktopPanel.setLayout(panelOfDesktopPanelLayout);
        panelOfDesktopPanelLayout.setHorizontalGroup(
            panelOfDesktopPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelOfDesktopPanelLayout.createSequentialGroup()
                .addComponent(desktopPane, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        panelOfDesktopPanelLayout.setVerticalGroup(
            panelOfDesktopPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelOfDesktopPanelLayout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(desktopPane)
                .addGap(0, 0, 0))
        );

        javax.swing.GroupLayout mainpanelLayout = new javax.swing.GroupLayout(mainpanel);
        mainpanel.setLayout(mainpanelLayout);
        mainpanelLayout.setHorizontalGroup(
            mainpanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mainpanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(mainNavigaterPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(panelOfDesktopPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        mainpanelLayout.setVerticalGroup(
            mainpanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mainpanelLayout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(mainpanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(mainpanelLayout.createSequentialGroup()
                        .addComponent(mainNavigaterPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(40, 40, 40))
                    .addComponent(panelOfDesktopPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );

        jMenuBar1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N

        jMenu2.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jMenu2.setText("About");
        jMenu2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N

        videoOrderUpdate.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_A, java.awt.event.InputEvent.ALT_MASK));
        videoOrderUpdate.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        videoOrderUpdate.setText("About");
        videoOrderUpdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                videoOrderUpdateActionPerformed(evt);
            }
        });
        jMenu2.add(videoOrderUpdate);

        jMenuBar1.add(jMenu2);

        ordersMenu.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        ordersMenu.setText("Orders");
        ordersMenu.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N

        orderUpdateMI.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_U, java.awt.event.InputEvent.ALT_MASK));
        orderUpdateMI.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        orderUpdateMI.setText("Update Orders");
        orderUpdateMI.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                orderUpdateMIActionPerformed(evt);
            }
        });
        ordersMenu.add(orderUpdateMI);

        pendingOrderMI.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        pendingOrderMI.setText("Pending Orders");
        pendingOrderMI.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pendingOrderMIActionPerformed(evt);
            }
        });
        ordersMenu.add(pendingOrderMI);

        updateInsMI.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        updateInsMI.setText("Update Instalments");
        updateInsMI.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                updateInsMIActionPerformed(evt);
            }
        });
        ordersMenu.add(updateInsMI);

        jMenuBar1.add(ordersMenu);

        jMenu4.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jMenu4.setText("Packages");
        jMenu4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N

        addPackagesMitem.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_P, java.awt.event.InputEvent.ALT_MASK));
        addPackagesMitem.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        addPackagesMitem.setText("Add New Package");
        addPackagesMitem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addPackagesMitemActionPerformed(evt);
            }
        });
        jMenu4.add(addPackagesMitem);

        jMenuBar1.add(jMenu4);

        jMenu5.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jMenu5.setText("Package Categories");
        jMenu5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N

        addCategoriesMItem.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        addCategoriesMItem.setText("Add/Update Package Categories");
        addCategoriesMItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addCategoriesMItemActionPerformed(evt);
            }
        });
        jMenu5.add(addCategoriesMItem);

        jMenuBar1.add(jMenu5);

        jMenu6.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jMenu6.setText("Item Categories");
        jMenu6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N

        addCategoriesMItem1.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_C, java.awt.event.InputEvent.ALT_MASK));
        addCategoriesMItem1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        addCategoriesMItem1.setText("Add/Update Item Categories");
        addCategoriesMItem1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addCategoriesMItem1ActionPerformed(evt);
            }
        });
        jMenu6.add(addCategoriesMItem1);

        jMenuBar1.add(jMenu6);

        jMenu7.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jMenu7.setText("Items");
        jMenu7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N

        addItemsMItem.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_I, java.awt.event.InputEvent.ALT_MASK));
        addItemsMItem.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        addItemsMItem.setText("Add/Update  Items");
        addItemsMItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addItemsMItemActionPerformed(evt);
            }
        });
        jMenu7.add(addItemsMItem);

        jMenuBar1.add(jMenu7);

        configMenu.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        configMenu.setText("Configurations");
        configMenu.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        configMenu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                configMenuActionPerformed(evt);
            }
        });

        changeSettingsMI.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        changeSettingsMI.setText("Change Settings");
        changeSettingsMI.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                changeSettingsMIActionPerformed(evt);
            }
        });
        configMenu.add(changeSettingsMI);

        jMenuBar1.add(configMenu);

        incomeMenu.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        incomeMenu.setText("Monthly Income");
        incomeMenu.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N

        incomeMI.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        incomeMI.setText("Income");
        incomeMI.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                incomeMIActionPerformed(evt);
            }
        });
        incomeMenu.add(incomeMI);

        jMenuBar1.add(incomeMenu);

        jMenu10.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jMenu10.setText("User Accounts");
        jMenu10.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N

        changeAdminMI.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        changeAdminMI.setText("Change Admin Password");
        changeAdminMI.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                changeAdminMIActionPerformed(evt);
            }
        });
        jMenu10.add(changeAdminMI);

        addUserMI.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        addUserMI.setText("Create New User");
        addUserMI.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addUserMIActionPerformed(evt);
            }
        });
        jMenu10.add(addUserMI);

        changeUserMI.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        changeUserMI.setText("Change User Dateils");
        changeUserMI.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                changeUserMIActionPerformed(evt);
            }
        });
        jMenu10.add(changeUserMI);

        jMenuBar1.add(jMenu10);

        optionMenu.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        optionMenu.setText("Options");
        optionMenu.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N

        backUpMI.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        backUpMI.setText("Back Up Database");
        backUpMI.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                backUpMIActionPerformed(evt);
            }
        });
        optionMenu.add(backUpMI);

        restoreMI.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        restoreMI.setText("Restore Database");
        restoreMI.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                restoreMIActionPerformed(evt);
            }
        });
        optionMenu.add(restoreMI);

        jMenuBar1.add(optionMenu);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(mainpanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(mainpanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void scheduleBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_scheduleBtnActionPerformed
        if (desktopPane.getComponentCount() > 0) {
            currentFrame = (JInternalFrame) desktopPane.getComponent(0);
            currentFrame.dispose();
        }
        TimeScheduleForm scheduleForm = new TimeScheduleForm();
        scheduleForm.setVisible(true);
        desktopPane.add(scheduleForm);

        viewPackageBtn.setEnabled(true);
        addOrderBtn.setEnabled(true);
        scheduleBtn.setEnabled(true);
        viewPackageBtn.setEnabled(true);
        advanceBtn.setEnabled(true);
        orderUpdateMI.setEnabled(true);
        quotationBtn.setEnabled(true);
        addPackagesMitem.setEnabled(true);
        addCategoriesMItem.setEnabled(true);
        pendingOrderMI.setEnabled(true);
        scheduleBtn.setEnabled(false);
        updateInsMI.setEnabled(true);

        viewOrderBtn.setEnabled(b);

        try {
            scheduleForm.setSelected(true);
        } catch (PropertyVetoException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(climaxMainFrame.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_scheduleBtnActionPerformed

    private void viewPackageBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_viewPackageBtnActionPerformed
        if (desktopPane.getComponentCount() > 0) {
            currentFrame = (JInternalFrame) desktopPane.getComponent(0);
            currentFrame.dispose();
        }
        ViewpackagesForm viewpackagesForm = new ViewpackagesForm();
        viewpackagesForm.setVisible(true);
        desktopPane.add(viewpackagesForm);

        viewPackageBtn.setEnabled(false);
        addOrderBtn.setEnabled(true);
        viewOrderBtn.setEnabled(b);
        scheduleBtn.setEnabled(true);
        viewPackageBtn.setEnabled(true);
        advanceBtn.setEnabled(true);
        orderUpdateMI.setEnabled(true);
        quotationBtn.setEnabled(true);
        addPackagesMitem.setEnabled(true);
        addCategoriesMItem.setEnabled(true);
        pendingOrderMI.setEnabled(true);
        scheduleBtn.setEnabled(true);
        updateInsMI.setEnabled(true);

        try {
            viewpackagesForm.setSelected(true);
        } catch (PropertyVetoException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(climaxMainFrame.class.getName()).log(Level.SEVERE, null, ex);
        }

    }//GEN-LAST:event_viewPackageBtnActionPerformed

    private void viewOrderBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_viewOrderBtnActionPerformed
        if (desktopPane.getComponentCount() > 0) {
            currentFrame = (JInternalFrame) desktopPane.getComponent(0);
            currentFrame.dispose();
        }
        ViewOrdersForm viewOrdersForm = new ViewOrdersForm();
        viewOrdersForm.setVisible(true);
        desktopPane.add(viewOrdersForm);

        viewPackageBtn.setEnabled(true);
        addOrderBtn.setEnabled(true);
        viewOrderBtn.setEnabled(false);
        scheduleBtn.setEnabled(true);
        viewPackageBtn.setEnabled(true);
        advanceBtn.setEnabled(true);
        orderUpdateMI.setEnabled(true);
        quotationBtn.setEnabled(true);
        addPackagesMitem.setEnabled(true);
        addCategoriesMItem.setEnabled(true);
        pendingOrderMI.setEnabled(true);
        scheduleBtn.setEnabled(true);
        updateInsMI.setEnabled(true);

        try {
            viewOrdersForm.setSelected(true);
        } catch (PropertyVetoException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(climaxMainFrame.class.getName()).log(Level.SEVERE, null, ex);
        }

    }//GEN-LAST:event_viewOrderBtnActionPerformed

    private void addOrderBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addOrderBtnActionPerformed
        if (desktopPane.getComponentCount() > 0) {
            currentFrame = (JInternalFrame) desktopPane.getComponent(0);
            currentFrame.dispose();
        }
        AddOrderForm addOrderForm = new AddOrderForm();
        addOrderForm.setVisible(true);
        desktopPane.add(addOrderForm);

        viewPackageBtn.setEnabled(true);
        addOrderBtn.setEnabled(false);
        viewOrderBtn.setEnabled(b);
        scheduleBtn.setEnabled(true);
        viewPackageBtn.setEnabled(true);
        advanceBtn.setEnabled(true);
        orderUpdateMI.setEnabled(true);
        quotationBtn.setEnabled(true);
        addPackagesMitem.setEnabled(true);
        addCategoriesMItem.setEnabled(true);
        pendingOrderMI.setEnabled(true);
        scheduleBtn.setEnabled(true);
        updateInsMI.setEnabled(true);

        try {
            addOrderForm.setSelected(true);
        } catch (PropertyVetoException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(climaxMainFrame.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_addOrderBtnActionPerformed

    private void advanceBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_advanceBtnActionPerformed
        if (desktopPane.getComponentCount() > 0) {
            currentFrame = (JInternalFrame) desktopPane.getComponent(0);
            currentFrame.dispose();
        }
        AdvancePaymentForm advancePaymentForm = new AdvancePaymentForm();
        advancePaymentForm.setVisible(true);
        desktopPane.add(advancePaymentForm);
        advancePaymentForm.orderCombo.requestFocusInWindow();

        viewPackageBtn.setEnabled(true);
        addOrderBtn.setEnabled(true);
        viewOrderBtn.setEnabled(b);
        scheduleBtn.setEnabled(true);
        viewPackageBtn.setEnabled(true);
        advanceBtn.setEnabled(false);
        orderUpdateMI.setEnabled(true);
        quotationBtn.setEnabled(true);
        addPackagesMitem.setEnabled(true);
        addCategoriesMItem.setEnabled(true);
        pendingOrderMI.setEnabled(true);
        scheduleBtn.setEnabled(true);
        updateInsMI.setEnabled(true);
        try {
            advancePaymentForm.setSelected(true);
        } catch (PropertyVetoException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(climaxMainFrame.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_advanceBtnActionPerformed

    private void videoOrderUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_videoOrderUpdateActionPerformed
        new About(this, true).setVisible(true);
    }//GEN-LAST:event_videoOrderUpdateActionPerformed

    private void orderUpdateMIActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_orderUpdateMIActionPerformed
        if (desktopPane.getComponentCount() > 0) {
            currentFrame = (JInternalFrame) desktopPane.getComponent(0);
            currentFrame.dispose();
        }
        UpdateOrderForm updateOrder = new UpdateOrderForm();
        updateOrder.setVisible(true);
        desktopPane.add(updateOrder);
        updateOrder.orderCombo.requestFocusInWindow();

        viewPackageBtn.setEnabled(true);
        addOrderBtn.setEnabled(true);
        viewOrderBtn.setEnabled(b);
        scheduleBtn.setEnabled(true);
        viewPackageBtn.setEnabled(true);
        advanceBtn.setEnabled(true);
        orderUpdateMI.setEnabled(false);
        quotationBtn.setEnabled(true);
        addPackagesMitem.setEnabled(true);
        addCategoriesMItem.setEnabled(true);
        pendingOrderMI.setEnabled(true);
        scheduleBtn.setEnabled(true);
        updateInsMI.setEnabled(true);
        try {
            updateOrder.setSelected(true);
        } catch (PropertyVetoException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(climaxMainFrame.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_orderUpdateMIActionPerformed

    private void quotationBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_quotationBtnActionPerformed
        if (desktopPane.getComponentCount() > 0) {
            currentFrame = (JInternalFrame) desktopPane.getComponent(0);
            currentFrame.dispose();
        }
        QuotationForm quotationForm = new QuotationForm();
        quotationForm.setVisible(true);
        desktopPane.add(quotationForm);

        viewPackageBtn.setEnabled(true);
        addOrderBtn.setEnabled(true);
        viewOrderBtn.setEnabled(b);
        scheduleBtn.setEnabled(true);
        viewPackageBtn.setEnabled(true);
        advanceBtn.setEnabled(true);
        orderUpdateMI.setEnabled(true);
        quotationBtn.setEnabled(false);
        addPackagesMitem.setEnabled(true);
        addCategoriesMItem.setEnabled(true);
        pendingOrderMI.setEnabled(true);
        scheduleBtn.setEnabled(true);
        updateInsMI.setEnabled(true);

        try {
            quotationForm.setSelected(true);
        } catch (PropertyVetoException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(climaxMainFrame.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_quotationBtnActionPerformed

    private void addPackagesMitemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addPackagesMitemActionPerformed
        if (desktopPane.getComponentCount() > 0) {
            currentFrame = (JInternalFrame) desktopPane.getComponent(0);
            currentFrame.dispose();
        }
        AddNewPackageForm addNewPackageForm = new AddNewPackageForm();
        addNewPackageForm.setVisible(true);
        desktopPane.add(addNewPackageForm);

        viewPackageBtn.setEnabled(true);
        addCategoriesMItem.setEnabled(true);
        addOrderBtn.setEnabled(true);
        viewOrderBtn.setEnabled(b);
        scheduleBtn.setEnabled(true);
        viewPackageBtn.setEnabled(true);
        advanceBtn.setEnabled(true);
        orderUpdateMI.setEnabled(true);
        quotationBtn.setEnabled(true);
        addPackagesMitem.setEnabled(false);
        pendingOrderMI.setEnabled(true);
        scheduleBtn.setEnabled(true);
        updateInsMI.setEnabled(true);

        try {
            addNewPackageForm.setSelected(true);
        } catch (PropertyVetoException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(climaxMainFrame.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_addPackagesMitemActionPerformed

    private void addCategoriesMItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addCategoriesMItemActionPerformed

        new AddPackageCategory(this, true).setVisible(true);

    }//GEN-LAST:event_addCategoriesMItemActionPerformed

    private void addCategoriesMItem1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addCategoriesMItem1ActionPerformed
        new AddItemCategory(this, true).setVisible(true);

    }//GEN-LAST:event_addCategoriesMItem1ActionPerformed

    private void addItemsMItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addItemsMItemActionPerformed
        new AddItems(this, true).setVisible(true);

    }//GEN-LAST:event_addItemsMItemActionPerformed

    private void configMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_configMenuActionPerformed

    }//GEN-LAST:event_configMenuActionPerformed

    private void changeSettingsMIActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_changeSettingsMIActionPerformed
        new SettingsForm(null, true).setVisible(true);
    }//GEN-LAST:event_changeSettingsMIActionPerformed

    private void pendingOrderMIActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pendingOrderMIActionPerformed
        if (desktopPane.getComponentCount() > 0) {
            currentFrame = (JInternalFrame) desktopPane.getComponent(0);
            currentFrame.dispose();
        }
        PendingOrderForm pendingOrderForm = new PendingOrderForm();
        pendingOrderForm.setVisible(true);
        desktopPane.add(pendingOrderForm);

        viewPackageBtn.setEnabled(true);
        addCategoriesMItem.setEnabled(true);
        addOrderBtn.setEnabled(true);
        viewOrderBtn.setEnabled(b);
        scheduleBtn.setEnabled(true);
        viewPackageBtn.setEnabled(true);
        advanceBtn.setEnabled(true);
        orderUpdateMI.setEnabled(true);
        quotationBtn.setEnabled(true);
        addPackagesMitem.setEnabled(true);
        pendingOrderMI.setEnabled(false);
        scheduleBtn.setEnabled(true);
        updateInsMI.setEnabled(true);

        try {
            pendingOrderForm.setSelected(true);
        } catch (PropertyVetoException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(climaxMainFrame.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_pendingOrderMIActionPerformed

    private void incomeMIActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_incomeMIActionPerformed
        new MonthlyIncomeForm(this, true).setVisible(true);

    }//GEN-LAST:event_incomeMIActionPerformed

    private void changeAdminMIActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_changeAdminMIActionPerformed
        new UpdateAdminAccount(this, true).setVisible(true);
    }//GEN-LAST:event_changeAdminMIActionPerformed

    private void addUserMIActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addUserMIActionPerformed
        new CreateUserAccount(this, true).setVisible(true);
    }//GEN-LAST:event_addUserMIActionPerformed

    private void changeUserMIActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_changeUserMIActionPerformed
        new UpdateUserAccount(this, true).setVisible(true);
    }//GEN-LAST:event_changeUserMIActionPerformed

    private void backUpMIActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backUpMIActionPerformed
        JFileChooser fileChoser = new JFileChooser();
        int res = fileChoser.showSaveDialog(null);

        File saveFile = null;

        if (res == JFileChooser.APPROVE_OPTION) {
            saveFile = fileChoser.getSelectedFile();

            String path = saveFile.getAbsolutePath();
            try {
                int r = BackupRestore.writeBackup(path);
                if (r == 0) {
                    JOptionPane.showMessageDialog(this, "BackUP File is Created..");
                } else {
                    JOptionPane.showMessageDialog(this, "BackUP File is Not Created.Try Again..", "Message", 0);
                }

            } catch (IOException | InterruptedException | HeadlessException ex) {
                javax.swing.JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            }
        }// TODO add y
    }//GEN-LAST:event_backUpMIActionPerformed

    private void restoreMIActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_restoreMIActionPerformed
        JFileChooser fileChoser = new JFileChooser();
        int res = fileChoser.showSaveDialog(null);

        File saveFile = null;

        if (res == JFileChooser.APPROVE_OPTION) {
            saveFile = fileChoser.getSelectedFile();

            String path = saveFile.getAbsolutePath();
            try {
                int r = BackupRestore.restoreBackup(path);
                if (r == 0) {
                    JOptionPane.showMessageDialog(this, "Restore Completed..");
                } else {
                    JOptionPane.showMessageDialog(this, "Restore Not Completed.Try Again..", "Message", 0);
                }

            } catch (IOException | InterruptedException | HeadlessException ex) {
                javax.swing.JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            }
        }
    }//GEN-LAST:event_restoreMIActionPerformed

    private void updateInsMIActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_updateInsMIActionPerformed
        if (desktopPane.getComponentCount() > 0) {
            currentFrame = (JInternalFrame) desktopPane.getComponent(0);
            currentFrame.dispose();
        }
        UpdateAdvanceForm updateAdvanceForm = new UpdateAdvanceForm();
        updateAdvanceForm.setVisible(true);
        desktopPane.add(updateAdvanceForm);
        updateAdvanceForm.orderCombo.requestFocusInWindow();

        viewPackageBtn.setEnabled(true);
        addCategoriesMItem.setEnabled(true);
        addOrderBtn.setEnabled(true);
        viewOrderBtn.setEnabled(b);
        scheduleBtn.setEnabled(true);
        viewPackageBtn.setEnabled(true);
        advanceBtn.setEnabled(true);
        orderUpdateMI.setEnabled(true);
        quotationBtn.setEnabled(true);
        addPackagesMitem.setEnabled(true);
        pendingOrderMI.setEnabled(true);
        updateInsMI.setEnabled(false);
        scheduleBtn.setEnabled(true);

        try {
            updateAdvanceForm.setSelected(true);
        } catch (PropertyVetoException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(climaxMainFrame.class.getName()).log(Level.SEVERE, null, ex);
        }

    }//GEN-LAST:event_updateInsMIActionPerformed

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

            java.util.logging.Logger.getLogger(climaxMainFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(climaxMainFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(climaxMainFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(climaxMainFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new climaxMainFrame().setVisible(true);
            }
        });
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuItem addCategoriesMItem;
    private javax.swing.JMenuItem addCategoriesMItem1;
    private javax.swing.JMenuItem addItemsMItem;
    public static javax.swing.JButton addOrderBtn;
    private javax.swing.JMenuItem addPackagesMitem;
    private javax.swing.JMenuItem addUserMI;
    private javax.swing.JButton advanceBtn;
    private javax.swing.JMenuItem backUpMI;
    private javax.swing.JMenuItem changeAdminMI;
    private javax.swing.JMenuItem changeSettingsMI;
    private javax.swing.JMenuItem changeUserMI;
    private javax.swing.JMenu configMenu;
    private javax.swing.JDesktopPane desktopPane;
    private javax.swing.JMenuItem incomeMI;
    private javax.swing.JMenu incomeMenu;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JMenu jMenu10;
    private javax.swing.JMenu jMenu2;
    private javax.swing.JMenu jMenu4;
    private javax.swing.JMenu jMenu5;
    private javax.swing.JMenu jMenu6;
    private javax.swing.JMenu jMenu7;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel mainNavigaterPanel2;
    private javax.swing.JPanel mainpanel;
    private javax.swing.JMenu optionMenu;
    private javax.swing.JMenuItem orderUpdateMI;
    private javax.swing.JMenu ordersMenu;
    private javax.swing.JPanel panelOfDesktopPanel;
    private javax.swing.JMenuItem pendingOrderMI;
    private javax.swing.JButton quotationBtn;
    private javax.swing.JMenuItem restoreMI;
    private javax.swing.JButton scheduleBtn;
    private javax.swing.JMenuItem updateInsMI;
    private javax.swing.JMenuItem videoOrderUpdate;
    private javax.swing.JButton viewOrderBtn;
    private javax.swing.JButton viewPackageBtn;
    // End of variables declaration//GEN-END:variables
}
