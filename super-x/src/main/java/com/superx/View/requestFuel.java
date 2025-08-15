package com.superx.View;

import com.superx.Model.RequestDataStore;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class requestFuel {

    Scene statusScene, dashScene, SOSPageScene, cngScene, newsScene, settingsScene;
    Stage statusStage;

    public void setStatusScene(Scene scene) {
        this.statusScene = scene;
    }

    public void setStatusStage(Stage stage) {
        this.statusStage = stage;
    }

    public Parent createScreen() {
        // Sidebar
        VBox sidebar = new VBox(30);  // Increased spacing
        sidebar.setPadding(new Insets(40));  // Increased padding
        sidebar.setPrefWidth(260);  // Wider sidebar
        sidebar.setStyle("-fx-background-color: linear-gradient(to bottom, #04183d, #0a2a6a);");

        Label logo = new Label("Fuelary");
        logo.setFont(Font.font(24));  // Larger font
        logo.setTextFill(Color.WHITE);

        Button dashboard = new Button("Dashboard");
        Button pumpBtn = new Button("CNG Pump Station");
        Button newsBtn = new Button("News");
        Button sosBtn = new Button("Emergency/SOS");
        Button settingsBtn = new Button("Settings");
        Button statusBtn = new Button("SOS Request Status");
        //statusBtn.setStyle("-fx-background-color: #FF5E5E; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 16px;");  // Larger font

        // Style all buttons
        String textStyle = "-fx-background-color: transparent; -fx-text-fill: white; -fx-font-size: 18px;  -fx-alignment: CENTER_LEFT;";

        for (Button btn : new Button[]{dashboard, pumpBtn, newsBtn, sosBtn, settingsBtn, statusBtn}) {
            btn.setStyle(textStyle);
            btn.setMaxWidth(Double.MAX_VALUE);
            btn.setPrefHeight(40);
        }


        dashboard.setOnMouseClicked(e -> {
            goToDashPage();
            statusStage.setScene(dashScene);
        });

        pumpBtn.setOnAction(e -> {
            goToGreenstn();
            statusStage.setScene(cngScene);
        });

        newsBtn.setOnAction(e -> {
            goToNewsPage();
            statusStage.setScene(newsScene);
        });

        sosBtn.setOnAction(e -> {
            goToSOSPage();
            statusStage.setScene(SOSPageScene);
        });

        settingsBtn.setOnAction(e -> {
            goTosettings();
            statusStage.setScene(settingsScene);
        });

        sidebar.getChildren().addAll(logo, dashboard, statusBtn, pumpBtn, newsBtn, sosBtn, settingsBtn);

        // Main content
        VBox content = new VBox(30);  // Increased spacing
        content.setPadding(new Insets(40));  // Increased padding

        Text title = new Text("🚨 SOS Request Status");
        title.setFont(Font.font("Arial", 32));  // Larger font
        title.setFill(Color.DARKSLATEGRAY);

        // Status Section
        VBox statusBox = new VBox(15);  // Increased spacing
        statusBox.setPadding(new Insets(30));  // Increased padding
        statusBox.setStyle("-fx-background-color: #F5F5F5; -fx-background-radius: 15;");  // Larger radius
        statusBox.setAlignment(Pos.TOP_LEFT);

        Label statusLabel = new Label("STATUS");
        statusLabel.setFont(Font.font("Arial", 20));  // Larger font

        Label requestStatusLabel = new Label("Status: " + RequestDataStore.getRequestStatus());
        requestStatusLabel.setFont(Font.font("Arial", 18));  // Larger font
        requestStatusLabel.setTextFill(Color.BLUE);

        Button refreshStatusBtn = new Button("Refresh Status");
        refreshStatusBtn.setFont(Font.font("Arial", 16));  // Larger font
        refreshStatusBtn.setPrefHeight(40);  // Taller button
        refreshStatusBtn.setPrefWidth(200);  // Wider button
        refreshStatusBtn.setOnAction(e -> {
            requestStatusLabel.setText("Status: " + RequestDataStore.getRequestStatus());
        });

        statusBox.getChildren().addAll(statusLabel, requestStatusLabel, refreshStatusBtn);

        // Info Box
        VBox infoBox = new VBox(15);  // Increased spacing
        infoBox.setPadding(new Insets(30));  // Increased padding
        infoBox.setStyle("-fx-background-color: #FFFFFF; -fx-background-radius: 15; -fx-border-color: #DDDDDD;");  // Larger radius
        infoBox.setAlignment(Pos.CENTER_LEFT);

        Label vehicleFuel = new Label(RequestDataStore.getVehicleFuel());
        vehicleFuel.setFont(Font.font("Arial", 18));  // Larger font

        Label eta = new Label("Estimated Arrival: " + RequestDataStore.getETA());
        eta.setFont(Font.font("Arial", 18));  // Larger font

        Label contact = new Label("Responder: " + RequestDataStore.getResponderContact());
        contact.setFont(Font.font("Arial", 18));  // Larger font

        Button cancelButton = new Button("Cancel Request");
        cancelButton.setFont(Font.font("Arial", 16));  // Larger font
        cancelButton.setStyle("-fx-background-color: #FF4D4F; -fx-text-fill: white; -fx-pref-width: 200; -fx-pref-height: 40;");  // Larger dimensions

        infoBox.getChildren().addAll(vehicleFuel, eta, contact, cancelButton);

        VBox mainBox = new VBox(40, title, statusBox, infoBox);  // Increased spacing
        mainBox.setPadding(new Insets(50, 40, 40, 40));  // More padding
        mainBox.setAlignment(Pos.TOP_CENTER);

        HBox root = new HBox(sidebar, mainBox);
        return root;
    }

    private void goTosettings() {
        SettingsPage settingsPage = new SettingsPage();
        settingsPage.setSettingsStage(statusStage);
        settingsScene = new Scene(settingsPage.createScreen(this::goback), 1540, 790);  // Updated size
        settingsPage.setSettingsScene(settingsScene);
    }

    private void goToSOSPage() {
        SOSPage sosPage = new SOSPage();
        sosPage.setSOSPageStage(statusStage);
        SOSPageScene = new Scene(sosPage.createScreen(this::goback), 1540, 790);  // Updated size
        sosPage.setSOSPageScene(SOSPageScene);
    }

    private void goToNewsPage() {
        NewsPage newsPage = new NewsPage();
        newsPage.setNewsStage(statusStage);
        newsScene = new Scene(newsPage.createScreen(this::goback), 1540, 790);  // Updated size
        newsPage.setNewsScene(newsScene);
    }

    private void goToGreenstn() {
        Greenstn greenstn = new Greenstn();
        greenstn.setCngStage(statusStage);
        cngScene = new Scene(greenstn.createScreen(), 1540, 790);  // Updated size
        greenstn.setCngScene(cngScene);
    }

    private void goToDashPage() {
        Dashboard dashboard = new Dashboard();
        dashboard.setDashStage(statusStage);
        dashScene = new Scene(dashboard.createSceneHBox(this::goback), 1540, 790);  // Updated size
        dashboard.setDashScene(dashScene);
    }

    private void goback() {
        // Implement return navigation logic if needed
    }
}
























