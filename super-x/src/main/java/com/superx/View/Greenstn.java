package com.superx.View;

import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import javafx.stage.Stage;

public class Greenstn {

    private StackPane contentArea;
    Scene cngScene, dashScene, newsScene, emergencyScene, reportScene, pumpScene, settingScene, fleetScene;
    Stage cngStage;

    public void setCngScene(Scene cngScene) {
        this.cngScene = cngScene;
    }

    public void setCngStage(Stage cnStage) {
        this.cngStage = cnStage;
    }

    public VBox createScreen() {

        
        BorderPane root = new BorderPane();     

        // === Sidebar ===
        VBox sidebar = new VBox();
        sidebar.setPadding(new Insets(25));
        sidebar.setStyle("-fx-background-color: linear-gradient(to bottom, #04183d, #0a2a6a);");
        sidebar.setPrefWidth(260);
        sidebar.setPrefHeight(790);

        // Fuelary title
        Label fuelaryTitle = new Label("Fuelary");
        fuelaryTitle.setTextFill(Color.WHITE);
        fuelaryTitle.setFont(Font.font("Arial", FontWeight.BOLD, 22));

        // Sidebar items
        VBox navItems = new VBox(30);
        navItems.setPadding(new Insets(50, 0, 0, 0));
        

        Label dashboardLabel = createSidebarItem("Dashboard");
        dashboardLabel.setOnMouseClicked(e->{
            gotodashboard();
            cngStage.setScene(dashScene);
        });
        
        Label pumpStationLabel = createSidebarItem("CNG Pump Station");
        
        Label newsLabel = createSidebarItem("News");
        newsLabel.setOnMouseClicked(e->{
            goToNewsPage();
            cngStage.setScene(newsScene);
        });
        
        Label emergencyLabel = createSidebarItem("Emergency/SOS");
        emergencyLabel.setOnMouseClicked(e->{
            gotoemergency();
            cngStage.setScene(emergencyScene);
        });
        
        Label fleetOwnerLabel = createSidebarItem("Fleet Owner Dashboard");
        fleetOwnerLabel.setOnMouseClicked(e->{
            gotoFleetOwnerPage();
            cngStage.setScene(fleetScene);
        });
        
        Label reportLabel = createSidebarItem("Report");
        reportLabel.setOnMouseClicked(e->{
            gotoReportPage();
            cngStage.setScene(reportScene);
        });
        
        Label settingLabel = createSidebarItem("Setting");
        settingLabel.setOnMouseClicked(e->{
            goToSettingPage();
            cngStage.setScene(settingScene);
        });

        navItems.getChildren().addAll(
            dashboardLabel, pumpStationLabel, newsLabel,
            emergencyLabel, fleetOwnerLabel, reportLabel, settingLabel
        );

        sidebar.getChildren().addAll(fuelaryTitle, navItems);

        // === Content Area ===
        contentArea = new StackPane();
        contentArea.getChildren().add(createStationContent());
        

        root.setLeft(sidebar);
        root.setCenter(contentArea);

        return new VBox(root);
    }

