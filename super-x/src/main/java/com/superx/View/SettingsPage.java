package com.superx.View;

import com.superx.Controller.AuthDatabase;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class SettingsPage {

    Scene settingsScene, dashScene, cngScene, newsScene, SOSPageScene, fleetScene, chatbotScene, aboutUsScene, reportScene;
    Stage settingsStage;

    public void setSettingsScene(Scene scene) {
        this.settingsScene = scene;
    }

    public void setSettingsStage(Stage stage) {
        this.settingsStage = stage;
    }

    public Parent createScreen(Runnable back) {
        // Sidebar
        VBox sidebar = new VBox(20);
        sidebar.setPadding(new Insets(30));
        sidebar.setPrefWidth(260);
        sidebar.setPrefHeight(790);
        sidebar.setStyle("-fx-background-color: linear-gradient(to bottom, #04183d, #0a2a6a);");
        sidebar.setAlignment(Pos.TOP_LEFT);

        Label logo = new Label("⛽ Fuelary");
        logo.setFont(Font.font("Arial", 20));
        logo.setTextFill(Color.WHITE);

        String textButtonStyle = "-fx-background-color: transparent; -fx-text-fill: white; -fx-font-size: 18px; -fx-font-weight: normal; -fx-border-color: transparent;";

        Button dashBtn = new Button("Dashboard");
        Button pumpBtn = new Button("CNG Pump Station");
        Button newsBtn = new Button("News");
        Button sosBtn = new Button("Emergency/SOS");
        Button fleetBtn = new Button("Fleet Owner Dashboard");
        Button chatbotBtn = new Button("Fuel AI Assistant");
        Button aboutBtn = new Button("About Us");
        Button reportBtn = new Button("Report");
        Button settingsBtn = new Button("Settings");

        Button[] buttons = {dashBtn, pumpBtn, newsBtn, sosBtn, fleetBtn, chatbotBtn, aboutBtn, reportBtn, settingsBtn};
        for (Button btn : buttons) {
            btn.setStyle(textButtonStyle);
            btn.setMaxWidth(Double.MAX_VALUE);
            btn.setAlignment(Pos.BASELINE_LEFT);
        }

        dashBtn.setOnAction(e -> { goToDashPage(); settingsStage.setScene(dashScene); });
        pumpBtn.setOnAction(e -> { goToGreenstn(); settingsStage.setScene(cngScene); });
        newsBtn.setOnAction(e -> { goToNewsPage(); settingsStage.setScene(newsScene); });
        sosBtn.setOnAction(e -> { goToSOSPage(); settingsStage.setScene(SOSPageScene); });
        fleetBtn.setOnAction(e -> { gotoFleetOwner(); settingsStage.setScene(fleetScene); });
        chatbotBtn.setOnAction(e -> { goTochatbotPage(); settingsStage.setScene(chatbotScene); });
        aboutBtn.setOnAction(e -> { gotoAboutUsPage(); settingsStage.setScene(aboutUsScene); });
        reportBtn.setOnAction(e -> { gotoReportPage(); settingsStage.setScene(reportScene); });

        sidebar.getChildren().addAll(logo, dashBtn, pumpBtn, newsBtn, sosBtn, fleetBtn, chatbotBtn, aboutBtn, reportBtn, settingsBtn);

        // Main content
        VBox content = new VBox(20);
        content.setPadding(new Insets(30));

        Text title = new Text("Settings");
        title.setFont(Font.font("Arial", 26));
        title.setFill(Color.web("#2E3A59"));

        // Profile
        ImageView profileImg = new ImageView(new Image("file:Assets/Images/user.jpg"));
        profileImg.setFitHeight(100);
        profileImg.setFitWidth(100);
        profileImg.setClip(new Circle(50, 50, 50));

        Label name = new Label((String) AuthDatabase.dataOfUser.get("username"));
        name.setFont(Font.font("Arial", 18));
        Label email = new Label((String) AuthDatabase.dataOfUser.get("email"));
        email.setFont(Font.font(14));
        email.setTextFill(Color.GRAY);

        VBox profileBox = new VBox(5, profileImg, name, email);
        profileBox.setAlignment(Pos.CENTER);

        // Form using GridPane
        GridPane formGrid = new GridPane();
        formGrid.setHgap(20);
        formGrid.setVgap(15);
        formGrid.setPadding(new Insets(10, 0, 0, 0));

        Label nameLbl = new Label("Full Name:");
        TextField nameField = new TextField((String) AuthDatabase.dataOfUser.get("username"));

        Label emailLbl = new Label("Email:");
        TextField emailField = new TextField((String) AuthDatabase.dataOfUser.get("email"));

        Label passLbl = new Label("Password:");
        Button changePassBtn = new Button("Change Password");

        Label addressLbl = new Label("Address:");
        TextField addressField = new TextField();
        addressField.setPromptText("123 Main Street, Mumbai");

        Label contactLbl = new Label("Contact No:");
        TextField contactField = new TextField();
        contactField.setPromptText("9876543210");

        Label vehicleLbl = new Label("Vehicle Type:");
        TextField vehicleField = new TextField();
        vehicleField.setPromptText("SUV, Bike, etc.");

        Label notesLbl = new Label("Additional Notes:");
        TextArea notesArea = new TextArea();
        notesArea.setPromptText("Enter request details here...");
        notesArea.setPrefRowCount(3);

        Label notifyLbl = new Label("Notifications:");
        CheckBox emailNotify = new CheckBox("Email");
        emailNotify.setSelected(true);

        // Logout button below notification
        Button logoutBtn = new Button("Logout");
        logoutBtn.setStyle("-fx-background-color: red; -fx-text-fill: white;");
        logoutBtn.setOnAction(e -> {
            LoginPage loginPage = new LoginPage();
            loginPage.setSignupStage(settingsStage);
            loginPage.start(settingsStage);
        });

        formGrid.add(nameLbl, 0, 0);      formGrid.add(nameField, 1, 0);
        formGrid.add(emailLbl, 0, 1);     formGrid.add(emailField, 1, 1);
        formGrid.add(passLbl, 0, 2);      formGrid.add(changePassBtn, 1, 2);
        formGrid.add(addressLbl, 0, 3);   formGrid.add(addressField, 1, 3);
        formGrid.add(contactLbl, 0, 4);   formGrid.add(contactField, 1, 4);
        formGrid.add(vehicleLbl, 0, 5);   formGrid.add(vehicleField, 1, 5);
        formGrid.add(notesLbl, 0, 6);     formGrid.add(notesArea, 1, 6);
        formGrid.add(notifyLbl, 0, 7);    formGrid.add(emailNotify, 1, 7);
        formGrid.add(logoutBtn, 1, 8);    // Logout right below notification

        VBox formSection = new VBox(20, formGrid);
        content.getChildren().addAll(title, profileBox, formSection);

        BorderPane root = new BorderPane();
        root.setLeft(sidebar);
        root.setCenter(content);

        return root;
    }

    // Navigation methods
    private void goToSOSPage() {
        SOSPage sosPage = new SOSPage();
        sosPage.setSOSPageStage(settingsStage);
        SOSPageScene = new Scene(sosPage.createScreen(this::goback), 1540, 790);
        sosPage.setSOSPageScene(SOSPageScene);
    }

    private void goToNewsPage() {
        NewsPage newsPage = new NewsPage();
        newsPage.setNewsStage(settingsStage);
        newsScene = new Scene(newsPage.createScreen(this::goback), 1540, 790);
        newsPage.setNewsScene(newsScene);
    }

    private void goToGreenstn() {
        Greenstn greenstn = new Greenstn();
        greenstn.setCngStage(settingsStage);
        cngScene = new Scene(greenstn.createScreen(), 1540, 790);
        greenstn.setCngScene(cngScene);
    }

    private void goToDashPage() {
        Dashboard dashboard = new Dashboard();
        dashboard.setDashStage(settingsStage);
        dashScene = new Scene(dashboard.createSceneHBox(this::goback), 1540, 790);
        dashboard.setDashScene(dashScene);
    }

    private void gotoFleetOwner() {
        FleetOwner fleetOwner = new FleetOwner();
        fleetOwner.setFleetStage(settingsStage);
        fleetScene = new Scene(fleetOwner.createScreen(this::goback), 1540, 790);
        fleetOwner.setFleetScene(fleetScene);
    }

    private void goTochatbotPage() {
        GeminiChatBot bot = new GeminiChatBot();
        bot.setChatStage(settingsStage);
        chatbotScene = new Scene(bot.createScreen(), 1540, 790);
        bot.setChatScene(chatbotScene);
    }

    private void gotoAboutUsPage() {
        AboutUsPage aboutUsPage = new AboutUsPage();
        aboutUsPage.setAboutUsStage(settingsStage);
        aboutUsScene = new Scene(aboutUsPage.createScreen(this::goback), 1540, 790);
        aboutUsPage.setAboutUsScene(aboutUsScene);
    }

    private void gotoReportPage() {
        ReportPage reportPage = new ReportPage();
        reportPage.setReportStage(settingsStage);
        reportScene = new Scene(reportPage.createScreen(this::goback), 1540, 790);
        reportPage.setReportScene(reportScene);
    }

    private void goback() {
        settingsStage.setScene(settingsScene);
    }
}





























