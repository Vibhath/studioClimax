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
public class User {
    
    private String userId;
    private String userType;
    private String userName;
    private String password;
    private int privilege;

    public User() {
    }

    public User(String userId, String userType, String userName, String password, int privilege) {
        this.userId = userId;
        this.userType = userType;
        this.userName = userName;
        this.password = password;
        this.privilege = privilege;
    }

    

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    
    
    public String getUserType() {
        return userType;
    }

    public void setUserType(String userType) {
        this.userType = userType;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public int getPrivilege() {
        return privilege;
    }

    public void setPrivilege(int privilege) {
        this.privilege = privilege;
    }
    
    
    
}
