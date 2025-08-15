package com.superx.View;

import com.superx.Model.RequestDataStore;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class SOSPage {

    Scene SOSPageScene, dashScene, statusScene, cngScene, newsScene, settingsScene;
    Stage SOSPageStage;

    public void setSOSPageScene(Scene sOSPageScene) {
        SOSPageScene = sOSPageScene;
    }

    public void setSOSPageStage(Stage sOSPageStage) {
        SOSPageStage = sOSPageStage;
    }

    public Parent createScreen(Runnable back) {
        // Sidebar (Dashboard-style)
        VBox sidebar = new VBox(35);
        sidebar.setPadding(new Insets(30));
        sidebar.setStyle("-fx-background-color: linear-gradient(to bottom, #04183d, #0a2a6a);");
        sidebar.setPrefWidth(260);
        sidebar.setPrefHeight(790);

        Label fuelaryTitle = new Label("Fuelary");
        fuelaryTitle.setTextFill(Color.WHITE);
        fuelaryTitle.setFont(Font.font("Arial", FontWeight.BOLD, 22));

        VBox navItems = new VBox(25);
        navItems.setPadding(new Insets(50, 0, 0, 0));

        Label dashboardLabel = createSidebarItem("Dashboard");
        dashboardLabel.setOnMouseClicked(e -> {
            goToDashPage();
            SOSPageStage.setScene(dashScene);
        });

        Label pumpStationLabel = createSidebarItem("CNG Pump Station");
        pumpStationLabel.setOnMouseClicked(e -> {
            goToGreenstn();
            SOSPageStage.setScene(cngScene);
        });

        Label newsLabel = createSidebarItem("News");
        newsLabel.setOnMouseClicked(e -> {
            goToNewsPage();
            SOSPageStage.setScene(newsScene);
        });

        Label emergencyLabel = createSidebarItem("Emergency/SOS");

        Label requestStatusLabel = createSidebarItem("SOS Request Status");
        requestStatusLabel.setOnMouseClicked(e -> {
            goToRequestStatusPage();
            SOSPageStage.setScene(statusScene);
        });

        Label settingsLabel = createSidebarItem("Settings");
        settingsLabel.setOnMouseClicked(e -> {
            goToSettings();
            SOSPageStage.setScene(settingsScene);
        });

        navItems.getChildren().addAll(
            dashboardLabel, pumpStationLabel, newsLabel,
            emergencyLabel, requestStatusLabel, settingsLabel
        );

        sidebar.getChildren().addAll(fuelaryTitle, navItems);

        // Main Content
        VBox content = new VBox(30);
        content.setPadding(new Insets(40, 60, 40, 60));
        content.setStyle("-fx-background-color: #F2F3F5;");

        Text title = new Text("Emergency SOS");
        title.setFont(Font.font(28));
        title.setFill(Color.DARKSLATEGRAY);

        VBox sosBox = new VBox(15);
        sosBox.setAlignment(Pos.CENTER);
        sosBox.setStyle("-fx-background-color: white; -fx-padding: 30; -fx-background-radius: 10;");
        sosBox.setPrefWidth(500);

        Label sosLabel = new Label("SOS");
        sosLabel.setStyle("-fx-font-size: 48px; -fx-text-fill: red;");

        Button sendRequestBtn = new Button("REQUEST EMERGENCY FUEL");
        sendRequestBtn.setStyle("-fx-background-color: red; -fx-text-fill: white; -fx-font-size: 16px;");
        sendRequestBtn.setPrefWidth(300);
        sendRequestBtn.setPrefHeight(45);

        Label sosTypeLabel = new Label("SOS Type:");
        ComboBox<String> sosType = new ComboBox<>();
        sosType.getItems().addAll("Refuel", "Tow", "Battery Jumpstart");
        sosType.setPrefWidth(300);
        sosType.setPrefHeight(35);

        Label fuelTypeLabel = new Label("Fuel Type:");
        ComboBox<String> fuelType = new ComboBox<>();
        fuelType.getItems().addAll("CNG", "Diesel", "Petrol", "EV");
        fuelType.setPrefWidth(300);
        fuelType.setPrefHeight(35);

        Label contactLabel = new Label("Contact Number:");
        TextField contactField = new TextField();
        contactField.setPrefWidth(300);
        contactField.setPrefHeight(35);

        Label contractLabel = new Label("Contract ID:");
        TextField contractField = new TextField();
        contractField.setPrefWidth(300);
        contractField.setPrefHeight(35);

        Label vehicleTypeLabel = new Label("Vehicle Type:");
        TextField vehicleField = new TextField();
        vehicleField.setPrefWidth(300);
        vehicleField.setPrefHeight(35);

        sendRequestBtn.setOnAction(e -> {
            String sos = sosType.getValue();
            String fuel = fuelType.getValue();
            String contact = contactField.getText();
            String contract = contractField.getText();
            String vehicle = vehicleField.getText();

            if (sos == null || fuel == null || contact.isEmpty() || contract.isEmpty() || vehicle.isEmpty()) {
                Alert alert = new Alert(Alert.AlertType.ERROR, "Please fill all fields.");
                alert.show();
                return;
            }

            RequestDataStore.submitRequest(sos, fuel, contact, contract, vehicle);
            Alert alert = new Alert(Alert.AlertType.INFORMATION, "Request sent to admin in real-time.");
            alert.show();
        });

        sosBox.getChildren().addAll(sosLabel, sendRequestBtn);

        GridPane detailsPane = new GridPane();
        detailsPane.setHgap(25);
        detailsPane.setVgap(20);
        detailsPane.setPadding(new Insets(30));

        detailsPane.add(sosTypeLabel, 0, 0);
        detailsPane.add(sosType, 1, 0);
        detailsPane.add(fuelTypeLabel, 0, 1);
        detailsPane.add(fuelType, 1, 1);
        detailsPane.add(contactLabel, 0, 2);
        detailsPane.add(contactField, 1, 2);
        detailsPane.add(contractLabel, 0, 3);
        detailsPane.add(contractField, 1, 3);
        detailsPane.add(vehicleTypeLabel, 0, 4);
        detailsPane.add(vehicleField, 1, 4);

        VBox mapBox = new VBox();
        mapBox.setPrefSize(300, 200);
        mapBox.setStyle("-fx-background-color: #D0E6FF; -fx-border-color: #A0A0A0; -fx-border-radius: 8;");
        mapBox.setAlignment(Pos.CENTER);

        ImageView mapImage = new ImageView(new Image("Assets\\Images\\photomap.jpg"));
        mapImage.setFitWidth(280);
        mapImage.setFitHeight(180);
        mapImage.setPreserveRatio(true);
        mapBox.getChildren().add(mapImage);

        HBox topContent = new HBox(40, sosBox, mapBox);
        HBox lowerContent = new HBox(50, detailsPane);
        lowerContent.setAlignment(Pos.TOP_LEFT);

        content.getChildren().addAll(title, topContent, lowerContent);

        BorderPane root = new BorderPane();
        root.setLeft(sidebar);
        root.setCenter(content);
        root.setPrefSize(1540, 790);

        return root;
    }

    private Label createSidebarItem(String name) {
        Label label = new Label(name);
        label.setTextFill(Color.WHITE);
        label.setFont(Font.font("Arial", FontWeight.NORMAL, 18));
        label.setStyle("-fx-cursor: hand;");
        return label;
    }

    private void goToDashPage() {
        Dashboard dashboard = new Dashboard();
        dashboard.setDashStage(SOSPageStage);
        dashScene = new Scene(dashboard.createSceneHBox(this::goback), 1540, 790);
        dashboard.setDashScene(dashScene);
    }

    private void goToGreenstn() {
        Greenstn greenstn = new Greenstn();
        greenstn.setCngStage(SOSPageStage);
        cngScene = new Scene(greenstn.createScreen(), 1540, 790);
        greenstn.setCngScene(cngScene);
    }

    private void goToNewsPage() {
        NewsPage newsPage = new NewsPage();
        newsPage.setNewsStage(SOSPageStage);
        newsScene = new Scene(newsPage.createScreen(this::goback), 1540, 790);
        newsPage.setNewsScene(newsScene);
    }

    private void goToSettings() {
        SettingsPage settingsPage = new SettingsPage();
        settingsPage.setSettingsStage(SOSPageStage);
        settingsScene = new Scene(settingsPage.createScreen(this::goback), 1540, 790);
        settingsPage.setSettingsScene(settingsScene);
    }

    private void goToRequestStatusPage() {
        requestFuel reqFuel = new requestFuel();
        reqFuel.setStatusStage(SOSPageStage);
        statusScene = new Scene(reqFuel.createScreen(), 1540, 790);
        reqFuel.setStatusScene(statusScene);
    }

    private void goback() {
        // Optional back navigation logic
    }
}





























