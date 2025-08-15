package com.superx.View;

import com.superx.Controller.ReportManager;
import com.superx.Model.Report;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class ReportPage {
    Scene reportScene, dashboardScene, scene, sosScene, settingScene, cngScene, newScene, fleetScene;
    Stage reportStage;
    private int selectedRating = 0;

    public void setReportScene(Scene reportScene) {
        this.reportScene = reportScene;
    }

    public void setReportStage(Stage reportStage) {
        this.reportStage = reportStage;
    }

    public HBox createScreen(Runnable back) {
        BorderPane root = new BorderPane();

        // Sidebar
        Text dashboardButton = new Text("Dashboard");
        dashboardButton.setFill(Color.WHITE);
        dashboardButton.setFont(Font.font(18));  // Larger font
        dashboardButton.setOnMouseClicked(e -> {
            System.out.println("Dashboard clicked");
            gotodashboard();
            reportStage.setScene(dashboardScene);
        });

        Text stationButton = new Text("CNG Pump Station");
        stationButton.setFill(Color.WHITE);
        stationButton.setFont(Font.font(18));  // Larger font
        stationButton.setOnMouseClicked(e ->{
            gotoCNG();
            reportStage.setScene(cngScene);
        });

        Text newsButton = new Text("News");
        newsButton.setFill(Color.WHITE);
        newsButton.setFont(Font.font(18));  // Larger font
        newsButton.setOnMouseClicked(e -> {
            goToNewsPage();
            reportStage.setScene(newScene);
        });

        Text emergencyButton = new Text("Emergency/SOS");
        emergencyButton.setFill(Color.WHITE);
        emergencyButton.setFont(Font.font(18));  // Larger font
        emergencyButton.setOnMouseClicked(e ->{
            gotosos();
            reportStage.setScene(sosScene);
        });

        Text fleetdashboardButton = new Text("Fleet Owner Dashboard");
        fleetdashboardButton.setFill(Color.WHITE);
        fleetdashboardButton.setFont(Font.font(18));  // Larger font
        fleetdashboardButton.setOnMouseClicked(e ->{
            gotoFleetOwner();
            reportStage.setScene(fleetScene);
        });

        Text report = new Text("Report");
        report.setFont(Font.font(18));  // Larger font
        report.setFill(Color.WHITE);
        report.setOnMouseClicked(e -> System.out.println("Report clicked"));

        Text settingButton = new Text("Setting");
        settingButton.setFill(Color.WHITE);
        settingButton.setFont(Font.font(18));  // Larger font
        settingButton.setOnMouseClicked(e -> {
            goToSettingPage();
            reportStage.setScene(settingScene);
        });

        VBox sidebar = new VBox(30, dashboardButton, stationButton, newsButton, 
                              emergencyButton, fleetdashboardButton, report, 
                              settingButton);
        sidebar.setAlignment(Pos.TOP_LEFT);
        sidebar.setStyle("-fx-background-color: linear-gradient(to bottom, #04183d, #0a2a6a)");    
        sidebar.setPadding(new Insets(40, 15, 15, 25));  // More padding
        sidebar.setPrefWidth(260);  // Wider sidebar
        sidebar.setPrefHeight(790);  // Adjusted height for new scene size

        // === Main Content ===
        Label title = new Label("⛽ Pump & EV Station Report");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 36));  // Larger font
        title.setTextFill(Color.web("#333"));

        // Station Selection
        ComboBox<String> stationSelector = new ComboBox<>();
        stationSelector.getItems().addAll(
            "Pump 1 - Diesel", 
            "Pump 2 - Petrol", 
            "Pump 3 - CNG",
            "EV Station 1 - Fast Charging",
            "EV Station 2 - Standard Charging"
        );
        stationSelector.setPromptText("Select Station");
        stationSelector.setStyle("-fx-font-size: 16px; -fx-background-radius: 8;");  // Larger font and radius
        stationSelector.setPrefWidth(350);  // Wider combobox

        // Issue Type Selection
        Label issueLabel = new Label("⚠ Issue Type:");
        issueLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 24));  // Larger font
        ComboBox<String> issueType = new ComboBox<>();
        issueType.getItems().addAll(
            "Fuel Quality", 
            "Pump Malfunction", 
            "Charging Issue",
            "Service Quality",
            "Pricing Error",
            "Equipment Failure"
        );
        issueType.setPromptText("Select Issue");
        issueType.setStyle("-fx-font-size: 16px; -fx-pref-width: 300;");  // Larger font and width

        // Report Details
        Label descriptionLabel = new Label("📝 Report Details:");
        descriptionLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));  // Larger font
        
        TextArea reportArea = new TextArea();
        reportArea.setPromptText("Describe the issue in detail...");
        reportArea.setPrefRowCount(5);
        reportArea.setWrapText(true);
        reportArea.setStyle("-fx-font-size: 16px; -fx-pref-width: 800px; -fx-pref-height: 200px;");  // Larger dimensions

        // Validation and Messages
        Label messageLabel = new Label();
        messageLabel.setFont(Font.font("Segoe UI", 18));  // Larger font
        messageLabel.setTextFill(Color.RED);
        
        // Submit Button
        Button submit = new Button("Submit Report");
        submit.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));  // Larger font
        submit.setStyle("-fx-background-color: #1b55f5; -fx-text-fill: white; -fx-background-radius: 8;");  // Larger radius
        submit.setPrefWidth(250);  // Wider button
        submit.setPrefHeight(45);  // Taller button

        submit.setOnMouseEntered(e -> submit.setStyle("-fx-background-color: #005bb5; -fx-text-fill: white;"));
        submit.setOnMouseExited(e -> submit.setStyle("-fx-background-color: #1b55f5; -fx-text-fill: white;"));

        // Submit Action
        submit.setOnAction(e -> {
            messageLabel.setText("");
            
            if (stationSelector.getValue() == null) {
                messageLabel.setText("Please select a station");
                return;
            }
            if (issueType.getValue() == null) {
                messageLabel.setText("Please select an issue type");
                return;
            }
            if (reportArea.getText().trim().isEmpty()) {
                messageLabel.setText("Please enter description");
                return;
            }
            
            // Create and save report
            String reportId = "RPT-" + System.currentTimeMillis();
            String date = java.time.LocalDate.now().toString();
            
            Report newReport = new Report(
                reportId,
                stationSelector.getValue(),
                issueType.getValue(),
                date,
                "Pending",
                reportArea.getText(),
                selectedRating
            );
            
            ReportManager.addReport(newReport);
            
            // Show success and clear form
            messageLabel.setTextFill(Color.GREEN);
            messageLabel.setText("Report submitted successfully!");
            
            reportArea.clear();
            stationSelector.setValue(null);
            issueType.setValue(null);
            selectedRating = 0;
        });

        VBox mainContent = new VBox(25,  // Increased spacing
            title,
            new HBox(15, new Label("📍 Station:"), stationSelector),
            new HBox(20, issueLabel, issueType),  // Increased spacing
            descriptionLabel, 
            reportArea,
            messageLabel, 
            submit
        );
        mainContent.setAlignment(Pos.CENTER);
        mainContent.setPadding(new Insets(40,40,40,120));  // More padding
        
        HBox rootHBox = new HBox(sidebar, mainContent);
        rootHBox.setStyle("-fx-background-color: #f4f6fa;");
        
        return rootHBox;
    }

    private void gotoFleetOwner() {
        FleetOwner fleetOwner = new FleetOwner();
        fleetOwner.setFleetStage(reportStage);
        fleetScene = new Scene(fleetOwner.createScreen(null), 1540, 790);  // Adjusted to new size
        fleetOwner.setFleetScene(fleetScene);
    }

    private void goToNewsPage() {
        NewsPage newsPage = new NewsPage();
        newsPage.setNewsStage(reportStage);
        newScene = new Scene(newsPage.createScreen(null), 1540, 790);  // Adjusted to new size
        newsPage.setNewsScene(newScene);
    }

    private void goToSettingPage() {
        SettingsPage settingsPage = new SettingsPage();
        settingsPage.setSettingsStage(reportStage);
        settingScene = new Scene(settingsPage.createScreen(null), 1540, 790);  // Adjusted to new size
        settingsPage.setSettingsScene(settingScene);
    }

    private void gotosos() {
        SOSPage sos = new SOSPage();
        sos.setSOSPageStage(reportStage);
        sosScene = new Scene(sos.createScreen(null), 1540, 790);  // Adjusted to new size
        sos.setSOSPageScene(sosScene);
    }

    private void gotoCNG() {
        Greenstn cng = new Greenstn();
        cng.setCngStage(reportStage);
        cngScene = new Scene(cng.createScreen(), 1540, 790);  // Adjusted to new size
        cng.setCngScene(cngScene);
    }

    private void gotodashboard() {
        Dashboard dashboard = new Dashboard();
        dashboard.setDashStage(reportStage);
        dashboardScene = new Scene(dashboard.createSceneHBox(this::goback), 1540, 790);  // Adjusted to new size
        dashboard.setDashScene(dashboardScene);
    }

    private void goback() {
        reportStage.setScene(dashboardScene);
    }
}























