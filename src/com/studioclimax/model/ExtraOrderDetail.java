/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.studioclimax.model;

/**
 *
 * @author Vibhath
 */
public class ExtraOrderDetail {
    
    private String orderId;
    private String itemId;
    private int qty;
    private double price;
    private boolean isGiven;

    public ExtraOrderDetail() {
    }

    public ExtraOrderDetail(String orderId, String itemId, int qty, double price, boolean isGiven) {
        this.orderId = orderId;
        this.itemId = itemId;
        this.qty = qty;
        this.price = price;
        this.isGiven = isGiven;
    }
    
    

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getItemId() {
        return itemId;
    }

    public void setItemId(String itemId) {
        this.itemId = itemId;
    }

    public int getQty() {
        return qty;
    }

    public void setQty(int qty) {
        this.qty = qty;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public boolean isIsGiven() {
        return isGiven;
    }

    public void setIsGiven(boolean isGiven) {
        this.isGiven = isGiven;
    }
    
    
    
}