    private VBox createStationContent() {

        
        VBox content = new VBox(30);
        content.setPadding(new Insets(40, 50, 40, 50));
        content.setStyle("-fx-background-color: #F4F4F4;");


        // Header
        HBox header = new HBox();
        Label pageTitle = new Label("Stations");
        pageTitle.setFont(Font.font("Arial", FontWeight.BOLD, 20));

        // Station Info
        VBox stationInfo = new VBox(10);
        Label stationName = new Label("Green Energy CNG");
        stationName.setFont(Font.font("Arial", FontWeight.BOLD, 26));
        Label distance = new Label("1.2 km away");
        distance.setTextFill(Color.GRAY);
        distance.setFont(Font.font(16));
        stationInfo.getChildren().addAll(stationName, distance);

        // Availability Card
        VBox availabilityCard = new VBox(15);
        availabilityCard.setStyle("-fx-background-color: white; -fx-background-radius: 15; -fx-padding: 20;");
        availabilityCard.setMaxWidth(500);

        Label availLabel = new Label("Availability");
        availLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        Label question = new Label("Availability not accurate?");
        question.setFont(Font.font(16));
        Button reportButton = new Button("Report Not Available");
        reportButton.setStyle("-fx-background-color: #E0EEFF; -fx-text-fill: #003B73; -fx-font-size: 16px;");
        reportButton.setPrefHeight(40);
        availabilityCard.getChildren().addAll(availLabel, question, reportButton);

        // Station Updates
        VBox updateCard = new VBox(15);
        updateCard.setStyle("-fx-background-color: white; -fx-background-radius: 15; -fx-padding: 20;");
        updateCard.setMaxWidth(500);

        Label updatesLabel = new Label("Station Updates");
        updatesLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        HBox update1 = createUpdateItem("Stock replenished", "4 mins ago");
        HBox update2 = createUpdateItem("Reported as unavailable", "2 hours ago");
        updateCard.getChildren().addAll(updatesLabel, update1, update2);

        content.getChildren().addAll(header, stationInfo, availabilityCard, updateCard);
        
        
        return content;
    }

    private HBox createUpdateItem(String message, String timeAgo) {
        Label messageLabel = new Label(message);
        messageLabel.setFont(Font.font("Arial", 16));
        Label timeLabel = new Label(timeAgo);
        timeLabel.setTextFill(Color.GRAY);
        timeLabel.setFont(Font.font(14));
        HBox row = new HBox(messageLabel, new Region(), timeLabel);
        HBox.setHgrow(row.getChildren().get(1), Priority.ALWAYS);
        return row;
    }

    private Label createSidebarItem(String name) {
        Label label = new Label(name);
        label.setTextFill(Color.WHITE);
        label.setFont(Font.font("Arial", FontWeight.NORMAL, 18));
        label.setStyle("-fx-cursor: hand;");
        return label;
    }

    // Navigation methods
    private void gotoFleetOwnerPage() {
        FleetOwner fleetOwner = new FleetOwner();
        fleetOwner.setFleetStage(cngStage);
        fleetScene = new Scene(fleetOwner.createScreen(null), 1540, 790);  // Updated size
        fleetOwner.setFleetScene(fleetScene);
    }

    private void goToNewsPage() {
        NewsPage newsPage = new NewsPage();
        newsPage.setNewsStage(cngStage);
        newsScene = new Scene(newsPage.createScreen(null), 1540, 790);  // Updated size
        newsPage.setNewsScene(newsScene);
    }

    private void gotodashboard() {
        Dashboard dashboard = new Dashboard();
        dashboard.setDashStage(cngStage);
        dashScene = new Scene(dashboard.createSceneHBox(this::goback), 1540, 790);  // Updated size
        dashboard.setDashScene(dashScene);
    }

    private void gotoemergency() {
        SOSPage sos = new SOSPage();
        sos.setSOSPageStage(cngStage);
        emergencyScene = new Scene(sos.createScreen(null), 1540, 790);  // Updated size
        sos.setSOSPageScene(emergencyScene);
    }

    private void goToSettingPage() {
        SettingsPage settingsPage = new SettingsPage();
        settingsPage.setSettingsStage(cngStage);
        settingScene = new Scene(settingsPage.createScreen(null), 1540, 790);  // Updated size
        settingsPage.setSettingsScene(settingScene);
    }

    private void gotoReportPage() {
        ReportPage reportPage = new ReportPage();
        reportPage.setReportStage(cngStage);
        reportScene = new Scene(reportPage.createScreen(null), 1540, 790);  // Updated size
        reportPage.setReportScene(reportScene);
    }

    public void goback() {
        // Navigation back implementation
    }

    public void setContentArea(StackPane contentArea) {
        this.contentArea = contentArea;
    }
}





















// package com.superx.View;

// import javafx.geometry.*;
// import javafx.scene.Parent;
// import javafx.scene.Scene;
// import javafx.scene.control.*;
// import javafx.scene.layout.*;
// import javafx.scene.paint.Color;
// import javafx.scene.text.*;
// import javafx.stage.Stage;

