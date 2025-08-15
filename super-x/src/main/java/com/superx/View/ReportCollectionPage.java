package com.superx.View;

import com.superx.Controller.ReportManager;
import com.superx.Model.Report;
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

public class ReportCollectionPage {
    Stage primaryStage;
    Scene collectioScene;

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
        topBar.setPadding(new Insets(25));  // Increased padding
        topBar.setStyle("-fx-background-color: #0D47A1;");

        // App name label
        Label appName = new Label("Fuelary");
        appName.setFont(Font.font("Arial", 30));  // Larger font
        appName.setTextFill(Color.WHITE);
        appName.setStyle("-fx-font-weight: bold;");
        StackPane.setAlignment(appName, Pos.TOP_LEFT);
        StackPane.setMargin(appName, new Insets(0, 0, 0, 30));  // Increased margin

        // Title label
        Label title = new Label("Report Collection");
        title.setFont(Font.font("Arial", 28));  // Larger font
        title.setTextFill(Color.WHITE);
        title.setStyle("-fx-font-weight: bold;");
        StackPane.setAlignment(title, Pos.CENTER);

        // Back button
        Button backButton = createHoverButton("Back", "#FFFFFF", "#EEEEEE");
        backButton.setStyle("-fx-text-fill: #0D47A1; -fx-font-size: 16px;");  // Larger font
        backButton.setPrefHeight(40);  // Taller button
        backButton.setPrefWidth(140);  // Wider button
        StackPane.setAlignment(backButton, Pos.TOP_RIGHT);
        StackPane.setMargin(backButton, new Insets(0, 30, 0, 0));  // Increased margin
        backButton.setOnAction(e -> returnToAdminDashboard());

