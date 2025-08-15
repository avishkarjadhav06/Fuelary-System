package com.superx.View;

import com.superx.Controller.PumpRegistrationController;
import com.superx.Model.PumpDetails;
import com.superx.Model.PumpRegistrationModel;

import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class PumpRegistrationView {
    private Stage primaryStage;
    private Scene loginScene;

    private Scene pumpRequestScene;
    private TextField stationNameField;
    private TextField ownerNameField;
    private TextField emailField;
    private TextField contactField;
    private TextField addressField;
    private TextField licenseField;
    private ListView<String> fuelTypeList;
    private Button submitBtn;
    private Button logoutBtn;

    private Runnable onLogoutHandler;
    private Runnable onSubmitHandler;

    public VBox createView() {
        BorderPane layout = new BorderPane();

        // === Sidebar ===
        VBox sidebar = new VBox(30);  // Increased spacing
        sidebar.setPadding(new Insets(40));  // Increased padding
        sidebar.setAlignment(Pos.TOP_CENTER);
        sidebar.setPrefWidth(260);  // Wider sidebar
        sidebar.setStyle("-fx-background-color: linear-gradient(to bottom, #04183d, #0a2a6a)");

        Label menuLabel = new Label("Menu");
        menuLabel.setFont(Font.font("Arial", FontWeight.BOLD, 22));  // Larger font
        menuLabel.setTextFill(Color.WHITE);

        Button dashboardBtn = new Button("Dashboard");
        Button requestDetailsBtn = new Button("Request Details");
        Button backBtn = new Button("LogOut");

        for (Button btn : new Button[]{dashboardBtn, requestDetailsBtn, backBtn}) {
            btn.setPrefWidth(200);  // Wider buttons
            btn.setPrefHeight(45);  // Taller buttons
            btn.setStyle("-fx-background-color: white; -fx-text-fill: #1A7D76; " +
                        "-fx-background-radius: 12; -fx-font-size: 16px;");  // Larger radius and font
        }

        // Sidebar actions
        dashboardBtn.setOnAction(e -> {
            System.out.println("Navigate to Dashboard");
        });

        requestDetailsBtn.setOnAction(e -> {
            pumpdashrequestFuel requestPage = new pumpdashrequestFuel();
            requestPage.setStatusStage(primaryStage);
            requestPage.setReturnToPumpRegistration(() -> {
                Scene regScene = new Scene(createView(), 1540, 790);  // Updated size
                primaryStage.setScene(regScene);
            });
            pumpRequestScene = new Scene(requestPage.createScreen(), 1540, 790);  // Updated size
            primaryStage.setScene(pumpRequestScene);
        });

        backBtn.setOnAction(e -> {
            if (loginScene != null && primaryStage != null) {
                clearForm();
                primaryStage.setScene(loginScene);
                primaryStage.setTitle("Fuelary - Login");
            }
        });

        sidebar.getChildren().addAll(menuLabel, dashboardBtn, requestDetailsBtn, backBtn);

        // === Form section ===
        Text title = new Text("Pump Registration");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 42));  // Larger font
        title.setFill(Color.web("#1A7D76"));

        stationNameField = createTextField("Enter Station Name");
        ownerNameField = createTextField("Enter Owner Name");
        emailField = createTextField("Enter Email Address");
        addressField = createTextField("Enter Station Address");
        contactField = createTextField("Enter Contact Number");
        licenseField = createTextField("Enter License Number");

        fuelTypeList = new ListView<>();
        fuelTypeList.getItems().addAll("Petrol,Diesel", "Petrol,Diesel,CNG", "CNG", "EV");
        fuelTypeList.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
        fuelTypeList.setPrefHeight(150);  // Taller list
        fuelTypeList.setMaxWidth(600);  // Wider list
        fuelTypeList.setStyle("-fx-background-radius: 10; -fx-font-size: 16px;");  // Larger radius and font

        Label messageLabel = new Label();
        messageLabel.setTextFill(Color.RED);
        messageLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 16px;");  // Larger font

        submitBtn = createButton("Submit", "#1b55f5ff");
        submitBtn.setOnAction(e -> {
            PumpDetails pumpdetailsinmodel = new PumpDetails();
           
            messageLabel.setText("");
            
            // Validate inputs
            if (stationNameField.getText().isEmpty() || ownerNameField.getText().isEmpty() || 
                emailField.getText().isEmpty() || addressField.getText().isEmpty() || 
                contactField.getText().isEmpty() || licenseField.getText().isEmpty()) {
                messageLabel.setText("All fields are required!");
                return;
            }

            try {
                // Create user object
                PumpDetails pumpobj = new PumpDetails();
                pumpobj.setPumpName(stationNameField.getText());
                pumpobj.setOwnerName(ownerNameField.getText());
                pumpobj.setEmail(emailField.getText());
                pumpobj.setAddress(addressField.getText());
                pumpobj.setContactNumber(contactField.getText());
                pumpobj.setFuelType((fuelTypeList).getSelectionModel().getSelectedItem());
                pumpobj.setLicense(licenseField.getText());
                
                PumpRegistrationController.addPumpdetailstofirebase(pumpobj);
                
                // Show success message
                messageLabel.setTextFill(Color.GREEN);
                messageLabel.setText("Registration successful!");
            } catch(Exception ex) {
                messageLabel.setTextFill(Color.RED);
                messageLabel.setText("Error during registration: " + ex.getMessage());
                ex.printStackTrace();
            }
            
            if (validateForm()) {
                if (onSubmitHandler != null) {
                    onSubmitHandler.run();
                }
                clearForm();
            }
        });

        VBox form = new VBox(20, title,
                stationNameField, ownerNameField, emailField,
                addressField, contactField, licenseField,
                fuelTypeList, submitBtn, messageLabel);
        form.setAlignment(Pos.CENTER);
        form.setPadding(new Insets(60));  // More padding
        form.setStyle("-fx-background-color: #f4f4f4;");

        layout.setLeft(sidebar);
        layout.setCenter(form);

        VBox wrapper = new VBox(layout);
        return wrapper;
    }       

    private boolean validateForm() {
        return !stationNameField.getText().isEmpty() &&
               !ownerNameField.getText().isEmpty() &&
               !emailField.getText().isEmpty() &&
               !addressField.getText().isEmpty() &&
               !contactField.getText().isEmpty() &&
               !licenseField.getText().isEmpty() &&
               !fuelTypeList.getSelectionModel().getSelectedItems().isEmpty();
    }

    private TextField createTextField(String prompt) {
        TextField tf = new TextField();
        tf.setPromptText(prompt);
        tf.setPrefWidth(600);  // Wider fields
        tf.setPrefHeight(60);  // Taller fields
        tf.setStyle("-fx-background-radius: 10; -fx-font-size: 16px;");  // Larger radius and font
        return tf;
    }

    private Button createButton(String text, String color) {
        Button btn = new Button(text);
        btn.setPrefWidth(400);  // Wider button
        btn.setPrefHeight(50);  // Taller button
        btn.setStyle("-fx-background-color: " + color + "; -fx-text-fill: white; " +
                    "-fx-background-radius: 15; -fx-font-size: 18px;");  // Larger radius and font
        return btn;
    }

    private void clearForm() {
        stationNameField.clear();
        ownerNameField.clear();
        emailField.clear();
        contactField.clear();
        addressField.clear();
        licenseField.clear();
        fuelTypeList.getSelectionModel().clearSelection();
    }

    // Setters
    public void setOnLogoutHandler(Runnable onLogoutHandler) {
        this.onLogoutHandler = onLogoutHandler;
    }

    public void setOnSubmitHandler(Runnable onSubmitHandler) {
        this.onSubmitHandler = onSubmitHandler;
    }

    public void setPrimaryStage(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

    public void setLoginScene(Scene loginScene) {
        this.loginScene = loginScene;
    }

    // Getters
    public TextField getStationNameField() { return stationNameField; }
    public TextField getOwnerNameField() { return ownerNameField; }
    public TextField getEmailField() { return emailField; }
    public TextField getContactField() { return contactField; }
    public TextField getAddressField() { return addressField; }
    public TextField getLicenseField() { return licenseField; }
    public ListView<String> getFuelTypeList() { return fuelTypeList; }
    public Button getSubmitBtn() { return submitBtn; }
    public Button getLogoutBtn() { return logoutBtn; }
}

























