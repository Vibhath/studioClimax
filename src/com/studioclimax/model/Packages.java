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
public class Packages {
    
    private String packageId;
    private String packageName;
    private String packageCategory;
    private double price;
    private String packageCID;
    private ArrayList<PackageDetail> packageDetailList;

    public ArrayList<PackageDetail> getPackageDetailList() {
        return packageDetailList;
    }

    public void setPackageDetailList(ArrayList<PackageDetail> packageDetailList) {
        this.packageDetailList = packageDetailList;
    }

    public Packages() {
    }

    public Packages(String packageId, String packageName, String packageCategory, double price, String packageCID) {
        this.packageId = packageId;
        this.packageName = packageName;
        this.packageCategory = packageCategory;
        this.price = price;
        this.packageCID = packageCID;
    }
    
    

    public String getPackageId() {
        return packageId;
    }

    public void setPackageId(String packageId) {
        this.packageId = packageId;
    }

    public String getPackageName() {
        return packageName;
    }

    public void setPackageName(String packageName) {
        this.packageName = packageName;
    }

    public String getPackageCategory() {
        return packageCategory;
    }

    public void setPackageCategory(String packageCategory) {
        this.packageCategory = packageCategory;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getPackageCID() {
        return packageCID;
    }

    public void setPackageCID(String packageCID) {
        this.packageCID = packageCID;
    }
    
    
    
}
