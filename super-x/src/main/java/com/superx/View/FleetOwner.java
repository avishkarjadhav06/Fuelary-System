package com.superx.View;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.chart.*;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class FleetOwner {
    public void setFleetScene(Scene fleetScene) {
        this.fleetScene = fleetScene;
    }

    public void setFleetStage(Stage fleeStage) {
        this.fleetStage = fleeStage;
    }

    Scene fleetScene, dashScene, newsScene, reportScene, cngScene, SOSScene, settingsScene;
    Stage fleetStage;

    private VBox contentArea;

    public Parent createScreen(Runnable back) {
        // === Sidebar ===
        VBox sidebar = new VBox(30);  // Increased spacing
        sidebar.setPrefWidth(260);    // Updated sidebar width
        sidebar.setStyle("-fx-background-color: linear-gradient(to bottom, #04183d, #0a2a6a)");
        sidebar.setPadding(new Insets(30));  // More padding
        sidebar.setAlignment(Pos.TOP_LEFT);

        Label appTitle = new Label("Fuelary");
        appTitle.setFont(Font.font("Arial", FontWeight.BOLD, 22));  // Larger font
        appTitle.setStyle("-fx-text-fill: white;");

        // Sidebar Navigation Items
        Label dashboardLabel = new Label("Dashboard");
        Label pumpStationLabel = new Label("CNG Pump Station");
        pumpStationLabel.setOnMouseClicked(e->{
            goToGreenstnPage();
            fleetStage.setScene(cngScene);
        });
        Label newsLabel = new Label("News");
        newsLabel.setOnMouseClicked(e -> {
            goToNewsPage();
            fleetStage.setScene(newsScene);
        });
        Label emergencyLabel = new Label("Emergency/SOS");
        emergencyLabel.setOnMouseClicked(e->{
            goToSOSPage();
            fleetStage.setScene(SOSScene);
        });
        Label fleetOwnerLabel = new Label("Fleet Owner Dashboard");
        Label reportLabel = new Label("Report");
        reportLabel.setOnMouseClicked(e -> {
            goToReportPage();
            fleetStage.setScene(reportScene);
        });
        Label settingLabel = new Label("Setting");
        settingLabel.setOnMouseClicked(e->{
            goToSettingsPage();
            fleetStage.setScene(settingsScene);
        });

        // Common styling
        for (Label label : new Label[]{dashboardLabel, pumpStationLabel, newsLabel, emergencyLabel,
                fleetOwnerLabel, reportLabel, settingLabel}) {
            label.setFont(Font.font("Arial", 18));  // Larger font
            label.setStyle("-fx-text-fill: lightgray;");
            label.setPadding(new Insets(8, 0, 0, 0));  // More padding
        }

        dashboardLabel.setOnMouseClicked(e -> {
            goToDashBoard();
            fleetStage.setScene(dashScene);
        });

        sidebar.getChildren().addAll(
                appTitle,
                dashboardLabel,
                pumpStationLabel,
                newsLabel,
                emergencyLabel,
                fleetOwnerLabel,
                reportLabel,
                settingLabel
        );

        // === Top bar: Fleet Owner Selector + Dropdown ===
        Label selectedOwnerLabel = new Label("Fleet Owner: Avishakr Jadhav");
        selectedOwnerLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));  // Larger font

        ComboBox<String> detailsDropdown = new ComboBox<>();
        detailsDropdown.getItems().addAll("Fleet Owner Info", "Driver Details", "Fuel Cost Overview (Week)", "Vehicle Info");
        detailsDropdown.setValue("Fleet Owner Info");
        detailsDropdown.setStyle("-fx-font-size: 16px;");  // Larger font
        detailsDropdown.setPrefWidth(300);  // Wider dropdown

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        HBox topBar = new HBox(15, selectedOwnerLabel, spacer, detailsDropdown);  // More spacing
        topBar.setPadding(new Insets(15));  // More padding
        topBar.setAlignment(Pos.CENTER_LEFT);

        // === Content Area ===
        contentArea = new VBox(15);  // More spacing
        contentArea.setPadding(new Insets(15));  // More padding
        showOwnerInfo(); // default view

        // === Dropdown Switch ===
        detailsDropdown.setOnAction(e -> {
            String selected = detailsDropdown.getValue();
            switch (selected) {
                case "Fleet Owner Info" -> showOwnerInfo();
                case "Driver Details" -> showDriverDetails();
                case "Fuel Cost Overview (Week)" -> showFuelOverview();
                case "Vehicle Info" -> showVehicleInfo();
            }
        });

        VBox rightContent = new VBox(topBar, contentArea);
        rightContent.setStyle("-fx-background-color: #f5f5f5;");
        rightContent.setPadding(new Insets(15));  // More padding
        rightContent.setPrefWidth(1220);  // Adjusted to fit scene

        HBox root = new HBox(sidebar, rightContent);
        root.setPrefSize(1540, 790);  // ✅ Updated scene size
        return root;
    }

    private void goToSettingsPage() {
       SettingsPage settingsPage = new SettingsPage();
       settingsPage.setSettingsStage(fleetStage);
       settingsScene = new Scene(settingsPage.createScreen(null), 1540, 790);
    }

    private void goToSOSPage() {
        SOSPage sosPage = new SOSPage();
        sosPage.setSOSPageStage(fleetStage);
        SOSScene = new Scene(sosPage.createScreen(null), 1540, 790);
    }

    private void goToGreenstnPage() {
        Greenstn greenstn = new Greenstn();
        greenstn.setCngStage(fleetStage);
        cngScene = new Scene(greenstn.createScreen(), 1540, 790);
    }

    private void goToReportPage() {
        ReportPage reportPage = new ReportPage();
        reportPage.setReportStage(fleetStage);
        reportScene = new Scene(reportPage.createScreen(null), 1540, 790);
        reportPage.setReportScene(reportScene);
    }

    private void goToNewsPage() {
        NewsPage newsPage = new NewsPage();
        newsPage.setNewsStage(fleetStage);
        newsScene = new Scene(newsPage.createScreen(null), 1540, 790);
        newsPage.setNewsScene(newsScene);
    }

    private void goToDashBoard() {
        Dashboard dashboard = new Dashboard();
        dashboard.setDashStage(fleetStage);
        dashScene = new Scene(dashboard.createSceneHBox(this::goback), 1540, 790);
        dashboard.setDashScene(dashScene);
    }

    private void goback() {
        // No changes needed
    }

    // === Updated Fleet Owner Profile Info with editable fields ===
    private void showOwnerInfo() {
        contentArea.getChildren().clear();

        Label title = new Label("Fleet Owner Profile");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 20));  // Larger font

        ImageView profilePic = new ImageView(new Image("https://via.placeholder.com/120"));  // Larger image
        profilePic.setFitWidth(120);
        profilePic.setFitHeight(120);

        TextField nameField = new TextField("Avishkar Jadhav");
        TextField emailField = new TextField("avi@example.com");
        TextField contactField = new TextField("+91-9876543210");
        TextField companyField = new TextField("ABC Transport");
        TextField addressField = new TextField("123 Main Street, City");

        for (TextField field : new TextField[]{nameField, emailField, contactField, companyField, addressField}) {
            field.setPrefWidth(400);
            field.setStyle("-fx-font-size: 16px;");
        }

        GridPane form = new GridPane();
        form.setHgap(15);
        form.setVgap(15);
        form.setPadding(new Insets(25));

        form.addRow(0, new Label("Name:"), nameField);
        form.addRow(1, new Label("Email:"), emailField);
        form.addRow(2, new Label("Contact:"), contactField);
        form.addRow(3, new Label("Company:"), companyField);
        form.addRow(4, new Label("Address:"), addressField);

        Button saveBtn = new Button("Save Changes");
        saveBtn.setStyle("-fx-background-color: #0a2a6a; -fx-text-fill: white; -fx-font-size: 16px;");
        saveBtn.setPrefWidth(200);
        saveBtn.setPrefHeight(40);
        saveBtn.setOnAction(e -> System.out.println("Profile updated"));

        VBox profileBox = new VBox(25, title, form, saveBtn);
        profileBox.setAlignment(Pos.CENTER);

        HBox mainContent = new HBox(40, profilePic, profileBox);
        mainContent.setAlignment(Pos.CENTER_LEFT);
        mainContent.setPadding(new Insets(25));

        contentArea.getChildren().add(mainContent);
    }

    private void showDriverDetails() {
        contentArea.getChildren().clear();

        Label title = new Label("Driver Details");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 20));

        TableView<String> table = new TableView<>();
        table.setPrefHeight(400);
        table.setPrefWidth(1050);

        TableColumn<String, String> nameCol = new TableColumn<>("Driver Name");
        TableColumn<String, String> contactCol = new TableColumn<>("Contact No");
        TableColumn<String, String> regNoCol = new TableColumn<>("Vehicle Reg No");
        TableColumn<String, String> fuelCol = new TableColumn<>("Fuel Type");
        TableColumn<String, String> costCol = new TableColumn<>("Cost");

        nameCol.setPrefWidth(210);
        contactCol.setPrefWidth(210);
        regNoCol.setPrefWidth(210);
        fuelCol.setPrefWidth(210);
        costCol.setPrefWidth(210);

        table.getColumns().addAll(nameCol, contactCol, regNoCol, fuelCol, costCol);
        contentArea.getChildren().addAll(title, table);
    }

    private void showFuelOverview() {
        contentArea.getChildren().clear();

        Label title = new Label("Fuel Cost Overview (Weekly)");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 20));

        CategoryAxis xAxis = new CategoryAxis();
        NumberAxis yAxis = new NumberAxis();
        BarChart<String, Number> chart = new BarChart<>(xAxis, yAxis);
        chart.setLegendVisible(false);
        chart.setPrefHeight(400);
        chart.setPrefWidth(1050);

        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.getData().add(new XYChart.Data<>("Mon", 200));
        series.getData().add(new XYChart.Data<>("Tue", 180));
        series.getData().add(new XYChart.Data<>("Wed", 220));
        series.getData().add(new XYChart.Data<>("Thu", 210));
        series.getData().add(new XYChart.Data<>("Fri", 230));
        series.getData().add(new XYChart.Data<>("Sat", 190));
        series.getData().add(new XYChart.Data<>("Sun", 240));

        chart.getData().add(series);
        contentArea.getChildren().addAll(title, chart);
    }

    private void showVehicleInfo() {
        contentArea.getChildren().clear();

        Label title = new Label("Vehicle Info");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 20));

        GridPane stats = new GridPane();
        stats.setHgap(25);
        stats.setVgap(15);
        stats.setPadding(new Insets(25));

        stats.addRow(0, createStatLabel("Total Vehicles:"), createStatValue("20"));
        stats.addRow(1, createStatLabel("Active Vehicles:"), createStatValue("16"));
        stats.addRow(2, createStatLabel("Service Due:"), createStatValue("4"));

        contentArea.getChildren().addAll(title, stats);
    }

    private Label createStatLabel(String text) {
        Label label = new Label(text);
        label.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        return label;
    }

    private Label createStatValue(String text) {
        Label label = new Label(text);
        label.setFont(Font.font("Arial", 18));
        return label;
    }
}