// package com.superx.View;

// import com.superx.Model.RequestDataStore;
// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.Parent;
// import javafx.scene.Scene;
// import javafx.scene.control.*;
// import javafx.scene.layout.*;
// import javafx.scene.paint.Color;
// import javafx.scene.text.Font;
// import javafx.scene.text.Text;
// import javafx.stage.Stage;

// public class requestFuel {

//     Scene statusScene, dashScene, SOSPageScene, cngScene, newsScene, settingsScene;
//     Stage statusStage;

//     public void setStatusScene(Scene scene) {
//         this.statusScene = scene;
//     }

//     public void setStatusStage(Stage stage) {
//         this.statusStage = stage;
//     }

//     public Parent createScreen() {
//         // Sidebar
//         VBox sidebar = new VBox(25);  // Increased spacing
//         sidebar.setPadding(new Insets(40));  // Increased padding
//         sidebar.setPrefWidth(250);  // Wider sidebar
//         sidebar.setStyle("-fx-background-color: linear-gradient(to bottom, #04183d, #0a2a6a);");

//         Label logo = new Label("Fuelary");
//         logo.setFont(Font.font(24));  // Larger font
//         logo.setTextFill(Color.WHITE);

//         Button dashboard = new Button("Dashboard");
//         Button pumpBtn = new Button("CNG Pump Station");
//         Button newsBtn = new Button("News");
//         Button sosBtn = new Button("SOS");
//         Button settingsBtn = new Button("Settings");
//         Button statusBtn = new Button("SOS Request Status");
//         //statusBtn.setStyle("-fx-background-color: #FF5E5E; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 16px;");  // Larger font

//         // Style all buttons
//         String textStyle = "-fx-background-color: transparent; -fx-text-fill: white; -fx-font-size: 16px; -fx-border-color: transparent; -fx-alignment: CENTER_LEFT;";

//         for (Button btn : new Button[]{dashboard, pumpBtn, newsBtn, sosBtn, settingsBtn, statusBtn}) {
//             btn.setStyle(textStyle);
//             btn.setMaxWidth(Double.MAX_VALUE);
//             btn.setPrefHeight(40);
//         }


//         dashboard.setOnMouseClicked(e -> {
//             goToDashPage();
//             statusStage.setScene(dashScene);
//         });

//         pumpBtn.setOnAction(e -> {
//             goToGreenstn();
//             statusStage.setScene(cngScene);
//         });

//         newsBtn.setOnAction(e -> {
//             goToNewsPage();
//             statusStage.setScene(newsScene);
//         });

//         sosBtn.setOnAction(e -> {
//             goToSOSPage();
//             statusStage.setScene(SOSPageScene);
//         });

//         settingsBtn.setOnAction(e -> {
//             goTosettings();
//             statusStage.setScene(settingsScene);
//         });

