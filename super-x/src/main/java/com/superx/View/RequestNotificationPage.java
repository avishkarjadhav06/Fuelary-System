package com.superx.View;

import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class RequestNotificationPage {

    private Stage primaryStage;
    
    public void setPrimaryStage(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

    public BorderPane createScreen() {
        BorderPane root = new BorderPane();
        root.setPrefSize(1360, 730);  // Set preferred size to match scene

        // === Top App Bar ===
        StackPane topBar = createTopBar();
        root.setTop(topBar);

        // === Center Content ===
        ScrollPane centerContent = createCenterContent();
        root.setCenter(centerContent);

        return root;
    }

    private StackPane createTopBar() {
        StackPane topBar = new StackPane();
        topBar.setPadding(new Insets(20));
        topBar.setStyle("-fx-background-color: #0D47A1;");
        topBar.setPrefHeight(80);  // Fixed height for top bar

        // App name label
        Label appName = new Label("Fuelary");
        appName.setFont(Font.font("Arial", 26));
        appName.setTextFill(Color.WHITE);
        appName.setStyle("-fx-font-weight: bold;");
        StackPane.setAlignment(appName, Pos.TOP_LEFT);
        StackPane.setMargin(appName, new Insets(0, 0, 0, 20));

        // Title label
        Label pageTitle = new Label("Emergency Fuel Requests");
        pageTitle.setFont(Font.font("Arial", 20));
        pageTitle.setTextFill(Color.WHITE);
        pageTitle.setStyle("-fx-font-weight: bold;");
        StackPane.setAlignment(pageTitle, Pos.CENTER);

        // Back button
        Button backButton = createHoverButton("Back", "#FFFFFF", "#EEEEEE");
        backButton.setStyle("-fx-text-fill: #0D47A1;");
        backButton.setPrefHeight(32);
        StackPane.setAlignment(backButton, Pos.TOP_RIGHT);
        StackPane.setMargin(backButton, new Insets(0, 20, 0, 0));
        backButton.setOnAction(e -> returnToAdminDashboard());

        topBar.getChildren().addAll(pageTitle, appName, backButton);
        return topBar;
    }

    private ScrollPane createCenterContent() {
        VBox contentBox = new VBox(20);
        contentBox.setPadding(new Insets(30));
        contentBox.setAlignment(Pos.TOP_CENTER);
        contentBox.setStyle("-fx-background-color: #F4F4F4;");
        contentBox.setPrefSize(1360, 650);  // Adjusted height

        // Sample request cards - now with wider cards
        for (int i = 1; i <= 5; i++) {
            contentBox.getChildren().add(createRequestCard(i));
        }

        ScrollPane scrollPane = new ScrollPane(contentBox);
        scrollPane.setFitToWidth(true);
        scrollPane.setFitToHeight(true);
        scrollPane.setStyle("-fx-background-color: transparent;");
        return scrollPane;
    }

    private VBox createRequestCard(int requestId) {
        VBox card = new VBox(10);
        card.setPadding(new Insets(15));
        card.setStyle("-fx-background-color: white; -fx-border-color: #CCCCCC; -fx-border-radius: 10; -fx-background-radius: 10;");
        card.setPrefWidth(1200);  // Wider cards to utilize the extra width

        Label requestLabel = new Label(
            "Request ID: REQ" + requestId + "\n" +
            "Station Name: Sample Station " + requestId + "\n" +
            "Fuel Type: CNG\n" +
            "Quantity: 500L\n" +
            "Requested At: 2025-07-22 12:00 PM\n" +
            "Status: Pending"
        );
        requestLabel.setFont(Font.font("Arial", 14));

        HBox buttonBox = new HBox(10);
        buttonBox.setAlignment(Pos.CENTER_RIGHT);
        
        Button approveBtn = createHoverButton("Approve", "#4CAF50", "#388E3C");
        Button rejectBtn = createHoverButton("Reject", "#F44336", "#D32F2F");
        
        buttonBox.getChildren().addAll(rejectBtn, approveBtn);
        card.getChildren().addAll(requestLabel, buttonBox);

        return card;
    }

    private void returnToAdminDashboard() {
        AdminDashboard adminDashboard = new AdminDashboard();
        adminDashboard.setPrimaryStage(primaryStage);
        Scene adminScene = new Scene(adminDashboard.createScreen(), 1540, 790);  // Updated scene size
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
}