// package com.superx.View;

// import com.superx.Controller.ReportManager;
// import com.superx.Model.Report;
// import javafx.geometry.*;
// import javafx.scene.Scene;
// import javafx.scene.control.*;
// import javafx.scene.layout.*;
// import javafx.scene.paint.Color;
// import javafx.scene.text.Font;
// import javafx.scene.text.FontWeight;
// import javafx.scene.text.Text;
// import javafx.stage.Stage;

// public class ReportPage {
//     Scene reportScene, dashboardScene, scene, sosScene, settingScene, cngScene, newScene, fleetScene;
//     Stage reportStage;
//     private int selectedRating = 0;

//     public void setReportScene(Scene reportScene) {
//         this.reportScene = reportScene;
//     }

//     public void setReportStage(Stage reportStage) {
//         this.reportStage = reportStage;
//     }

//     public HBox createScreen(Runnable back) {
//         BorderPane root = new BorderPane();

//         // Sidebar
//         Text dashboardButton = new Text("Dashboard");
//         dashboardButton.setFill(Color.WHITE);
//         dashboardButton.setFont(Font.font(18));  // Larger font
//         dashboardButton.setOnMouseClicked(e -> {
//             System.out.println("Dashboard clicked");
//             gotodashboard();
//             reportStage.setScene(dashboardScene);
//         });