        topBar.getChildren().addAll(title, appName, backButton);
        return topBar;
    }

    private VBox createCenterContent() {
        VBox centerBox = new VBox(25);  // Increased spacing
        centerBox.setPadding(new Insets(40));  // Increased padding
        centerBox.setAlignment(Pos.TOP_CENTER);

        // === Filter Controls ===
        HBox filterBox = new HBox(20);  // Increased spacing
        filterBox.setAlignment(Pos.CENTER);
        
        ComboBox<String> stationFilter = new ComboBox<>();
        stationFilter.getItems().addAll("All Stations", "Pump 1", "Pump 2", "EV Station 1");
        stationFilter.setPromptText("Filter by Station");
        stationFilter.setStyle("-fx-font-size: 16px;");  // Larger font
        stationFilter.setPrefWidth(250);  // Wider combobox
        
        ComboBox<String> statusFilter = new ComboBox<>();
        statusFilter.getItems().addAll("All Statuses", "Pending", "Resolved", "In Progress");
        statusFilter.setPromptText("Filter by Status");
        statusFilter.setStyle("-fx-font-size: 16px;");  // Larger font
        statusFilter.setPrefWidth(250);  // Wider combobox
        
        ComboBox<String> typeFilter = new ComboBox<>();
        typeFilter.getItems().addAll("All Types", "Fuel Quality", "Equipment", "Service");
        typeFilter.setPromptText("Filter by Type");
        typeFilter.setStyle("-fx-font-size: 16px;");  // Larger font
        typeFilter.setPrefWidth(250);  // Wider combobox
        
        Button applyFilterBtn = createHoverButton("Apply Filters", "#4CAF50", "#388E3C");
        Button clearFilterBtn = createHoverButton("Clear Filters", "#F44336", "#D32F2F");
        
        filterBox.getChildren().addAll(
            new Label("Filters:"), 
            stationFilter, 
            statusFilter, 
            typeFilter,
            applyFilterBtn,
            clearFilterBtn
        );

        // === Reports Table ===
        VBox tableBox = new VBox(20);  // Increased spacing
        tableBox.setPadding(new Insets(30));  // Increased padding
        tableBox.setStyle("-fx-background-color: #F4F4F4; -fx-border-radius: 10; -fx-background-radius: 10;");

        Label tableTitle = new Label("User Reports");
        tableTitle.setFont(Font.font("Arial", 22));  // Larger font
        tableTitle.setStyle("-fx-font-weight: bold;");

        TableView<Report> reportTable = createReportTable();
        
        // === Action Buttons ===
        HBox actionBox = new HBox(20);  // Increased spacing
        actionBox.setAlignment(Pos.CENTER);
        
        Button deleteBtn = createHoverButton("Delete Report", "#F44336", "#D32F2F");
        Button refreshBtn = createHoverButton("Refresh", "#2196F3", "#1976D2");
        
        // Refresh button action
        refreshBtn.setOnAction(e -> reportTable.setItems(FXCollections.observableArrayList(ReportManager.getAllReports())));
        
        actionBox.getChildren().addAll(deleteBtn, refreshBtn);
        
        tableBox.getChildren().addAll(tableTitle, reportTable, actionBox);
        centerBox.getChildren().addAll(filterBox, tableBox);

        return centerBox;
    }

    private TableView<Report> createReportTable() {
        TableView<Report> table = new TableView<>();
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        table.setPrefHeight(500);  // Taller table
        table.setPrefWidth(1400);  // Wider table to fit new scene size
        table.setStyle("-fx-font-size: 16px;");  // Larger font

        // Columns
        TableColumn<Report, String> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        idCol.setStyle("-fx-font-size: 16px;");  // Larger column header font

        TableColumn<Report, String> stationCol = new TableColumn<>("Station");
        stationCol.setCellValueFactory(new PropertyValueFactory<>("station"));
        stationCol.setStyle("-fx-font-size: 16px;");

        TableColumn<Report, String> typeCol = new TableColumn<>("Type");
        typeCol.setCellValueFactory(new PropertyValueFactory<>("type"));
        typeCol.setStyle("-fx-font-size: 16px;");

        TableColumn<Report, String> dateCol = new TableColumn<>("Date");
        dateCol.setCellValueFactory(new PropertyValueFactory<>("date"));
        dateCol.setStyle("-fx-font-size: 16px;");

        TableColumn<Report, String> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));
        statusCol.setStyle("-fx-font-size: 16px;");

        TableColumn<Report, String> detailsCol = new TableColumn<>("Details");
        detailsCol.setCellValueFactory(new PropertyValueFactory<>("details"));
        detailsCol.setStyle("-fx-font-size: 16px;");

        table.getColumns().addAll(idCol, stationCol, typeCol, dateCol, statusCol, detailsCol);

        // Set fixed row height
        table.setFixedCellSize(45);  // Taller rows

        // Load data from ReportManager
        ObservableList<Report> data = FXCollections.observableArrayList(ReportManager.getAllReports());
        table.setItems(data);

        return table;
    }

    private void returnToAdminDashboard() {
        AdminDashboard adminDashboard = new AdminDashboard();
        adminDashboard.setPrimaryStage(primaryStage);
        Scene adminScene = new Scene(adminDashboard.createScreen(), 1540, 790);  // Adjusted to new size
        primaryStage.setScene(adminScene);
    }

    private Button createHoverButton(String text, String color, String hoverColor) {
        Button btn = new Button(text);
        btn.setPrefWidth(200);  // Wider button
        btn.setPrefHeight(45);  // Taller button
        btn.setStyle("-fx-background-color: " + color + "; -fx-text-fill: white; " +
                    "-fx-font-weight: bold; -fx-font-size: 16px; " +  // Larger font
                    "-fx-background-radius: 10;");  // Larger radius
        btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color: " + hoverColor + 
                    "; -fx-text-fill: white; -fx-font-weight: bold; " +
                    "-fx-font-size: 16px; -fx-background-radius: 10;"));
        btn.setOnMouseExited(e -> btn.setStyle("-fx-background-color: " + color + 
                    "; -fx-text-fill: white; -fx-font-weight: bold; " +
                    "-fx-font-size: 16px; -fx-background-radius: 10;"));
        return btn;
    }

    public void setCollectioScene(Scene collectioScene) {
        this.collectioScene = collectioScene;
    }
}




















// package com.superx.View;

// import com.superx.Controller.ReportManager;
// import com.superx.Model.Report;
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

// public class ReportCollectionPage {
//     Stage primaryStage;
//     Scene collectioScene;

//     public void setPrimaryStage(Stage primaryStage) {
//         this.primaryStage = primaryStage;
//     }

//     public BorderPane createScreen() {
//         BorderPane root = new BorderPane();

//         // === Top App Bar ===
//         StackPane topBar = createTopBar();
//         root.setTop(topBar);

