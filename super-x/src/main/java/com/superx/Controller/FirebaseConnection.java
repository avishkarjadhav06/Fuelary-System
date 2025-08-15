package com.superx.Controller;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.firestore.Firestore;

import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.cloud.FirestoreClient;

import java.io.FileInputStream;

public class FirebaseConnection {

    static{
        initializeFirebase();
    }
    public static void initializeFirebase(){
        try{
            FileInputStream serviceAccount =new FileInputStream("C:\\Users\\admin\\Desktop\\Fuelary\\super-x\\src\\main\\resources\\fuelaryprivatekey.json");

            FirebaseOptions options = new FirebaseOptions.Builder()
            .setCredentials(GoogleCredentials.fromStream(serviceAccount))
            .build();
            if (FirebaseApp.getApps().isEmpty()) {
                FirebaseApp.initializeApp(options);
                System.out.println("Firebase Connected Successfully");
            }
            
        }catch(Exception e){
            System.out.println("Failed to initialize Firebase"+e.getMessage());
            e.printStackTrace();
        }
    }
    public static Firestore getFirestore() {
        return FirestoreClient.getFirestore();
    }
}
