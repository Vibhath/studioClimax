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
public class Settings {
    
    private String STID;
    private int beforeShootAd;

    public Settings() {
    }

    public Settings(String STID, int beforeShootAd) {
        this.STID = STID;
        this.beforeShootAd = beforeShootAd;
    }
    
    

    public String getSTID() {
        return STID;
    }

    public void setSTID(String STID) {
        this.STID = STID;
    }

    public int getBeforeShootAd() {
        return beforeShootAd;
    }

    public void setBeforeShootAd(int beforeShootAd) {
        this.beforeShootAd = beforeShootAd;
    }
    
    
    
}
