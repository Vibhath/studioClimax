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
public class Customer {

    private String customerId;
    private String customerName;
    private long contactNo1;
    private long contactNo2;
    private String email;
    private String weddingLocation;
    private String hComingLocation;
    private String weddingDate;
    private String hComingDate;
    private String otherDetails;
    private String addressLine1;
    private String addressLine2;
    private String city;

    private String person; //// only for Jasper Report... not send to the data base

    private ArrayList<Instalments> insList;

    public ArrayList<Instalments> getInsList() {
        return insList;
    }

    public void setInsList(ArrayList<Instalments> insList) {
        this.insList = insList;
    }

    public Customer() {
    }

    public Customer(String customerId, String customerName, int contactNo1, int contactNo2, String email, String weddingLocation, String weddingDate, String otherDetails, String addressLine1, String addressLine2, String city) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.contactNo1 = contactNo1;
        this.contactNo2 = contactNo2;
        this.email = email;
        this.weddingLocation = weddingLocation;
        this.weddingDate = weddingDate;
        this.otherDetails = otherDetails;
        this.addressLine1 = addressLine1;
        this.addressLine2 = addressLine2;
        this.city = city;

    }

    public String getCustomerId() {

        return customerId;

    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public long getContactNo1() {
        return contactNo1;
    }

    public void setContactNo1(long contactNo1) {
        this.contactNo1 = contactNo1;
    }

    public long getContactNo2() {
        return contactNo2;
    }

    public void setContactNo2(long contactNo2) {
        this.contactNo2 = contactNo2;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getWeddingLocation() {
        return weddingLocation;
    }

    public void setWeddingLocation(String weddingLocation) {
        this.weddingLocation = weddingLocation;
    }

    public String getWeddingDate() {
        return weddingDate;
    }

    public void setWeddingDate(String weddingDate) {
        this.weddingDate = weddingDate;
    }

    public String getOtherDetails() {
        return otherDetails;
    }

    public void setOtherDetails(String otherDetails) {
        this.otherDetails = otherDetails;
    }

    public String getAddressLine1() {
        return addressLine1;
    }

    public void setAddressLine1(String addressLine1) {
        this.addressLine1 = addressLine1;
    }

    public String getAddressLine2() {
        return addressLine2;
    }

    public void setAddressLine2(String addressLine2) {
        this.addressLine2 = addressLine2;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String gethComingLocation() {
        return hComingLocation;
    }

    public void sethComingLocation(String hComingLocation) {
        this.hComingLocation = hComingLocation;
    }

    public String gethComingDate() {
        return hComingDate;
    }

    public void sethComingDate(String hComingDate) {
        this.hComingDate = hComingDate;
    }

    public String getPerson() {
        return person;
    }

    public void setPerson(String person) {
        this.person = person;
    }

}