//         Text stationButton = new Text("CNG Pump Station");
//         stationButton.setFill(Color.WHITE);
//         stationButton.setFont(Font.font(18));  // Larger font
//         stationButton.setOnMouseClicked(e ->{
//             gotoCNG();
//             reportStage.setScene(cngScene);
//         });

//         Text newsButton = new Text("News");
//         newsButton.setFill(Color.WHITE);
//         newsButton.setFont(Font.font(18));  // Larger font
//         newsButton.setOnMouseClicked(e -> {
//             goToNewsPage();
//             reportStage.setScene(newScene);
//         });

//         Text emergencyButton = new Text("Emergency/SOS");
//         emergencyButton.setFill(Color.WHITE);
//         emergencyButton.setFont(Font.font(18));  // Larger font
//         emergencyButton.setOnMouseClicked(e ->{
//             gotosos();
//             reportStage.setScene(sosScene);
//         });

//         Text fleetdashboardButton = new Text("Fleet Owner Dashboard");
//         fleetdashboardButton.setFill(Color.WHITE);
//         fleetdashboardButton.setFont(Font.font(18));  // Larger font
//         fleetdashboardButton.setOnMouseClicked(e ->{
//             gotoFleetOwner();
//             reportStage.setScene(fleetScene);
//         });

//         Text report = new Text("Report");
//         report.setFont(Font.font(18));  // Larger font
//         report.setFill(Color.WHITE);
//         report.setOnMouseClicked(e -> System.out.println("Report clicked"));

//         Text settingButton = new Text("Setting");
//         settingButton.setFill(Color.WHITE);
//         settingButton.setFont(Font.font(18));  // Larger font
//         settingButton.setOnMouseClicked(e -> {
//             goToSettingPage();
//             reportStage.setScene(settingScene);
//         });

//         VBox sidebar = new VBox(20, dashboardButton, stationButton, newsButton, 
//                               emergencyButton, fleetdashboardButton, report, 
//                               settingButton);
//         sidebar.setAlignment(Pos.TOP_LEFT);
//         sidebar.setStyle("-fx-background-color: #04183dff");    
//         sidebar.setPadding(new Insets(40, 15, 15, 25));  // More padding
//         sidebar.setPrefWidth(300);  // Wider sidebar
//         sidebar.setPrefHeight(730);  // Adjusted height

//         // === Main Content ===
//         Label title = new Label("⛽ Pump & EV Station Report");
//         title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 36));  // Larger font
//         title.setTextFill(Color.web("#333"));

//         // Station Selection
//         ComboBox<String> stationSelector = new ComboBox<>();
//         stationSelector.getItems().addAll(
//             "Pump 1 - Diesel", 
//             "Pump 2 - Petrol", 
//             "Pump 3 - CNG",
//             "EV Station 1 - Fast Charging",
//             "EV Station 2 - Standard Charging"
//         );
//         stationSelector.setPromptText("Select Station");
//         stationSelector.setStyle("-fx-font-size: 16px; -fx-background-radius: 8;");  // Larger font and radius
//         stationSelector.setPrefWidth(350);  // Wider combobox

//         // Issue Type Selection
//         Label issueLabel = new Label("⚠️ Issue Type:");
//         issueLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 24));  // Larger font
//         ComboBox<String> issueType = new ComboBox<>();
//         issueType.getItems().addAll(
//             "Fuel Quality", 
//             "Pump Malfunction", 
//             "Charging Issue",
//             "Service Quality",
//             "Pricing Error",
//             "Equipment Failure"
//         );
//         issueType.setPromptText("Select Issue");
//         issueType.setStyle("-fx-font-size: 16px; -fx-pref-width: 300;");  // Larger font and width

//         // Report Details
//         Label descriptionLabel = new Label("📝 Report Details:");
//         descriptionLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));  // Larger font
        