// package com.superx.View;

// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.Parent;
// import javafx.scene.Scene;
// import javafx.scene.chart.*;
// import javafx.scene.control.*;
// import javafx.scene.image.Image;
// import javafx.scene.image.ImageView;
// import javafx.scene.layout.*;
// import javafx.scene.text.Font;
// import javafx.scene.text.FontWeight;
// import javafx.stage.Stage;

// public class FleetOwner {
//     public void setFleetScene(Scene fleetScene) {
//         this.fleetScene = fleetScene;
//     }

//     public void setFleetStage(Stage fleeStage) {
//         this.fleetStage = fleeStage;
//     }

//     Scene fleetScene, dashScene, newsScene, reportScene, cngScene, SOSScene, settingsScene;
//     Stage fleetStage;

//     private VBox contentArea;

//     public Parent createScreen(Runnable back) {
//         // === Sidebar ===
//         VBox sidebar = new VBox(25);  // Increased spacing
//         sidebar.setPrefWidth(250);    // Wider sidebar
//         sidebar.setStyle("-fx-background-color: #0a2a6a;");
//         sidebar.setPadding(new Insets(30));  // More padding
//         sidebar.setAlignment(Pos.TOP_LEFT);

//         Label appTitle = new Label("Fuelary");
//         appTitle.setFont(Font.font("Arial", FontWeight.BOLD, 22));  // Larger font
//         appTitle.setStyle("-fx-text-fill: white;");

