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
public class ItemCategory {
    
    private String itemCID;
    private String itemCName;
    private String type;
    private ArrayList<ItemCategory> categoryList;

    public ItemCategory() {
    }

    public ItemCategory(String itemCID, String itemCName) {
        this.itemCID = itemCID;
        this.itemCName = itemCName;
    }

    public ItemCategory(String itemCID, String itemCName, String type) {
        this.itemCID = itemCID;
        this.itemCName = itemCName;
        this.type = type;
    }
    
    

    public ItemCategory(String itemCID, String itemCName, ArrayList<ItemCategory> categoryList) {
        this.itemCID = itemCID;
        this.itemCName = itemCName;
        this.categoryList = categoryList;
    }
    
    

    public String getItemCID() {
        return itemCID;
    }

    public void setItemCID(String itemCID) {
        this.itemCID = itemCID;
    }

    public String getItemCName() {
        return itemCName;
    }

    public void setItemCName(String itemCName) {
        this.itemCName = itemCName;
    }

    public ArrayList<ItemCategory> getCategoryList() {
        return categoryList;
    }

    public void setCategoryList(ArrayList<ItemCategory> categoryList) {
        this.categoryList = categoryList;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
    
    
    
}