// package com.superx.View;

// import com.superx.Model.RequestDataStore;
// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.Parent;
// import javafx.scene.Scene;
// import javafx.scene.control.*;
// import javafx.scene.image.Image;
// import javafx.scene.image.ImageView;
// import javafx.scene.layout.*;
// import javafx.scene.paint.Color;
// import javafx.scene.text.Font;
// import javafx.scene.text.Text;
// import javafx.stage.Stage;

// public class SOSPage {

//     Scene SOSPageScene, dashScene, statusScene, cngScene, newsScene, settingsScene;
//     Stage SOSPageStage;

//     public void setSOSPageScene(Scene sOSPageScene) {
//         SOSPageScene = sOSPageScene;
//     }

//     public void setSOSPageStage(Stage sOSPageStage) {
//         SOSPageStage = sOSPageStage;
//     }

//     public Parent createScreen(Runnable back) {
//         // Sidebar - made wider
//         VBox sidebar = new VBox(20);
//         sidebar.setPadding(new Insets(30));
//         sidebar.setPrefWidth(250);  // Increased from 200
//         sidebar.setStyle("-fx-background-color: linear-gradient(to bottom, #04183d, #0a2a6a);");
//         sidebar.setAlignment(Pos.TOP_LEFT);

//         Label logo = new Label("Fuelary");
//         logo.setFont(Font.font(24));  // Larger font
//         logo.setTextFill(Color.WHITE);