//         // Sidebar Navigation Items
//         Label dashboardLabel = new Label("Dashboard");
//         Label pumpStationLabel = new Label("CNG Pump Station");
//         pumpStationLabel.setOnMouseClicked(e->{
//             goToGreenstnPage();
//             fleetStage.setScene(cngScene);
//         });
//         Label newsLabel = new Label("News");
//         newsLabel.setOnMouseClicked(e -> {
//             goToNewsPage();
//             fleetStage.setScene(newsScene);
//         });
//         Label emergencyLabel = new Label("Emergency/SOS");
//         emergencyLabel.setOnMouseClicked(e->{
//             goToSOSPage();
//             fleetStage.setScene(SOSScene);
//         });
//         Label fleetOwnerLabel = new Label("Fleet Owner Dashboard");
//         Label reportLabel = new Label("Report");
//         reportLabel.setOnMouseClicked(e -> {
//             goToReportPage();
//             fleetStage.setScene(reportScene);
//         });
//         Label settingLabel = new Label("Setting");
//         settingLabel.setOnMouseClicked(e->{
//             goToSettingsPage();
//             fleetStage.setScene(settingsScene);
//         });

//         // Common styling
//         for (Label label : new Label[]{dashboardLabel, pumpStationLabel, newsLabel, emergencyLabel,
//                 fleetOwnerLabel, reportLabel, settingLabel}) {
//             label.setFont(Font.font("Arial", 18));  // Larger font
//             label.setStyle("-fx-text-fill: lightgray;");
//             label.setPadding(new Insets(8, 0, 0, 0));  // More padding
//         }

