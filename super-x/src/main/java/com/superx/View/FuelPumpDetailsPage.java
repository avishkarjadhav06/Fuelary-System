package com.superx.View;

import java.util.List;
import java.util.Map;
import com.superx.Controller.PumpRegistrationController;
import com.superx.Model.PumpDetails;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class FuelPumpDetailsPage {
    Stage primaryStage;
    Scene pumpdetailScene;
    ObservableList<PumpDetails> data = FXCollections.observableArrayList();

    public void setPumpdetailScene(Scene pumpdetailScene) {
        this.pumpdetailScene = pumpdetailScene;
    }

    public void setPrimaryStage(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

    public BorderPane createScreen() {
        BorderPane root = new BorderPane();

        // Top Bar
        StackPane topBar = createTopBar();
        root.setTop(topBar);

        // Center Content
        VBox centerBox = createCenterContent();
        root.setCenter(centerBox);

        return root;
    }

    private StackPane createTopBar() {
        StackPane topBar = new StackPane();
        topBar.setPadding(new Insets(25));  // Increased padding
        topBar.setStyle("-fx-background-color: #0D47A1;");

        Label appName = new Label("Fuelary");
        appName.setFont(Font.font("Arial", 30));  // Larger font
        appName.setTextFill(Color.WHITE);
        appName.setStyle("-fx-font-weight: bold;");
        StackPane.setAlignment(appName, Pos.TOP_LEFT);
        StackPane.setMargin(appName, new Insets(0, 0, 0, 30));  // Increased margin

        Label title = new Label("Registered Fuel Pumps");
        title.setFont(Font.font("Arial", 24));  // Larger font
        title.setTextFill(Color.WHITE);
        title.setStyle("-fx-font-weight: bold;");
        StackPane.setAlignment(title, Pos.CENTER);

        Button backBtn = new Button("Back");
        backBtn.setStyle("-fx-background-color: #FFFFFF; -fx-text-fill: #0D47A1; " +
                        "-fx-font-size: 16px; -fx-font-weight: bold;");  // Larger font
        backBtn.setPrefWidth(140);  // Wider button
        backBtn.setPrefHeight(40);  // Taller button
        backBtn.setOnAction(e -> returnToAdminDashboard());
        StackPane.setAlignment(backBtn, Pos.TOP_RIGHT);
        StackPane.setMargin(backBtn, new Insets(0, 30, 0, 0));  // Increased margin

        topBar.getChildren().addAll(title, appName, backBtn);
        return topBar;
    }

    private VBox createCenterContent() {
        VBox centerBox = new VBox(25);  // Increased spacing
        centerBox.setPadding(new Insets(40));  // Increased padding
        centerBox.setAlignment(Pos.TOP_CENTER);

        // Table View
        TableView<PumpDetails> table = createPumpTable();
        centerBox.getChildren().addAll(table);

        return centerBox;
    }

    private TableView<PumpDetails> createPumpTable() {
        TableView<PumpDetails> table = new TableView<>();
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        table.setPrefHeight(550);  // Taller table
        table.setPrefWidth(1200);  // Wider table
        table.setStyle("-fx-font-size: 16px;");  // Larger font for table content

        TableColumn<PumpDetails, String> nameCol = new TableColumn<>("Pump Name");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("pumpName"));
        nameCol.setStyle("-fx-font-size: 16px;");  // Larger column header font

        TableColumn<PumpDetails, String> ownerCol = new TableColumn<>("Owner Name");
        ownerCol.setCellValueFactory(new PropertyValueFactory<>("ownerName"));
        ownerCol.setStyle("-fx-font-size: 16px;");

        TableColumn<PumpDetails, String> emailCol = new TableColumn<>("Email");
        emailCol.setCellValueFactory(new PropertyValueFactory<>("email"));
        emailCol.setStyle("-fx-font-size: 16px;");

        TableColumn<PumpDetails, String> addressCol = new TableColumn<>("Address");
        addressCol.setCellValueFactory(new PropertyValueFactory<>("address"));
        addressCol.setStyle("-fx-font-size: 16px;");

        TableColumn<PumpDetails, String> contactCol = new TableColumn<>("Contact");
        contactCol.setCellValueFactory(new PropertyValueFactory<>("contactNumber"));
        contactCol.setStyle("-fx-font-size: 16px;");

        TableColumn<PumpDetails, String> fuelCol = new TableColumn<>("Fuel Type");
        fuelCol.setCellValueFactory(new PropertyValueFactory<>("fuelType"));
        fuelCol.setStyle("-fx-font-size: 16px;");

        TableColumn<PumpDetails, String> licenceCol = new TableColumn<>("Licence");
        licenceCol.setCellValueFactory(new PropertyValueFactory<>("license"));
        licenceCol.setStyle("-fx-font-size: 16px;");

        table.getColumns().addAll(nameCol, ownerCol, emailCol, addressCol, contactCol, fuelCol, licenceCol);

        // Set fixed row height
        table.setFixedCellSize(45);  // Taller rows

        // Load Data
        List<Map<String, Object>> rawData = PumpRegistrationController.getAllPumpData();
        
        ObservableList<PumpDetails> data = FXCollections.observableArrayList();
        for (Map<String, Object> map : rawData) {
            PumpDetails details = new PumpDetails(
                    (String) map.get("stationName"),
                    (String) map.get("ownerName"),
                    (String) map.get("email"),
                    (String) map.get("address"),
                    (String) map.get("contact"),
                    (String) map.get("fuelType"),
                    (String) map.get("licence")
            );
            data.add(details);
        }

        table.setItems(data);

        return table;
    }

    private void returnToAdminDashboard() {
        AdminDashboard adminDashboard = new AdminDashboard();
        adminDashboard.setPrimaryStage(primaryStage);
        Scene adminScene = new Scene(adminDashboard.createScreen(), 1540, 790);  // Updated size
        primaryStage.setScene(adminScene);
    }
}

















