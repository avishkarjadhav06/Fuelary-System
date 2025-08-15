package com.superx.View;

import java.util.Map;

import com.superx.Controller.AuthDatabase;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class LoginPage extends Application {

    Scene loginScene, signupScene, scene, dashboardScene, pumpScene, adminScene;
    Stage loginStage;

    public void setloginsc(Scene scene) {
        this.scene = scene;
    }

    public void setSignupStage(Stage loginStage) {
        this.loginStage = loginStage;
    }

    @Override
    public void start(Stage primaryStage) {
        BorderPane root = new BorderPane();

        // Split HBox
        HBox splitPane = new HBox();
        splitPane.setPrefSize(1540, 790);

        // ========== LEFT PANEL ==========
        VBox leftPane = new VBox(10);
        leftPane.setPadding(new Insets(80, 60, 60, 100));
        leftPane.setSpacing(25);
        leftPane.setStyle("-fx-background-color: white;");
        leftPane.setPrefWidth(770);

        Label helloLabel = new Label("Hello!");
        helloLabel.setFont(Font.font("Arial", FontWeight.EXTRA_BOLD, 52));
        helloLabel.setTextFill(Color.BLACK);

        Label welcomeLabel = new Label("Welcome back to the community\n\nhere we are to serve you\n\nBuilt with care, trusted by drivers.");
        welcomeLabel.setFont(Font.font("Arial", 20));
        welcomeLabel.setTextFill(Color.GRAY);

        TextField emailField = new TextField();
        emailField.setPromptText("Your email");
        styleInput(emailField);

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");
        styleInput(passwordField);

        Button loginButton = new Button("Log in");
        loginButton.setPrefWidth(620);
        loginButton.setPrefHeight(50);
        loginButton.setStyle("-fx-background-color: black; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 12;");
        loginButton.setFont(Font.font("Arial", FontWeight.BOLD, 18));

        Label messageLabel = new Label();
        messageLabel.setTextFill(Color.RED);
        messageLabel.setStyle("-fx-font-weight: bold");
        messageLabel.setFont(Font.font(16));

        loginButton.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent arg0) {
                messageLabel.setText("");

                if (emailField.getText().isEmpty() || passwordField.getText().isEmpty()) {
                    messageLabel.setText("All fields are required!");
                    return;
                }
                if (emailField.getText().equals("admin1@gmail.com") && passwordField.getText().equals("admin00")) {
                    emailField.clear();
                    passwordField.clear();
                    gotoAdminPage();
                    loginStage.setScene(adminScene);
                    return;
                }

                if (emailField.getText() != null && passwordField != null) {
                    try {
                        Map<String, Object> userData = new AuthDatabase().checkUser(emailField.getText());
                        Object emailid = userData.get("email");
                        Object password = userData.get("password");
                        Object typeObject = userData.get("type");
                        if (emailid != null || emailid.equals(emailField.getText()) || password != null
                                || password.equals(passwordField.getText())) {

                            emailField.clear();
                            passwordField.clear();
                            if (typeObject != null && typeObject.equals("User")) {
                                gotoDashboard();
                                loginStage.setScene(dashboardScene);

                            } else if (typeObject != null && typeObject.equals("Pump Registration")) {

                                gotoPumpDashboard();
                                loginStage.setScene(pumpScene);

                            } else {
                                messageLabel.setText("Incorrect Email ID or Password !!");
                            }
                        }
                    } catch (Exception e) {
                        messageLabel.setText("login Failed");
                        e.printStackTrace();
                    }
                }
            }
        });

        Label signUpText = new Label("Don't have an account?");
        signUpText.setFont(Font.font("Arial", 16));
        Hyperlink signUpLink = new Hyperlink("Sign up");
        signUpLink.setOnMouseClicked(e -> {
            goToSignup();
            loginStage.setScene(signupScene);
        });

        signUpLink.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        signUpLink.setTextFill(Color.DODGERBLUE);
        HBox signUpRow = new HBox(signUpText, signUpLink);
        signUpRow.setAlignment(Pos.CENTER);
        signUpRow.setSpacing(8);

        leftPane.getChildren().addAll(
                helloLabel, welcomeLabel, emailField, passwordField, loginButton, messageLabel, signUpRow);

        // ========== RIGHT PANEL ==========
        StackPane rightPane = new StackPane();
        rightPane.setPrefWidth(770);

        BackgroundFill gradientFill = new BackgroundFill(
                new LinearGradient(0, 0, 1, 1, true, CycleMethod.NO_CYCLE,
                        new Stop(0, Color.web("#3f51b5")),
                        new Stop(1, Color.web("#8e24aa"))),
                new CornerRadii(0, 40, 40, 0, false), Insets.EMPTY
        );
        rightPane.setBackground(new Background(gradientFill));

        Label fuelaryLabel = new Label("Fuelary");
        fuelaryLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 54));
        fuelaryLabel.setTextFill(Color.WHITE);
        StackPane.setAlignment(fuelaryLabel, Pos.TOP_LEFT);
        StackPane.setMargin(fuelaryLabel, new Insets(40, 0, 0, 280));

        Image img = new Image("Assets/Images/signup page image/fuelarylogo.png");
        ImageView imgView = new ImageView(img);
        imgView.setFitHeight(200);
        imgView.setFitWidth(200);
        StackPane.setAlignment(imgView, Pos.TOP_LEFT);
        StackPane.setMargin(imgView, new Insets(160, 0, 0, 280));

        VBox messageBox = new VBox(20);
        messageBox.setAlignment(Pos.TOP_LEFT);
        messageBox.setPadding(new Insets(450, 80, 100, 130));  // Positioned below the logo

        Label title = new Label("Discover the hidden gems of the\nworld, one step at a time.");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 28));
        title.setTextFill(Color.WHITE);

        Label subtitle = new Label("Get the facts behind every fill — Fuelary gives you the power of fuel analytics");
        subtitle.setFont(Font.font("Arial", 18));
        subtitle.setTextFill(Color.LIGHTGRAY);

        messageBox.getChildren().addAll(title, subtitle);
        rightPane.getChildren().addAll(fuelaryLabel, imgView, messageBox);

        // Final layout
        splitPane.getChildren().addAll(leftPane, rightPane);
        root.setCenter(splitPane);

        Scene scene = new Scene(root, 1540, 790);
        loginScene = scene;
        loginStage = primaryStage;
        primaryStage.setScene(scene);
        primaryStage.setTitle("Fuelary Login");
        primaryStage.show();
    }

    private void styleInput(TextField field) {
        field.setPrefWidth(400);
        field.setPrefHeight(50);
        field.setStyle("-fx-background-radius: 10; -fx-background-color: #f5f5f5; -fx-prompt-text-fill: #888;");
        field.setFont(Font.font(16));
    }

    private void goToSignup() {
        SignupPage signupPage = new SignupPage();
        signupPage.setSignupStage(loginStage);
        signupScene = new Scene(signupPage.createScreen(), 1540, 790);
        signupPage.setsignupScene(loginScene);
    }

    private void goback() {
        loginStage.setScene(loginScene);
    }

    private void gotoDashboard() {
        Dashboard dashboard = new Dashboard();
        dashboard.setDashStage(loginStage);
        dashboard.setDashScene(loginScene);
        dashboardScene = new Scene(dashboard.createSceneHBox(this::goback), 1540, 790);
        loginStage.setScene(dashboardScene);
    }

    private void gotoPumpDashboard() {
        PumpRegistrationView pump = new PumpRegistrationView();
        pump.setPrimaryStage(loginStage);
        pumpScene = new Scene(pump.createView(), 1540, 790);
        pump.setLoginScene(loginScene);
    }

    private void gotoAdminPage() {
        AdminDashboard adminDashboard = new AdminDashboard();
        adminDashboard.setPrimaryStage(loginStage);
        adminScene = new Scene(adminDashboard.createScreen(), 1540, 790);
        adminDashboard.setAdminScene(adminScene);
    }
}
