package com.superx.Model;

public class RequestDataStore {
    private static String sosType;
    private static String fuelType;
    private static String contactNumber;
    private static String contractID;
    private static String vehicleType;
    private static String status = "Pending"; // default

    public static void submitRequest(String sos, String fuel, String contact, String contract, String vehicle) {
        sosType = sos;
        fuelType = fuel;
        contactNumber = contact;
        contractID = contract;
        vehicleType = vehicle;
        status = "Pending";
    }

    public static boolean hasRequest() {
        return sosType != null;
    }

    public static String getFormattedRequest() {
        if (!hasRequest()) return "No Request Available.";
        return String.format(
            "SOS Type: %s\nFuel Type: %s\nContact: %s\nContract ID: %s\nVehicle: %s\nStatus: %s",
            sosType, fuelType, contactNumber, contractID, vehicleType, status
        );
    }

    public static void approveRequest() {
        if (hasRequest()) {
            status = "Approved";
        }
    }

    public static String getRequestStatus() {
        return status;
    }

    public static String getVehicleFuel() {
        return "Vehicle: " + vehicleType + " / Fuel: " + fuelType;
    }

    public static String getResponderContact() {
        return "+1 (555) 123-4567"; // static/dummy for now
    }

    public static String getETA() {
        return status.equals("Approved") ? "10 minutes" : "Waiting for approval...";
    }
}





