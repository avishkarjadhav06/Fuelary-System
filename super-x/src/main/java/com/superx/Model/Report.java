package com.superx.Model;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Report {
    private final StringProperty id;
    private final StringProperty station;
    private final StringProperty type;
    private final StringProperty date;
    private final StringProperty status;
    private final StringProperty details;
    private final int rating;

    public Report(String id, String station, String type, 
                 String date, String status, String details, int rating) {
        this.id = new SimpleStringProperty(id);
        this.station = new SimpleStringProperty(station);
        this.type = new SimpleStringProperty(type);
        this.date = new SimpleStringProperty(date);
        this.status = new SimpleStringProperty(status);
        this.details = new SimpleStringProperty(details);
        this.rating = rating;
    }

    // Property getters
    public StringProperty idProperty() {
         return id;
    }
    public StringProperty stationProperty() {
         return station; 
    }
    public StringProperty typeProperty() { 
        return type; 
    }
    public StringProperty dateProperty() { 
        return date; 
    }
    public StringProperty statusProperty() {
         return status;
     }
    public StringProperty detailsProperty() { 
        return details;
     }

    // Regular getters
    public String getId() {
         return id.get();
     }
    public String getStation() { 
        return station.get(); 
    }
    public String getType() { 
        return type.get(); 
    }
    public String getDate() { 
        return date.get(); 
    }
    public String getStatus() {
         return status.get(); 
    }
    public String getDetails() {
         return details.get(); 
    }
    public int getRating() {
         return rating; 
    }
}