//         Button dashboard = createNavButton("Dashboard");
//         Button pumpBtn = createNavButton("CNG Pump Station");
//         Button newsBtn = createNavButton("News");
//         Button sosBtn = createNavButton("Emergency/SOS");
//         Button settingsBtn = createNavButton("Settings");
//         Button statusBtn = createNavButton("SOS Request Status");
//         //statusBtn.setStyle("-fx-background-color: #FF5E5E; -fx-text-fill: white; -fx-font-weight: bold;");

//         // Button Actions
//         dashboard.setOnAction(e -> goToDashPage());
//         pumpBtn.setOnAction(e -> goToGreenstn());
//         newsBtn.setOnAction(e -> goToNewsPage());
//         sosBtn.setOnAction(e -> goToSOSPage());
//         settingsBtn.setOnAction(e -> goToSettings());
//         statusBtn.setOnAction(e -> goToRequestStatusPage());

//         sidebar.getChildren().addAll(logo, dashboard, pumpBtn, newsBtn, sosBtn, settingsBtn, statusBtn);

//         // Main Content - expanded
//         VBox content = new VBox(30);  // Increased spacing
//         content.setPadding(new Insets(40, 60, 40, 60));  // More padding
//         content.setStyle("-fx-background-color: #F2F3F5;");

//         Text title = new Text("Emergency SOS");
//         title.setFont(Font.font(28));  // Larger title
//         title.setFill(Color.DARKSLATEGRAY);