//         // === Center Content ===
//         VBox centerBox = createCenterContent();
//         root.setCenter(centerBox);

//         return root;
//     }

//     private StackPane createTopBar() {
//         StackPane topBar = new StackPane();
//         topBar.setPadding(new Insets(25));  // Increased padding
//         topBar.setStyle("-fx-background-color: #0D47A1;");

//         // App name label
//         Label appName = new Label("Fuelary");
//         appName.setFont(Font.font("Arial", 30));  // Larger font
//         appName.setTextFill(Color.WHITE);
//         appName.setStyle("-fx-font-weight: bold;");
//         StackPane.setAlignment(appName, Pos.TOP_LEFT);
//         StackPane.setMargin(appName, new Insets(0, 0, 0, 30));  // Increased margin

//         // Title label
//         Label title = new Label("Report Collection");
//         title.setFont(Font.font("Arial", 28));  // Larger font
//         title.setTextFill(Color.WHITE);
//         title.setStyle("-fx-font-weight: bold;");
//         StackPane.setAlignment(title, Pos.CENTER);

//         // Back button
//         Button backButton = createHoverButton("Back", "#FFFFFF", "#EEEEEE");
//         backButton.setStyle("-fx-text-fill: #0D47A1; -fx-font-size: 16px;");  // Larger font
//         backButton.setPrefHeight(40);  // Taller button
//         backButton.setPrefWidth(140);  // Wider button
//         StackPane.setAlignment(backButton, Pos.TOP_RIGHT);
//         StackPane.setMargin(backButton, new Insets(0, 30, 0, 0));  // Increased margin
//         backButton.setOnAction(e -> returnToAdminDashboard());

//         topBar.getChildren().addAll(title, appName, backButton);
//         return topBar;
//     }

//     private VBox createCenterContent() {
//         VBox centerBox = new VBox(25);  // Increased spacing
//         centerBox.setPadding(new Insets(40));  // Increased padding
//         centerBox.setAlignment(Pos.TOP_CENTER);

//         // === Filter Controls ===
//         HBox filterBox = new HBox(20);  // Increased spacing
//         filterBox.setAlignment(Pos.CENTER);
        
//         ComboBox<String> stationFilter = new ComboBox<>();
//         stationFilter.getItems().addAll("All Stations", "Pump 1", "Pump 2", "EV Station 1");
//         stationFilter.setPromptText("Filter by Station");
//         stationFilter.setStyle("-fx-font-size: 16px;");  // Larger font
//         stationFilter.setPrefWidth(250);  // Wider combobox
        
//         ComboBox<String> statusFilter = new ComboBox<>();
//         statusFilter.getItems().addAll("All Statuses", "Pending", "Resolved", "In Progress");
//         statusFilter.setPromptText("Filter by Status");
//         statusFilter.setStyle("-fx-font-size: 16px;");  // Larger font
//         statusFilter.setPrefWidth(250);  // Wider combobox
        
//         ComboBox<String> typeFilter = new ComboBox<>();
//         typeFilter.getItems().addAll("All Types", "Fuel Quality", "Equipment", "Service");
//         typeFilter.setPromptText("Filter by Type");
//         typeFilter.setStyle("-fx-font-size: 16px;");  // Larger font
//         typeFilter.setPrefWidth(250);  // Wider combobox
        
//         Button applyFilterBtn = createHoverButton("Apply Filters", "#4CAF50", "#388E3C");
//         Button clearFilterBtn = createHoverButton("Clear Filters", "#F44336", "#D32F2F");
        
//         filterBox.getChildren().addAll(
//             new Label("Filters:"), 
//             stationFilter, 
//             statusFilter, 
//             typeFilter,
//             applyFilterBtn,
//             clearFilterBtn
//         );

//         // === Reports Table ===
//         VBox tableBox = new VBox(20);  // Increased spacing
//         tableBox.setPadding(new Insets(30));  // Increased padding
//         tableBox.setStyle("-fx-background-color: #F4F4F4; -fx-border-radius: 10; -fx-background-radius: 10;");

//         Label tableTitle = new Label("User Reports");
//         tableTitle.setFont(Font.font("Arial", 22));  // Larger font
//         tableTitle.setStyle("-fx-font-weight: bold;");