//
// package com.superx.View;

// import com.superx.Controller.AuthDatabase;
// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.Parent;
// import javafx.scene.Scene;
// import javafx.scene.control.*;
// import javafx.scene.image.Image;
// import javafx.scene.image.ImageView;
// import javafx.scene.layout.*;
// import javafx.scene.paint.Color;
// import javafx.scene.shape.Circle;
// import javafx.scene.text.Font;
// import javafx.scene.text.Text;
// import javafx.stage.Stage;

// public class SettingsPage {

//     Scene settingsScene, dashScene, cngScene, newsScene, SOSPageScene;
//     Stage settingsStage;

//     public void setSettingsScene(Scene scene) {
//         this.settingsScene = scene;
//     }

//     public void setSettingsStage(Stage stage) {
//         this.settingsStage = stage;
//     }

//     public Parent createScreen(Runnable back) {
//         // Sidebar
//         VBox sidebar = new VBox(20);
//         sidebar.setPadding(new Insets(30));
//         sidebar.setPrefWidth(200);
//         sidebar.setStyle("-fx-background-color: linear-gradient(to bottom, #04183d, #0a2a6a);");

//         Label logo = new Label("⛽ Fuelary");
//         logo.setFont(Font.font(20));
//         logo.setTextFill(Color.WHITE);

