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
public class PhotographyOrder {
    
    private String POID;
    private String orderId;
    private double pAmount;
    private String packageName;

    public String getPackageName() {
        return packageName;
    }

    public void setPackageName(String packageName) {
        this.packageName = packageName;
    }

    public double getpAmount() {
        return pAmount;
    }

    public void setpAmount(double pAmount) {
        this.pAmount = pAmount;
    }

    public PhotographyOrder() {
    }

    public PhotographyOrder(String POID, String orderId, double pAmount, String packageName) {
        this.POID = POID;
        this.orderId = orderId;
        this.pAmount = pAmount;
        this.packageName = packageName;
    }
    
    public String getPOID() {
        return POID;
    }

    public void setPOID(String POID) {
        this.POID = POID;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }
    
    
    
}
