/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.studioclimax.controller;

import com.studioclimax.db.DBConnection;
import com.studioclimax.model.Customer;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

/**
 *
 * @author Vibhath
 */
public class CustomerController {

    public static ArrayList getAllCustomers() throws ClassNotFoundException, SQLException {
        Connection connection = DBConnection.getConnection();
        Statement statement = connection.createStatement();
        String SQL = "Select * From customer";
        ResultSet resultSet = statement.executeQuery(SQL);
        ArrayList customerList = new ArrayList();
        while (resultSet.next()) {

            customerList.add(resultSet.getString("customerName"));
        }

        return customerList;
    }

    public static boolean addCustomer(Customer customer) throws ClassNotFoundException, SQLException {
        Connection connection = DBConnection.getConnection();
        Statement statement = connection.createStatement();
        String SQL = "Insert Into customer Values ('" + customer.getCustomerId() + "','" + customer.getCustomerName() + "'," + customer.getContactNo1() + "," + customer.getContactNo2() + ",'" + customer.getEmail() + "', '" + customer.getWeddingLocation() + "','" + customer.getWeddingDate() + "','" + customer.getOtherDetails() + "','" + customer.getAddressLine1() + "', '" + customer.getAddressLine2() + "', '" + customer.getCity() + "','" + customer.gethComingDate() + "','" + customer.gethComingLocation() + "')";
        int res = statement.executeUpdate(SQL);
        return res == 1;
    }

    public static Customer getAllCustomerData(String orderId) throws ClassNotFoundException, SQLException {
        Connection connection = DBConnection.getConnection();
        Statement statement = connection.createStatement();
        String SQL = "Select customer.* From customer, orders Where customer.customerId = orders.customerId AND orders.orderId = '" + orderId + "' ";
        ResultSet resultSet = statement.executeQuery(SQL);
        Customer customer = new Customer();
        while (resultSet.next()) {

            customer.setCustomerId(resultSet.getString(1));
            customer.setCustomerName(resultSet.getString(2));
            customer.setContactNo1(resultSet.getInt(3));
            customer.setContactNo2(resultSet.getInt(4));
            customer.setEmail(resultSet.getString(5));
            customer.setWeddingLocation(resultSet.getString(6));
            customer.setWeddingDate(resultSet.getString(7));
            customer.setOtherDetails(resultSet.getString(8));
            customer.setAddressLine1(resultSet.getString(9));
            customer.setAddressLine2(resultSet.getString(10));
            customer.setCity(resultSet.getString(11));
            System.out.println("HcomingDate " + resultSet.getString(12));
            customer.sethComingDate(resultSet.getString(12));
            customer.sethComingLocation(resultSet.getString(13));

        }
        return customer;
    }

    public static boolean updateCustomer(Customer customer) throws ClassNotFoundException, SQLException {
        Connection connection = DBConnection.getConnection();
        Statement statement = connection.createStatement();
        String SQL = "Update customer Set customerName = '" + customer.getCustomerName() + "',contactNo1 = " + customer.getContactNo1() + ", contactNo2 = " + customer.getContactNo2() + ", email = '" + customer.getEmail() + "', weddingLocation= '" + customer.getWeddingLocation() + "',  weddingDate ='" + customer.getWeddingDate() + "', otherDetails = '" + customer.getOtherDetails() + "',  addressLine1 = '" + customer.getAddressLine1() + "',addressLine2 = '" + customer.getAddressLine2() + "', city = '" + customer.getCity() + "',  homeComingDate ='" + customer.gethComingDate() + "', homeComingLocation ='" + customer.gethComingLocation() + "' Where customerId = '" + customer.getCustomerId() + "'  ";
        int res = statement.executeUpdate(SQL);
        return res == 1;
    }

    public static ArrayList<String> getWeddingFuntionDates(int year, String month) throws ClassNotFoundException, SQLException {
        Connection connection = DBConnection.getConnection();
        Statement statement = connection.createStatement();
        String sql = "SELECT weddingDate as busyDay FROM `customer` WHERE year(weddingDate) = " + year + " and month(weddingDate) = '" + month + "' UNION SELECT homeComingDate as busyDay FROM `customer` WHERE year(homeComingDate) = " + year + " and month(homeComingDate) = '" + month + "' ";
        ResultSet res = statement.executeQuery(sql);
        ArrayList<String> weddingDateList = new ArrayList<>();
        while (res.next()) {
            String dates = res.getString(1);

            weddingDateList.add(dates);
        }

        return weddingDateList;

    }

}
