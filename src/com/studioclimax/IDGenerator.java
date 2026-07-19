/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.studioclimax;

import com.studioclimax.db.DBConnection;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.NumberFormat;


/**
 *
 * @author ADMIN
 */
public class IDGenerator {
     public static String getNextid(String prefix, String table, String coloumn) throws ClassNotFoundException, SQLException, FileNotFoundException, IOException {

        NumberFormat format = NumberFormat.getInstance();
        format.setMinimumIntegerDigits(5);
        format.setGroupingUsed(false);
        Connection conn = DBConnection.getConnection();
        
        String sql = "Select " + coloumn + " From " + table + " Order by " + coloumn + " Desc Limit 1";
        Statement stm = conn.createStatement();
        ResultSet rst = stm.executeQuery(sql);

        if (rst.next()) {

            String id = rst.getString(1);

            int index = 0;

            for (int i = 0; i < id.length(); i++) {

                char ch = id.charAt(i);

                boolean b = Character.isDigit(ch);

                if (b) {
                    index = i;
                    break;
                }

            }
            String digits = id.substring(index);
            int x = Integer.parseInt(digits);
            x++;

            String nextId = prefix + format.format(x);
            return nextId;

        } else {

            return prefix + "00001";

        }

    }
}