// public class Greenstn {

//     private StackPane contentArea;
//     Scene cngScene, dashScene, newsScene, emergencyScene, reportScene, pumpScene, settingScene, fleetScene;
//     Stage cngStage;

//     public void setCngScene(Scene cngScene) {
//         this.cngScene = cngScene;
//     }

//     public void setCngStage(Stage cnStage) {
//         this.cngStage = cnStage;
//     }

//     public VBox createScreen() {
//         BorderPane root = new BorderPane();     

//         // === Sidebar ===
//         VBox sidebar = new VBox(30);
//         sidebar.setPadding(new Insets(30));
//         sidebar.setStyle("-fx-background-color: #1F2A37;");
//         sidebar.setPrefWidth(300);
//         sidebar.setPrefHeight(730);

//         // Fuelary title
//         Label fuelaryTitle = new Label("Fuelary");
//         fuelaryTitle.setTextFill(Color.WHITE);
//         fuelaryTitle.setFont(Font.font("Arial", FontWeight.BOLD, 22));

//         // Sidebar items
//         VBox navItems = new VBox(25);
//         navItems.setPadding(new Insets(50, 0, 0, 0));

//         Label dashboardLabel = createSidebarItem("Dashboard");
//         dashboardLabel.setOnMouseClicked(e->{
//             gotodashboard();
//             cngStage.setScene(dashScene);
//         });
        
//         Label pumpStationLabel = createSidebarItem("CNG Pump Station");
        
//         Label newsLabel = createSidebarItem("News");
//         newsLabel.setOnMouseClicked(e->{
//             goToNewsPage();
//             cngStage.setScene(newsScene);
//         });
        
//         Label emergencyLabel = createSidebarItem("Emergency/SOS");
//         emergencyLabel.setOnMouseClicked(e->{
//             gotoemergency();
//             cngStage.setScene(emergencyScene);
//         });
        
//         Label fleetOwnerLabel = createSidebarItem("Fleet Owner Dashboard");
//         fleetOwnerLabel.setOnMouseClicked(e->{
//             gotoFleetOwnerPage();
//             cngStage.setScene(fleetScene);
//         });
        
//         Label reportLabel = createSidebarItem("Report");
//         reportLabel.setOnMouseClicked(e->{
//             gotoReportPage();
//             cngStage.setScene(reportScene);
//         });
        
//         Label settingLabel = createSidebarItem("Setting");
//         settingLabel.setOnMouseClicked(e->{
//             goToSettingPage();
//             cngStage.setScene(settingScene);
//         });

//         navItems.getChildren().addAll(
//             dashboardLabel, pumpStationLabel, newsLabel,
//             emergencyLabel, fleetOwnerLabel, reportLabel, settingLabel
//         );

//         sidebar.getChildren().addAll(fuelaryTitle, navItems);

//         // === Content Area ===
//         contentArea = new StackPane();
//         contentArea.getChildren().add(createStationContent());

//         root.setLeft(sidebar);
//         root.setCenter(contentArea);

//         return new VBox(root);
//     }

//     private VBox createStationContent() {
//         VBox content = new VBox(30);
//         content.setPadding(new Insets(40, 50, 40, 50));
//         content.setStyle("-fx-background-color: #F4F4F4;");

//         // Header
//         HBox header = new HBox();
//         Label pageTitle = new Label("Stations");
//         pageTitle.setFont(Font.font("Arial", FontWeight.BOLD, 20));

//         // Station Info
//         VBox stationInfo = new VBox(10);
//         Label stationName = new Label("Green Energy CNG");
//         stationName.setFont(Font.font("Arial", FontWeight.BOLD, 26));
//         Label distance = new Label("1.2 km away");
//         distance.setTextFill(Color.GRAY);
//         distance.setFont(Font.font(16));
//         stationInfo.getChildren().addAll(stationName, distance);

