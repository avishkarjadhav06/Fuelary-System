package com.superx;

import java.util.List;
import java.util.Map;

import com.google.api.Authentication;
import com.superx.Controller.AuthDatabase;
import com.superx.Controller.FirebaseConnection;
// import com.superx.View.AboutUsPage;
import com.superx.View.LoginPage;

import javafx.application.Application;
import javafx.scene.text.Text;


public class Main {
    public static void main(String[] args) {
        FirebaseConnection.getFirestore();
        List<Map<String,Object>> data = AuthDatabase.getAllUserData();   

        for(int i = 0;i < data.size();i++){

            String email = data.get(i).get("email").toString();
            System.out.println("-------"+email);
            Text tx = new Text();
            tx.setText(email);
        }

        System.out.println("Hello Avishkar!");
        Application.launch(LoginPage.class,args);
    }

}