//         sidebar.getChildren().addAll(logo, dashboard, statusBtn, pumpBtn, newsBtn, sosBtn, settingsBtn);

//         // Main content
//         VBox content = new VBox(30);  // Increased spacing
//         content.setPadding(new Insets(40));  // Increased padding

//         Text title = new Text("🚨 SOS Request Status");
//         title.setFont(Font.font("Arial", 32));  // Larger font
//         title.setFill(Color.DARKSLATEGRAY);

//         // Status Section
//         VBox statusBox = new VBox(15);  // Increased spacing
//         statusBox.setPadding(new Insets(30));  // Increased padding
//         statusBox.setStyle("-fx-background-color: #F5F5F5; -fx-background-radius: 15;");  // Larger radius
//         statusBox.setAlignment(Pos.TOP_LEFT);

//         Label statusLabel = new Label("STATUS");
//         statusLabel.setFont(Font.font("Arial", 20));  // Larger font

//         Label requestStatusLabel = new Label("Status: " + RequestDataStore.getRequestStatus());
//         requestStatusLabel.setFont(Font.font("Arial", 18));  // Larger font
//         requestStatusLabel.setTextFill(Color.BLUE);

//         Button refreshStatusBtn = new Button("Refresh Status");
//         refreshStatusBtn.setFont(Font.font("Arial", 16));  // Larger font
//         refreshStatusBtn.setPrefHeight(40);  // Taller button
//         refreshStatusBtn.setPrefWidth(200);  // Wider button
//         refreshStatusBtn.setOnAction(e -> {
//             requestStatusLabel.setText("Status: " + RequestDataStore.getRequestStatus());
//         });

//         statusBox.getChildren().addAll(statusLabel, requestStatusLabel, refreshStatusBtn);

//         // Info Box
//         VBox infoBox = new VBox(15);  // Increased spacing
//         infoBox.setPadding(new Insets(30));  // Increased padding
//         infoBox.setStyle("-fx-background-color: #FFFFFF; -fx-background-radius: 15; -fx-border-color: #DDDDDD;");  // Larger radius
//         infoBox.setAlignment(Pos.CENTER_LEFT);

//         Label vehicleFuel = new Label(RequestDataStore.getVehicleFuel());
//         vehicleFuel.setFont(Font.font("Arial", 18));  // Larger font

//         Label eta = new Label("Estimated Arrival: " + RequestDataStore.getETA());
//         eta.setFont(Font.font("Arial", 18));  // Larger font

//         Label contact = new Label("Responder: " + RequestDataStore.getResponderContact());
//         contact.setFont(Font.font("Arial", 18));  // Larger font

//         Button cancelButton = new Button("Cancel Request");
//         cancelButton.setFont(Font.font("Arial", 16));  // Larger font
//         cancelButton.setStyle("-fx-background-color: #FF4D4F; -fx-text-fill: white; -fx-pref-width: 200; -fx-pref-height: 40;");  // Larger dimensions

//         infoBox.getChildren().addAll(vehicleFuel, eta, contact, cancelButton);

//         VBox mainBox = new VBox(40, title, statusBox, infoBox);  // Increased spacing
//         mainBox.setPadding(new Insets(50, 40, 40, 40));  // More padding
//         mainBox.setAlignment(Pos.TOP_CENTER);

//         HBox root = new HBox(sidebar, mainBox);
//         return root;
//     }

//     private void goTosettings() {
//         SettingsPage settingsPage = new SettingsPage();
//         settingsPage.setSettingsStage(statusStage);
//         settingsScene = new Scene(settingsPage.createScreen(this::goback), 1360, 730);  // Adjusted size
//         settingsPage.setSettingsScene(settingsScene);
//     }

//     private void goToSOSPage() {
//         SOSPage sosPage = new SOSPage();
//         sosPage.setSOSPageStage(statusStage);
//         SOSPageScene = new Scene(sosPage.createScreen(this::goback), 1360, 730);  // Adjusted size
//         sosPage.setSOSPageScene(SOSPageScene);
//     }

//     private void goToNewsPage() {
//         NewsPage newsPage = new NewsPage();
//         newsPage.setNewsStage(statusStage);
//         newsScene = new Scene(newsPage.createScreen(this::goback), 1360, 730);  // Adjusted size
//         newsPage.setNewsScene(newsScene);
//     }

//     private void goToGreenstn() {
//         Greenstn greenstn = new Greenstn();
//         greenstn.setCngStage(statusStage);
//         cngScene = new Scene(greenstn.createScreen(), 1360, 730);  // Adjusted size
//         greenstn.setCngScene(cngScene);
//     }

//     private void goToDashPage() {
//         Dashboard dashboard = new Dashboard();
//         dashboard.setDashStage(statusStage);
//         dashScene = new Scene(dashboard.createSceneHBox(this::goback), 1360, 730);  // Adjusted size
//         dashboard.setDashScene(dashScene);
//     }

//     private void goback() {
//         // Implement return navigation logic if needed
//     }
// }