// package com.superx.View;

// import com.superx.Controller.PumpRegistrationController;
// import com.superx.Model.PumpDetails;
// import com.superx.Model.PumpRegistrationModel;

// import javafx.application.Platform;
// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.Scene;
// import javafx.scene.control.*;
// import javafx.scene.layout.*;
// import javafx.scene.paint.Color;
// import javafx.scene.text.Font;
// import javafx.scene.text.FontWeight;
// import javafx.scene.text.Text;
// import javafx.stage.Stage;

// public class PumpRegistrationView {
//     private Stage primaryStage;
//     private Scene loginScene;

//     private Scene pumpRequestScene;
//     private TextField stationNameField;
//     private TextField ownerNameField;
//     private TextField emailField;
//     private TextField contactField;
//     private TextField addressField;
//     private TextField licenseField;
//     private ListView<String> fuelTypeList;
//     private Button submitBtn;
//     private Button logoutBtn;

//     private Runnable onLogoutHandler;
//     private Runnable onSubmitHandler;

//     public VBox createView() {
//         BorderPane layout = new BorderPane();

//         // === Sidebar ===
//         VBox sidebar = new VBox(25);  // Increased spacing
//         sidebar.setPadding(new Insets(40));  // Increased padding
//         sidebar.setAlignment(Pos.TOP_CENTER);
//         sidebar.setPrefWidth(250);  // Wider sidebar
//         sidebar.setStyle("-fx-background-color: #1A7D76;");

