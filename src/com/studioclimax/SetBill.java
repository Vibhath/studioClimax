/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.studioclimax;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.NumberFormat;
import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Vibhath
 */
public class SetBill {

    static NumberFormat format = NumberFormat.getInstance();
    private static String full =null;

    public static String forSetExtraCostPhoto(DefaultTableModel dtm,String netAmount) {
        

        String line = "";
        double plus = 0;
        f1:
        for (int i = 0; i < dtm.getRowCount(); i++) {
            //
            String item = (String) dtm.getValueAt(i, 0);
            full= null;
            if (item.equalsIgnoreCase("                                                                 EXTRA Items")) {
                i++;

                f2:
                for (int j = i; j < dtm.getRowCount(); j++) {

                    Object priceob =  dtm.getValueAt(j, 2);
                    
                    double price2 = 0;
                    
                    if (priceob == null) {
                        price2 = 0;
                    } else {
                        price2 = (double) priceob;
                    }
                    
                    String price = format.format(price2);

                    line += "+" + price + " ";
                    plus += price2;

                    
                }
                String extraCost = format.format(Double.parseDouble(netAmount) - plus);
                String grandtot = format.format(Double.parseDouble(netAmount));

                full = "             Package Price(" + extraCost + ")  " + line + " = " + grandtot;

                break f1;

            }

        }
        return full;

    }
    
    public static boolean IsExsistDataBase() throws ClassNotFoundException, SQLException{
        Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3307/", "root", "horizon99");
        Statement statement = connection.createStatement();
        String SQL = "SHOW DATABASES LIKE 'climax' ";
        ArrayList<String> dbList = new ArrayList<>();
        ResultSet resultSet = statement.executeQuery(SQL);
        
        if(resultSet.next()){
            dbList.add(resultSet.getString(1));
        }
        
        return dbList.size()==1;
    }
    public static boolean createDataBase() throws ClassNotFoundException, SQLException{
        Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3307/", "root", "horizon99");
        Statement statement = connection.createStatement();
        String SQL = "create database climax";
        int isUpdate = statement.executeUpdate(SQL);
        
        return isUpdate==1;
    }
    public static boolean dropDataBase() throws ClassNotFoundException, SQLException{
        Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3307/", "root", "horizon99");
        Statement statement = connection.createStatement();
        String SQL = "drop database climax ";
        int isUpdate = statement.executeUpdate(SQL);
        return isUpdate>=0;
    }
}
