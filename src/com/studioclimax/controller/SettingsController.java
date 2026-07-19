/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.studioclimax.controller;

import com.studioclimax.db.DBConnection;
import com.studioclimax.model.Settings;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 *
 * @author Vibhath
 */
public class SettingsController {
    
    public static boolean addOrUpdateRate(Settings settings) throws ClassNotFoundException, SQLException{
        Connection connection = DBConnection.getConnection();
        Statement statement = connection.createStatement();
        String sql = "Select * From settings";
        ResultSet res = statement.executeQuery(sql);
        
        String value = "";
        
        if(res.next()){
            
            value = res.getString(1);
            
        }else{
            value= null;
        }
        
        int res2=0;
        int res3=0;
        if(value==null){
            String sql2 = "Insert Into settings Values ('"+settings.getSTID()+"', "+settings.getBeforeShootAd()+")";
            res2 = statement.executeUpdate(sql2);
        }else{
            String sql3 = "Update settings Set beforeShootAd = "+settings.getBeforeShootAd()+" Where STID = '"+value+"' ";
            res3 = statement.executeUpdate(sql3);
        }
        
        if((res2==1)||(res3==1) ){
            return true;
        }else{
            return false;
        }
    }
    
    public static int getDateFixRate() throws SQLException, ClassNotFoundException{
        Connection connection = DBConnection.getConnection();
        Statement statement = connection.createStatement();
        String sql = "Select * From settings";
        ResultSet res = statement.executeQuery(sql);
        int rate =0;
        if(res.next()){
            rate = res.getInt(2);
            
        }
        return rate;
    }
    
}
