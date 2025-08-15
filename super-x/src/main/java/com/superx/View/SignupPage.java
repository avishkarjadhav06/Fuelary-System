package com.superx.View;
import com.superx.Controller.AuthDatabase;
import com.superx.Model.UserModel;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class SignupPage {
    Scene signupScene, loginScene;
    Stage SignupStage;

    public void setsignupScene(Scene signupScene) {
        this.signupScene = signupScene;
    }

    public void setSignupStage(Stage signupStage) {
        this.SignupStage = signupStage;
    }

    public VBox createScreen() {
        // Left side panel with logo
        Image img = new Image("Assets/Images/signup page image/fuelarylogo.png");
        ImageView imgView = new ImageView(img);
        imgView.setFitHeight(200);
        imgView.setFitWidth(200);
        Label label = new Label("FUELARY");
        label.setFont(Font.font(null, FontWeight.BOLD, 40));
        label.setStyle("-fx-stroke:white");
        label.setTextFill(Color.WHITE);        
        VBox vb = new VBox(10, imgView, label);
        vb.setStyle("-fx-padding:40;-fx-background-color:#1A7D76");
        vb.setAlignment(Pos.CENTER);
        vb.setPrefWidth(670);      
        vb.setPrefHeight(700);

        // Right side panel with form
        Text signup = new Text("Sign up");
        signup.setFont(Font.font(null, FontWeight.BOLD, 40));
       
        TextField name = new TextField();
        name.setStyle("-fx-background-radius:7");
        name.setPrefWidth(400);
        name.setPrefHeight(50);
        name.setPromptText("Enter Full name");

        TextField email = new TextField();
        email.setStyle("-fx-background-radius:7");
        email.setPrefWidth(400);
        email.setPrefHeight(50);
        email.setPromptText("Enter Email Address");

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Enter Password");
        passwordField.setStyle("-fx-background-radius:7");   
        passwordField.setPrefWidth(400);
        passwordField.setPrefHeight(50);    

        PasswordField confirmpassfield = new PasswordField();
        confirmpassfield.setPromptText("Confirm Password");
        confirmpassfield.setStyle("-fx-background-radius:7");
        confirmpassfield.setPrefWidth(400);
        confirmpassfield.setPrefHeight(50);

        ComboBox<String> userTypeCombo = new ComboBox<>();
        userTypeCombo.setPromptText("Select User Type");
        userTypeCombo.getItems().addAll("User","Pump Registration");
        userTypeCombo.setStyle("-fx-background-radius:7");
        userTypeCombo.setPrefWidth(400);
        userTypeCombo.setPrefHeight(50);
        
        Label messageLabel = new Label();
        messageLabel.setTextFill(Color.RED);
        messageLabel.setStyle("-fx-font-weight: bold");

        Button signupButton = new Button("Sign Up");
        signupButton.setPrefWidth(400);
        signupButton.setStyle("-fx-background-color: #1b55f5ff; -fx-text-fill: white; -fx-background-radius:15");
        
        signupButton.setOnAction(e -> {
            messageLabel.setText("");
            
            // Validate inputs
            if (name.getText().isEmpty() || email.getText().isEmpty() || 
                passwordField.getText().isEmpty() || confirmpassfield.getText().isEmpty() || 
                userTypeCombo.getValue() == null) {
                messageLabel.setText("All fields are required!");
                return;
            }
            
            if (passwordField.getText().length() < 6) {
                messageLabel.setText("Password must be at least 6 characters long!");
                return;
            }

            if (!passwordField.getText().equals(confirmpassfield.getText())) {
                messageLabel.setText("Passwords do not match!");
                return;
            }

            try {
                // Create user object
                UserModel userSignUppObj = new UserModel();
                userSignUppObj.setEmail(email.getText());
                userSignUppObj.setFullName(name.getText());
                userSignUppObj.setPassword(passwordField.getText());
                userSignUppObj.setUserId(email.getText());
                userSignUppObj.setUserType(userTypeCombo.getValue());
                // authDatabase =new AuthDatabase();
                AuthDatabase.addUsertofirebase(userSignUppObj);
                
                
                    // Show success message
                    messageLabel.setTextFill(Color.GREEN);
                    messageLabel.setText("Registration successful!");
                    
                    // Clear form
                    name.clear();
                    email.clear();
                    passwordField.clear();
                    confirmpassfield.clear();
                    userTypeCombo.getSelectionModel().clearSelection();

                    
                        // Default navigation when back is null
                        if (SignupStage != null && loginScene != null) {
                            SignupStage.setScene(loginScene);
                        }               
            } catch (Exception ex) {
                messageLabel.setTextFill(Color.RED);
                messageLabel.setText("Error during registration: " + ex.getMessage());
                ex.printStackTrace();
            }
        });

        // Login link
        Text tx = new Text("Already have an account?");
        Text login = new Text("Log in");
        login.setFill(Color.BLUE);
        login.setOnMouseClicked(e -> {
            
                if (SignupStage != null && loginScene != null) {
                SignupStage.setScene(loginScene);
            }else{
                LoginPage loginPage = new LoginPage();
                Stage newStage = SignupStage != null ? SignupStage : new Stage();
                loginPage.start(newStage);
                if (SignupStage == null) {
                    newStage.show();
                }
            }
            
        });

        // Car image at bottom
        Image img2 = new Image("Assets/Images/signup page image/car image.png");
        ImageView imgView2 = new ImageView(img2);
        imgView2.setFitHeight(200);
        imgView2.setFitWidth(300);
        
        // Right side form layout
        VBox vb2 = new VBox(15, signup, name, email, passwordField, confirmpassfield, 
                           userTypeCombo, signupButton, messageLabel, tx, login, imgView2);
        vb2.setPadding(new Insets(100, 130, 100, 130)); 
        vb2.setAlignment(Pos.TOP_CENTER);
        
        // Combine both sides
        HBox hb = new HBox(vb, vb2); 
        VBox vb3 = new VBox(hb);
        return vb3;
    }
}