//         // SOS Box - made larger
//         VBox sosBox = new VBox(15);  // Increased spacing
//         sosBox.setAlignment(Pos.CENTER);
//         sosBox.setStyle("-fx-background-color: white; -fx-padding: 30; -fx-background-radius: 10;");
//         sosBox.setPrefWidth(500);  // Wider box

//         Label sosLabel = new Label("SOS");
//         sosLabel.setStyle("-fx-font-size: 48px; -fx-text-fill: red;");  // Larger label

//         Button sendRequestBtn = new Button("REQUEST EMERGENCY FUEL");
//         sendRequestBtn.setStyle("-fx-background-color: red; -fx-text-fill: white; -fx-font-size: 16px;");
//         sendRequestBtn.setPrefWidth(300);  // Wider button
//         sendRequestBtn.setPrefHeight(45);  // Taller button

//         // Form Fields - larger controls
//         Label sosTypeLabel = new Label("SOS Type:");
//         sosTypeLabel.setStyle("-fx-font-size: 14px;");
//         ComboBox<String> sosType = new ComboBox<>();
//         sosType.getItems().addAll("Refuel", "Tow", "Battery Jumpstart");
//         sosType.setPrefWidth(300);  // Wider
//         sosType.setPrefHeight(35);  // Taller

//         Label fuelTypeLabel = new Label("Fuel Type:");
//         fuelTypeLabel.setStyle("-fx-font-size: 14px;");
//         ComboBox<String> fuelType = new ComboBox<>();
//         fuelType.getItems().addAll("CNG", "Diesel", "Petrol", "EV");
//         fuelType.setPrefWidth(300);
//         fuelType.setPrefHeight(35);

//         Label contactLabel = new Label("Contact Number:");
//         contactLabel.setStyle("-fx-font-size: 14px;");
//         TextField contactField = new TextField();
//         contactField.setPrefWidth(300);
//         contactField.setPrefHeight(35);

//         Label contractLabel = new Label("Contract ID:");
//         contractLabel.setStyle("-fx-font-size: 14px;");
//         TextField contractField = new TextField();
//         contractField.setPrefWidth(300);
//         contractField.setPrefHeight(35);

//         Label vehicleTypeLabel = new Label("Vehicle Type:");
//         vehicleTypeLabel.setStyle("-fx-font-size: 14px;");
//         TextField vehicleField = new TextField();
//         vehicleField.setPrefWidth(300);
//         vehicleField.setPrefHeight(35);

//         sendRequestBtn.setOnAction(e -> {
//             String sos = sosType.getValue();
//             String fuel = fuelType.getValue();
//             String contact = contactField.getText();
//             String contract = contractField.getText();
//             String vehicle = vehicleField.getText();

//             if (sos == null || fuel == null || contact.isEmpty() || contract.isEmpty() || vehicle.isEmpty()) {
//                 Alert alert = new Alert(Alert.AlertType.ERROR, "Please fill all fields.");
//                 alert.show();
//                 return;
//             }

//             RequestDataStore.submitRequest(sos, fuel, contact, contract, vehicle);

//             Alert alert = new Alert(Alert.AlertType.INFORMATION, "Request sent to admin in real-time.");
//             alert.show();
//         });

//         sosBox.getChildren().addAll(sosLabel, sendRequestBtn);

//         GridPane detailsPane = new GridPane();
//         detailsPane.setHgap(25);  // Increased gap
//         detailsPane.setVgap(20);  // Increased gap
//         detailsPane.setPadding(new Insets(30));  // More padding

//         detailsPane.add(sosTypeLabel, 0, 0);
//         detailsPane.add(sosType, 1, 0);
//         detailsPane.add(fuelTypeLabel, 0, 1);
//         detailsPane.add(fuelType, 1, 1);
//         detailsPane.add(contactLabel, 0, 2);
//         detailsPane.add(contactField, 1, 2);
//         detailsPane.add(contractLabel, 0, 3);
//         detailsPane.add(contractField, 1, 3);
//         detailsPane.add(vehicleTypeLabel, 0, 4);
//         detailsPane.add(vehicleField, 1, 4);