//         Label menuLabel = new Label("Menu");
//         menuLabel.setFont(Font.font("Arial", FontWeight.BOLD, 22));  // Larger font
//         menuLabel.setTextFill(Color.WHITE);

//         Button dashboardBtn = new Button("Dashboard");
//         Button requestDetailsBtn = new Button("Request Details");
//         Button backBtn = new Button("LogOut");

//         for (Button btn : new Button[]{dashboardBtn, requestDetailsBtn, backBtn}) {
//             btn.setPrefWidth(200);  // Wider buttons
//             btn.setPrefHeight(45);  // Taller buttons
//             btn.setStyle("-fx-background-color: white; -fx-text-fill: #1A7D76; " +
//                         "-fx-background-radius: 12; -fx-font-size: 16px;");  // Larger radius and font
//         }

//         // Sidebar actions
//         dashboardBtn.setOnAction(e -> {
//             System.out.println("Navigate to Dashboard");
//         });

//         requestDetailsBtn.setOnAction(e -> {
//             pumpdashrequestFuel requestPage = new pumpdashrequestFuel();
//             requestPage.setStatusStage(primaryStage);
//             requestPage.setReturnToPumpRegistration(() -> {
//                 Scene regScene = new Scene(createView(), 1360, 730);  // Adjusted size
//                 primaryStage.setScene(regScene);
//             });
//             pumpRequestScene = new Scene(requestPage.createScreen(), 1360, 730);  // Adjusted size
//             primaryStage.setScene(pumpRequestScene);
//         });

//         backBtn.setOnAction(e -> {
//             if (loginScene != null && primaryStage != null) {
//                 clearForm();
//                 primaryStage.setScene(loginScene);
//                 primaryStage.setTitle("Fuelary - Login");
//             }
//         });

//         sidebar.getChildren().addAll(menuLabel, dashboardBtn, requestDetailsBtn, backBtn);

//         // === Form section ===
//         Text title = new Text("Pump Registration");
//         title.setFont(Font.font("Arial", FontWeight.BOLD, 42));  // Larger font
//         title.setFill(Color.web("#1A7D76"));

//         stationNameField = createTextField("Enter Station Name");
//         ownerNameField = createTextField("Enter Owner Name");
//         emailField = createTextField("Enter Email Address");
//         addressField = createTextField("Enter Station Address");
//         contactField = createTextField("Enter Contact Number");
//         licenseField = createTextField("Enter License Number");

//         fuelTypeList = new ListView<>();
//         fuelTypeList.getItems().addAll("Petrol,Diesel", "Petrol,Diesel,CNG", "CNG", "EV");
//         fuelTypeList.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
//         fuelTypeList.setPrefHeight(150);  // Taller list
//         fuelTypeList.setMaxWidth(600);  // Wider list
//         fuelTypeList.setStyle("-fx-background-radius: 10; -fx-font-size: 16px;");  // Larger radius and font

//         Label messageLabel = new Label();
//         messageLabel.setTextFill(Color.RED);
//         messageLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 16px;");  // Larger font

//         submitBtn = createButton("Submit", "#1b55f5ff");
//         submitBtn.setOnAction(e -> {
//             PumpDetails pumpdetailsinmodel = new PumpDetails();
           
//             messageLabel.setText("");
            
