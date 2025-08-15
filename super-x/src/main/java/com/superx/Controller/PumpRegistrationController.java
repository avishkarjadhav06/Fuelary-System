package com.superx.Controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import com.google.firebase.cloud.FirestoreClient;
import com.superx.Model.PumpDetails;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class PumpRegistrationController {

    static Firestore db = FirestoreClient.getFirestore();
    static final String PumpCollectionName = "PumpRegistrationlogin";

    public static void addPumpdetailstofirebase(PumpDetails obj) {

        Map<String, Object> PumpData = new HashMap<>();
        PumpData.put("stationName", obj.getPumpName());
        PumpData.put("ownerName", obj.getOwnerName());
        PumpData.put("email", obj.getEmail());
        PumpData.put("contact", obj.getContactNumber());
        PumpData.put("address", obj.getAddress());
        PumpData.put("licence", obj.getLicense());
        PumpData.put("fuelType", obj.getFuelType());
        //PumpData.put("status", obj.getStatus());

        try {
            db.collection(PumpCollectionName).document(obj.getEmail()).set(PumpData);
            System.out.println("Data Added");
        } catch (Exception e) {
            // TODO: handle exception
        }

    }
    public static List<Map<String, Object>> getAllPumpData() {

        List<Map<String, Object>> data = new ArrayList<>();

        try {
            // Query Firestore where type is user
            ApiFuture<QuerySnapshot> docRef = db.collection("PumpRegistrationlogin").get();
            List<QueryDocumentSnapshot> docs = docRef.get().getDocuments();

            for (QueryDocumentSnapshot doc : docs) {
                Map<String, Object> PumpData = new HashMap<>();

                String pumpname = doc.getString("stationName");
                String ownername = doc.getString("ownerName");
                String email=doc.getString("email");
                String  address= doc.getString("address");
                String  contact= doc.getString("contact");
                String  fuelType= doc.getString("fuelType");
                //String  status= doc.getString("status");
                String li=doc.getString("licence");                
                
                PumpData.put("stationName", pumpname);
                PumpData.put("ownerName", ownername);
                PumpData.put("email", email);
                PumpData.put("address", address);
                PumpData.put("contact", contact);
                PumpData.put("fuelType", fuelType);
                //PumpData.put("status", status);
                PumpData.put("licence", li);

                data.add(PumpData);
            }

        } catch (Exception e) {
            System.out.println("Exception in fetching user data: " + e.getMessage());
        }

        return data;
    }

    public static ObservableList<PumpDetails> fetchPumpDetailsFromFirestore() {
    ObservableList<PumpDetails> pumpList = FXCollections.observableArrayList();

    List<Map<String, Object>> rawData = getAllPumpData(); 

    for (Map<String, Object> map : rawData) {
        String name = (String) map.get("stationName");
        String owner = (String) map.get("ownerName");
        String email=(String) map.get("email");
        String address = (String) map.get("address");
        String contact = (String) map.get("contact");
        String fuel = (String) map.get("fuelType");
        //String status = (String) map.get("status");
        String li=(String)map.get("licence");

        pumpList.add(new PumpDetails(name, owner,email, address, contact, fuel,li));
    }

    return pumpList;
}

    
   

    
}