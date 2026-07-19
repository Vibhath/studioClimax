/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.studioclimax.controller;

import com.studioclimax.IDGenerator;
import com.studioclimax.db.DBConnection;
import com.studioclimax.model.Item;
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
public class ItemController {

    public static boolean addItems(Item item) throws ClassNotFoundException, SQLException, IOException {

        Connection connection = DBConnection.getConnection();
        Statement statement = connection.createStatement();

        int res = 0;

        ArrayList<Item> itemList = item.getItemList();
        for (Item i : itemList) {

            String nextid = IDGenerator.getNextid("I", "item", "itemId");

            String SQL = "Insert Into item Values('" + nextid + "', '" + i.getItemName() + "', '" + i.getItemType() + "', '" + i.getItemCID() + "')";
            res = statement.executeUpdate(SQL);

        }

        return res == 1;

    }

    public static ArrayList<Item> getAllItems(String itemCategoryId) throws ClassNotFoundException, SQLException {
        Connection connection = DBConnection.getConnection();
        Statement statement = connection.createStatement();
        String sql = "Select * From Item Where itemCID = '"+itemCategoryId+"'";
        ResultSet resultSet = statement.executeQuery(sql);
        ArrayList<Item> itemList = new ArrayList<>();
        while (resultSet.next()) {
            Item item = new Item(resultSet.getString("itemId"), resultSet.getString("itemName"), resultSet.getString("itemType"), resultSet.getString("itemCID"));
            itemList.add(item);
        }

        return itemList;
    }

    public static boolean updateItems(Item item) throws ClassNotFoundException, SQLException {
        Connection connection = DBConnection.getConnection();
        Statement statement = connection.createStatement();
        String sql = "Update item Set itemName = '"+item.getItemName()+"' Where itemId = '"+item.getItemId()+"'";
        int isUpdate = statement.executeUpdate(sql);
        return isUpdate==1;
    }
    
    public static boolean deleteItem(String id) throws ClassNotFoundException, SQLException{
        Connection connection = DBConnection.getConnection();
        Statement statement = connection.createStatement();
        String sql = "Delete From item Where itemId = '" + id + "'";
        int executeUpdate = statement.executeUpdate(sql);
        return executeUpdate == 1;
    }
    
    public static ArrayList<Item> getSelectedItemNames(String itemCategoryId) throws ClassNotFoundException, SQLException {
        Connection connection = DBConnection.getConnection();
        Statement statement = connection.createStatement();
        String sql = "Select * From Item Where itemCID = '"+itemCategoryId+"'";
        ResultSet resultSet = statement.executeQuery(sql);
        ArrayList<Item> itemList = new ArrayList<>();
        while (resultSet.next()) {
            Item item= new Item();
            item.setItemId(resultSet.getString("itemId"));
            item.setItemName(resultSet.getString("itemName"));
            
            itemList.add(item);
        }

        return itemList;
    }

}