//         TableView<Report> reportTable = createReportTable();
        
//         // === Action Buttons ===
//         HBox actionBox = new HBox(20);  // Increased spacing
//         actionBox.setAlignment(Pos.CENTER);
        
//         Button deleteBtn = createHoverButton("Delete Report", "#F44336", "#D32F2F");
//         Button refreshBtn = createHoverButton("Refresh", "#2196F3", "#1976D2");
        
//         // Refresh button action
//         refreshBtn.setOnAction(e -> reportTable.setItems(FXCollections.observableArrayList(ReportManager.getAllReports())));
        
//         actionBox.getChildren().addAll(deleteBtn, refreshBtn);
        
//         tableBox.getChildren().addAll(tableTitle, reportTable, actionBox);
//         centerBox.getChildren().addAll(filterBox, tableBox);

//         return centerBox;
//     }

//     private TableView<Report> createReportTable() {
//         TableView<Report> table = new TableView<>();
//         table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
//         table.setPrefHeight(500);  // Taller table
//         table.setPrefWidth(1200);  // Wider table
//         table.setStyle("-fx-font-size: 16px;");  // Larger font

//         // Columns
//         TableColumn<Report, String> idCol = new TableColumn<>("ID");
//         idCol.setCellValueFactory(new PropertyValueFactory<>("id"));
//         idCol.setStyle("-fx-font-size: 16px;");  // Larger column header font

//         TableColumn<Report, String> stationCol = new TableColumn<>("Station");
//         stationCol.setCellValueFactory(new PropertyValueFactory<>("station"));
//         stationCol.setStyle("-fx-font-size: 16px;");

//         TableColumn<Report, String> typeCol = new TableColumn<>("Type");
//         typeCol.setCellValueFactory(new PropertyValueFactory<>("type"));
//         typeCol.setStyle("-fx-font-size: 16px;");

//         TableColumn<Report, String> dateCol = new TableColumn<>("Date");
//         dateCol.setCellValueFactory(new PropertyValueFactory<>("date"));
//         dateCol.setStyle("-fx-font-size: 16px;");

//         TableColumn<Report, String> statusCol = new TableColumn<>("Status");
//         statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));
//         statusCol.setStyle("-fx-font-size: 16px;");

//         TableColumn<Report, String> detailsCol = new TableColumn<>("Details");
//         detailsCol.setCellValueFactory(new PropertyValueFactory<>("details"));
//         detailsCol.setStyle("-fx-font-size: 16px;");

//         table.getColumns().addAll(idCol, stationCol, typeCol, dateCol, statusCol, detailsCol);

//         // Set fixed row height
//         table.setFixedCellSize(45);  // Taller rows

//         // Load data from ReportManager
//         ObservableList<Report> data = FXCollections.observableArrayList(ReportManager.getAllReports());
//         table.setItems(data);

//         return table;
//     }

//     private void returnToAdminDashboard() {
//         AdminDashboard adminDashboard = new AdminDashboard();
//         adminDashboard.setPrimaryStage(primaryStage);
//         Scene adminScene = new Scene(adminDashboard.createScreen(), 1360, 730);  // Adjusted size
//         primaryStage.setScene(adminScene);
//     }

//     private Button createHoverButton(String text, String color, String hoverColor) {
//         Button btn = new Button(text);
//         btn.setPrefWidth(200);  // Wider button
//         btn.setPrefHeight(45);  // Taller button
//         btn.setStyle("-fx-background-color: " + color + "; -fx-text-fill: white; " +
//                     "-fx-font-weight: bold; -fx-font-size: 16px; " +  // Larger font
//                     "-fx-background-radius: 10;");  // Larger radius
//         btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color: " + hoverColor + 
//                     "; -fx-text-fill: white; -fx-font-weight: bold; " +
//                     "-fx-font-size: 16px; -fx-background-radius: 10;"));
//         btn.setOnMouseExited(e -> btn.setStyle("-fx-background-color: " + color + 
//                     "; -fx-text-fill: white; -fx-font-weight: bold; " +
//                     "-fx-font-size: 16px; -fx-background-radius: 10;"));
//         return btn;
//     }

//     public void setCollectioScene(Scene collectioScene) {
//         this.collectioScene = collectioScene;
//     }
// }