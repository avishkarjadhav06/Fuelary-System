package com.superx.View;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.*;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class FleetDetailPage {

    private Stage primaryStage;

    public void setPrimaryStage(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

    public BorderPane createScreen() {
        BorderPane root = new BorderPane();

        // === Top App Bar ===
        StackPane topBar = createTopBar();
        root.setTop(topBar);

        // === Center Content ===
        VBox centerBox = createCenterContent();
        root.setCenter(centerBox);

        return root;
    }

    private StackPane createTopBar() {
        StackPane topBar = new StackPane();
        topBar.setPadding(new Insets(20));
        topBar.setStyle("-fx-background-color: #0D47A1;");

        // App name label
        Label appName = new Label("Fuelary");
        appName.setFont(Font.font("Arial", 26));
        appName.setTextFill(Color.WHITE);
        appName.setStyle("-fx-font-weight: bold;");
        StackPane.setAlignment(appName, Pos.TOP_LEFT);
        StackPane.setMargin(appName, new Insets(0, 0, 0, 20));

        // Title label
        Label title = new Label("Fleet Owner Details");
        title.setFont(Font.font("Arial", 20));
        title.setTextFill(Color.WHITE);
        title.setStyle("-fx-font-weight: bold;");
        StackPane.setAlignment(title, Pos.CENTER);

        // Back button
        Button backButton = createHoverButton("Back", "#FFFFFF", "#EEEEEE");
        backButton.setStyle("-fx-text-fill: #0D47A1;");
        backButton.setPrefHeight(32);
        StackPane.setAlignment(backButton, Pos.TOP_RIGHT);
        StackPane.setMargin(backButton, new Insets(0, 20, 0, 0));
        backButton.setOnAction(e -> returnToAdminDashboard());

        topBar.getChildren().addAll(title, appName, backButton);
        return topBar;
    }

    private VBox createCenterContent() {
        VBox centerBox = new VBox(20);
        centerBox.setAlignment(Pos.TOP_CENTER);
        centerBox.setPadding(new Insets(30));

        Label tableTitle = new Label("Registered Fleet Owners");
        tableTitle.setFont(Font.font("Arial", 18));
        tableTitle.setStyle("-fx-font-weight: bold;");

        TableView<FleetOwner> table = createFleetOwnerTable();
        centerBox.getChildren().addAll(tableTitle, table);

        return centerBox;
    }

    private TableView<FleetOwner> createFleetOwnerTable() {
        TableView<FleetOwner> table = new TableView<>();
        table.setPrefWidth(700);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        // Columns
        TableColumn<FleetOwner, String> nameCol = new TableColumn<>("Fleet Owner Name");
        nameCol.setCellValueFactory(data -> data.getValue().nameProperty());

        TableColumn<FleetOwner, String> contactCol = new TableColumn<>("Contact No");
        contactCol.setCellValueFactory(data -> data.getValue().contactProperty());

        TableColumn<FleetOwner, String> vehicleCol = new TableColumn<>("Active Vehicles");
        vehicleCol.setCellValueFactory(data -> data.getValue().vehiclesProperty());

        table.getColumns().addAll(nameCol, contactCol, vehicleCol);

        // Sample data
        ObservableList<FleetOwner> data = FXCollections.observableArrayList(
            new FleetOwner("Rahul Sharma", "9876543210", "12"),
            new FleetOwner("Anjali Mehta", "8765432109", "8"),
            new FleetOwner("Karan Verma", "9123456789", "5")
        );
        table.setItems(data);

        return table;
    }

    private void returnToAdminDashboard() {
        AdminDashboard adminDashboard = new AdminDashboard();
        adminDashboard.setPrimaryStage(primaryStage);
        Scene adminScene = new Scene(adminDashboard.createScreen(), 1540, 790);
        primaryStage.setScene(adminScene);
    }

    private Button createHoverButton(String text, String color, String hoverColor) {
        Button btn = new Button(text);
        btn.setPrefWidth(120);
        btn.setPrefHeight(35);
        btn.setStyle("-fx-background-color: " + color + "; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8;");
        btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color: " + hoverColor + "; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8;"));
        btn.setOnMouseExited(e -> btn.setStyle("-fx-background-color: " + color + "; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8;"));
        return btn;
    }

    // === Internal model class ===
    public static class FleetOwner {
        private final StringProperty name;
        private final StringProperty contact;
        private final StringProperty vehicles;

        public FleetOwner(String name, String contact, String vehicles) {
            this.name = new SimpleStringProperty(name);
            this.contact = new SimpleStringProperty(contact);
            this.vehicles = new SimpleStringProperty(vehicles);
        }

        public StringProperty nameProperty() {
            return name;
        }

        public StringProperty contactProperty() {
            return contact;
        }

        public StringProperty vehiclesProperty() {
            return vehicles;
        }
    }
}