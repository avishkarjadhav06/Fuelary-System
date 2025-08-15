package com.superx.View;

import com.superx.Model.PumpRegistrationModel;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class AdminDashboard {
    
    Stage primaryStage;
    Scene adminScene, pumpdetailScene, loginDetailScene;
    
    Button loginDetailBtn;
    Button requestNotificationBtn;
    Button pumpRegistrationBtn;
    Button fleetOwnersBtn;
    Button reportCollectionBtn;
    Button logoutBtn;
    Button logoutTopBtn;

    public void setAdminScene(Scene adminScene) {
        this.adminScene = adminScene;
    }

    public void setPrimaryStage(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

    public BorderPane createScreen() {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #cccccc;");

        StackPane topBar = createTopBar();
        root.setTop(topBar);

        // Wrap centerBox in ScrollPane
        ScrollPane scrollPane = new ScrollPane(createCenterBox());
        scrollPane.setFitToWidth(true);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent;");
        root.setCenter(scrollPane);

        return root;
    }

    private StackPane createTopBar() {
        StackPane topBar = new StackPane();
        topBar.setPadding(new Insets(20));
        topBar.setStyle("-fx-background-color: #0D47A1;");

        Label appName = new Label("Fuelary");
        appName.setFont(Font.font("Arial", 26));
        appName.setTextFill(Color.WHITE);
        appName.setStyle("-fx-font-weight: bold;");
        StackPane.setAlignment(appName, Pos.TOP_LEFT);
        StackPane.setMargin(appName, new Insets(0, 0, 0, 20));

        Label adminTitle = new Label("Admin Panel");
        adminTitle.setFont(Font.font("Arial", 20));
        adminTitle.setTextFill(Color.WHITE);
        adminTitle.setStyle("-fx-font-weight: bold;");
        StackPane.setAlignment(adminTitle, Pos.CENTER);

        logoutTopBtn = createHoverButton("Log Out", "#F44336", "#D32F2F");
        logoutTopBtn.setPrefHeight(32);
        StackPane.setAlignment(logoutTopBtn, Pos.TOP_RIGHT);
        StackPane.setMargin(logoutTopBtn, new Insets(0, 20, 0, 0));
        logoutTopBtn.setOnAction(e -> returnToLogin());

        topBar.getChildren().addAll(adminTitle, appName, logoutTopBtn);
        return topBar;
    }

    private VBox createCenterBox() {
        VBox centerBox = new VBox(20);
        centerBox.setPadding(new Insets(40));
        centerBox.setAlignment(Pos.TOP_CENTER);

        Label welcomeLabel = new Label("Welcome Administrator!");
        welcomeLabel.setFont(Font.font("Arial", 18));
        centerBox.getChildren().add(welcomeLabel);

        centerBox.getChildren().add(createFunctionCardBox());
        return centerBox;
    }

    private VBox createFunctionCardBox() {
        VBox cardBox = new VBox(20);
        cardBox.setAlignment(Pos.CENTER);

        Label functionsTitle = new Label("Admin Functions");
        functionsTitle.setFont(Font.font("Arial", 20));
        functionsTitle.setStyle("-fx-font-weight: bold;");
        functionsTitle.setPadding(new Insets(10, 0, 20, 0));

        GridPane grid = new GridPane();
        grid.setHgap(20);
        grid.setVgap(20);
        grid.setAlignment(Pos.CENTER);

        loginDetailBtn = createCardStyleButton("Login Detail");
        requestNotificationBtn = createCardStyleButton("Request Notification");
        pumpRegistrationBtn = createCardStyleButton("Pump Registration");
        fleetOwnersBtn = createCardStyleButton("Fleet Owners");
        reportCollectionBtn = createCardStyleButton("Report Collection");
        logoutBtn = createCardStyleButton("Logout");

        grid.add(loginDetailBtn, 0, 0);
        grid.add(requestNotificationBtn, 1, 0);
        grid.add(pumpRegistrationBtn, 2, 0);
        grid.add(fleetOwnersBtn, 0, 1);
        grid.add(reportCollectionBtn, 1, 1);
        grid.add(logoutBtn, 2, 1);

        loginDetailBtn.setOnAction(e -> navigateToLoginDetail());
        requestNotificationBtn.setOnAction(e -> navigateToRequestNotification());
        pumpRegistrationBtn.setOnAction(e -> gotofuelpumpdetails());
        fleetOwnersBtn.setOnAction(e -> navigateToFleetOwners());
        reportCollectionBtn.setOnAction(e -> navigateToReportCollection());
        logoutBtn.setOnAction(e -> returnToLogin());

        cardBox.getChildren().addAll(functionsTitle, grid);
        return cardBox;
    }

    private void gotofuelpumpdetails() {
        FuelPumpDetailsPage fuelPumpDetailsPage = new FuelPumpDetailsPage();
        fuelPumpDetailsPage.setPrimaryStage(primaryStage);
        pumpdetailScene = new Scene(fuelPumpDetailsPage.createScreen(),1540,790);
        fuelPumpDetailsPage.setPumpdetailScene(pumpdetailScene);
        primaryStage.setScene(pumpdetailScene);
        primaryStage.show();
    }

    private Button createCardStyleButton(String text) {
        Button btn = new Button(text);
        btn.setPrefWidth(400);
        btn.setPrefHeight(240);
        btn.setFont(Font.font("Arial", 25));
        btn.setStyle(
            "-fx-background-color: #e3f2fd;" + // light blue
            "-fx-text-fill: black;" +
            "-fx-font-weight: bold;" +
            "-fx-background-radius: 5;" +
            "-fx-border-color: #ccc;" +
            "-fx-border-width: 1;" +
            "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 5, 0, 2, 2);"
        );
        btn.setOnMouseEntered(e -> btn.setStyle(
            "-fx-background-color: #bbdefb;" + // slightly darker on hover
            "-fx-text-fill: black;" +
            "-fx-font-weight: bold;" +
            "-fx-background-radius: 5;" +
            "-fx-border-color: #bbb;" +
            "-fx-border-width: 1;" +
            "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.3), 6, 0, 3, 3);"
        ));
        btn.setOnMouseExited(e -> btn.setStyle(
            "-fx-background-color: #e3f2fd;" +
            "-fx-text-fill: black;" +
            "-fx-font-weight: bold;" +
            "-fx-background-radius: 5;" +
            "-fx-border-color: #ccc;" +
            "-fx-border-width: 1;" +
            "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 5, 0, 2, 2);"
        ));
        return btn;
    }

    private Button createHoverButton(String text, String color, String hoverColor) {
        Button btn = new Button(text);
        btn.setPrefWidth(100);
        btn.setPrefHeight(30);
        btn.setStyle("-fx-background-color: " + color + "; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 10;");
        btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color: " + hoverColor + "; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 10;"));
        btn.setOnMouseExited(e -> btn.setStyle("-fx-background-color: " + color + "; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 10;"));
        return btn;
    }

    private void navigateToLoginDetail() {
        LoginDetailPage loginDetailPage = new LoginDetailPage();
        loginDetailPage.setPrimaryStage(primaryStage);
        loginDetailScene = new Scene(loginDetailPage.createScreen(), 1540,790);
        loginDetailPage.setLoginDetailScene(loginDetailScene);
        primaryStage.setScene(loginDetailScene);
    }

    private void navigateToRequestNotification() {
        RequestNotificationPage requestPage = new RequestNotificationPage();
        requestPage.setPrimaryStage(primaryStage);
        Scene requestScene = new Scene(requestPage.createScreen(),1540,790);
        primaryStage.setScene(requestScene);
    }

    private void navigateToFleetOwners() {
        FleetDetailPage fleetPage = new FleetDetailPage();
        fleetPage.setPrimaryStage(primaryStage);
        Scene fleetScene = new Scene(fleetPage.createScreen(), 1540,790);
        primaryStage.setScene(fleetScene);
    }

    private void navigateToReportCollection() {
        ReportCollectionPage reportPage = new ReportCollectionPage();
        reportPage.setPrimaryStage(primaryStage);
        Scene reportScene = new Scene(reportPage.createScreen(), 1540,790);
        primaryStage.setScene(reportScene);
    }

    private void returnToLogin() {
        LoginPage loginPage = new LoginPage();
        loginPage.start(primaryStage);
    }
}