//         Button dashBtn = new Button("Dashboard");
//         Button pumpBtn = new Button("CNG Pump Station");
//         Button newsBtn = new Button("News");
//         Button sosBtn = new Button("Emergency/SOS");
//         Button settingsBtn = new Button("Settings");
//         settingsBtn.setStyle("-fx-background-color: #1C2C3C; -fx-text-fill: white; -fx-font-weight: bold;");

//         String textButtonStyle = "-fx-background-color: transparent; -fx-text-fill: white; -fx-font-size: 14px; -fx-font-weight: normal; -fx-border-color: transparent;";

//         dashBtn.setStyle(textButtonStyle);
//         pumpBtn.setStyle(textButtonStyle);
//         newsBtn.setStyle(textButtonStyle);
//         sosBtn.setStyle(textButtonStyle);
        
//         dashBtn.setMaxWidth(Double.MAX_VALUE);
//         pumpBtn.setMaxWidth(Double.MAX_VALUE);
//         newsBtn.setMaxWidth(Double.MAX_VALUE);
//         sosBtn.setMaxWidth(Double.MAX_VALUE);
//         settingsBtn.setMaxWidth(Double.MAX_VALUE);


//         dashBtn.setOnAction(e -> {
//             goToDashPage();
//             settingsStage.setScene(dashScene);
//         });

//         pumpBtn.setOnAction(e -> {
//             goToGreenstn();
//             settingsStage.setScene(cngScene);
//         });

//         newsBtn.setOnAction(e -> {
//             goToNewsPage();
//             settingsStage.setScene(newsScene);
//         });

//         sosBtn.setOnAction(e -> {
//             goToSOSPage();
//             settingsStage.setScene(SOSPageScene);
//         });

//         sidebar.getChildren().addAll(logo, dashBtn, pumpBtn, newsBtn, sosBtn, settingsBtn);

//         // Main content
//         VBox content = new VBox(20);
//         content.setPadding(new Insets(30));

//         Text title = new Text("Settings");
//         title.setFont(Font.font("Arial", 26));
//         title.setFill(Color.web("#2E3A59"));

//         // Profile
//         ImageView profileImg = new ImageView(new Image("file:Assets/Images/user.jpg"));
//         profileImg.setFitHeight(100);
//         profileImg.setFitWidth(100);
//         profileImg.setClip(new Circle(50, 50, 50));