// package com.superx.View;

// import java.util.List;
// import java.util.Map;
// import com.superx.Controller.PumpRegistrationController;
// import com.superx.Model.PumpDetails;

// import javafx.collections.FXCollections;
// import javafx.collections.ObservableList;
// import javafx.geometry.*;
// import javafx.scene.Scene;
// import javafx.scene.control.*;
// import javafx.scene.control.cell.PropertyValueFactory;
// import javafx.scene.layout.*;
// import javafx.scene.paint.Color;
// import javafx.scene.text.Font;
// import javafx.stage.Stage;

// public class FuelPumpDetailsPage {
//     Stage primaryStage;
//     Scene pumpdetailScene;
//     ObservableList<PumpDetails> data = FXCollections.observableArrayList();

//     public void setPumpdetailScene(Scene pumpdetailScene) {
//         this.pumpdetailScene = pumpdetailScene;
//     }

//     public void setPrimaryStage(Stage primaryStage) {
//         this.primaryStage = primaryStage;
//     }

//     public BorderPane createScreen() {
//         BorderPane root = new BorderPane();

//         // Top Bar
//         StackPane topBar = createTopBar();
//         root.setTop(topBar);

//         // Center Content
//         VBox centerBox = createCenterContent();
//         root.setCenter(centerBox);

//         return root;
//     }

//     private StackPane createTopBar() {
//         StackPane topBar = new StackPane();
//         topBar.setPadding(new Insets(25));  // Increased padding
//         topBar.setStyle("-fx-background-color: #0D47A1;");

//         Label appName = new Label("Fuelary");
//         appName.setFont(Font.font("Arial", 30));  // Larger font
//         appName.setTextFill(Color.WHITE);
//         appName.setStyle("-fx-font-weight: bold;");
//         StackPane.setAlignment(appName, Pos.TOP_LEFT);
//         StackPane.setMargin(appName, new Insets(0, 0, 0, 30));  // Increased margin

//         Label title = new Label("Registered Fuel Pumps");
//         title.setFont(Font.font("Arial", 24));  // Larger font
//         title.setTextFill(Color.WHITE);
//         title.setStyle("-fx-font-weight: bold;");
//         StackPane.setAlignment(title, Pos.CENTER);