//         TextArea reportArea = new TextArea();
//         reportArea.setPromptText("Describe the issue in detail...");
//         reportArea.setPrefRowCount(5);
//         reportArea.setWrapText(true);
//         reportArea.setStyle("-fx-font-size: 16px; -fx-pref-width: 800px; -fx-pref-height: 200px;");  // Larger dimensions

//         // Validation and Messages
//         Label messageLabel = new Label();
//         messageLabel.setFont(Font.font("Segoe UI", 18));  // Larger font
//         messageLabel.setTextFill(Color.RED);
        
//         // Submit Button
//         Button submit = new Button("Submit Report");
//         submit.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));  // Larger font
//         submit.setStyle("-fx-background-color: #1b55f5; -fx-text-fill: white; -fx-background-radius: 8;");  // Larger radius
//         submit.setPrefWidth(250);  // Wider button
//         submit.setPrefHeight(45);  // Taller button

//         submit.setOnMouseEntered(e -> submit.setStyle("-fx-background-color: #005bb5; -fx-text-fill: white;"));
//         submit.setOnMouseExited(e -> submit.setStyle("-fx-background-color: #1b55f5; -fx-text-fill: white;"));

//         // Submit Action
//         submit.setOnAction(e -> {
//             messageLabel.setText("");
            
//             if (stationSelector.getValue() == null) {
//                 messageLabel.setText("Please select a station");
//                 return;
//             }
//             if (issueType.getValue() == null) {
//                 messageLabel.setText("Please select an issue type");
//                 return;
//             }
//             if (reportArea.getText().trim().isEmpty()) {
//                 messageLabel.setText("Please enter description");
//                 return;
//             }
            
//             // Create and save report
//             String reportId = "RPT-" + System.currentTimeMillis();
//             String date = java.time.LocalDate.now().toString();
            
//             Report newReport = new Report(
//                 reportId,
//                 stationSelector.getValue(),
//                 issueType.getValue(),
//                 date,
//                 "Pending",
//                 reportArea.getText(),
//                 selectedRating
//             );
            
//             ReportManager.addReport(newReport);
            
//             // Show success and clear form
//             messageLabel.setTextFill(Color.GREEN);
//             messageLabel.setText("Report submitted successfully!");
            
//             reportArea.clear();
//             stationSelector.setValue(null);
//             issueType.setValue(null);
//             selectedRating = 0;
//         });

//         VBox mainContent = new VBox(25,  // Increased spacing
//             title,
//             new HBox(15, new Label("📍 Station:"), stationSelector),
//             new HBox(20, issueLabel, issueType),  // Increased spacing
//             descriptionLabel, 
//             reportArea,
//             messageLabel, 
//             submit
//         );
//         mainContent.setAlignment(Pos.CENTER);
//         mainContent.setPadding(new Insets(40,40,40,120));  // More padding
        
//         HBox rootHBox = new HBox(sidebar, mainContent);
//         rootHBox.setStyle("-fx-background-color: #f4f6fa;");
        
//         return rootHBox;
//     }

//     private void gotoFleetOwner() {
//         FleetOwner fleetOwner = new FleetOwner();
//         fleetOwner.setFleetStage(reportStage);
//         fleetScene = new Scene(fleetOwner.createScreen(null), 1360, 730);  // Adjusted size
//         fleetOwner.setFleetScene(fleetScene);
//     }

//     private void goToNewsPage() {
//         NewsPage newsPage = new NewsPage();
//         newsPage.setNewsStage(reportStage);
//         newScene = new Scene(newsPage.createScreen(null), 1360, 730);  // Adjusted size
//         newsPage.setNewsScene(newScene);
//     }

//     private void goToSettingPage() {
//         SettingsPage settingsPage = new SettingsPage();
//         settingsPage.setSettingsStage(reportStage);
//         settingScene = new Scene(settingsPage.createScreen(null), 1360, 730);  // Adjusted size
//         settingsPage.setSettingsScene(settingScene);
//     }

//     private void gotosos() {
//         SOSPage sos = new SOSPage();
//         sos.setSOSPageStage(reportStage);
//         sosScene = new Scene(sos.createScreen(null), 1360, 730);  // Adjusted size
//         sos.setSOSPageScene(sosScene);
//     }

//     private void gotoCNG() {
//         Greenstn cng = new Greenstn();
//         cng.setCngStage(reportStage);
//         cngScene = new Scene(cng.createScreen(), 1360, 730);  // Adjusted size
//         cng.setCngScene(cngScene);
//     }

//     private void gotodashboard() {
//         Dashboard dashboard = new Dashboard();
//         dashboard.setDashStage(reportStage);
//         dashboardScene = new Scene(dashboard.createSceneHBox(this::goback), 1360, 730);  // Adjusted size
//         dashboard.setDashScene(dashboardScene);
//     }

//     private void goback() {
//         reportStage.setScene(dashboardScene);
//     }
// }