//         Label name = new Label((String) AuthDatabase.dataOfUser.get("username"));
//         name.setFont(Font.font("Arial", 18));
//         Label email = new Label((String) AuthDatabase.dataOfUser.get("email"));
//         email.setFont(Font.font(14));
//         email.setTextFill(Color.GRAY);

//         VBox profileBox = new VBox(5, profileImg, name, email);
//         profileBox.setAlignment(Pos.CENTER);

//         // Form using GridPane
//         GridPane formGrid = new GridPane();
//         formGrid.setHgap(20);
//         formGrid.setVgap(15);
//         formGrid.setPadding(new Insets(10, 0, 0, 0));

//         Label nameLbl = new Label("Full Name:");
//         TextField nameField = new TextField((String) AuthDatabase.dataOfUser.get("username"));

//         Label emailLbl = new Label("Email:");
//         TextField emailField = new TextField((String) AuthDatabase.dataOfUser.get("email"));

//         Label passLbl = new Label("Password:");
//         Button changePassBtn = new Button("Change Password");

//         Label addressLbl = new Label("Address:");
//         TextField addressField = new TextField();
//         addressField.setPromptText("123 Main Street, Mumbai");

//         Label contactLbl = new Label("Contact No:");
//         TextField contactField = new TextField();
//         contactField.setPromptText("9876543210");

//         Label vehicleLbl = new Label("Vehicle Type:");
//         TextField vehicleField = new TextField();
//         vehicleField.setPromptText("SUV, Bike, etc.");

//         Label notesLbl = new Label("Additional Notes:");
//         TextArea notesArea = new TextArea();
//         notesArea.setPromptText("Enter request details here...");
//         notesArea.setPrefRowCount(3);

//         Label notifyLbl = new Label("Notifications:");
//         CheckBox emailNotify = new CheckBox("Email");
//         emailNotify.setSelected(true);

//         formGrid.add(nameLbl, 0, 0);      formGrid.add(nameField, 1, 0);
//         formGrid.add(emailLbl, 0, 1);     formGrid.add(emailField, 1, 1);
//         formGrid.add(passLbl, 0, 2);      formGrid.add(changePassBtn, 1, 2);
//         formGrid.add(addressLbl, 0, 3);   formGrid.add(addressField, 1, 3);
//         formGrid.add(contactLbl, 0, 4);   formGrid.add(contactField, 1, 4);
//         formGrid.add(vehicleLbl, 0, 5);   formGrid.add(vehicleField, 1, 5);
//         formGrid.add(notesLbl, 0, 6);     formGrid.add(notesArea, 1, 6);
//         formGrid.add(notifyLbl, 0, 7);    formGrid.add(emailNotify, 1, 7);

//         Button logoutBtn = new Button("Logout");
//         logoutBtn.setStyle("-fx-background-color: red; -fx-text-fill: white;");
//         logoutBtn.setOnAction(e -> {
//             LoginPage loginPage = new LoginPage();
//             loginPage.setSignupStage(settingsStage);
//             loginPage.start(settingsStage);
//         });

//         HBox logoutBox = new HBox(logoutBtn);
//         logoutBox.setAlignment(Pos.CENTER_RIGHT);

//         VBox formSection = new VBox(20, formGrid, logoutBox);
//         content.getChildren().addAll(title, profileBox, formSection);

//         BorderPane root = new BorderPane();
//         root.setLeft(sidebar);
//         root.setCenter(content);

//         return root;
//     }

//     private void goToSOSPage() {
//         SOSPage sosPage = new SOSPage();
//         sosPage.setSOSPageStage(settingsStage);
//         SOSPageScene = new Scene(sosPage.createScreen(this::goback), 1540, 790);
//         sosPage.setSOSPageScene(SOSPageScene);
//     }

//     private void goToNewsPage() {
//         NewsPage newsPage = new NewsPage();
//         newsPage.setNewsStage(settingsStage);
//         newsScene = new Scene(newsPage.createScreen(this::goback), 1540, 790);
//         newsPage.setNewsScene(newsScene);
//     }

//     private void goToGreenstn() {
//         Greenstn greenstn = new Greenstn();
//         greenstn.setCngStage(settingsStage);
//         cngScene = new Scene(greenstn.createScreen(), 1540, 790);
//         greenstn.setCngScene(cngScene);
//     }