//         Button backBtn = new Button("Back");
//         backBtn.setStyle("-fx-background-color: #FFFFFF; -fx-text-fill: #0D47A1; " +
//                         "-fx-font-size: 16px; -fx-font-weight: bold;");  // Larger font
//         backBtn.setPrefWidth(140);  // Wider button
//         backBtn.setPrefHeight(40);  // Taller button
//         backBtn.setOnAction(e -> returnToAdminDashboard());
//         StackPane.setAlignment(backBtn, Pos.TOP_RIGHT);
//         StackPane.setMargin(backBtn, new Insets(0, 30, 0, 0));  // Increased margin

//         topBar.getChildren().addAll(title, appName, backBtn);
//         return topBar;
//     }

//     private VBox createCenterContent() {
//         VBox centerBox = new VBox(25);  // Increased spacing
//         centerBox.setPadding(new Insets(40));  // Increased padding
//         centerBox.setAlignment(Pos.TOP_CENTER);

//         // Table View
//         TableView<PumpDetails> table = createPumpTable();
//         centerBox.getChildren().addAll(table);

//         return centerBox;
//     }

//     private TableView<PumpDetails> createPumpTable() {
//         TableView<PumpDetails> table = new TableView<>();
//         table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
//         table.setPrefHeight(550);  // Taller table
//         table.setPrefWidth(1200);  // Wider table
//         table.setStyle("-fx-font-size: 16px;");  // Larger font for table content

//         TableColumn<PumpDetails, String> nameCol = new TableColumn<>("Pump Name");
//         nameCol.setCellValueFactory(new PropertyValueFactory<>("pumpName"));
//         nameCol.setStyle("-fx-font-size: 16px;");  // Larger column header font

//         TableColumn<PumpDetails, String> ownerCol = new TableColumn<>("Owner Name");
//         ownerCol.setCellValueFactory(new PropertyValueFactory<>("ownerName"));
//         ownerCol.setStyle("-fx-font-size: 16px;");

//         TableColumn<PumpDetails, String> emailCol = new TableColumn<>("Email");
//         emailCol.setCellValueFactory(new PropertyValueFactory<>("email"));
//         emailCol.setStyle("-fx-font-size: 16px;");

//         TableColumn<PumpDetails, String> addressCol = new TableColumn<>("Address");
//         addressCol.setCellValueFactory(new PropertyValueFactory<>("address"));
//         addressCol.setStyle("-fx-font-size: 16px;");

//         TableColumn<PumpDetails, String> contactCol = new TableColumn<>("Contact");
//         contactCol.setCellValueFactory(new PropertyValueFactory<>("contactNumber"));
//         contactCol.setStyle("-fx-font-size: 16px;");

//         TableColumn<PumpDetails, String> fuelCol = new TableColumn<>("Fuel Type");
//         fuelCol.setCellValueFactory(new PropertyValueFactory<>("fuelType"));
//         fuelCol.setStyle("-fx-font-size: 16px;");

//         TableColumn<PumpDetails, String> licenceCol = new TableColumn<>("Licence");
//         licenceCol.setCellValueFactory(new PropertyValueFactory<>("license"));
//         licenceCol.setStyle("-fx-font-size: 16px;");

//         table.getColumns().addAll(nameCol, ownerCol, emailCol, addressCol, contactCol, fuelCol, licenceCol);

//         // Set fixed row height
//         table.setFixedCellSize(45);  // Taller rows

//         // Load Data
//         List<Map<String, Object>> rawData = PumpRegistrationController.getAllPumpData();
        
//         ObservableList<PumpDetails> data = FXCollections.observableArrayList();
//         for (Map<String, Object> map : rawData) {
//             PumpDetails details = new PumpDetails(
//                     (String) map.get("stationName"),
//                     (String) map.get("ownerName"),
//                     (String) map.get("email"),
//                     (String) map.get("address"),
//                     (String) map.get("contact"),
//                     (String) map.get("fuelType"),
//                     (String) map.get("licence")
//             );
//             data.add(details);
//         }

//         table.setItems(data);

//         return table;
//     }

//     private void returnToAdminDashboard() {
//         AdminDashboard adminDashboard = new AdminDashboard();
//         adminDashboard.setPrimaryStage(primaryStage);
//         Scene adminScene = new Scene(adminDashboard.createScreen(), 1360, 730);  // Adjusted size
//         primaryStage.setScene(adminScene);
//     }
// }