//         // Map Box - larger
//         VBox mapBox = new VBox();
//         mapBox.setPrefSize(300, 200);
//         mapBox.setStyle("-fx-background-color: #D0E6FF; -fx-border-color: #A0A0A0; -fx-border-radius: 8;");
//         mapBox.setAlignment(Pos.CENTER);

//         ImageView mapImage = new ImageView(new Image("Assets\\Images\\photomap.jpg"));
//         mapImage.setFitWidth(280);
//         mapImage.setFitHeight(180);
//         mapImage.setPreserveRatio(true);

//         mapBox.getChildren().add(mapImage);

//         HBox topContent = new HBox(40, sosBox, mapBox);  // Increased spacing
//         HBox lowerContent = new HBox(50, detailsPane);  // Increased spacing
//         lowerContent.setAlignment(Pos.TOP_LEFT);

//         content.getChildren().addAll(title, topContent, lowerContent);

//         BorderPane root = new BorderPane();
//         root.setLeft(sidebar);
//         root.setCenter(content);
//         root.setPrefSize(1540, 790);  // Updated to new size

//         return root;
//     }

//     // Navigation Methods - updated to use 1540x790
//     private void goToDashPage() {
//         Dashboard dashboard = new Dashboard();
//         dashboard.setDashStage(SOSPageStage);
//         dashScene = new Scene(dashboard.createSceneHBox(this::goback), 1540, 790);
//         dashboard.setDashScene(dashScene);
//         SOSPageStage.setScene(dashScene);
//     }

//     private void goToGreenstn() {
//         Greenstn greenstn = new Greenstn();
//         greenstn.setCngStage(SOSPageStage);
//         cngScene = new Scene(greenstn.createScreen(), 1540, 790);
//         greenstn.setCngScene(cngScene);
//         SOSPageStage.setScene(cngScene);
//     }

//     private void goToNewsPage() {
//         NewsPage newsPage = new NewsPage();
//         newsPage.setNewsStage(SOSPageStage);
//         newsScene = new Scene(newsPage.createScreen(this::goback), 1540, 790);
//         newsPage.setNewsScene(newsScene);
//         SOSPageStage.setScene(newsScene);
//     }

//     private void goToSettings() {
//         SettingsPage settingsPage = new SettingsPage();
//         settingsPage.setSettingsStage(SOSPageStage);
//         settingsScene = new Scene(settingsPage.createScreen(this::goback), 1540, 790);
//         settingsPage.setSettingsScene(settingsScene);
//         SOSPageStage.setScene(settingsScene);
//     }

//     private void goToSOSPage() {
//         SOSPage sosPage = new SOSPage();
//         sosPage.setSOSPageStage(SOSPageStage);
//         SOSPageScene = new Scene(sosPage.createScreen(this::goback), 1540, 790);
//         sosPage.setSOSPageScene(SOSPageScene);
//         SOSPageStage.setScene(SOSPageScene);
//     }

//     private void goToRequestStatusPage() {
//         requestFuel reqFuel = new requestFuel();
//         reqFuel.setStatusStage(SOSPageStage);
//         statusScene = new Scene(reqFuel.createScreen(), 1540, 790);
//         reqFuel.setStatusScene(statusScene);
//         SOSPageStage.setScene(statusScene);
//     }

//     private void goback() {
//         // Optional back nav logic
//     }

//     private Button createNavButton(String name) {
//         Button btn = new Button(name);
//         btn.setMaxWidth(Double.MAX_VALUE);
//         btn.setMinHeight(45);  // Taller buttons
//         btn.setAlignment(Pos.BASELINE_LEFT);
//         btn.setStyle("-fx-background-color: transparent; -fx-text-fill: white; -fx-font-size: 15px;");  // Larger font
//         btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color: #2A3F54; -fx-text-fill: white;"));
//         btn.setOnMouseExited(e -> btn.setStyle("-fx-background-color: transparent; -fx-text-fill: white;"));
//         return btn;
//     }
// }



























