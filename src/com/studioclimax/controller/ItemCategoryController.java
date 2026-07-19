/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.studioclimax.controller;

import com.studioclimax.IDGenerator;
import com.studioclimax.db.DBConnection;
import com.studioclimax.model.ItemCategory;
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
public class ItemCategoryController {

    public static boolean addItemCategory(ItemCategory category) throws ClassNotFoundException, SQLException, IOException {

        Connection connection = DBConnection.getConnection();
        Statement statement = connection.createStatement();

        int res = 0;

        ArrayList<ItemCategory> categoryList = category.getCategoryList();
        for (ItemCategory c : categoryList) {

            String nextid = IDGenerator.getNextid("IC", "itemcategory", "itemCID");

            String SQL = "Insert Into itemcategory Values('" + nextid + "', '" + c.getItemCName() + "', '"+c.getType()+"')";
            res = statement.executeUpdate(SQL);

        }

        return res == 1;

    }

    public static ArrayList<String> getItemCategorynames() throws ClassNotFoundException, SQLException {
        Connection connection = DBConnection.getConnection(); //String prifix
        Statement statement = connection.createStatement();
        String sql = "Select itemCName From itemcategory";
        ResultSet resultSet = statement.executeQuery(sql);
        ArrayList<String> nameList = new ArrayList<>();
        while (resultSet.next()) {
            nameList.add(resultSet.getString("itemCName"));

        }

        return nameList;
    }

    public static ArrayList<ItemCategory> getItemCategories() throws ClassNotFoundException, SQLException {
        Connection connection = DBConnection.getConnection(); //String prifix
        Statement statement = connection.createStatement();
        String sql = "Select * From itemcategory";
        ResultSet resultSet = statement.executeQuery(sql);
        ArrayList<ItemCategory> nameList = new ArrayList<>();
        while (resultSet.next()) {
            ItemCategory ic = new ItemCategory(resultSet.getString("itemCID"), resultSet.getString("itemCName"),resultSet.getString("type"));
            nameList.add(ic);

        }

        return nameList;
    }

    public static boolean updateItemCategory(ItemCategory ic) throws ClassNotFoundException, SQLException {
        Connection connection = DBConnection.getConnection();
        Statement statement = connection.createStatement();
        String sql = "Update itemcategory Set itemCName ='" + ic.getItemCName() + "', type = '"+ic.getType()+"' Where itemCID = '" + ic.getItemCID() + "'";
        int executeUpdate = statement.executeUpdate(sql);
        return executeUpdate == 1;
    }

    public static boolean deleteItemCategory(String id) throws ClassNotFoundException, SQLException {
        Connection connection = DBConnection.getConnection();
        Statement statement = connection.createStatement();
        String sql = "Delete From itemcategory Where itemCID = '" + id + "'";
        int executeUpdate = statement.executeUpdate(sql);
        return executeUpdate == 1;
    }
    
    
    public static ArrayList<ItemCategory> getSelectedItemCategories(String type) throws ClassNotFoundException, SQLException {
        Connection connection = DBConnection.getConnection(); //String prifix
        Statement statement = connection.createStatement();
        String sql = "Select * From itemcategory Where type = '"+type+"' OR type = 'All' ";
        ResultSet resultSet = statement.executeQuery(sql);
        ArrayList<ItemCategory> nameList = new ArrayList<>();
        while (resultSet.next()) {
            ItemCategory ic = new ItemCategory(resultSet.getString("itemCID"), resultSet.getString("itemCName"),resultSet.getString("type"));
            nameList.add(ic);

        }

        return nameList;
    }
    public static ArrayList<ItemCategory> getAllItemCategories() throws ClassNotFoundException, SQLException {
        Connection connection = DBConnection.getConnection(); //String prifix
        Statement statement = connection.createStatement();
        String sql = "Select * From itemcategory";
        ResultSet resultSet = statement.executeQuery(sql);
        ArrayList<ItemCategory> nameList = new ArrayList<>();
        while (resultSet.next()) {
            ItemCategory ic = new ItemCategory(resultSet.getString("itemCID"), resultSet.getString("itemCName"),resultSet.getString("type"));
            nameList.add(ic);

        }

        return nameList;
    }
//    public static String getSelectedItemType(String itemCID) throws ClassNotFoundException, SQLException {
//        Connection connection = DBConnection.getConnection(); //String prifix
//        Statement statement = connection.createStatement();
//        String sql = "Select type From itemcategory Where itemCID = '"+itemCID+"' ";
//        ResultSet resultSet = statement.executeQuery(sql);
//        String id = null;
//        if (resultSet.next()) {
//            id = resultSet.getString(1);
//           
//        }
//
//        return id;
//    }

}
