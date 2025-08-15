package com.superx.Model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class PumpRegistrationModel {
    private ObservableList<PumpDetails> registeredPumps = FXCollections.observableArrayList();

    public static class PumpDetails {
        private String stationName;
        private String ownerName;
        private String email;
        private String contact;
        private String address;
        private String license;
        private String fuelType;
       // private String status;

        

        public PumpDetails(String stationName, String ownerName, String email, 
                         String contact, String address, String license, 
                         String fuelType) {
            this.stationName = stationName;
            this.ownerName = ownerName;
            this.email = email;
            this.contact = contact;
            this.address = address;
            this.license = license;
            this.fuelType = fuelType;
           // this.status = status;
        }

        // Getters
        public String getStationName() {
             return stationName; 
        }
        public String getOwnerName() { 
            return ownerName; 
        }
        public String getEmail() {
             return email; 
        }
        public String getContact() { 
            return contact; 
        }
        public String getAddress() { 
            return address; 
        }
        public String getLicense() { 
            return license;
         }
        public String getFuelType() {
             return fuelType; 
        }
        // public String getStatus() { 
        //     return status;
        //  }

        // Setters
        public void setStationName(String stationName) {
            this.stationName = stationName;
        }
        public void setOwnerName(String ownerName) { 
            this.ownerName = ownerName;
         }
        public void setEmail(String email) { 
            this.email = email;
         }
        public void setContact(String contact) {
             this.contact = contact; 
        }
        public void setAddress(String address) { 
            this.address = address; 
        }
        public void setLicense(String license) { 
            this.license = license;
         }
        public void setFuelType(String fuelType) {
             this.fuelType = fuelType;
         }
        // public void setStatus(String status) { 
        //     this.status = status;
        //  }
    }

    public void addPumpRegistration(String stationName, String ownerName, String email, 
                                  String contact, String address, String license, 
                                  String fuelType) {
        registeredPumps.add(new PumpDetails(stationName, ownerName, email, contact, 
                                         address, license, fuelType));
    }

    public ObservableList<PumpDetails> getRegisteredPumps() {
        return registeredPumps;
    }

    public void removePumpRegistration(PumpDetails pump) {
        registeredPumps.remove(pump);
    }

    public void updatePumpRegistration(PumpDetails pump, String stationName, String ownerName, 
                                     String email, String contact, String address, 
                                     String license, String fuelType, String status) {
        pump.setStationName(stationName);
        pump.setOwnerName(ownerName);
        pump.setEmail(email);
        pump.setContact(contact);
        pump.setAddress(address);
        pump.setLicense(license);
        pump.setFuelType(fuelType);
       // pump.setStatus(status);
    }
}