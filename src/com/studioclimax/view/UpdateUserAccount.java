/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.studioclimax.view;

import com.studioclimax.IDGenerator;
import com.studioclimax.MD5;
import com.studioclimax.controller.UserController;
import com.studioclimax.model.User;
import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import org.jb2011.lnf.beautyeye.ch3_button.BEButtonUI;

/**
 *
 * @author Vibhath
 */
public class UpdateUserAccount extends javax.swing.JDialog {

    public Connection connection;
    public Statement statement;
    public ResultSet resultSet;

    public UpdateUserAccount(java.awt.Frame parent, boolean modal) {
        super(parent, modal);

        initComponents();
        this.setAutoRequestFocus(true);
        this.setLocationRelativeTo(null);
        this.setAlwaysOnTop(true);

        changeBtn.setUI(new BEButtonUI().setNormalColor(BEButtonUI.NormalColor.red));
    }

    private boolean isCurrentPasswordValid() {
        boolean isValidPW = false;
        try {
            String uName = txtCurrentUserName.getText();

            String s1 = String.copyValueOf(txtCurrentPassword.getPassword());

            String tPW = MD5.getMD5(s1);

            String validPassword = UserController.isValidPasswordUser(0, uName, tPW);
            if (validPassword != null) {
                String dPW = validPassword;

                isValidPW = dPW.equals(tPW);
            }else{
                JOptionPane.showMessageDialog(this, "No Such a User Found..", "ERROR", 0);
            }
        } catch (ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(UpdateUserAccount.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(UpdateUserAccount.class.getName()).log(Level.SEVERE, null, ex);
        }

        return isValidPW;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel3 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtCurrentUserName = new javax.swing.JTextField();
        txtCurrentPassword = new javax.swing.JPasswordField();
        jLabel3 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        txtNewPassword = new javax.swing.JPasswordField();
        changeBtn = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        txtRePassword = new javax.swing.JPasswordField();
        jLabel6 = new javax.swing.JLabel();
        txtUserName = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Exo 2.0", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(204, 0, 51));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Change User Details");
        jPanel3.add(jLabel1);

        txtCurrentUserName.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txtCurrentUserName.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtCurrentUserNameKeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtCurrentUserNameKeyReleased(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtCurrentUserNameKeyTyped(evt);
            }
        });

        txtCurrentPassword.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txtCurrentPassword.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtCurrentPasswordKeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtCurrentPasswordKeyReleased(evt);
            }
        });

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setText("Current Password :");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setText("Enter new Username :");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel4.setText("New Password :");

        txtNewPassword.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txtNewPassword.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtNewPasswordKeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtNewPasswordKeyReleased(evt);
            }
        });

        changeBtn.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        changeBtn.setText("Change");
        changeBtn.setEnabled(false);
        changeBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                changeBtnActionPerformed(evt);
            }
        });

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel5.setText("Confirm New password :");

        txtRePassword.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txtRePassword.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtRePasswordKeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtRePasswordKeyReleased(evt);
            }
        });

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel6.setText("Current Username :");

        txtUserName.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txtUserName.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtUserNameKeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtUserNameKeyReleased(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtUserNameKeyTyped(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jLabel5)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(changeBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 118, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(42, 42, 42)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(txtNewPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 339, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtRePassword, javax.swing.GroupLayout.PREFERRED_SIZE, 339, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(0, 8, Short.MAX_VALUE))))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel6)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel3)
                                    .addComponent(jLabel2)
                                    .addComponent(jLabel4))
                                .addGap(62, 62, 62)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtCurrentUserName, javax.swing.GroupLayout.PREFERRED_SIZE, 337, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtCurrentPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 339, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtUserName, javax.swing.GroupLayout.PREFERRED_SIZE, 337, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(txtCurrentUserName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtCurrentPassword, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtUserName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtNewPassword, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txtRePassword, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(changeBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtCurrentUserNameKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCurrentUserNameKeyPressed

    }//GEN-LAST:event_txtCurrentUserNameKeyPressed

    private void txtCurrentUserNameKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCurrentUserNameKeyReleased
        if (evt.getKeyCode() == evt.VK_ENTER && txtCurrentUserName.getText().length() != 0) {
            txtCurrentPassword.requestFocus();
        }
        if (txtCurrentPassword.getPassword().length != 0 && txtCurrentUserName.getText().length() != 0 && txtNewPassword.getPassword().length != 0) {
            changeBtn.setEnabled(true);
        } else {
            changeBtn.setEnabled(false);
        }
    }//GEN-LAST:event_txtCurrentUserNameKeyReleased

    private void txtCurrentUserNameKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCurrentUserNameKeyTyped

    }//GEN-LAST:event_txtCurrentUserNameKeyTyped

    private void txtCurrentPasswordKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCurrentPasswordKeyPressed

    }//GEN-LAST:event_txtCurrentPasswordKeyPressed

    private void txtCurrentPasswordKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCurrentPasswordKeyReleased
        if (evt.getKeyCode() == evt.VK_ENTER && txtCurrentUserName.getText().length() != 0) {
            txtUserName.requestFocus();
        }
        if (txtCurrentPassword.getPassword().length != 0 && txtCurrentUserName.getText().length() != 0 && txtNewPassword.getPassword().length != 0 && txtRePassword.getPassword().length != 0) {
            changeBtn.setEnabled(true);
        } else {
            changeBtn.setEnabled(false);
        }
    }//GEN-LAST:event_txtCurrentPasswordKeyReleased

    private void txtNewPasswordKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtNewPasswordKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNewPasswordKeyPressed

    private void txtNewPasswordKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtNewPasswordKeyReleased
        if (evt.getKeyCode() == evt.VK_ENTER && txtCurrentUserName.getText().length() != 0) {
            txtRePassword.requestFocus();
        }
        if (txtCurrentPassword.getPassword().length != 0 && txtCurrentUserName.getText().length() != 0 && txtNewPassword.getPassword().length != 0 && txtRePassword.getPassword().length != 0) {
            changeBtn.setEnabled(true);
        } else {
            changeBtn.setEnabled(false);
        }
    }//GEN-LAST:event_txtNewPasswordKeyReleased

    private void changeBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_changeBtnActionPerformed
        String cp = String.copyValueOf(txtCurrentPassword.getPassword());

        boolean isValid = isCurrentPasswordValid();
        if (isValid) {
            String s1 = String.copyValueOf(txtNewPassword.getPassword());
            String s2 = String.copyValueOf(txtRePassword.getPassword());

            boolean bPasswordValid = false;

            bPasswordValid = s1.equals(s2);

            if (bPasswordValid) {
                try {
                    String enPassword = MD5.getMD5(s1);
                    User user = new User();

                    user.setUserName(txtUserName.getText().trim());
                    user.setPassword(enPassword);

                    String currentPW = MD5.getMD5(cp);

                    boolean isAdded = UserController.updateUserAccount(user, currentPW, txtCurrentUserName.getText().trim());

                    if (isAdded) {
                        JOptionPane.showMessageDialog(this, "User Details Changed..", "Information", 1);

                    } else {
                        JOptionPane.showMessageDialog(this, "Enter Valid Information", "ERROR", 0);
                    }

                } catch (ClassNotFoundException ex) {
                    JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
                    Logger.getLogger(UpdateUserAccount.class.getName()).log(Level.SEVERE, null, ex);
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
                    Logger.getLogger(UpdateUserAccount.class.getName()).log(Level.SEVERE, null, ex);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Password Not Matched", "ERROR", 0);
                txtCurrentPassword.setText("");
                txtNewPassword.setText("");
            }

        } else {
            JOptionPane.showMessageDialog(this, "Current Password Not Matched", "ERROR", 0);
        }

        txtCurrentPassword.setText("");
        txtNewPassword.setText("");
        txtCurrentUserName.setText("");
        txtRePassword.setText("");
        txtUserName.setText("");

    }//GEN-LAST:event_changeBtnActionPerformed

    private void txtRePasswordKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtRePasswordKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtRePasswordKeyPressed

    private void txtRePasswordKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtRePasswordKeyReleased
        if (evt.getKeyCode() == evt.VK_ENTER && txtCurrentUserName.getText().length() != 0) {
            changeBtn.doClick();
        }
        if (txtCurrentPassword.getPassword().length != 0 && txtCurrentUserName.getText().length() != 0 && txtNewPassword.getPassword().length != 0 && txtRePassword.getPassword().length != 0) {
            changeBtn.setEnabled(true);
        } else {
            changeBtn.setEnabled(false);
        }
    }//GEN-LAST:event_txtRePasswordKeyReleased

    private void txtUserNameKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtUserNameKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtUserNameKeyPressed

    private void txtUserNameKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtUserNameKeyReleased
        if (evt.getKeyCode() == evt.VK_ENTER && txtCurrentUserName.getText().length() != 0) {
            txtNewPassword.requestFocus();
        }
        if (txtCurrentPassword.getPassword().length != 0 && txtCurrentUserName.getText().length() != 0 && txtNewPassword.getPassword().length != 0 && txtRePassword.getPassword().length != 0) {
            changeBtn.setEnabled(true);
        } else {
            changeBtn.setEnabled(false);
        }
    }//GEN-LAST:event_txtUserNameKeyReleased

    private void txtUserNameKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtUserNameKeyTyped
        // TODO add your handling code here:
    }//GEN-LAST:event_txtUserNameKeyTyped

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
            java.util.logging.Logger.getLogger(UpdateUserAccount.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(UpdateUserAccount.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(UpdateUserAccount.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(UpdateUserAccount.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                UpdateUserAccount dialog = new UpdateUserAccount(new javax.swing.JFrame(), true);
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
    private javax.swing.JButton changeBtn;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPasswordField txtCurrentPassword;
    private javax.swing.JTextField txtCurrentUserName;
    private javax.swing.JPasswordField txtNewPassword;
    private javax.swing.JPasswordField txtRePassword;
    private javax.swing.JTextField txtUserName;
    // End of variables declaration//GEN-END:variables
}
