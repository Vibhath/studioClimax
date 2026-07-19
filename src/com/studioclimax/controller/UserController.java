/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.studioclimax.controller;

import com.studioclimax.db.DBConnection;
import com.studioclimax.model.User;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

/**
 *
 * @author Vibhath
 */
public class UserController {

    public static boolean createAdminAccount(User user) throws ClassNotFoundException, SQLException {
        Connection connection = DBConnection.getConnection();
        Statement statement = connection.createStatement();
        String sql = "Insert Into user Values ('" + user.getUserId() + "', '" + user.getUserType() + "', '" + user.getUserName() + "', '" + user.getPassword() + "', " + user.getPrivilege() + ")";
        int res = statement.executeUpdate(sql);

        return res == 1;
    }

    public static String isValidPassword(int pri,String uName) throws ClassNotFoundException, SQLException {
        Connection connection = DBConnection.getConnection();
        Statement statement = connection.createStatement();
        String sql = "Select password From user Where privilege = " + pri + " ";
        ResultSet res = statement.executeQuery(sql);
        String pw = null;
        while (res.next()) {
            pw = res.getString(1);
        }
        return pw;
    }

    public static boolean updateAdminAccount(User user) throws ClassNotFoundException, SQLException {
        Connection connection = DBConnection.getConnection();
        Statement statement = connection.createStatement();
        String sql = "Update user Set password = '" + user.getPassword() + "', userName = '" + user.getUserName() + "' Where privilege = " + user.getPrivilege() + " ";
        int res = statement.executeUpdate(sql);

        return res == 1;
    }
    
    public static String isValidPasswordUser(int pri,String uName,String password) throws ClassNotFoundException, SQLException {
        Connection connection = DBConnection.getConnection();
        Statement statement = connection.createStatement();
        String sql = "Select password From user Where privilege = " + pri + " AND userName = '"+uName+"' AND password = '"+password+"' ";
        ResultSet res = statement.executeQuery(sql);
        String pw = null;
        while (res.next()) {
            pw = res.getString(1);
        }
        return pw;
    }
    
    public static boolean updateUserAccount(User user,String pw,String un) throws ClassNotFoundException, SQLException {
        Connection connection = DBConnection.getConnection();
        Statement statement = connection.createStatement();
        String sql = "Update user Set password = '" + user.getPassword() + "', userName = '" + user.getUserName() + "' Where userName = '" + un + "' AND password = '"+pw+"' ";
        int res = statement.executeUpdate(sql);

        return res == 1;
    }
    
    /**
     * This method is used to get all user details from database.
     * 
     * @return
     * @throws ClassNotFoundException
     * @throws SQLException 
     */
    public static ArrayList<User> getAllUsers() throws ClassNotFoundException, SQLException {
        Connection connection = DBConnection.getConnection();
        Statement statement = connection.createStatement();
        String sql = "Select * From user ";
        ResultSet res = statement.executeQuery(sql);
        ArrayList<User> userList = new ArrayList<>();
        while(res.next()){
            User u = new User();
            u.setUserName(res.getString("userName"));
            u.setPassword(res.getString("password"));
            
            userList.add(u);
        }

        return userList;
    }
    
    public static boolean isAdmin(String uName,String pw) throws ClassNotFoundException, SQLException {
        Connection connection = DBConnection.getConnection();
        Statement statement = connection.createStatement();
        String sql = "Select privilege From user Where userName = '"+uName+"' AND password = '"+pw+"' ";
        ResultSet res = statement.executeQuery(sql);
        int pri = 100;
        if(res.next()){
            pri = res.getInt(1);
        }
        

        return pri==1;
    }
    
    public static User getAP() throws ClassNotFoundException, SQLException{
        Connection connection = DBConnection.getConnection();
        Statement statement = connection.createStatement();
        String sql = "Select userName,password From user Where privilege = "+1+" ";
        ResultSet res = statement.executeQuery(sql);
        User u = new User();
        while(res.next()){
            u.setUserName(res.getString("userName")); 
            u.setPassword(res.getString("password")); 
        }
        
        return u;
    }
    
    
    

}