// package com.superx.View;

// import com.superx.Model.RequestDataStore;
// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.Parent;
// import javafx.scene.Scene;
// import javafx.scene.control.*;
// import javafx.scene.image.Image;
// import javafx.scene.image.ImageView;
// import javafx.scene.layout.*;
// import javafx.scene.paint.Color;
// import javafx.scene.text.Font;
// import javafx.scene.text.Text;
// import javafx.stage.Stage;

// public class SOSPage {

//     Scene SOSPageScene, dashScene, statusScene, cngScene, newsScene, settingsScene;
//     Stage SOSPageStage;

//     public void setSOSPageScene(Scene sOSPageScene) {
//         SOSPageScene = sOSPageScene;
//     }

//     public void setSOSPageStage(Stage sOSPageStage) {
//         SOSPageStage = sOSPageStage;
//     }

//     public Parent createScreen(Runnable back) {
//         // Sidebar - made wider
//         VBox sidebar = new VBox(20);
//         sidebar.setPadding(new Insets(30));
//         sidebar.setPrefWidth(250);  // Increased from 200
//         sidebar.setStyle("-fx-background-color: linear-gradient(to bottom, #04183d, #0a2a6a);");
//         sidebar.setAlignment(Pos.TOP_LEFT);

//         Label logo = new Label("Fuelary");
//         logo.setFont(Font.font(24));  // Larger font
//         logo.setTextFill(Color.WHITE);

//         Button dashboard = createNavButton("Dashboard");
//         Button pumpBtn = createNavButton("CNG Pump Station");
//         Button newsBtn = createNavButton("News");
//         Button sosBtn = createNavButton("Emergency/SOS");
//         Button settingsBtn = createNavButton("Settings");
//         Button statusBtn = createNavButton("SOS Request Status");
//         //statusBtn.setStyle("-fx-background-color: #FF5E5E; -fx-text-fill: white; -fx-font-weight: bold;");

//         // Button Actions
//         dashboard.setOnAction(e -> goToDashPage());
//         pumpBtn.setOnAction(e -> goToGreenstn());
//         newsBtn.setOnAction(e -> goToNewsPage());
//         sosBtn.setOnAction(e -> goToSOSPage());
//         settingsBtn.setOnAction(e -> goToSettings());
//         statusBtn.setOnAction(e -> goToRequestStatusPage());

//         sidebar.getChildren().addAll(logo, dashboard, pumpBtn, newsBtn, sosBtn, settingsBtn, statusBtn);

//         // Main Content - expanded
//         VBox content = new VBox(30);  // Increased spacing
//         content.setPadding(new Insets(40, 60, 40, 60));  // More padding
//         content.setStyle("-fx-background-color: #F2F3F5;");

//         Text title = new Text("Emergency SOS");
//         title.setFont(Font.font(28));  // Larger title
//         title.setFill(Color.DARKSLATEGRAY);

//         // SOS Box - made larger
//         VBox sosBox = new VBox(15);  // Increased spacing
//         sosBox.setAlignment(Pos.CENTER);
//         sosBox.setStyle("-fx-background-color: white; -fx-padding: 30; -fx-background-radius: 10;");
//         sosBox.setPrefWidth(500);  // Wider box

//         Label sosLabel = new Label("SOS");
//         sosLabel.setStyle("-fx-font-size: 48px; -fx-text-fill: red;");  // Larger label

//         Button sendRequestBtn = new Button("REQUEST EMERGENCY FUEL");
//         sendRequestBtn.setStyle("-fx-background-color: red; -fx-text-fill: white; -fx-font-size: 16px;");
//         sendRequestBtn.setPrefWidth(300);  // Wider button
//         sendRequestBtn.setPrefHeight(45);  // Taller button

