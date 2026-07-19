/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.studioclimax;

import com.studioclimax.db.DBConnection;
import com.studioclimax.view.CreateAdminAccount;
import com.studioclimax.view.Logon;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.Timer;

/**
 *
 * @author ADMIN
 */
public class SplashScreen extends javax.swing.JFrame {

    private ImageIcon icon = new ImageIcon(getClass().getResource("/com/studioclimax/extra/Splash.jpg"));
    private Image i = icon.getImage(); //./src/com/studioclimax/reports/InstalmentDoubleForm.report

    private Logon l;

    private Timer timer;

    private boolean isExsist;

    private class CustomerLayerPane extends javax.swing.JLayeredPane {

        @Override
        protected void paintComponent(Graphics arg0) {
            super.paintComponent(arg0); //To change body of generated methods, choose Tools | Templates.

            Graphics2D gd = (Graphics2D) arg0;
            gd.drawImage(i, 0, 0, null);
        }

    }

    /**
     * Creates new form SplashScreen
     */
    public SplashScreen() {
        this.timer = new Timer(200, new ActionListener() { //200

            public void actionPerformed(ActionEvent e) {

                switch (pgb.getValue()) {
                    case 0:
                        lblStatus.setText("Welcome...");

                        break;
                    case 25:

                        lblStatus.setText("Searching for database... ");
                        

                        break;
                    case 35:
                        lblStatus.setText("Initializing basics...");
                        l = new Logon();
                        break;

                    case 45:
                        lblStatus.setText("Searching for Connection...");
                        try {
                            l.connection = DBConnection.getConnection();
                        } catch (ClassNotFoundException ex) {
                            JOptionPane.showMessageDialog(SplashScreen.this, "" + ex.getMessage() + "", "Error", 0);
                            Logger.getLogger(SplashScreen.class.getName()).log(Level.SEVERE, null, ex);
                        } catch (SQLException ex) {
                            JOptionPane.showMessageDialog(SplashScreen.this, "" + ex.getMessage() + "", "Error", 0);
                            Logger.getLogger(SplashScreen.class.getName()).log(Level.SEVERE, null, ex);
                        }
                        break;
                    case 55:

                        lblStatus.setText("Connection has been initialized...");
                        break;
                    case 65:
                        lblStatus.setText("Looking for admin details...");
                        try {
                            l.statement = l.connection.createStatement();
                            String sql = "SELECT * FROM user";
                            l.resultSet = l.statement.executeQuery(sql);
//                        if (!l.resultSet.first()) {
//                            new CreateAdminAccount(null, true, l).setVisible(true);
////                            JOptionPane.showMessageDialog(SplashScreen.this,"It is could not able to find any admin details. It can be due to harmfull attack. So please contact your system administrator.","No Admin Data",JOptionPane.ERROR_MESSAGE);
////                            System.exit(0);
//                        } else {
//
//                        }
                        } catch (SQLException ex) {
                            Logger.getLogger(SplashScreen.class.getName()).log(Level.SEVERE, null, ex);
                            JOptionPane.showMessageDialog(SplashScreen.this, "" + ex.getMessage() + "", "Error", 0);
                        }

                        break;
                    case 75:
                        lblStatus.setText("Collecting informations has been finished...");
                        break;
                    case 90:
                        lblStatus.setText("About to connect with login screen...");
                        break;
                    case 95:
                        lblStatus.setText("Thank you for waiting...");
                        break;
                }
                pgb.setValue(pgb.getValue() + 1);
                if (pgb.getValue() >= 100) {

                    //l.setVisible(true);
                    SplashScreen.this.dispose();
                    timer.stop();

                    
                    try {
                        if (!l.resultSet.first()) {
                            new CreateAdminAccount(null, true).setVisible(true);
//                            JOptionPane.showMessageDialog(SplashScreen.this,"It is could not able to find any admin details. It can be due to harmfull attack. So please contact your system administrator.","No Admin Data",JOptionPane.ERROR_MESSAGE);
//                            System.exit(0);
                        } else {
                            l.setVisible(true);
                        }
                    } catch (SQLException ex) {
                        JOptionPane.showMessageDialog(SplashScreen.this, "" + ex.getMessage() + "", "Error", 0);
                        Logger.getLogger(SplashScreen.class.getName()).log(Level.SEVERE, null, ex);
                    }

                }
            }
        });
        this.setUndecorated(true);
        initComponents();
        this.setSize(i.getWidth(null), i.getHeight(null));
        this.setLocationRelativeTo(null);
        this.setOpacity(0.925f);
        this.setAlwaysOnTop(true);
        panelLabel.setLocation(0, panelLabel.getLocation().y);
        panelLabel.setSize(this.getWidth(), panelLabel.getHeight());
        pgb.setSize(this.getWidth(), 6);
        pgb.setLocation(0, this.getHeight() - pgb.getHeight());
        timer.start();

        Image image = Toolkit.getDefaultToolkit().getImage(getClass().getResource("/com/studioclimax/extra/Icon.png"));
        setIconImage(image);
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panel = new CustomerLayerPane();
        pgb = new javax.swing.JProgressBar();
        panelLabel = new javax.swing.JPanel();
        lblStatus = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        pgb.setBackground(new java.awt.Color(204, 204, 204));
        pgb.setForeground(new java.awt.Color(255, 0, 0));
        panel.add(pgb);
        pgb.setBounds(30, 240, 470, 10);

        panelLabel.setOpaque(false);

        lblStatus.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        lblStatus.setForeground(new java.awt.Color(255, 255, 255));
        lblStatus.setText("Loading...");
        panelLabel.add(lblStatus);

        panel.add(panelLabel);
        panelLabel.setBounds(50, 160, 400, 30);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panel, javax.swing.GroupLayout.DEFAULT_SIZE, 560, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panel, javax.swing.GroupLayout.DEFAULT_SIZE, 328, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lblStatus;
    private javax.swing.JLayeredPane panel;
    private javax.swing.JPanel panelLabel;
    private javax.swing.JProgressBar pgb;
    // End of variables declaration//GEN-END:variables
}