//             // Validate inputs
//             if (stationNameField.getText().isEmpty() || ownerNameField.getText().isEmpty() || 
//                 emailField.getText().isEmpty() || addressField.getText().isEmpty() || 
//                 contactField.getText().isEmpty() || licenseField.getText().isEmpty()) {
//                 messageLabel.setText("All fields are required!");
//                 return;
//             }

//             try {
//                 // Create user object
//                 PumpDetails pumpobj = new PumpDetails();
//                 pumpobj.setPumpName(stationNameField.getText());
//                 pumpobj.setOwnerName(ownerNameField.getText());
//                 pumpobj.setEmail(emailField.getText());
//                 pumpobj.setAddress(addressField.getText());
//                 pumpobj.setContactNumber(contactField.getText());
//                 pumpobj.setFuelType((fuelTypeList).getSelectionModel().getSelectedItem());
//                 pumpobj.setLicense(licenseField.getText());
                
//                 PumpRegistrationController.addPumpdetailstofirebase(pumpobj);
                
//                 // Show success message
//                 messageLabel.setTextFill(Color.GREEN);
//                 messageLabel.setText("Registration successful!");
//             } catch(Exception ex) {
//                 messageLabel.setTextFill(Color.RED);
//                 messageLabel.setText("Error during registration: " + ex.getMessage());
//                 ex.printStackTrace();
//             }
            
//             if (validateForm()) {
//                 if (onSubmitHandler != null) {
//                     onSubmitHandler.run();
//                 }
//                 clearForm();
//             }
//         });

//         VBox form = new VBox(20, title,
//                 stationNameField, ownerNameField, emailField,
//                 addressField, contactField, licenseField,
//                 fuelTypeList, submitBtn, messageLabel);
//         form.setAlignment(Pos.CENTER);
//         form.setPadding(new Insets(60));  // More padding
//         form.setStyle("-fx-background-color: #f4f4f4;");

//         layout.setLeft(sidebar);
//         layout.setCenter(form);

//         VBox wrapper = new VBox(layout);
//         return wrapper;
//     }       

//     private boolean validateForm() {
//         return !stationNameField.getText().isEmpty() &&
//                !ownerNameField.getText().isEmpty() &&
//                !emailField.getText().isEmpty() &&
//                !addressField.getText().isEmpty() &&
//                !contactField.getText().isEmpty() &&
//                !licenseField.getText().isEmpty() &&
//                !fuelTypeList.getSelectionModel().getSelectedItems().isEmpty();
//     }

//     private TextField createTextField(String prompt) {
//         TextField tf = new TextField();
//         tf.setPromptText(prompt);
//         tf.setPrefWidth(600);  // Wider fields
//         tf.setPrefHeight(60);  // Taller fields
//         tf.setStyle("-fx-background-radius: 10; -fx-font-size: 16px;");  // Larger radius and font
//         return tf;
//     }

//     private Button createButton(String text, String color) {
//         Button btn = new Button(text);
//         btn.setPrefWidth(400);  // Wider button
//         btn.setPrefHeight(50);  // Taller button
//         btn.setStyle("-fx-background-color: " + color + "; -fx-text-fill: white; " +
//                     "-fx-background-radius: 15; -fx-font-size: 18px;");  // Larger radius and font
//         return btn;
//     }

//     private void clearForm() {
//         stationNameField.clear();
//         ownerNameField.clear();
//         emailField.clear();
//         contactField.clear();
//         addressField.clear();
//         licenseField.clear();
//         fuelTypeList.getSelectionModel().clearSelection();
//     }

//     // Setters
//     public void setOnLogoutHandler(Runnable onLogoutHandler) {
//         this.onLogoutHandler = onLogoutHandler;
//     }

//     public void setOnSubmitHandler(Runnable onSubmitHandler) {
//         this.onSubmitHandler = onSubmitHandler;
//     }

//     public void setPrimaryStage(Stage primaryStage) {
//         this.primaryStage = primaryStage;
//     }

//     public void setLoginScene(Scene loginScene) {
//         this.loginScene = loginScene;
//     }

//     // Getters
//     public TextField getStationNameField() { return stationNameField; }
//     public TextField getOwnerNameField() { return ownerNameField; }
//     public TextField getEmailField() { return emailField; }
//     public TextField getContactField() { return contactField; }
//     public TextField getAddressField() { return addressField; }
//     public TextField getLicenseField() { return licenseField; }
//     public ListView<String> getFuelTypeList() { return fuelTypeList; }
//     public Button getSubmitBtn() { return submitBtn; }
//     public Button getLogoutBtn() { return logoutBtn; }
// }