//         dashboardLabel.setOnMouseClicked(e -> {
//             goToDashBoard();
//             fleetStage.setScene(dashScene);
//         });

//         sidebar.getChildren().addAll(
//                 appTitle,
//                 dashboardLabel,
//                 pumpStationLabel,
//                 newsLabel,
//                 emergencyLabel,
//                 fleetOwnerLabel,
//                 reportLabel,
//                 settingLabel
//         );

//         // === Top bar: Fleet Owner Selector + Dropdown ===
//         Label selectedOwnerLabel = new Label("Fleet Owner: Avishakr Jadhav");
//         selectedOwnerLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));  // Larger font

//         ComboBox<String> detailsDropdown = new ComboBox<>();
//         detailsDropdown.getItems().addAll("Fleet Owner Info", "Driver Details", "Fuel Cost Overview (Week)", "Vehicle Info");
//         detailsDropdown.setValue("Fleet Owner Info");
//         detailsDropdown.setStyle("-fx-font-size: 16px;");  // Larger font
//         detailsDropdown.setPrefWidth(300);  // Wider dropdown

//         Region spacer = new Region();
//         HBox.setHgrow(spacer, Priority.ALWAYS);
//         HBox topBar = new HBox(15, selectedOwnerLabel, spacer, detailsDropdown);  // More spacing
//         topBar.setPadding(new Insets(15));  // More padding
//         topBar.setAlignment(Pos.CENTER_LEFT);

//         // === Content Area ===
//         contentArea = new VBox(15);  // More spacing
//         contentArea.setPadding(new Insets(15));  // More padding
//         showOwnerInfo(); // default view

//         // === Dropdown Switch ===
//         detailsDropdown.setOnAction(e -> {
//             String selected = detailsDropdown.getValue();
//             switch (selected) {
//                 case "Fleet Owner Info" -> showOwnerInfo();
//                 case "Driver Details" -> showDriverDetails();
//                 case "Fuel Cost Overview (Week)" -> showFuelOverview();
//                 case "Vehicle Info" -> showVehicleInfo();
//             }
//         });

