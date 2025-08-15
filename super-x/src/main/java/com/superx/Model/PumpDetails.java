package com.superx.Model;

public class PumpDetails {
    private String stationName;
    private String ownerName;
    private String address;
    private String contact;
    private String fuelType;
    //private String status;
    public void setPumpName(String  stationName) {
        this.stationName = stationName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setContactNumber(String contact) {
        this.contact = contact;
    }

    public void setFuelType(String fuelType) {
        this.fuelType = fuelType;
    }

    //public void setStatus(String status) {
    //    this.status = status;
    //}
    private String licence;
    private String email;

    

    public String getLicense() {
        return licence;
    }

    public void setLicense(String licence) {
        this.licence = licence;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }


    public PumpDetails(){}

    // Constructor
    public PumpDetails(String stationName, String ownerName,String email, String address, String contact, String fuelType,String licence) {
        this.stationName = stationName;
        this.ownerName = ownerName;
        this.email=email;
        this.address = address;
        this.contact = contact;
        this.fuelType = fuelType;
        //this.status = status;
        
        this.licence=licence;
    }

    // Getters (needed for TableView binding)
    public String getPumpName() { 
        return stationName;
     }
    public String getOwnerName() {
         return ownerName;
         }
    public String getAddress() {
         return address;
         }
    public String getContactNumber() {
         return contact; 
        }
    public String getFuelType() { 
        return fuelType; 
    
    }
    // public String getStatus() { 
    //     return status;
    //  }
}

