/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.studioclimax.controller;

import com.studioclimax.db.DBConnection;
import com.studioclimax.model.Customer;
import com.studioclimax.model.ExtraOrderDetail;
import com.studioclimax.model.Instalments;
import com.studioclimax.model.OrderDetail;
import com.studioclimax.model.Orders;
import com.studioclimax.model.PhotographyOrder;
import com.studioclimax.model.VideographyOrder;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

/**
 *
 * @author Vibhath
 */
public class OrderController {

    public static boolean addPhotographyOrder(Orders orders) throws ClassNotFoundException, SQLException {
        Connection connection = DBConnection.getConnection();
        connection.setAutoCommit(false);
        Statement statement = connection.createStatement();
        String sql = "Insert Into orders Values('" + orders.getOrderId() + "', '" + orders.getCustomerId() + "','" + orders.getDate() + "', '" + orders.getTime() + "', '" + orders.getType() + "', " + orders.getAdvance() + ", " + orders.getDiscount() + ", " + orders.getTotalAmount() + ", " + orders.isIsOrderClosed() + ")";

        int res1 = statement.executeUpdate(sql);

        try {
            int res2 = 0;

            if (res1 == 1) {
                PhotographyOrder po = orders.getPhotographyOrder();

                String sql2 = "Insert Into photographyorder Values ('" + po.getPOID() + "', '" + po.getOrderId() + "', " + po.getpAmount() + ", '" + po.getPackageName() + "')";
                res2 = statement.executeUpdate(sql2);

                int res3 = 0;
                if (res2 == 1) {
                    ArrayList<OrderDetail> orderDetailList = orders.getOrderDetailList();
                    for (OrderDetail od : orderDetailList) {
                        String sql3 = "Insert Into orderdetail Values ('" + od.getOrderId() + "', '" + od.getItemId() + "', " + od.getQty() + ", " + od.isIsGave() + ")";
                        res3 = statement.executeUpdate(sql3);
                    }
                } else {
                    connection.rollback();
                    return false;

                }

                if (res3 == 1) {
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

    public static boolean addVideographyOrder(Orders orders) throws ClassNotFoundException, SQLException {
        Connection connection = DBConnection.getConnection();
        connection.setAutoCommit(false);
        Statement statement = connection.createStatement();
        String sql = "Insert Into orders Values('" + orders.getOrderId() + "', '" + orders.getCustomerId() + "','" + orders.getDate() + "', '" + orders.getTime() + "', '" + orders.getType() + "', " + orders.getAdvance() + ", " + orders.getDiscount() + ", " + orders.getTotalAmount() + ", " + orders.isIsOrderClosed() + ")";

        int res1 = statement.executeUpdate(sql);

        try {
            int res2 = 0;

            if (res1 == 1) {
                VideographyOrder vo = orders.getVideographyOrder();

                String sql2 = "Insert Into videographyorder Values ('" + vo.getVOID() + "', '" + vo.getOrderId() + "', " + vo.getvAmount() + ", '" + vo.getPackageName() + "')";
                res2 = statement.executeUpdate(sql2);

                int res3 = 0;
                if (res2 == 1) {
                    ArrayList<OrderDetail> orderDetailList = orders.getOrderDetailList();
                    for (OrderDetail od : orderDetailList) {
                        String sql3 = "Insert Into orderdetail Values ('" + od.getOrderId() + "', '" + od.getItemId() + "', " + od.getQty() + ", " + od.isIsGave() + ")";
                        res3 = statement.executeUpdate(sql3);
                    }
                } else {
                    connection.rollback();
                    return false;

                }

                if (res3 == 1) {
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

    public static boolean addPhotoVideoOrder(Orders orders) throws ClassNotFoundException, SQLException {
        Connection connection = DBConnection.getConnection();
        connection.setAutoCommit(false);
        Statement statement = connection.createStatement();
        String sql = "Insert Into orders Values('" + orders.getOrderId() + "', '" + orders.getCustomerId() + "','" + orders.getDate() + "', '" + orders.getTime() + "', '" + orders.getType() + "', " + orders.getAdvance() + ", " + orders.getDiscount() + ", " + orders.getTotalAmount() + " , " + orders.isIsOrderClosed() + ")";

        int res1 = statement.executeUpdate(sql);

        try {
            int res2 = 0;

            if (res1 == 1) {
                PhotographyOrder po = orders.getPhotographyOrder();

                String sql2 = "Insert Into photographyorder Values ('" + po.getPOID() + "', '" + po.getOrderId() + "', " + po.getpAmount() + ", '" + po.getPackageName() + "')";
                res2 = statement.executeUpdate(sql2);

                int res3 = 0;
                if (res2 == 1) {
                    VideographyOrder vo = orders.getVideographyOrder();
                    String sql3 = "Insert Into videographyorder Values ('" + vo.getVOID() + "', '" + vo.getOrderId() + "', " + vo.getvAmount() + ", '" + vo.getPackageName() + "')";
                    res3 = statement.executeUpdate(sql3);

                    int res4 = 0;
                    if (res3 == 1) {
                        ArrayList<OrderDetail> orderDetailList = orders.getOrderDetailList();
                        for (OrderDetail od : orderDetailList) {

                            String sql4 = "Insert Into orderdetail Values ('" + od.getOrderId() + "', '" + od.getItemId() + "', " + od.getQty() + ", " + od.isIsGave() + ")";
                            res4 = statement.executeUpdate(sql4);
                        }
                    } else {
                        connection.rollback();
                        return false;
                    }

                    if (res4 == 1) {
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

    public static boolean addExtraOrderDetails(ArrayList<ExtraOrderDetail> eodList) throws ClassNotFoundException, SQLException {
        Connection connection = DBConnection.getConnection();
        connection.setAutoCommit(false);
        Statement statement = connection.createStatement();
        try {
            int res = 0;
            for (ExtraOrderDetail eod : eodList) {
                String sql = "Insert Into extraorderdetails Values('" + eod.getOrderId() + "', '" + eod.getItemId() + "', " + eod.getQty() + ", " + eod.getPrice() + ", " + eod.isIsGiven() + ")";
                
                res = statement.executeUpdate(sql);
            }
            if (res == 1) {
                connection.commit();
                return true;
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

    public static boolean updateExtraOrderDetails(ArrayList<ExtraOrderDetail> eodList,String orderId) throws ClassNotFoundException, SQLException {
        Connection connection = DBConnection.getConnection();
        connection.setAutoCommit(false);
        Statement statement = connection.createStatement();
        String sql1 = "Delete From extraorderdetails Where orderId = '"  +orderId+ "' ";
        int res1 = statement.executeUpdate(sql1);
        try {
            if (res1 >= 1) {
                int res2 = 0;
                for (ExtraOrderDetail eod : eodList) {
                    String sql = "Insert Into extraorderdetails Values('" + eod.getOrderId() + "', '" + eod.getItemId() + "', " + eod.getQty() + ", " + eod.getPrice() + ", " + eod.isIsGiven() + ")"; 
                    
                    res2 = statement.executeUpdate(sql);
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
    
    public static boolean deleteExtraOrderDetails(ArrayList<ExtraOrderDetail> eodList,String orderId) throws ClassNotFoundException, SQLException {
        Connection connection = DBConnection.getConnection();
        Statement statement = connection.createStatement();
        String sql1 = "Delete From extraorderdetails Where orderId = '"  +orderId+ "' ";
        int res1 = statement.executeUpdate(sql1);
        return res1>0;
    }

    public static ArrayList<Customer> getOrder() throws ClassNotFoundException, SQLException {
        Connection connection = DBConnection.getConnection();
        Statement statement = connection.createStatement();
        String sql = "Select c.customerName, o.orderId, c.contactNo1 From orders o, customer c Where c.customerId = o.customerId AND o.isOrderClosed = false ";
        ResultSet res = statement.executeQuery(sql);
        ArrayList<Customer> orderList = new ArrayList<>();
        while (res.next()) {
            Customer customer = new Customer();
            customer.setCustomerName(res.getString(1));
            customer.setCustomerId(res.getString(2)); //orderId
            customer.setContactNo1(res.getInt(3));

            orderList.add(customer);

        }

        return orderList;
    }

    public static ArrayList<Customer> getAllOrders() throws ClassNotFoundException, SQLException {
        Connection connection = DBConnection.getConnection();
        Statement statement = connection.createStatement();
        String sql = "Select c.customerName, o.orderId, c.contactNo1 From orders o, customer c Where c.customerId = o.customerId ";
        ResultSet res = statement.executeQuery(sql);
        ArrayList<Customer> orderList = new ArrayList<>();
        while (res.next()) {
            Customer customer = new Customer();
            customer.setCustomerName(res.getString(1));
            customer.setCustomerId(res.getString(2)); //orderId
            customer.setContactNo1(res.getInt(3));

            orderList.add(customer);

        }

        return orderList;
    }

    public static ArrayList<Orders> getallOrderDetailsPhotography(String orderId) throws ClassNotFoundException, SQLException {
        Connection connection = DBConnection.getConnection();
        Statement statement = connection.createStatement();
        String sql = "Select o.advance,o.discount,o.totalAmount,i.itemName,od.qty,(Select packageName From photographyorder Where orderId = '" + orderId + "'),i.itemId AS pName From orders o, orderdetail od, item i Where o.orderId = od.orderId AND od.itemId = i.itemId AND o.orderId = '" + orderId + "' ";
        ResultSet res = statement.executeQuery(sql); //(Select pAmount From photographyorder Where orderId = '"+orderId+"')
        ArrayList<Orders> orderList = new ArrayList<>();
        ArrayList<OrderDetail> orderDetailList = new ArrayList<>();

        while (res.next()) {
            Orders orders = new Orders();
            orders.setAdvance(res.getDouble(1));
            orders.setDiscount(res.getDouble(2));
            orders.setTotalAmount(res.getDouble(3));

            OrderDetail od = new OrderDetail();
            od.setItemId(res.getString(4)); // set itemNames
            od.setQty(res.getInt(5)); // set qty
            od.setOrderId(res.getString(7)); // set ItemId
            orderDetailList.add(od);
            orders.setOrderDetailList(orderDetailList);

            orders.setCustomerId(res.getString(6)); //set packageName

            orderList.add(orders);
        }

        return orderList;
    }

    public static ArrayList<ExtraOrderDetail> getExtraOrderDetails(String orderId) throws ClassNotFoundException, SQLException {
        Connection connection = DBConnection.getConnection();
        Statement statement = connection.createStatement();
        String sql = "Select i.itemName, eod.qty, eod.price,eod.itemId From item i, extraorderdetails eod Where i.itemId = eod.itemId AND orderId = '" + orderId + "' ";
        ResultSet res = statement.executeQuery(sql); //(Select pAmount From photographyorder Where orderId = '"+orderId+"')
        ArrayList<ExtraOrderDetail> eodList = new ArrayList<>();

        while (res.next()) {
            ExtraOrderDetail eod = new ExtraOrderDetail();
            eod.setItemId(res.getString(1));
            eod.setQty(res.getInt(2));
            eod.setPrice(res.getDouble(3));
            eod.setOrderId(res.getString(4));  // set Item Id
            eodList.add(eod);
        }

        return eodList;
    }

    public static boolean updatePhotographyOrder(Orders orders) throws ClassNotFoundException, SQLException {
        Connection connection = DBConnection.getConnection();
        connection.setAutoCommit(false);
        Statement statement = connection.createStatement();
        String sql = "Update orders Set date = '" + orders.getDate() + "', time = '" + orders.getTime() + "', type = '" + orders.getType() + "', advance = " + orders.getAdvance() + ", discount =" + orders.getDiscount() + ", totalAmount = " + orders.getTotalAmount() + " , isOrderClosed = " + orders.isIsOrderClosed() + " Where orderId = '" + orders.getOrderId() + "'  ";
        int res1 = statement.executeUpdate(sql);

        try {
            int res2 = 0;

            if (res1 == 1) {
                PhotographyOrder po = orders.getPhotographyOrder();

                String sql2 = "Update photographyorder Set pAmount = " + po.getpAmount() + ",  packageName ='" + po.getPackageName() + "'  Where orderId = '" + po.getOrderId() + "'";
                res2 = statement.executeUpdate(sql2);

                int res3 = 0;
                if (res2 == 1) {

                    String sql3 = "Delete From orderdetail Where orderId = '" + orders.getOrderId() + "' ";

                    res3 = statement.executeUpdate(sql3);

                    int res4 = 0;
                    if (res3 >= 1) {
                        ArrayList<OrderDetail> orderDetailList = orders.getOrderDetailList();
                        for (OrderDetail od : orderDetailList) {
                            String sql4 = "Insert Into orderdetail Values ('" + od.getOrderId() + "', '" + od.getItemId() + "', " + od.getQty() + ", " + od.isIsGave() + ")";
                            res4 = statement.executeUpdate(sql4);
                        }
                    } else {
                        connection.rollback();
                        return false;

                    }

                    if (res4 == 1) {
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

    public static ArrayList<Orders> getallOrderDetailsVideography(String orderId) throws ClassNotFoundException, SQLException {
        Connection connection = DBConnection.getConnection();
        Statement statement = connection.createStatement();
        String sql = "Select o.advance,o.discount,o.totalAmount,i.itemName,od.qty,(Select packageName From videographyorder Where orderId = '" + orderId + "') AS pName ,i.itemId  From orders o, orderdetail od, item i Where o.orderId = od.orderId AND od.itemId = i.itemId AND o.orderId = '" + orderId + "' ";
        ResultSet res = statement.executeQuery(sql); //(Select pAmount From photographyorder Where orderId = '"+orderId+"')
        ArrayList<Orders> orderList = new ArrayList<>();
        ArrayList<OrderDetail> orderDetailList = new ArrayList<>();

        while (res.next()) {
            Orders orders = new Orders();
            orders.setAdvance(res.getDouble(1));
            orders.setDiscount(res.getDouble(2));
            orders.setTotalAmount(res.getDouble(3));

            OrderDetail od = new OrderDetail();
            od.setItemId(res.getString(4)); // set itemNames
            od.setQty(res.getInt(5)); // set qty
            od.setOrderId(res.getString(7)); // set ItemId
            orderDetailList.add(od);
            orders.setOrderDetailList(orderDetailList);

            orders.setCustomerId(res.getString(6)); //set packageName

            orderList.add(orders);
        }

        return orderList;
    }

    public static boolean updateVideographyOrder(Orders orders) throws ClassNotFoundException, SQLException {
        Connection connection = DBConnection.getConnection();
        connection.setAutoCommit(false);
        Statement statement = connection.createStatement();
        String sql = "Update orders Set date = '" + orders.getDate() + "', time = '" + orders.getTime() + "', type = '" + orders.getType() + "', advance = " + orders.getAdvance() + ", discount =" + orders.getDiscount() + ", totalAmount = " + orders.getTotalAmount() + " , isOrderClosed = " + orders.isIsOrderClosed() + " Where orderId = '" + orders.getOrderId() + "'  ";
        int res1 = statement.executeUpdate(sql);

        try {
            int res2 = 0;

            if (res1 == 1) {
                VideographyOrder vo = orders.getVideographyOrder();

                String sql2 = "Update videographyorder Set vAmount = " + vo.getvAmount() + ",  packageName ='" + vo.getPackageName() + "'  Where orderId = '" + vo.getOrderId() + "'";
                res2 = statement.executeUpdate(sql2);

                int res3 = 0;
                if (res2 == 1) {

                    String sql3 = "Delete From orderdetail Where orderId = '" + orders.getOrderId() + "' ";

                    res3 = statement.executeUpdate(sql3);

                    int res4 = 0;
                    if (res3 >= 1) {
                        ArrayList<OrderDetail> orderDetailList = orders.getOrderDetailList();
                        for (OrderDetail od : orderDetailList) {
                            String sql4 = "Insert Into orderdetail Values ('" + od.getOrderId() + "', '" + od.getItemId() + "', " + od.getQty() + ", " + od.isIsGave() + ")";
                            res4 = statement.executeUpdate(sql4);
                        }
                    } else {
                        connection.rollback();
                        return false;

                    }

                    if (res4 == 1) {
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

    public static ArrayList<Orders> getallOrderDetailsPV(String orderId) throws ClassNotFoundException, SQLException {
        Connection connection = DBConnection.getConnection();
        Statement statement = connection.createStatement();
        String sql = "Select o.advance,o.discount,o.totalAmount,i.itemName,od.qty,(Select packageName From photographyorder Where orderId = '" + orderId + "') AS pName ,i.itemId, (Select pAmount From photographyorder Where orderId = '" + orderId + "') AS pAmount, (Select packageName From videographyorder Where orderId = '" + orderId + "'),(Select vAmount From videographyorder Where orderId = '" + orderId + "') From orders o, orderdetail od, item i Where o.orderId = od.orderId AND od.itemId = i.itemId AND o.orderId = '" + orderId + "' ";
        ResultSet res = statement.executeQuery(sql); //(Select pAmount From photographyorder Where orderId = '"+orderId+"')
        ArrayList<Orders> orderList = new ArrayList<>();
        ArrayList<OrderDetail> orderDetailList = new ArrayList<>();

        while (res.next()) {
            Orders orders = new Orders();
            orders.setAdvance(res.getDouble(1));
            orders.setDiscount(res.getDouble(2));
            orders.setTotalAmount(res.getDouble(3));

            OrderDetail od = new OrderDetail();
            od.setItemId(res.getString(4)); // set itemNames
            od.setQty(res.getInt(5)); // set qty
            od.setOrderId(res.getString(7)); // set ItemId
            orderDetailList.add(od);
            orders.setOrderDetailList(orderDetailList);

            orders.setCustomerId(res.getString(6)); //set packageName

            PhotographyOrder po = new PhotographyOrder();
            po.setpAmount(res.getDouble(8));

            VideographyOrder vo = new VideographyOrder();
            vo.setPackageName(res.getString(9));
            vo.setvAmount(res.getDouble(10));

            orders.setPhotographyOrder(po);
            orders.setVideographyOrder(vo);

            orderList.add(orders);
        }

        return orderList;
    }

    public static ArrayList<OrderDetail> getPhotographyItemsInOrder(String orderId) throws SQLException, ClassNotFoundException {

        Connection connection = DBConnection.getConnection();
        Statement statement = connection.createStatement();
        String SQL = "Select item.itemId, item.itemName, orderdetail.qty,(Select pAmount From photographyorder Where orderId = '" + orderId + "'),(Select packageName From photographyorder Where orderId = '" + orderId + "') From item, orderdetail Where orderdetail.itemId = item.itemId AND orderdetail.orderId = '" + orderId + "' AND item.itemType = 'Photography' ";
        ResultSet res = statement.executeQuery(SQL);
        ArrayList<OrderDetail> orderDetailList = new ArrayList<>();
        while (res.next()) {

            OrderDetail od = new OrderDetail();
            od.setOrderId(res.getString(1)); //set ItemIds....
            od.setItemId(res.getString(2)); // Set Item Names..
            od.setQty(res.getInt(3));

            od.setpAmount(res.getDouble(4));
            od.setPackageName(res.getString(5));

            orderDetailList.add(od);
        }

        return orderDetailList;

    }

    public static ArrayList<OrderDetail> getVideographyItemsInOrder(String orderId) throws SQLException, ClassNotFoundException {

        Connection connection = DBConnection.getConnection();
        Statement statement = connection.createStatement();
        String SQL = "Select item.itemId, item.itemName, orderdetail.qty,(Select vAmount From videographyorder Where orderId = '" + orderId + "'),(Select packageName From videographyorder Where orderId = '" + orderId + "') From item, orderdetail Where orderdetail.itemId = item.itemId AND orderdetail.orderId = '" + orderId + "' AND item.itemType = 'Videography' ";
        ResultSet res = statement.executeQuery(SQL);
        ArrayList<OrderDetail> orderDetailList = new ArrayList<>();
        while (res.next()) {

            OrderDetail od = new OrderDetail();
            od.setOrderId(res.getString(1)); //set ItemIds....
            od.setItemId(res.getString(2)); // Set Item Names..
            od.setQty(res.getInt(3));

            od.setpAmount(res.getDouble(4));
            od.setPackageName(res.getString(5));

            orderDetailList.add(od);
        }

        return orderDetailList;

    }

    public static boolean updatePVOrder(Orders orders) throws ClassNotFoundException, SQLException {
        Connection connection = DBConnection.getConnection();
        connection.setAutoCommit(false);
        Statement statement = connection.createStatement();
        String sql = "Update orders Set date = '" + orders.getDate() + "', time = '" + orders.getTime() + "', type = '" + orders.getType() + "', advance = " + orders.getAdvance() + ", discount =" + orders.getDiscount() + ", totalAmount = " + orders.getTotalAmount() + ", isOrderClosed = " + orders.isIsOrderClosed() + " Where orderId = '" + orders.getOrderId() + "'  ";
        System.out.println("sql "+sql);
        int res1 = statement.executeUpdate(sql);

        try {
            int res2 = 0;

            if (res1 == 1) {
                PhotographyOrder po = orders.getPhotographyOrder();

                String sql2 = "Update photographyorder Set pAmount = " + po.getpAmount() + ",  packageName ='" + po.getPackageName() + "'  Where orderId = '" + po.getOrderId() + "'";
                System.out.println("sql2 "+sql2);
                res2 = statement.executeUpdate(sql2);

                int res3 = 0;
                if (res2 == 1) {
                    VideographyOrder vo = orders.getVideographyOrder();

                    String sql3 = "Update videographyorder Set vAmount = " + vo.getvAmount() + ",  packageName ='" + vo.getPackageName() + "'  Where orderId = '" + vo.getOrderId() + "'";
                    System.out.println("sql3 "+sql3);
                    res3 = statement.executeUpdate(sql3);

                    int res4 = 0;
                    if (res3 == 1) {

                        String sql4 = "Delete From orderdetail Where orderId = '" + orders.getOrderId() + "' ";
                        System.out.println("sql4 "+sql4);
                        res4 = statement.executeUpdate(sql4);

                        int res5 = 0;
                        if (res4 >= 1) {
                            ArrayList<OrderDetail> orderDetailList = orders.getOrderDetailList();
                            for (OrderDetail od : orderDetailList) {
                                String sql5 = "Insert Into orderdetail Values ('" + od.getOrderId() + "', '" + od.getItemId() + "', " + od.getQty() + ", " + od.isIsGave() + ")";
                                System.out.println("sql5 "+sql5);
                                res5 = statement.executeUpdate(sql5);
                            }
                        } else {
                            connection.rollback();
                            return false;

                        }

                        if (res5 == 1) {
                            connection.commit();
                            return true;
                        } else {
                            connection.rollback();
                            return false;
                        }

                    } else {
                        connection.rollback();
                        return false;

                    } //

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
    ///////// new update
    public static boolean updatePhotoPlusVideo(Orders orders) throws ClassNotFoundException, SQLException {
        Connection connection = DBConnection.getConnection();
        connection.setAutoCommit(false);
        Statement statement = connection.createStatement();
        String sql = "Update orders Set date = '" + orders.getDate() + "', time = '" + orders.getTime() + "', type = '" + orders.getType() + "', advance = " + orders.getAdvance() + ", discount =" + orders.getDiscount() + ", totalAmount = " + orders.getTotalAmount() + ", isOrderClosed = " + orders.isIsOrderClosed() + " Where orderId = '" + orders.getOrderId() + "'  ";
        System.out.println("sql "+sql);
        int res1 = statement.executeUpdate(sql);

        try {
            int res2 = 0;

            if (res1 == 1) {
                PhotographyOrder po = orders.getPhotographyOrder();

                String sql2 = "Update photographyorder Set pAmount = " + po.getpAmount() + ",  packageName ='" + po.getPackageName() + "'  Where orderId = '" + po.getOrderId() + "'";
                System.out.println("sql2 "+sql2);
                res2 = statement.executeUpdate(sql2);

                int res3 = 0;
                if (res2 == 1) {
                    VideographyOrder vo = orders.getVideographyOrder();

                    String sql3 = "Insert Into videographyorder Values('"+vo.getVOID()+"', '"+vo.getOrderId()+"' " + vo.getvAmount() + ", '" + vo.getPackageName() + "') ";
                    System.out.println("sql3 "+sql3);
                    res3 = statement.executeUpdate(sql3);

                    int res4 = 0;
                    if (res3 == 1) {

                        String sql4 = "Delete From orderdetail Where orderId = '" + orders.getOrderId() + "' ";
                        System.out.println("sql4 "+sql4);
                        res4 = statement.executeUpdate(sql4);

                        int res5 = 0;
                        if (res4 >= 1) {
                            ArrayList<OrderDetail> orderDetailList = orders.getOrderDetailList();
                            for (OrderDetail od : orderDetailList) {
                                String sql5 = "Insert Into orderdetail Values ('" + od.getOrderId() + "', '" + od.getItemId() + "', " + od.getQty() + ", " + od.isIsGave() + ")";
                                System.out.println("sql5 "+sql5);
                                res5 = statement.executeUpdate(sql5);
                            }
                        } else {
                            connection.rollback();
                            return false;

                        }

                        if (res5 == 1) {
                            connection.commit();
                            return true;
                        } else {
                            connection.rollback();
                            return false;
                        }

                    } else {
                        connection.rollback();
                        return false;

                    } //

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
    ///////// new update
    public static boolean updateVideoPlusPhoto(Orders orders) throws ClassNotFoundException, SQLException {
        Connection connection = DBConnection.getConnection();
        connection.setAutoCommit(false);
        Statement statement = connection.createStatement();
        String sql = "Update orders Set date = '" + orders.getDate() + "', time = '" + orders.getTime() + "', type = '" + orders.getType() + "', advance = " + orders.getAdvance() + ", discount =" + orders.getDiscount() + ", totalAmount = " + orders.getTotalAmount() + ", isOrderClosed = " + orders.isIsOrderClosed() + " Where orderId = '" + orders.getOrderId() + "'  ";
        System.out.println("sql "+sql);
        int res1 = statement.executeUpdate(sql);

        try {
            int res2 = 0;

            if (res1 == 1) {
                PhotographyOrder po = orders.getPhotographyOrder();

                String sql2 = "Insert Into photographyorder Values ( '"+po.getPOID()+"', '"+po.getOrderId()+"', " + po.getpAmount() + ",  '" + po.getPackageName() + "')";
                System.out.println("sql2 "+sql2);
                res2 = statement.executeUpdate(sql2);

                int res3 = 0;
                if (res2 == 1) {
                    VideographyOrder vo = orders.getVideographyOrder();

                    String sql3 = "Update videographyorder Set vAmount = " + vo.getvAmount() + ",  packageName ='" + vo.getPackageName() + "'  Where orderId = '" + vo.getOrderId() + "'";
                    System.out.println("sql3 "+sql3);
                    res3 = statement.executeUpdate(sql3);

                    int res4 = 0;
                    if (res3 == 1) {

                        String sql4 = "Delete From orderdetail Where orderId = '" + orders.getOrderId() + "' ";
                        System.out.println("sql4 "+sql4);
                        res4 = statement.executeUpdate(sql4);

                        int res5 = 0;
                        if (res4 >= 1) {
                            ArrayList<OrderDetail> orderDetailList = orders.getOrderDetailList();
                            for (OrderDetail od : orderDetailList) {
                                String sql5 = "Insert Into orderdetail Values ('" + od.getOrderId() + "', '" + od.getItemId() + "', " + od.getQty() + ", " + od.isIsGave() + ")";
                                System.out.println("sql5 "+sql5);
                                res5 = statement.executeUpdate(sql5);
                            }
                        } else {
                            connection.rollback();
                            return false;

                        }

                        if (res5 == 1) {
                            connection.commit();
                            return true;
                        } else {
                            connection.rollback();
                            return false;
                        }

                    } else {
                        connection.rollback();
                        return false;

                    } //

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

    public static String CheckOrderTypeC(String orderId) throws ClassNotFoundException, SQLException {

        Connection connection = DBConnection.getConnection();
        Statement statement = connection.createStatement();
        String sql = "Select type From orders Where orderId = '" + orderId + "'";
        ResultSet res = statement.executeQuery(sql);
        String type = null;
        if (res.next()) {
            type = res.getString("type");
        }

        return type;
    }

    public static boolean setOrderClose(String orderId, boolean val) throws ClassNotFoundException, SQLException {
        Connection connection = DBConnection.getConnection();
        Statement statement = connection.createStatement();
        String sql = "Update orders Set isOrderClosed = " + val + " Where orderId = '" + orderId + "'";
        int res = statement.executeUpdate(sql);
        return res == 1;
    }

    public static boolean setFunctionDateZero(String customerId) throws ClassNotFoundException, SQLException {
        Connection connection = DBConnection.getConnection();
        Statement statement = connection.createStatement();
        String sql = "Update customer Set weddingDate = '" + null + "', homeComingDate = '" + null + "' Where customerId = '" + customerId + "'";
        int res = statement.executeUpdate(sql);
        return res == 1;
    }

    public static boolean deleteOrder(String orderId) throws ClassNotFoundException, SQLException {
        Connection connection = DBConnection.getConnection();
        Statement statement = connection.createStatement();
        String sql = "Delete from orders Where orderId = '" + orderId + "' ";
        int res = statement.executeUpdate(sql);
        return res == 1;
    }

    public static boolean deleteCustomer(String customerId) throws ClassNotFoundException, SQLException {
        Connection connection = DBConnection.getConnection();
        Statement statement = connection.createStatement();
        String sql = "delete From customer Where customerId = '" + customerId + "'";
        int res = statement.executeUpdate(sql);
        return res == 1;
    }

    public static ArrayList<Orders> getAllOrders(String type, String oneDay, String twoDay, int val, String city) throws ClassNotFoundException, SQLException {
        String sql = "";
        Connection connection = DBConnection.getConnection();
        Statement statement = connection.createStatement();
        if (val == 0) {
            if (type.equals("all")) {
                sql = "Select o.orderId,c.customerName,c.weddingDate, c.homeComingDate, o.type,o.advance,o.discount,o.totalAmount,o.isOrderClosed From orders o, customer c  Where o.customerId = c.customerId  AND c.weddingDate between '" + oneDay + "' AND '" + twoDay + "' UNION Select o.orderId,c.customerName,c.weddingDate, c.homeComingDate,o.type,o.advance,o.discount,o.totalAmount,o.isOrderClosed From orders o, customer c  Where o.customerId = c.customerId  AND c.homeComingDate between '" + oneDay + "' AND '" + twoDay + "' ";
            } else {
                sql = "Select o.orderId,c.customerName,c.weddingDate,c.homeComingDate,o.type,o.advance,o.discount,o.totalAmount,o.isOrderClosed From orders o, customer c  Where o.customerId = c.customerId AND  o.type = '" + type + "' AND c.weddingDate between '" + oneDay + "' AND '" + twoDay + "' UNION Select o.orderId,c.customerName,c.weddingDate,c.homeComingDate,o.type,o.advance,o.discount,o.totalAmount,o.isOrderClosed From orders o, customer c  Where o.customerId = c.customerId AND  o.type = '" + type + "' AND c.homeComingDate between '" + oneDay + "' AND '" + twoDay + "' ";
            }
        } else {
            if (type.equals("all")) {
                sql = "Select o.orderId,c.customerName,c.weddingDate,c.homeComingDate,o.type,o.advance,o.discount,o.totalAmount,o.isOrderClosed From orders o, customer c  Where o.customerId = c.customerId AND c.city = '" + city + "' AND c.weddingDate between '" + oneDay + "' AND '" + twoDay + "' UNION Select o.orderId,c.customerName,c.weddingDate,c.homeComingDate,o.type,o.advance,o.discount,o.totalAmount,o.isOrderClosed From orders o, customer c  Where o.customerId = c.customerId AND c.city = '" + city + "' AND c.homeComingDate between '" + oneDay + "' AND '" + twoDay + "' ";

            } else {
                sql = "Select o.orderId,c.customerName,c.weddingDate,c.homeComingDate,o.type,o.advance,o.discount,o.totalAmount,o.isOrderClosed From orders o, customer c  Where o.customerId = c.customerId AND c.city = '" + city + "' AND  o.type = '" + type + "' AND c.weddingDate between '" + oneDay + "' AND '" + twoDay + "' UNION Select o.orderId,c.customerName,c.weddingDate,c.homeComingDate,o.type,o.advance,o.discount,o.totalAmount,o.isOrderClosed From orders o, customer c  Where o.customerId = c.customerId AND c.city = '" + city + "' AND  o.type = '" + type + "' AND c.homeComingDate between '" + oneDay + "' AND '" + twoDay + "' ";
            }
        }

        ResultSet res = statement.executeQuery(sql);
        ArrayList<Orders> orderList = new ArrayList<>();
        while (res.next()) {
            Orders o = new Orders();
            o.setOrderId(res.getString(1));
            o.setCustomerId(res.getString(2));  // Set Customer Name
            o.setDate(res.getString(3));
            o.sethComingDate(res.getString(4));
            o.setType(res.getString(5));
            o.setAdvance(res.getDouble(6));
            o.setDiscount(res.getDouble(7));
            o.setTotalAmount(res.getDouble(8));
            o.setIsOrderClosed(res.getBoolean(9));

            orderList.add(o);
        }

        return orderList;
    }

    public static ArrayList<Orders> getAllOrdersByMonth(String type, int year, String month, int val, String city) throws ClassNotFoundException, SQLException {
        String sql = "";
        Connection connection = DBConnection.getConnection();
        Statement statement = connection.createStatement();
        if (val == 0) {
            if (type.equals("all")) {
                sql = "Select o.orderId,c.customerName,c.weddingDate, c.homeComingDate, o.type,o.advance,o.discount,o.totalAmount,o.isOrderClosed From orders o, customer c  Where o.customerId = c.customerId  AND  year(weddingDate) = " + year + " and month(weddingDate) = '" + month + "' UNION Select o.orderId,c.customerName,c.weddingDate, c.homeComingDate,o.type,o.advance,o.discount,o.totalAmount,o.isOrderClosed From orders o, customer c  Where o.customerId = c.customerId  AND  year(homeComingDate) = " + year + " and month(homeComingDate) = '" + month + "' ";
            } else {
                sql = "Select o.orderId,c.customerName,c.weddingDate,c.homeComingDate,o.type,o.advance,o.discount,o.totalAmount,o.isOrderClosed From orders o, customer c  Where o.customerId = c.customerId AND  o.type = '" + type + "' AND year(weddingDate) = " + year + " and month(weddingDate) = '" + month + "' UNION Select o.orderId,c.customerName,c.weddingDate,c.homeComingDate,o.type,o.advance,o.discount,o.totalAmount,o.isOrderClosed From orders o, customer c  Where o.customerId = c.customerId AND  o.type = '" + type + "' AND year(homeComingDate) = " + year + " and month(homeComingDate) = '" + month + "' ";
            }
        } else {
            if (type.equals("all")) {
                sql = "Select o.orderId,c.customerName,c.weddingDate,c.homeComingDate,o.type,o.advance,o.discount,o.totalAmount,o.isOrderClosed From orders o, customer c  Where o.customerId = c.customerId AND c.city = '" + city + "' AND year(weddingDate) = " + year + " and month(weddingDate) = '" + month + "' UNION Select o.orderId,c.customerName,c.weddingDate,c.homeComingDate,o.type,o.advance,o.discount,o.totalAmount,o.isOrderClosed From orders o, customer c  Where o.customerId = c.customerId AND c.city = '" + city + "' AND year(homeComingDate) = " + year + " and month(homeComingDate) = '" + month + "' ";

            } else {
                sql = "Select o.orderId,c.customerName,c.weddingDate,c.homeComingDate,o.type,o.advance,o.discount,o.totalAmount,o.isOrderClosed From orders o, customer c  Where o.customerId = c.customerId AND c.city = '" + city + "' AND  o.type = '" + type + "' AND year(weddingDate) = " + year + " and month(weddingDate) = '" + month + "' UNION Select o.orderId,c.customerName,c.weddingDate,c.homeComingDate,o.type,o.advance,o.discount,o.totalAmount,o.isOrderClosed From orders o, customer c  Where o.customerId = c.customerId AND c.city = '" + city + "' AND  o.type = '" + type + "' AND year(homeComingDate) = " + year + " and month(homeComingDate) = '" + month + "' ";
            }
        }

        ResultSet res = statement.executeQuery(sql);
        ArrayList<Orders> orderList = new ArrayList<>();
        while (res.next()) {
            Orders o = new Orders();
            o.setOrderId(res.getString(1));
            o.setCustomerId(res.getString(2));  // Set Customer Name
            o.setDate(res.getString(3));
            o.sethComingDate(res.getString(4));
            o.setType(res.getString(5));
            o.setAdvance(res.getDouble(6));
            o.setDiscount(res.getDouble(7));
            o.setTotalAmount(res.getDouble(8));
            o.setIsOrderClosed(res.getBoolean(9));

            orderList.add(o);
        }

        return orderList;
    }

    public static ArrayList<String> getOrderCityes() throws ClassNotFoundException, SQLException {
        Connection connection = DBConnection.getConnection();
        Statement statement = connection.createStatement();
        String sql = "Select city From customer group by city";
        ResultSet res = statement.executeQuery(sql);
        ArrayList<String> cityList = new ArrayList<>();
        while (res.next()) {
            cityList.add(res.getString(1));
        }
        return cityList;
    }

    public static ArrayList<Orders> getAllOrdersByName(String orderId) throws ClassNotFoundException, SQLException {

        Connection connection = DBConnection.getConnection();
        Statement statement = connection.createStatement();
        String sql = "Select o.orderId,c.customerName,c.weddingDate, c.homeComingDate, o.type,o.advance,o.discount,o.totalAmount,o.isOrderClosed From orders o, customer c  Where o.customerId = c.customerId  AND  o.orderId = '" + orderId + "' ";

        ResultSet res = statement.executeQuery(sql);
        ArrayList<Orders> orderList = new ArrayList<>();
        while (res.next()) {
            Orders o = new Orders();
            o.setOrderId(res.getString(1));
            o.setCustomerId(res.getString(2));  // Set Customer Name
            o.setDate(res.getString(3));
            o.sethComingDate(res.getString(4));
            o.setType(res.getString(5));
            o.setAdvance(res.getDouble(6));
            o.setDiscount(res.getDouble(7));
            o.setTotalAmount(res.getDouble(8));
            o.setIsOrderClosed(res.getBoolean(9));

            orderList.add(o);
        }

        return orderList;
    }

    public static ArrayList<Customer> getCustomerANDInsDetails(String orderId) throws ClassNotFoundException, SQLException {
        Connection connection = DBConnection.getConnection();
        Statement statement = connection.createStatement();
        String sql = "Select c.* From orders o, customer c Where o.customerId = c.customerId  AND o.orderId = '" + orderId + "'";
        ResultSet res = statement.executeQuery(sql);
        ArrayList<Customer> cusList = new ArrayList<>();

        while (res.next()) {

            Customer c = new Customer();
            c.setCustomerName(res.getString("customerName"));
            c.setAddressLine1(res.getString("addressLine1"));
            c.setAddressLine2(res.getString("addressLine2"));
            c.setContactNo1(res.getInt("contactNo1"));
            c.setContactNo2(res.getInt("contactNo2"));
            c.setEmail(res.getString("email"));
            c.setWeddingDate(res.getString("weddingDate"));
            c.setWeddingLocation(res.getString("weddingLocation"));
            c.sethComingDate(res.getString("homeComingDate"));
            c.sethComingLocation(res.getString("homeComingLocation"));
            c.setCustomerId(res.getString("customerId"));

            cusList.add(c);

        }

        return cusList;
    }

    public static ArrayList<Orders> getPendingOrders() throws ClassNotFoundException, SQLException {
        String sql = "";
        Connection connection = DBConnection.getConnection();
        Statement statement = connection.createStatement();
        sql = "Select o.orderId,c.customerName,c.weddingDate,c.homeComingDate,o.type,o.advance,o.discount,o.totalAmount,o.isOrderClosed From orders o, customer c  Where o.customerId = c.customerId AND o.isOrderClosed = false ";
        ResultSet res = statement.executeQuery(sql);
        ArrayList<Orders> orderList = new ArrayList<>();
        while (res.next()) {
            Orders o = new Orders();
            o.setOrderId(res.getString(1));
            o.setCustomerId(res.getString(2));  // Set Customer Name
            o.setDate(res.getString(3));        // set wedding Date
            o.setTime(res.getString(4));        // set homeComing Date
            o.setType(res.getString(5));
            o.setAdvance(res.getDouble(6));
            o.setDiscount(res.getDouble(7));
            o.setTotalAmount(res.getDouble(8));
            o.setIsOrderClosed(res.getBoolean(9));

            orderList.add(o);
        }

        return orderList;
    }

    public static ArrayList<Orders> getPendingNotPaidOrders() throws ClassNotFoundException, SQLException {
        String sql = "";
        Connection connection = DBConnection.getConnection();
        Statement statement = connection.createStatement();
        sql = "Select o.orderId,c.customerName,o.date,o.type,o.advance,o.discount,o.totalAmount,o.isOrderClosed From orders o, customer c  Where o.customerId = c.customerId AND o.isOrderClosed = false AND o.advance = 0 ";
        ResultSet res = statement.executeQuery(sql);
        ArrayList<Orders> orderList = new ArrayList<>();
        while (res.next()) {
            Orders o = new Orders();
            o.setOrderId(res.getString(1));
            o.setCustomerId(res.getString(2));  // Set Customer Name
            o.setDate(res.getString(3));
            o.setType(res.getString(4));
            o.setAdvance(res.getDouble(5));
            o.setDiscount(res.getDouble(6));
            o.setTotalAmount(res.getDouble(7));
            o.setIsOrderClosed(res.getBoolean(8));

            orderList.add(o);
        }

        return orderList;
    }

    public static ArrayList<Orders> getSelectedWeddingDates(String date) throws ClassNotFoundException, SQLException {
        String sql = "";
        Connection connection = DBConnection.getConnection();
        Statement statement = connection.createStatement();
        sql = "Select o.orderId,c.customerName,o.date,o.type,o.advance,o.discount,o.totalAmount,o.isOrderClosed From orders o, customer c  Where o.customerId = c.customerId AND c.weddingDate = '" + date + "' ";
        ResultSet res = statement.executeQuery(sql);
        ArrayList<Orders> orderList = new ArrayList<>();
        while (res.next()) {
            Orders o = new Orders();
            o.setOrderId(res.getString(1));
            o.setCustomerId(res.getString(2));  // Set Customer Name
            o.setDate(res.getString(3));
            o.setType(res.getString(4));
            o.setAdvance(res.getDouble(5));
            o.setDiscount(res.getDouble(6));
            o.setTotalAmount(res.getDouble(7));
            o.setIsOrderClosed(res.getBoolean(8));

            orderList.add(o);
        }

        return orderList;
    }

    public static ArrayList<Orders> getSelectedHCDates(String date) throws ClassNotFoundException, SQLException {
        String sql = "";
        Connection connection = DBConnection.getConnection();
        Statement statement = connection.createStatement();
        sql = "Select o.orderId,c.customerName,o.date,o.type,o.advance,o.discount,o.totalAmount,o.isOrderClosed From orders o, customer c  Where o.customerId = c.customerId AND c.homeComingDate = '" + date + "' ";

        ResultSet res = statement.executeQuery(sql);
        ArrayList<Orders> orderList = new ArrayList<>();
        while (res.next()) {
            Orders o = new Orders();
            o.setOrderId(res.getString(1));
            o.setCustomerId(res.getString(2));  // Set Customer Name
            o.setDate(res.getString(3));
            o.setType(res.getString(4));
            o.setAdvance(res.getDouble(5));
            o.setDiscount(res.getDouble(6));
            o.setTotalAmount(res.getDouble(7));
            o.setIsOrderClosed(res.getBoolean(8));

            orderList.add(o);
        }

        return orderList;
    }
}