//         VBox rightContent = new VBox(topBar, contentArea);
//         rightContent.setStyle("-fx-background-color: #f5f5f5;");
//         rightContent.setPadding(new Insets(15));  // More padding
//         rightContent.setPrefWidth(1110);  // Wider content area

//         HBox root = new HBox(sidebar, rightContent);
//         return root;
//     }

//     private void goToSettingsPage() {
//        SettingsPage settingsPage = new SettingsPage();
//        settingsPage.setSettingsStage(fleetStage);
//        settingsScene = new Scene(settingsPage.createScreen(null), 1360, 730);
//     }

//     private void goToSOSPage() {
//         SOSPage sosPage = new SOSPage();
//         sosPage.setSOSPageStage(fleetStage);
//         SOSScene = new Scene(sosPage.createScreen(null), 1360, 730);
//     }

//     private void goToGreenstnPage() {
//         Greenstn greenstn = new Greenstn();
//         greenstn.setCngStage(fleetStage);
//         cngScene = new Scene(greenstn.createScreen(), 1360, 730);
//     }

//     private void goToReportPage() {
//         ReportPage reportPage = new ReportPage();
//         reportPage.setReportStage(fleetStage);
//         reportScene = new Scene(reportPage.createScreen(null), 1360, 730);
//         reportPage.setReportScene(reportScene);
//     }

//     private void goToNewsPage() {
//         NewsPage newsPage = new NewsPage();
//         newsPage.setNewsStage(fleetStage);
//         newsScene = new Scene(newsPage.createScreen(null), 1360, 730);
//         newsPage.setNewsScene(newsScene);
//     }

//     private void goToDashBoard() {
//         Dashboard dashboard = new Dashboard();
//         dashboard.setDashStage(fleetStage);
//         dashScene = new Scene(dashboard.createSceneHBox(this::goback), 1360, 730);
//         dashboard.setDashScene(dashScene);
//     }

//     private void goback() {
//         // No changes needed
//     }

//     // === Updated Fleet Owner Profile Info with editable fields ===
//     private void showOwnerInfo() {
//         contentArea.getChildren().clear();

//         Label title = new Label("Fleet Owner Profile");
//         title.setFont(Font.font("Arial", FontWeight.BOLD, 20));  // Larger font

//         ImageView profilePic = new ImageView(new Image("https://via.placeholder.com/120"));  // Larger image
//         profilePic.setFitWidth(120);
//         profilePic.setFitHeight(120);

//         // Create form fields
//         TextField nameField = new TextField("Avishkar Jadhav");
//         TextField emailField = new TextField("avi@example.com");
//         TextField contactField = new TextField("+91-9876543210");
//         TextField companyField = new TextField("ABC Transport");
//         TextField addressField = new TextField("123 Main Street, City");

//         // Style fields
//         for (TextField field : new TextField[]{nameField, emailField, contactField, companyField, addressField}) {
//             field.setPrefWidth(400);  // Wider fields
//             field.setStyle("-fx-font-size: 16px;");  // Larger font
//         }

//         // Create form layout
//         GridPane form = new GridPane();
//         form.setHgap(15);  // More spacing
//         form.setVgap(15);  // More spacing
//         form.setPadding(new Insets(25));  // More padding

//         form.addRow(0, new Label("Name:"), nameField);
//         form.addRow(1, new Label("Email:"), emailField);
//         form.addRow(2, new Label("Contact:"), contactField);
//         form.addRow(3, new Label("Company:"), companyField);
//         form.addRow(4, new Label("Address:"), addressField);

//         // Save button
//         Button saveBtn = new Button("Save Changes");
//         saveBtn.setStyle("-fx-background-color: #0a2a6a; -fx-text-fill: white; -fx-font-size: 16px;");  // Larger font
//         saveBtn.setPrefWidth(200);  // Wider button
//         saveBtn.setPrefHeight(40);  // Taller button
//         saveBtn.setOnAction(e -> {
//             // Save logic would go here
//             System.out.println("Profile updated");
//         });