//         // Form Fields - larger controls
//         Label sosTypeLabel = new Label("SOS Type:");
//         sosTypeLabel.setStyle("-fx-font-size: 14px;");
//         ComboBox<String> sosType = new ComboBox<>();
//         sosType.getItems().addAll("Refuel", "Tow", "Battery Jumpstart");
//         sosType.setPrefWidth(300);  // Wider
//         sosType.setPrefHeight(35);  // Taller

//         Label fuelTypeLabel = new Label("Fuel Type:");
//         fuelTypeLabel.setStyle("-fx-font-size: 14px;");
//         ComboBox<String> fuelType = new ComboBox<>();
//         fuelType.getItems().addAll("CNG", "Diesel", "Petrol", "EV");
//         fuelType.setPrefWidth(300);
//         fuelType.setPrefHeight(35);

//         Label contactLabel = new Label("Contact Number:");
//         contactLabel.setStyle("-fx-font-size: 14px;");
//         TextField contactField = new TextField();
//         contactField.setPrefWidth(300);
//         contactField.setPrefHeight(35);

//         Label contractLabel = new Label("Contract ID:");
//         contractLabel.setStyle("-fx-font-size: 14px;");
//         TextField contractField = new TextField();
//         contractField.setPrefWidth(300);
//         contractField.setPrefHeight(35);

//         Label vehicleTypeLabel = new Label("Vehicle Type:");
//         vehicleTypeLabel.setStyle("-fx-font-size: 14px;");
//         TextField vehicleField = new TextField();
//         vehicleField.setPrefWidth(300);
//         vehicleField.setPrefHeight(35);

//         sendRequestBtn.setOnAction(e -> {
//             String sos = sosType.getValue();
//             String fuel = fuelType.getValue();
//             String contact = contactField.getText();
//             String contract = contractField.getText();
//             String vehicle = vehicleField.getText();

//             if (sos == null || fuel == null || contact.isEmpty() || contract.isEmpty() || vehicle.isEmpty()) {
//                 Alert alert = new Alert(Alert.AlertType.ERROR, "Please fill all fields.");
//                 alert.show();
//                 return;
//             }

//             RequestDataStore.submitRequest(sos, fuel, contact, contract, vehicle);

//             Alert alert = new Alert(Alert.AlertType.INFORMATION, "Request sent to admin in real-time.");
//             alert.show();
//         });

//         sosBox.getChildren().addAll(sosLabel, sendRequestBtn);

//         GridPane detailsPane = new GridPane();
//         detailsPane.setHgap(25);  // Increased gap
//         detailsPane.setVgap(20);  // Increased gap
//         detailsPane.setPadding(new Insets(30));  // More padding

//         detailsPane.add(sosTypeLabel, 0, 0);
//         detailsPane.add(sosType, 1, 0);
//         detailsPane.add(fuelTypeLabel, 0, 1);
//         detailsPane.add(fuelType, 1, 1);
//         detailsPane.add(contactLabel, 0, 2);
//         detailsPane.add(contactField, 1, 2);
//         detailsPane.add(contractLabel, 0, 3);
//         detailsPane.add(contractField, 1, 3);
//         detailsPane.add(vehicleTypeLabel, 0, 4);
//         detailsPane.add(vehicleField, 1, 4);

//         // Map Box - larger
//         VBox mapBox = new VBox();
//         mapBox.setPrefSize(300, 200);
//         mapBox.setStyle("-fx-background-color: #D0E6FF; -fx-border-color: #A0A0A0; -fx-border-radius: 8;");
//         mapBox.setAlignment(Pos.CENTER);

//         ImageView mapImage = new ImageView(new Image("Assets\\Images\\photomap.jpg"));
//         mapImage.setFitWidth(280);
//         mapImage.setFitHeight(180);
//         mapImage.setPreserveRatio(true);

//         mapBox.getChildren().add(mapImage);


