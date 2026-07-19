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
public class Instalments {
    
    private String insId;
    private String customerId;
    private String orderId;
    private String paidDate;
    private double amount;

    public Instalments() {
    }

    public Instalments(String insId, String customerId, String orderId, String paidDate, double amount) {
        this.insId = insId;
        this.customerId = customerId;
        this.orderId = orderId;
        this.paidDate = paidDate;
        this.amount = amount;
    }
    
    

    public String getInsId() {
        return insId;
    }

    public void setInsId(String insId) {
        this.insId = insId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getPaidDate() {
        return paidDate;
    }

    public void setPaidDate(String paidDate) {
        this.paidDate = paidDate;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }
    
    
    
}
