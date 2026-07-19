/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.studioclimax.controller;

import com.studioclimax.db.DBConnection;
import com.studioclimax.model.Instalments;
import com.studioclimax.model.OrderDetail;
import com.studioclimax.model.Orders;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

/**
 *
 * @author Vibhath
 */
public class InstalmentContoller {

    public static ArrayList<Orders> GetAdvanceDetails(String orderId, String type, String table, String coloum) throws ClassNotFoundException, SQLException {

        Connection connection = DBConnection.getConnection();
        Statement statement = connection.createStatement();
        String sql = "Select sum(amount) From instalments Where orderId = '" + orderId + "' ";
        ResultSet res = statement.executeQuery(sql);
        String value = "";
        if (res.next()) {
            value = res.getString(1);

        }

        ArrayList<Orders> orderList = new ArrayList<>();
        ArrayList<OrderDetail> orderDetailList = new ArrayList<>();

        if (value == null) {

            String sql2 = "Select i.itemName, od.qty, o.advance, o.totalAmount, (o.totalAmount-o.advance) as dueAmount,i.itemId,(Select " + coloum + " From " + table + " Where orderId = '" + orderId + "'),(Select packageName From " + table + " Where orderId = '" + orderId + "') From orders o, item i, orderDetail od Where o.orderId = od.orderId AND od.itemId = i.itemId  AND o.orderId = '" + orderId + "'";
            ResultSet res2 = statement.executeQuery(sql2);

            while (res2.next()) {
                Orders orders = new Orders();

                OrderDetail od = new OrderDetail();
                od.setItemId(res2.getString(6));
                od.setOrderId(res2.getString(1)); // Item names
                od.setQty(res2.getInt(2));

                orderDetailList.add(od);
                orders.setOrderDetailList(orderDetailList);

                orders.setAdvance(res2.getDouble(3));
                orders.setTotalAmount(res2.getDouble(4));
                orders.setDiscount(res2.getDouble(5));  //Due Amount

                orders.setpAmount(res2.getDouble(7));
                orders.setTime(res2.getString(8));  /// set Package Name not Time
                orderList.add(orders);

            }

            return orderList;
        } else {
            String sql3 = "Select i.itemName, od.qty, (o.advance + " + value + "), o.totalAmount, (o.totalAmount-o.advance - " + value + ") as dueAmount,i.itemId, (Select " + coloum + " From " + table + " Where orderId = '" + orderId + "'),(Select packageName From " + table + " Where orderId = '" + orderId + "') From orders o, item i, orderDetail od Where o.orderId = od.orderId AND od.itemId = i.itemId  AND o.orderId = '" + orderId + "'";
            ResultSet res3 = statement.executeQuery(sql3);

            while (res3.next()) {
                Orders orders = new Orders();

                OrderDetail od = new OrderDetail();
                od.setItemId(res3.getString(6));
                od.setOrderId(res3.getString(1)); // Item names
                od.setQty(res3.getInt(2));

                orderDetailList.add(od);
                orders.setOrderDetailList(orderDetailList);

                orders.setAdvance(res3.getDouble(3));
                orders.setTotalAmount(res3.getDouble(4));
                orders.setDiscount(res3.getDouble(5));  //Due Amount

                orders.setpAmount(res3.getDouble(7));
                orders.setTime(res3.getString(8));  /// set Package Name not Time

                orderList.add(orders);
            }

            return orderList;
        }

    }

    public static boolean addInstalments(Instalments ins) throws ClassNotFoundException, SQLException {

        Connection connection = DBConnection.getConnection();

        Statement statement = connection.createStatement();
        String sql = "Insert Into instalments Values ('" + ins.getInsId() + "', '" + ins.getCustomerId() + "', '" + ins.getOrderId() + "', '" + ins.getPaidDate() + "', " + ins.getAmount() + ")";
        int res = statement.executeUpdate(sql);

        return res == 1;

    }
    public static boolean updateInstalments(String insId, double amount) throws ClassNotFoundException, SQLException {

        Connection connection = DBConnection.getConnection();

        Statement statement = connection.createStatement();
        String sql = "Update instalments set amount = "+amount+" Where insId = '"+insId+"'";
        int res = statement.executeUpdate(sql);

        return res == 1;

    }

    public static ArrayList<Instalments> getInsDetailInOrder(String orderId) throws ClassNotFoundException, SQLException {
        Connection connection = DBConnection.getConnection();
        Statement statement = connection.createStatement();
        String sql = "Select i.InsId, i.paidDate, c.customerName, i.amount From  instalments i, customer c Where  c.customerId = i.customerId AND i.orderId = '" + orderId + "'  ";
        ResultSet res = statement.executeQuery(sql);
        ArrayList<Instalments> insList = new ArrayList<>();
        while (res.next()) {
            Instalments i = new Instalments();
            i.setInsId(res.getString(1));
            i.setPaidDate(res.getString(2));
            i.setCustomerId(res.getString(3));
            i.setAmount(res.getDouble(4));

            insList.add(i);
        }

        return insList;
    }

    public static double GetDueAmount(String orderId) throws ClassNotFoundException, SQLException {

        Connection connection = DBConnection.getConnection();
        Statement statement = connection.createStatement();
        String sql = "Select sum(amount) From instalments Where orderId = '" + orderId + "' ";
        ResultSet res = statement.executeQuery(sql);
        String value = "";
        if (res.next()) {
            value = res.getString(1);

        }

        double dueAmount = 0;
        if (value == null) {

            String sql2 = "Select (o.totalAmount-o.advance) as dueAmount From orders o, item i, orderDetail od Where o.orderId = od.orderId AND od.itemId = i.itemId  AND o.orderId = '" + orderId + "'";
            ResultSet res2 = statement.executeQuery(sql2);

            while (res2.next()) {
                dueAmount = res2.getDouble(1);

            }

            return dueAmount;
        } else {
            String sql3 = "Select  (o.totalAmount-o.advance - " + value + ") as dueAmount From orders o, item i, orderDetail od Where o.orderId = od.orderId AND od.itemId = i.itemId  AND o.orderId = '" + orderId + "'";
            ResultSet res3 = statement.executeQuery(sql3);

            while (res3.next()) {
                dueAmount = res3.getDouble(1);
            }

            return dueAmount;
        }

    }

    

    public static  ResultSet getChartData(String startDate) throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getConnection();
        Statement statement = connection.createStatement();
        String sql = "Select iYear as Year, iMonth as Month,MONTHNAME(STR_TO_DATE(iMonth , '%m')) as MonthName, SUM(Income) as totalIncome From ( SELECT YEAR(paidDate) as iYear,MONTH(paidDate) as iMonth,SUM(amount) as Income FROM instalments WHERE paidDate > '" + startDate + "' GROUP BY iYear,iMonth UNION SELECT YEAR(date) as iYear,MONTH(date) as iMonth, SUM(advance) as Income FROM orders WHERE date > '" + startDate + "' GROUP BY iYear,iMonth) as DataSo GROUP BY iYear,iMonth,MonthName";
        System.out.println("Sql "+sql);
        ResultSet res= statement.executeQuery(sql);
                
        return res;
    }

}