//     private void goToDashPage() {
//         Dashboard dashboard = new Dashboard();
//         dashboard.setDashStage(settingsStage);
//         dashScene = new Scene(dashboard.createSceneHBox(this::goback), 1540, 790);
//         dashboard.setDashScene(dashScene);
//     }

//     private void goback() {
//         // Back logic if required
//     }
// }
























// package com.superx.View;

// import com.superx.Controller.AuthDatabase;
// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.Parent;
// import javafx.scene.Scene;
// import javafx.scene.control.*;
// import javafx.scene.image.Image;
// import javafx.scene.image.ImageView;
// import javafx.scene.layout.*;
// import javafx.scene.paint.Color;
// import javafx.scene.shape.Circle;
// import javafx.scene.text.Font;
// import javafx.scene.text.Text;
// import javafx.stage.Stage;

// public class SettingsPage {

//     Scene settingsScene, dashScene, cngScene, newsScene, SOSPageScene;
//     Stage settingsStage;

//     public void setSettingsScene(Scene scene) {
//         this.settingsScene = scene;
//     }

//     public void setSettingsStage(Stage stage) {
//         this.settingsStage = stage;
//     }

//     public Parent createScreen(Runnable back) {
//         // Sidebar
//         VBox sidebar = new VBox(20);
//         sidebar.setPadding(new Insets(30));
//         sidebar.setPrefWidth(200);
//         sidebar.setStyle("-fx-background-color: linear-gradient(to bottom, #04183d, #0a2a6a);");

//         Label logo = new Label("⛽ Fuelary");
//         logo.setFont(Font.font(20));
//         logo.setTextFill(Color.WHITE);

//         Button dashBtn = new Button("Dashboard");
//         Button pumpBtn = new Button("CNG Pump Station");
//         Button newsBtn = new Button("News");
//         Button sosBtn = new Button("Emergency/SOS");
//         Button settingsBtn = new Button("Settings");
//         settingsBtn.setStyle("-fx-background-color: #1C2C3C; -fx-text-fill: white; -fx-font-weight: bold;");

//         String textButtonStyle = "-fx-background-color: transparent; -fx-text-fill: white; -fx-font-size: 14px; -fx-font-weight: normal; -fx-border-color: transparent;";

//         dashBtn.setStyle(textButtonStyle);
//         pumpBtn.setStyle(textButtonStyle);
//         newsBtn.setStyle(textButtonStyle);
//         sosBtn.setStyle(textButtonStyle);
        
//         dashBtn.setMaxWidth(Double.MAX_VALUE);
//         pumpBtn.setMaxWidth(Double.MAX_VALUE);
//         newsBtn.setMaxWidth(Double.MAX_VALUE);
//         sosBtn.setMaxWidth(Double.MAX_VALUE);
//         settingsBtn.setMaxWidth(Double.MAX_VALUE);


//         dashBtn.setOnAction(e -> {
//             goToDashPage();
//             settingsStage.setScene(dashScene);
//         });

//         pumpBtn.setOnAction(e -> {
//             goToGreenstn();
//             settingsStage.setScene(cngScene);
//         });

//         newsBtn.setOnAction(e -> {
//             goToNewsPage();
//             settingsStage.setScene(newsScene);
//         });

//         sosBtn.setOnAction(e -> {
//             goToSOSPage();
//             settingsStage.setScene(SOSPageScene);
//         });

//         sidebar.getChildren().addAll(logo, dashBtn, pumpBtn, newsBtn, sosBtn, settingsBtn);

//         // Main content
//         VBox content = new VBox(20);
//         content.setPadding(new Insets(30));

//         Text title = new Text("Settings");
//         title.setFont(Font.font("Arial", 26));
//         title.setFill(Color.web("#2E3A59"));

//         // Profile
//         ImageView profileImg = new ImageView(new Image("file:Assets/Images/user.jpg"));
//         profileImg.setFitHeight(100);
//         profileImg.setFitWidth(100);
//         profileImg.setClip(new Circle(50, 50, 50));

//         Label name = new Label((String) AuthDatabase.dataOfUser.get("username"));
//         name.setFont(Font.font("Arial", 18));
//         Label email = new Label((String) AuthDatabase.dataOfUser.get("email"));
//         email.setFont(Font.font(14));
//         email.setTextFill(Color.GRAY);

