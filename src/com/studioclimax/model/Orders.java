/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.studioclimax.model;

import java.util.ArrayList;

/**
 *
 * @author Vibhath
 */
public class Orders {
    
    private String orderId;
    private String customerId;
    private String date;
    private String hComingDate;
    private String time;
    private String type;
    private double advance;
    private double discount;
    private double totalAmount;
    private boolean isOrderClosed;
    
    private double pAmount; /// for Instalment Form

    public double getpAmount() {
        return pAmount;
    }

    public void setpAmount(double pAmount) {
        this.pAmount = pAmount;
    }

    public boolean isIsOrderClosed() {
        return isOrderClosed;
    }

    public void setIsOrderClosed(boolean isOrderClosed) {
        this.isOrderClosed = isOrderClosed;
    }
    
    
    private PhotographyOrder photographyOrder;
    private VideographyOrder videographyOrder;
    
    private ArrayList<OrderDetail> orderDetailList;

    public Orders() {
    }

    public Orders(String orderId, String customerId, String date, String time, String type, double advance, double discount, double totalAmount, PhotographyOrder photographyOrder, VideographyOrder videographyOrder, ArrayList<OrderDetail> orderDetailList) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.date = date;
        this.time = time;
        this.type = type;
        this.advance = advance;
        this.discount = discount;
        this.totalAmount = totalAmount;
        this.photographyOrder = photographyOrder;
        this.videographyOrder = videographyOrder;
        this.orderDetailList = orderDetailList;
    }

    
    
    

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public double getAdvance() {
        return advance;
    }

    public void setAdvance(double advance) {
        this.advance = advance;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public PhotographyOrder getPhotographyOrder() {
        return photographyOrder;
    }

    public void setPhotographyOrder(PhotographyOrder photographyOrder) {
        this.photographyOrder = photographyOrder;
    }

    public ArrayList<OrderDetail> getOrderDetailList() {
        return orderDetailList;
    }

    public void setOrderDetailList(ArrayList<OrderDetail> orderDetailList) {
        this.orderDetailList = orderDetailList;
    }

    public VideographyOrder getVideographyOrder() {
        return videographyOrder;
    }

    public void setVideographyOrder(VideographyOrder videographyOrder) {
        this.videographyOrder = videographyOrder;
    }

    public String gethComingDate() {
        return hComingDate;
    }

    public void sethComingDate(String hComingDate) {
        this.hComingDate = hComingDate;
    }

   
    
    
    
}
