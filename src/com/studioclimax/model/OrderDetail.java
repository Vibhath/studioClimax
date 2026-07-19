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
public class OrderDetail {
    
    private String orderId;
    private String itemId;
    private int qty;
    private boolean isGave;
    
    private double pAmount;  //  only Instalments Form
    private String packageName; //only Instalments Form

    public double getpAmount() {
        return pAmount;
    }

    public void setpAmount(double pAmount) {
        this.pAmount = pAmount;
    }

    public String getPackageName() {
        return packageName;
    }

    public void setPackageName(String packageName) {
        this.packageName = packageName;
    }

    public int getQty() {
        return qty;
    }

    public void setQty(int qty) {
        this.qty = qty;
    }
    

    public OrderDetail() {
    }

    public OrderDetail(String orderId, String itemId, int qty, boolean isGave) {
        this.orderId = orderId;
        this.itemId = itemId;
        this.qty = qty;
        this.isGave = isGave;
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

    public boolean isIsGave() {
        return isGave;
    }

    public void setIsGave(boolean isGave) {
        this.isGave = isGave;
    }
    
    
    
}
