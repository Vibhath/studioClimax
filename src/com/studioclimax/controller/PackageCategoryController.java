/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.studioclimax.controller;

import com.studioclimax.IDGenerator;
import com.studioclimax.db.DBConnection;
import com.studioclimax.model.PackageCategory;
import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

/**
 *
 * @author Vibhath
 */
public class PackageCategoryController {

    public static boolean addCategory(PackageCategory category) throws ClassNotFoundException, SQLException, IOException {

        Connection connection = DBConnection.getConnection();
        Statement statement = connection.createStatement();

        int res = 0;

        ArrayList<PackageCategory> categoryList = category.getCategoryList();
        for (PackageCategory c : categoryList) {

            String nextid = IDGenerator.getNextid("PC", "packagecategory", "packageCID");

            String SQL = "Insert Into packagecategory Values('" + nextid + "', '" + c.getCategoryName() + "', '" + c.getType() + "')";
            res = statement.executeUpdate(SQL);

        }

        return res == 1;

    }

    public static ArrayList<String> getCategorynames() throws ClassNotFoundException, SQLException {
        Connection connection = DBConnection.getConnection(); //String prifix
        Statement statement = connection.createStatement();
        String sql = "Select categoryName From packagecategory";
        ResultSet resultSet = statement.executeQuery(sql);
        ArrayList<String> nameList = new ArrayList<>();
        while (resultSet.next()) {
            nameList.add(resultSet.getString("categoryName"));
        }

        return nameList;
    }

    public static ArrayList<PackageCategory> getPackageCategories() throws ClassNotFoundException, SQLException {
        Connection connection = DBConnection.getConnection();
        Statement statement = connection.createStatement();
        String sql = "Select * From packagecategory";
        ResultSet resultSet = statement.executeQuery(sql);
        ArrayList<PackageCategory> nameList = new ArrayList<>();
        while (resultSet.next()) {
            PackageCategory pc = new PackageCategory(resultSet.getString("packageCID"), resultSet.getString("categoryName"), resultSet.getString("type"));
            nameList.add(pc);

        }

        return nameList;
    
    }
    
    public static ArrayList<PackageCategory> getSelectedPackageCategories(String type) throws ClassNotFoundException, SQLException {
        Connection connection = DBConnection.getConnection();
        Statement statement = connection.createStatement();
        String sql = "Select * From packagecategory Where type = '"+type+"'";
        ResultSet resultSet = statement.executeQuery(sql);
        ArrayList<PackageCategory> nameList = new ArrayList<>();
        while (resultSet.next()) {
            PackageCategory pc = new PackageCategory(resultSet.getString("packageCID"), resultSet.getString("categoryName"), resultSet.getString("type"));
            nameList.add(pc);

        }

        return nameList;
    
    }


    public static boolean updateItemCategory(PackageCategory pc) throws ClassNotFoundException, SQLException {
        Connection connection = DBConnection.getConnection();
        Statement statement = connection.createStatement();
        String sql = "Update packagecategory Set categoryName ='" + pc.getCategoryName() + "', type = '" + pc.getType() + "' Where packageCID = '" + pc.getPackageCID() + "'";
        int executeUpdate = statement.executeUpdate(sql);
        return executeUpdate == 1;
    }

    public static boolean deletePackageCategory(String id) throws ClassNotFoundException, SQLException {
        Connection connection = DBConnection.getConnection();
        Statement statement = connection.createStatement();
        String sql = "Delete From packagecategory Where packageCID = '" + id + "'";
        int executeUpdate = statement.executeUpdate(sql);
        return executeUpdate == 1;
    }

}