//         VBox profileBox = new VBox(5, profileImg, name, email);
//         profileBox.setAlignment(Pos.CENTER);

//         // Form using GridPane
//         GridPane formGrid = new GridPane();
//         formGrid.setHgap(20);
//         formGrid.setVgap(15);
//         formGrid.setPadding(new Insets(10, 0, 0, 0));

//         Label nameLbl = new Label("Full Name:");
//         TextField nameField = new TextField((String) AuthDatabase.dataOfUser.get("username"));

//         Label emailLbl = new Label("Email:");
//         TextField emailField = new TextField((String) AuthDatabase.dataOfUser.get("email"));

//         Label passLbl = new Label("Password:");
//         Button changePassBtn = new Button("Change Password");

//         Label addressLbl = new Label("Address:");
//         TextField addressField = new TextField();
//         addressField.setPromptText("123 Main Street, Mumbai");

//         Label contactLbl = new Label("Contact No:");
//         TextField contactField = new TextField();
//         contactField.setPromptText("9876543210");

//         Label vehicleLbl = new Label("Vehicle Type:");
//         TextField vehicleField = new TextField();
//         vehicleField.setPromptText("SUV, Bike, etc.");

//         Label notesLbl = new Label("Additional Notes:");
//         TextArea notesArea = new TextArea();
//         notesArea.setPromptText("Enter request details here...");
//         notesArea.setPrefRowCount(3);

//         Label notifyLbl = new Label("Notifications:");
//         CheckBox emailNotify = new CheckBox("Email");
//         emailNotify.setSelected(true);

//         formGrid.add(nameLbl, 0, 0);      formGrid.add(nameField, 1, 0);
//         formGrid.add(emailLbl, 0, 1);     formGrid.add(emailField, 1, 1);
//         formGrid.add(passLbl, 0, 2);      formGrid.add(changePassBtn, 1, 2);
//         formGrid.add(addressLbl, 0, 3);   formGrid.add(addressField, 1, 3);
//         formGrid.add(contactLbl, 0, 4);   formGrid.add(contactField, 1, 4);
//         formGrid.add(vehicleLbl, 0, 5);   formGrid.add(vehicleField, 1, 5);
//         formGrid.add(notesLbl, 0, 6);     formGrid.add(notesArea, 1, 6);
//         formGrid.add(notifyLbl, 0, 7);    formGrid.add(emailNotify, 1, 7);

//         Button logoutBtn = new Button("Logout");
//         logoutBtn.setStyle("-fx-background-color: red; -fx-text-fill: white;");
//         logoutBtn.setOnAction(e -> {
//             LoginPage loginPage = new LoginPage();
//             loginPage.setSignupStage(settingsStage);
//             loginPage.start(settingsStage);
//         });

//         HBox logoutBox = new HBox(logoutBtn);
//         logoutBox.setAlignment(Pos.CENTER_RIGHT);

//         VBox formSection = new VBox(20, formGrid, logoutBox);
//         content.getChildren().addAll(title, profileBox, formSection);

//         BorderPane root = new BorderPane();
//         root.setLeft(sidebar);
//         root.setCenter(content);

//         return root;
//     }

//     private void goToSOSPage() {
//         SOSPage sosPage = new SOSPage();
//         sosPage.setSOSPageStage(settingsStage);
//         SOSPageScene = new Scene(sosPage.createScreen(this::goback), 1370, 730);
//         sosPage.setSOSPageScene(SOSPageScene);
//     }

//     private void goToNewsPage() {
//         NewsPage newsPage = new NewsPage();
//         newsPage.setNewsStage(settingsStage);
//         newsScene = new Scene(newsPage.createScreen(this::goback), 1370, 730);
//         newsPage.setNewsScene(newsScene);
//     }

//     private void goToGreenstn() {
//         Greenstn greenstn = new Greenstn();
//         greenstn.setCngStage(settingsStage);
//         cngScene = new Scene(greenstn.createScreen(), 1370, 730);
//         greenstn.setCngScene(cngScene);
//     }

//     private void goToDashPage() {
//         Dashboard dashboard = new Dashboard();
//         dashboard.setDashStage(settingsStage);
//         dashScene = new Scene(dashboard.createSceneHBox(this::goback), 1370, 730);
//         dashboard.setDashScene(dashScene);
//     }

//     private void goback() {
//         // Back logic if required
//     }
// }