//         VBox profileBox = new VBox(25, title, form, saveBtn);  // More spacing
//         profileBox.setAlignment(Pos.CENTER);

//         HBox mainContent = new HBox(40, profilePic, profileBox);  // More spacing
//         mainContent.setAlignment(Pos.CENTER_LEFT);
//         mainContent.setPadding(new Insets(25));  // More padding

//         contentArea.getChildren().add(mainContent);
//     }

//     // === Driver Details Section ===
//     private void showDriverDetails() {
//         contentArea.getChildren().clear();

//         Label title = new Label("Driver Details");
//         title.setFont(Font.font("Arial", FontWeight.BOLD, 20));  // Larger font

//         TableView<String> table = new TableView<>();
//         table.setPrefHeight(400);  // Taller table
//         table.setPrefWidth(1050);  // Wider table

//         TableColumn<String, String> nameCol = new TableColumn<>("Driver Name");
//         TableColumn<String, String> contactCol = new TableColumn<>("Contact No");
//         TableColumn<String, String> regNoCol = new TableColumn<>("Vehicle Reg No");
//         TableColumn<String, String> fuelCol = new TableColumn<>("Fuel Type");
//         TableColumn<String, String> costCol = new TableColumn<>("Cost");

//         nameCol.setPrefWidth(210);  // Wider columns
//         contactCol.setPrefWidth(210);
//         regNoCol.setPrefWidth(210);
//         fuelCol.setPrefWidth(210);
//         costCol.setPrefWidth(210);

//         table.getColumns().addAll(nameCol, contactCol, regNoCol, fuelCol, costCol);

//         contentArea.getChildren().addAll(title, table);
//     }

//     // === Fuel Cost Overview (Weekly) ===
//     private void showFuelOverview() {
//         contentArea.getChildren().clear();

//         Label title = new Label("Fuel Cost Overview (Weekly)");
//         title.setFont(Font.font("Arial", FontWeight.BOLD, 20));  // Larger font

//         CategoryAxis xAxis = new CategoryAxis();
//         NumberAxis yAxis = new NumberAxis();
//         BarChart<String, Number> chart = new BarChart<>(xAxis, yAxis);
//         chart.setLegendVisible(false);
//         chart.setPrefHeight(400);  // Taller chart
//         chart.setPrefWidth(1050);  // Wider chart

//         XYChart.Series<String, Number> series = new XYChart.Series<>();
//         series.getData().add(new XYChart.Data<>("Mon", 200));
//         series.getData().add(new XYChart.Data<>("Tue", 180));
//         series.getData().add(new XYChart.Data<>("Wed", 220));
//         series.getData().add(new XYChart.Data<>("Thu", 210));
//         series.getData().add(new XYChart.Data<>("Fri", 230));
//         series.getData().add(new XYChart.Data<>("Sat", 190));
//         series.getData().add(new XYChart.Data<>("Sun", 240));

//         chart.getData().add(series);

//         contentArea.getChildren().addAll(title, chart);
//     }

//     // === Vehicle Info Section ===
//     private void showVehicleInfo() {
//         contentArea.getChildren().clear();

//         Label title = new Label("Vehicle Info");
//         title.setFont(Font.font("Arial", FontWeight.BOLD, 20));  // Larger font

//         GridPane stats = new GridPane();
//         stats.setHgap(25);  // More spacing
//         stats.setVgap(15);  // More spacing
//         stats.setPadding(new Insets(25));  // More padding

//         // Add styled labels
//         stats.addRow(0, createStatLabel("Total Vehicles:"), createStatValue("20"));
//         stats.addRow(1, createStatLabel("Active Vehicles:"), createStatValue("16"));
//         stats.addRow(2, createStatLabel("Service Due:"), createStatValue("4"));

//         contentArea.getChildren().addAll(title, stats);
//     }

//     private Label createStatLabel(String text) {
//         Label label = new Label(text);
//         label.setFont(Font.font("Arial", FontWeight.BOLD, 18));  // Larger font
//         return label;
//     }

//     private Label createStatValue(String text) {
//         Label label = new Label(text);
//         label.setFont(Font.font("Arial", 18));  // Larger font
//         return label;
//     }
// }