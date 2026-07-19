/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.studioclimax;

import com.studioclimax.controller.BackupRestore;
import java.io.File;
import java.io.IOException;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;

/**
 *
 * @author Vibhath
 */
public class StudioClimax {

    private static boolean isExsist;
    private static boolean isCreated;

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        checkTheDataBase();
                                                                              // awul- fast,         // notbad -smart                         
//        try {
//            
//            UIManager.setLookAndFeel(new AluminiumLookAndFeel()); // mcwin   Hifi Acry Aero    // Aero, Graphite, Mint, Texture,Aluminium
//            
//            //new climaxMainFrame().setVisible(true); 
//            
//           
//        } catch (UnsupportedLookAndFeelException ex) {
        //JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
//            Logger.getLogger(StudioClimax.class.getName()).log(Level.SEVERE, null, ex);
//        }
//         
    }

    private static void checkTheDataBase() {
        try {
            isExsist = SetBill.IsExsistDataBase();
            

        } catch (ClassNotFoundException | SQLException ex) {
            Logger.getLogger(SplashScreen.class.getName()).log(Level.SEVERE, null, ex);

        }
        
        if (!isExsist) {
            JOptionPane.showMessageDialog(null, "Climax Database doesn't have in Mysql Server. If you Want to Restore the dataBase Press 'OK' ", "Warring", JOptionPane.WARNING_MESSAGE);
            try {
                isCreated = SetBill.createDataBase();

            } catch (ClassNotFoundException ex) {
                Logger.getLogger(StudioClimax.class.getName()).log(Level.SEVERE, null, ex);
            } catch (SQLException ex) {
                Logger.getLogger(StudioClimax.class.getName()).log(Level.SEVERE, null, ex);
            }
            if (isCreated) {
                JFileChooser fileChoser = new JFileChooser();
                int res = fileChoser.showSaveDialog(null);

                File saveFile = null;

                if (res == JFileChooser.APPROVE_OPTION) {
                    try {
                        saveFile = fileChoser.getSelectedFile();

                        String path = saveFile.getAbsolutePath();

                        int r = BackupRestore.restoreBackup(path);
                        if (r == 0) {

                            JOptionPane.showMessageDialog(null, "Restore Completed..");
                            new SplashScreen().setVisible(true); 
                        } else {
                            JOptionPane.showMessageDialog(null, "Restore Not Completed.Try Again..", "Message", 0);
                        }

                    } catch (IOException | InterruptedException ex) {
                        try {
                            SetBill.createDataBase();
                        } catch (ClassNotFoundException ex1) {
                            Logger.getLogger(StudioClimax.class.getName()).log(Level.SEVERE, null, ex1);
                        } catch (SQLException ex1) {
                            Logger.getLogger(StudioClimax.class.getName()).log(Level.SEVERE, null, ex1);
                        }
                        Logger.getLogger(StudioClimax.class.getName()).log(Level.SEVERE, null, ex);
                        javax.swing.JOptionPane.showMessageDialog(null, "" + ex.getMessage() + "", "Error", 0);
                        
                    }
                }else{
                    try {
                        boolean isDrop = SetBill.dropDataBase();
                        
                        if(isDrop){
                            JOptionPane.showMessageDialog(null, "Database is not Restored....  ", "Message", 0);
                        }
                    } catch (ClassNotFoundException ex) {
                        Logger.getLogger(StudioClimax.class.getName()).log(Level.SEVERE, null, ex);
                        
                    } catch (SQLException ex) {
                        Logger.getLogger(StudioClimax.class.getName()).log(Level.SEVERE, null, ex);
                    }
                }
            }else{
                javax.swing.JOptionPane.showMessageDialog(null, "DataBase Climax is Not Created", "Error", 0);
            }
        } else {
            new SplashScreen().setVisible(true); 
        }
    }
}
