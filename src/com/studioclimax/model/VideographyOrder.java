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
public class VideographyOrder {
    
    private String VOID;
    private String orderId;
    private double vAmount;
    private String packageName;

    public String getPackageName() {
        return packageName;
    }

    public void setPackageName(String packageName) {
        this.packageName = packageName;
    }

    public double getvAmount() {
        return vAmount;
    }

    public void setvAmount(double vAmount) {
        this.vAmount = vAmount;
    }

    public VideographyOrder() {
    }

    public VideographyOrder(String VOID, String orderId, double vAmount, String packageName) {
        this.VOID = VOID;
        this.orderId = orderId;
        this.vAmount = vAmount;
        this.packageName = packageName;
    }

    
    public String getVOID() {
        return VOID;
    }

    public void setVOID(String VOID) {
        this.VOID = VOID;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }
    
    
    
}
