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
public class Item {
    
    private String itemId;
    private String itemName;
    private String itemType;
    private String itemCID;
    private ArrayList<Item> itemList;

    public Item() {
    }

    public Item(String itemId, String itemName, String itemType, String itemCID) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.itemType = itemType;
        this.itemCID = itemCID;
    }
    
    

    public String getItemId() {
        return itemId;
    }

    public void setItemId(String itemId) {
        this.itemId = itemId;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getItemType() {
        return itemType;
    }

    public void setItemType(String itemType) {
        this.itemType = itemType;
    }

    public String getItemCID() {
        return itemCID;
    }

    public void setItemCID(String itemCID) {
        this.itemCID = itemCID;
    }

    public ArrayList<Item> getItemList() {
        return itemList;
    }

    public void setItemList(ArrayList<Item> itemList) {
        this.itemList = itemList;
    }
    
    
    
}