//         // Availability Card
//         VBox availabilityCard = new VBox(15);
//         availabilityCard.setStyle("-fx-background-color: white; -fx-background-radius: 15; -fx-padding: 20;");
//         availabilityCard.setMaxWidth(500);

//         Label availLabel = new Label("Availability");
//         availLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));
//         Label question = new Label("Availability not accurate?");
//         question.setFont(Font.font(16));
//         Button reportButton = new Button("Report Not Available");
//         reportButton.setStyle("-fx-background-color: #E0EEFF; -fx-text-fill: #003B73; -fx-font-size: 16px;");
//         reportButton.setPrefHeight(40);
//         availabilityCard.getChildren().addAll(availLabel, question, reportButton);

//         // Station Updates
//         VBox updateCard = new VBox(15);
//         updateCard.setStyle("-fx-background-color: white; -fx-background-radius: 15; -fx-padding: 20;");
//         updateCard.setMaxWidth(500);

//         Label updatesLabel = new Label("Station Updates");
//         updatesLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));
//         HBox update1 = createUpdateItem("Stock replenished", "4 mins ago");
//         HBox update2 = createUpdateItem("Reported as unavailable", "2 hours ago");
//         updateCard.getChildren().addAll(updatesLabel, update1, update2);

//         content.getChildren().addAll(header, stationInfo, availabilityCard, updateCard);
//         return content;
//     }

//     private HBox createUpdateItem(String message, String timeAgo) {
//         Label messageLabel = new Label(message);
//         messageLabel.setFont(Font.font("Arial", 16));
//         Label timeLabel = new Label(timeAgo);
//         timeLabel.setTextFill(Color.GRAY);
//         timeLabel.setFont(Font.font(14));
//         HBox row = new HBox(messageLabel, new Region(), timeLabel);
//         HBox.setHgrow(row.getChildren().get(1), Priority.ALWAYS);
//         return row;
//     }

//     private Label createSidebarItem(String name) {
//         Label label = new Label(name);
//         label.setTextFill(Color.WHITE);
//         label.setFont(Font.font("Arial", FontWeight.NORMAL, 18));
//         label.setStyle("-fx-cursor: hand;");
//         return label;
//     }

//     // Navigation methods
//     private void gotoFleetOwnerPage() {
//         FleetOwner fleetOwner = new FleetOwner();
//         fleetOwner.setFleetStage(cngStage);
//         fleetScene = new Scene(fleetOwner.createScreen(null), 1360, 730);
//         fleetOwner.setFleetScene(fleetScene);
//     }

//     private void goToNewsPage() {
//         NewsPage newsPage = new NewsPage();
//         newsPage.setNewsStage(cngStage);
//         newsScene = new Scene(newsPage.createScreen(null), 1360, 730);
//         newsPage.setNewsScene(newsScene);
//     }

//     private void gotodashboard() {
//         Dashboard dashboard = new Dashboard();
//         dashboard.setDashStage(cngStage);
//         dashScene = new Scene(dashboard.createSceneHBox(this::goback), 1360, 730);
//         dashboard.setDashScene(dashScene);
//     }

//     private void gotoemergency() {
//         SOSPage sos = new SOSPage();
//         sos.setSOSPageStage(cngStage);
//         emergencyScene = new Scene(sos.createScreen(null), 1360, 730);
//         sos.setSOSPageScene(emergencyScene);
//     }

//     private void goToSettingPage() {
//         SettingsPage settingsPage = new SettingsPage();
//         settingsPage.setSettingsStage(cngStage);
//         settingScene = new Scene(settingsPage.createScreen(null), 1360, 730);
//         settingsPage.setSettingsScene(settingScene);
//     }

//     private void gotoReportPage() {
//         ReportPage reportPage = new ReportPage();
//         reportPage.setReportStage(cngStage);
//         reportScene = new Scene(reportPage.createScreen(null), 1360, 730);
//         reportPage.setReportScene(reportScene);
//     }

//     public void goback() {
//         // Navigation back implementation
//     }

//     public void setContentArea(StackPane contentArea) {
//         this.contentArea = contentArea;
//     }
// }