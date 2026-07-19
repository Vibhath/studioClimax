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
public class PackageCategory {
    
    private String packageCID;
    private String categoryName;
    private String type;
    private ArrayList<PackageCategory> categoryList;

    public PackageCategory() {
    }

    public PackageCategory(String packageCID, String categoryName, ArrayList<PackageCategory> categoryList) {
        this.packageCID = packageCID;
        this.categoryName = categoryName;
        this.categoryList = categoryList;
    }

    public PackageCategory(String packageCID, String categoryName) {
        this.packageCID = packageCID;
        this.categoryName = categoryName;
    }

    public PackageCategory(String packageCID, String categoryName, String type) {
        this.packageCID = packageCID;
        this.categoryName = categoryName;
        this.type = type;
    }

   
    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public ArrayList<PackageCategory> getCategoryList() {
        return categoryList;
    }

    public void setCategoryList(ArrayList<PackageCategory> categoryList) {
        this.categoryList = categoryList;
    }

    public String getPackageCID() {
        return packageCID;
    }

    public void setPackageCID(String packageCID) {
        this.packageCID = packageCID;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
    
    
    
}
