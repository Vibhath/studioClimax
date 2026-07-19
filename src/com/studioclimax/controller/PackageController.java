/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.studioclimax.controller;

import com.studioclimax.db.DBConnection;
import com.studioclimax.model.PackageDetail;
import com.studioclimax.model.Packages;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

/**
 *
 * @author Vibhath
 */
public class PackageController {

    public static boolean addPackage(Packages packages) throws ClassNotFoundException, SQLException {
        Connection connection = DBConnection.getConnection();
        connection.setAutoCommit(false);
        Statement statement = connection.createStatement();
        String sql = "Insert Into package Values('" + packages.getPackageId() + "', '" + packages.getPackageName() + "','" + packages.getPackageCategory() + "', " + packages.getPrice() + ", '" + packages.getPackageCID() + "')";
        int res1 = statement.executeUpdate(sql);

        try {
            int res2 = 0;
            if (res1 == 1) {
                ArrayList<PackageDetail> packageDetailList = packages.getPackageDetailList();
                for (PackageDetail pd : packageDetailList) {
                    String sql2 = "Insert Into packagedetails Values ('" + pd.getPackageId() + "', '" + pd.getItemId() + "', " + pd.getQuantity() + ")";
                    res2 = statement.executeUpdate(sql2);
                }

                if (res2 == 1) {
                    connection.commit();
                    return true;
                } else {
                    connection.rollback();
                    return false;
                }
            } else {
                connection.rollback();
                return false;
            }
        } catch (SQLException e) {
            connection.rollback();
            throw e;
        } finally {
            connection.setAutoCommit(true);
        }

    }

    public static ArrayList<Packages> loadPackageNames(String packageCID) throws ClassNotFoundException, SQLException {
        Connection connection = DBConnection.getConnection();
        Statement statement = connection.createStatement();
        String sql = "Select packageName, packageId From package Where packageCID = '" + packageCID + "'";
        ResultSet res = statement.executeQuery(sql);
        ArrayList<Packages> packageNameList = new ArrayList<>();
        while (res.next()) {
            Packages packages = new Packages();
            packages.setPackageId(res.getString("packageId"));
            packages.setPackageName(res.getString("packageName"));
            packageNameList.add(packages);
        }

        return packageNameList;

    }

    public static ArrayList<PackageDetail> loadPackageItems(String packageID) throws ClassNotFoundException, SQLException {
        Connection connection = DBConnection.getConnection();
        Statement statement = connection.createStatement();
        String sql = "Select i.itemName, pd.quantity,i.itemId, (Select price From package Where packageId = '" + packageID + "') FROM item i, packagedetails pd WHERE pd.itemId = i.itemId AND packageId = '" + packageID + "'";
        ResultSet res = statement.executeQuery(sql);
        ArrayList<PackageDetail> packageNameList = new ArrayList<>();
        while (res.next()) {
            PackageDetail pd = new PackageDetail();
            pd.setPackageId(res.getString(1));
            pd.setQuantity(res.getInt(2));
            pd.setItemId(res.getString(3));
            pd.setPrice(res.getDouble(4));
            packageNameList.add(pd);
        }

        return packageNameList;

    }

    public static boolean editPackage(Packages packages) throws ClassNotFoundException, SQLException {
        Connection connection = DBConnection.getConnection();
        connection.setAutoCommit(false);
        Statement statement = connection.createStatement();
        String sql = "Delete From package Where packageId  = '" + packages.getPackageId() + "'";
        int res = statement.executeUpdate(sql);
        
        try {
            int res1 = 0;
            if (res == 1) {
                String sql1 = "Insert Into package Values('" + packages.getPackageId() + "', '" + packages.getPackageName() + "','" + packages.getPackageCategory() + "', " + packages.getPrice() + ", '" + packages.getPackageCID() + "')";
                res1 = statement.executeUpdate(sql1);
                

                int res2 = 0;
                if (res1 == 1) {
                    ArrayList<PackageDetail> packageDetailList = packages.getPackageDetailList();
                    for (PackageDetail pd : packageDetailList) {
                        String sql2 = "Insert Into packagedetails Values ('" + pd.getPackageId() + "', '" + pd.getItemId() + "', " + pd.getQuantity() + ")";
                        res2 = statement.executeUpdate(sql2);
                        
                        
                    }

                    if (res2 == 1) {
                        connection.commit();
                        return true;
                    } else {
                        connection.rollback();
                        return false;
                    }
                } else {
                    connection.rollback();
                    return false;
                }
            } else {
                connection.rollback();
                return false;
            }
        } catch (SQLException e) {
            connection.rollback();
            throw e;
        } finally {
            connection.setAutoCommit(true);
        }

    }
    
    public static boolean deletePackage(String packageId) throws ClassNotFoundException, SQLException {
        Connection connection = DBConnection.getConnection();
        connection.setAutoCommit(false);
        Statement statement = connection.createStatement();
        String sql = "Delete From package Where packageId  = '" + packageId + "'";
        int res = statement.executeUpdate(sql);
        return res==1;
        
    }
    

}
