package com.superx.View;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Dashboard {

    Scene dashScene, reportSc, settingPageScene, SOSPageScene, statusScene, fuelPumpScene, searchScene, chatbotScene;
    Scene newsScene, fleetScene, cngScene, aboutUsScene;

    Stage dashStage;

    public void setDashScene(Scene dashScene) { this.dashScene = dashScene; }

    public void setDashStage(Stage dashStage) { this.dashStage = dashStage; }

    public HBox createSceneHBox(Runnable back) {

        Label username = new Label("⛽Fuelary");
        username.setTextFill(Color.WHITE);
        username.setFont(Font.font("Arial", FontWeight.BOLD, 24));

        Text dashboardButton = new Text("Dashboard");
        dashboardButton.setFill(Color.WHITE);
        dashboardButton.setFont(new Font(20));

        Text stationButton = new Text("CNG Pump Station");
        stationButton.setFill(Color.WHITE);
        stationButton.setFont(new Font(20));
        stationButton.setOnMouseClicked(e -> {
            gotocng();
            dashStage.setScene(cngScene);
        });

        Text newsButton = new Text("News");
        newsButton.setFill(Color.WHITE);
        newsButton.setFont(new Font(20));
        newsButton.setOnMouseClicked(e -> {
            goToNewsPage();
            dashStage.setScene(newsScene);
        });

        Text emergencyButton = new Text("Emergency/SOS");
        emergencyButton.setFill(Color.WHITE);
        emergencyButton.setFont(new Font(20));
        emergencyButton.setOnMouseClicked(e -> {
            gotoSOSPage();
            dashStage.setScene(SOSPageScene);
        });

        Text fleetdashboardButton = new Text("Fleet Owner Dashboard");
        fleetdashboardButton.setFill(Color.WHITE);
        fleetdashboardButton.setFont(new Font(20));
        fleetdashboardButton.setOnMouseClicked(e -> {
            gotoFleetOwner();
            dashStage.setScene(fleetScene);
        });

        Text report = new Text("Report");
        report.setFont(new Font(20));
        report.setFill(Color.WHITE);
        report.setOnMouseClicked(e -> {
            gotoReportPage();
            dashStage.setScene(reportSc);
        });

        Text settingButton = new Text("Settings");
        settingButton.setFill(Color.WHITE);
        settingButton.setFont(new Font(20));
        settingButton.setOnMouseClicked(e -> {
            goToSettingPage();
            dashStage.setScene(settingPageScene);
        });

        Text ChatBot = new Text("Fuel AI Assistant");
        ChatBot.setFill(Color.WHITE);
        ChatBot.setFont(new Font(20));
        ChatBot.setOnMouseClicked(e -> {
            goTochatbotPage();
            dashStage.setScene(chatbotScene);
        });

        Text aboutUsButton = new Text("About Us");
        aboutUsButton.setFill(Color.WHITE);
        aboutUsButton.setFont(new Font(18));
        aboutUsButton.setOnMouseClicked(e -> {
            gotoAboutUsPage();
            dashStage.setScene(aboutUsScene);
        });

        VBox vb = new VBox(30, username, dashboardButton, stationButton, newsButton,
                emergencyButton, fleetdashboardButton, ChatBot, aboutUsButton, report, settingButton);
        vb.setAlignment(Pos.TOP_LEFT);
        vb.setPadding(new Insets(40, 20, 40, 30));
        vb.setStyle("-fx-background-color: linear-gradient(to bottom, #04183d, #0a2a6a);");
        vb.setPrefWidth(260);
        vb.setPrefHeight(790);

        // Center section - Top headline
        Text headline = new Text("⛽ Nearby Stations");
        headline.setFont(Font.font("Arial", FontWeight.BOLD, 40));
        headline.setFill(Color.DARKSLATEBLUE);

        // First row of boxes (CNG and EV)
        Text cngtext = new Text("⛽🌿 Green Energy CNG");
        cngtext.setFont(Font.font("Arial", FontWeight.BOLD, 36));

        Text distance = new Text("1.2 km away");
        distance.setFont(Font.font("Arial", FontWeight.BOLD, 24));

        Button available = new Button("Available");
        available.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; " +
                "-fx-font-weight: bold; -fx-font-size: 18px; " +
                "-fx-background-radius: 20; -fx-padding: 12 25;");
        available.setEffect(new DropShadow(8, Color.rgb(0, 150, 0, 0.3)));

        VBox cngBox = new VBox(15, cngtext, distance, available);
        cngBox.setStyle("-fx-background-color: #e8f5e9; -fx-border-color: #4CAF50; " +
                "-fx-border-radius: 30; -fx-border-width: 2;");
        cngBox.setPadding(new Insets(25));
        cngBox.setAlignment(Pos.CENTER);
        cngBox.setPrefHeight(220);
        cngBox.setPrefWidth(600);
        cngBox.setOnMouseClicked(e -> {
            gotocng();
            dashStage.setScene(cngScene);
        });

        Text evtext = new Text("🔋 Downtime EV Station");
        evtext.setFont(Font.font("Arial", FontWeight.BOLD, 36));

        Text distanceev = new Text("0.9 km away");
        distanceev.setFont(Font.font("Arial", FontWeight.BOLD, 24));

        Text chargerType = new Text("Fast Charger");
        chargerType.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        chargerType.setFill(Color.BLUE);

        VBox EVBox = new VBox(15, evtext, distanceev, chargerType);
        EVBox.setStyle("-fx-background-color: #e3f2fd; -fx-border-color: #2196F3; " +
                "-fx-border-radius: 30; -fx-border-width: 2;");
        EVBox.setPadding(new Insets(25));
        EVBox.setAlignment(Pos.CENTER);
        EVBox.setPrefHeight(220);
        EVBox.setPrefWidth(600);
        EVBox.setOnMouseClicked(e -> {
            goTosearchPage();
            dashStage.setScene(searchScene);
        });

        // Second row of boxes (Emergency and News)
        Label alertLabel = new Label("⚠ Emergency Alert");
        alertLabel.setFont(Font.font(null, FontWeight.BOLD, 32));

        Button alertBtn = new Button("Request Emergency Fuel");
        alertBtn.setMaxWidth(350);
        alertBtn.setMaxHeight(60);
        alertBtn.setPadding(new Insets(15));
        alertBtn.setStyle("-fx-background-color: red; -fx-text-fill: white; " +
                "-fx-font-weight: bold; -fx-font-size: 20px; " +
                "-fx-background-radius: 20;");
        alertBtn.setOnAction(e -> {
            goTorequestFuelPage();
            dashStage.setScene(SOSPageScene);
        });

        VBox emergencyBox = new VBox(25, alertLabel, alertBtn);
        emergencyBox.setPadding(new Insets(25));
        emergencyBox.setStyle("-fx-background-color: #ffe5e5; -fx-border-color: red; " +
                "-fx-border-radius: 30;");
        emergencyBox.setPrefHeight(220);
        emergencyBox.setPrefWidth(600);
        emergencyBox.setAlignment(Pos.CENTER);

        Label newsLabel = new Label("📰 News & Alerts");
        newsLabel.setFont(Font.font("Arial", FontWeight.BOLD, 32));
        newsLabel.setTextFill(Color.DARKSLATEBLUE);

        VBox newsBox = new VBox(newsLabel);
        newsBox.setStyle("-fx-background-color: #f5f5f5; -fx-border-color: #a57ef9ff; " +
                "-fx-border-radius: 30; -fx-border-width: 2;");
        newsBox.setPadding(new Insets(25));
        newsBox.setPrefHeight(220);
        newsBox.setPrefWidth(600);
        newsBox.setAlignment(Pos.CENTER);
        newsBox.setOnMouseClicked(e -> {
            goToNewsPage();
            dashStage.setScene(newsScene);
        });

        // Create grid for the four boxes
        GridPane gridPane = new GridPane();
        gridPane.setHgap(30);
        gridPane.setVgap(30);
        gridPane.setAlignment(Pos.CENTER);
        
        // Add boxes to grid
        gridPane.add(cngBox, 0, 0);
        gridPane.add(EVBox, 0, 1);
        gridPane.add(emergencyBox, 1, 0);
        gridPane.add(newsBox, 1, 1);

        // Fleet box at bottom (same height as two rows)
        Label fleetLabel = new Label("Fleet Owner Dashboard");
        fleetLabel.setFont(Font.font("Arial", FontWeight.BOLD, 36));
        fleetLabel.setTextFill(Color.DARKSLATEBLUE);

        HBox fleetBox = new HBox(fleetLabel);
        fleetBox.setStyle("-fx-background-color: #e8f5e9; -fx-border-color: #4CAF50; " +
                "-fx-border-radius: 30; -fx-border-width: 2;");
        fleetBox.setPadding(new Insets(25));
        fleetBox.setPrefHeight(470); // Matches two rows plus gap
        fleetBox.setPrefWidth(1230); // Matches two columns plus gap
        fleetBox.setAlignment(Pos.CENTER);
        fleetBox.setOnMouseClicked(e -> {
            gotoFleetOwner();
            dashStage.setScene(fleetScene);
        });

        // Combine all sections
        VBox centerContent = new VBox(30, headline, gridPane, fleetBox);
        centerContent.setAlignment(Pos.TOP_CENTER);
        centerContent.setPadding(new Insets(50, 40, 40, 40));

        // Main layout
        HBox hb = new HBox(vb, centerContent);
        hb.setStyle("-fx-background-color: #f9f9f9;");
        return hb;
    }

    // All other methods remain exactly the same...
    private void goTochatbotPage() {
        GeminiChatBot bot = new GeminiChatBot();
        bot.setChatStage(dashStage);
        chatbotScene = new Scene(bot.createScreen(), 1540, 790);
        bot.setChatScene(chatbotScene);
    }

    private void goTosearchPage() {
        searchPage SearchPage = new searchPage();
        SearchPage.setSearchStage(dashStage);
        searchScene = new Scene(SearchPage.createScreen(), 1540, 790);
    }

    private void goTorequestFuelPage() {
        SOSPage SOSPage = new SOSPage();
        SOSPage.setSOSPageStage(dashStage);
        SOSPageScene = new Scene(SOSPage.createScreen(this::goback), 1540, 790);
        SOSPage.setSOSPageScene(SOSPageScene);
    }

    private void goToSettingPage() {
        SettingsPage settingsPage = new SettingsPage();
        settingsPage.setSettingsStage(dashStage);
        settingPageScene = new Scene(settingsPage.createScreen(this::goback), 1540, 790);
        settingsPage.setSettingsScene(settingPageScene);
    }

    private void gotoFleetOwner() {
        FleetOwner fleetOwner = new FleetOwner();
        fleetOwner.setFleetStage(dashStage);
        fleetScene = new Scene(fleetOwner.createScreen(this::goback), 1540, 790);
        fleetOwner.setFleetScene(fleetScene);
    }

    private void goToNewsPage() {
        NewsPage newsPage = new NewsPage();
        newsPage.setNewsStage(dashStage);
        newsScene = new Scene(newsPage.createScreen(this::goback), 1540, 790);
        newsPage.setNewsScene(newsScene);
    }

    public void gotoReportPage() {
        ReportPage reportPage = new ReportPage();
        reportPage.setReportStage(dashStage);
        reportSc = new Scene(reportPage.createScreen(this::goback), 1540, 790);
        reportPage.setReportScene(reportSc);
    }

    public void gotoSOSPage() {
        SOSPage SOSPage = new SOSPage();
        SOSPage.setSOSPageStage(dashStage);
        SOSPageScene = new Scene(SOSPage.createScreen(this::goback), 1540, 790);
        SOSPage.setSOSPageScene(SOSPageScene);
    }

    private void gotoAboutUsPage() {
        AboutUsPage aboutUsPage = new AboutUsPage();
        aboutUsPage.setAboutUsStage(dashStage);
        aboutUsScene = new Scene(aboutUsPage.createScreen(this::goback), 1540, 790);
        aboutUsPage.setAboutUsScene(aboutUsScene);
    }

    private void gotocng() {
        Greenstn cng = new Greenstn();
        cng.setCngStage(dashStage);
        cngScene = new Scene(cng.createScreen(), 1540, 790);
        cng.setCngScene(cngScene);
    }

    private void goback() {
        dashStage.setScene(dashScene);
    }
}