//         // VBox stationBox = new VBox(10);
//         // stationBox.setAlignment(Pos.CENTER);
//         // stationBox.setPrefSize(150,100);
//         // stationBox.setStyle("-fx-background-color: #E5FFE5; -fx-border-color: #A0A0A0; -fx-border-radius: 8;");

//         // ImageView stationImage = new ImageView(new Image("Assets\\Images\\photoresstation.jpg"));
//         // stationImage.setFitWidth(180);
//         // stationImage.setFitHeight(100);
//         // stationImage.setPreserveRatio(true);

//         // stationBox.getChildren().add(stationImage);
//         HBox topContent = new HBox(40, sosBox, mapBox);  // Increased spacing
//         HBox lowerContent = new HBox(50, detailsPane);  // Increased spacing
//         lowerContent.setAlignment(Pos.TOP_LEFT);

//         content.getChildren().addAll(title, topContent, lowerContent);

//         BorderPane root = new BorderPane();
//         root.setLeft(sidebar);
//         root.setCenter(content);
//         root.setPrefSize(1360, 730);  // Set preferred size

//         return root;
//     }

//     // Navigation Methods - updated to use 1360x730
//     private void goToDashPage() {
//         Dashboard dashboard = new Dashboard();
//         dashboard.setDashStage(SOSPageStage);
//         dashScene = new Scene(dashboard.createSceneHBox(this::goback), 1360, 730);
//         dashboard.setDashScene(dashScene);
//         SOSPageStage.setScene(dashScene);
//     }

//     private void goToGreenstn() {
//         Greenstn greenstn = new Greenstn();
//         greenstn.setCngStage(SOSPageStage);
//         cngScene = new Scene(greenstn.createScreen(), 1360, 730);
//         greenstn.setCngScene(cngScene);
//         SOSPageStage.setScene(cngScene);
//     }

//     private void goToNewsPage() {
//         NewsPage newsPage = new NewsPage();
//         newsPage.setNewsStage(SOSPageStage);
//         newsScene = new Scene(newsPage.createScreen(this::goback), 1360, 730);
//         newsPage.setNewsScene(newsScene);
//         SOSPageStage.setScene(newsScene);
//     }

//     private void goToSettings() {
//         SettingsPage settingsPage = new SettingsPage();
//         settingsPage.setSettingsStage(SOSPageStage);
//         settingsScene = new Scene(settingsPage.createScreen(this::goback), 1360, 730);
//         settingsPage.setSettingsScene(settingsScene);
//         SOSPageStage.setScene(settingsScene);
//     }

//     private void goToSOSPage() {
//         SOSPage sosPage = new SOSPage();
//         sosPage.setSOSPageStage(SOSPageStage);
//         SOSPageScene = new Scene(sosPage.createScreen(this::goback), 1360, 730);
//         sosPage.setSOSPageScene(SOSPageScene);
//         SOSPageStage.setScene(SOSPageScene);
//     }

//     private void goToRequestStatusPage() {
//         requestFuel reqFuel = new requestFuel();
//         reqFuel.setStatusStage(SOSPageStage);
//         statusScene = new Scene(reqFuel.createScreen(), 1360, 730);
//         reqFuel.setStatusScene(statusScene);
//         SOSPageStage.setScene(statusScene);
//     }

//     private void goback() {
//         // Optional back nav logic
//     }

//     private Button createNavButton(String name) {
//         Button btn = new Button(name);
//         btn.setMaxWidth(Double.MAX_VALUE);
//         btn.setMinHeight(45);  // Taller buttons
//         btn.setAlignment(Pos.BASELINE_LEFT);
//         btn.setStyle("-fx-background-color: transparent; -fx-text-fill: white; -fx-font-size: 15px;");  // Larger font
//         btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color: #2A3F54; -fx-text-fill: white;"));
//         btn.setOnMouseExited(e -> btn.setStyle("-fx-background-color: transparent; -fx-text-fill: white;"));
//         return btn;
//     }
// }