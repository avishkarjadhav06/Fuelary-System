package com.superx.View;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class searchPage {

    VBox stationList;
    Scene searchScene,dashScene;
    Stage searchStage;

    public void setSearchScene(Scene searchScene) {
        this.searchScene = searchScene;
    }

    public void setSearchStage(Stage searchStage) {
        this.searchStage = searchStage;
    }

    public Parent createScreen() {
        VBox root = new VBox(20);
        root.setPadding(new Insets(30));
        root.setStyle("-fx-background-color: #E6EFF4;");
        root.setPrefSize(1540, 790);  // Updated preferred size to match new scene dimensions

        // Title
        Label title = new Label("🔋 EV Station Search");
        title.setFont(Font.font("Arial", 30));

        // Filters
        HBox filters = new HBox(15);
        filters.setAlignment(Pos.CENTER_LEFT);
        filters.setPadding(new Insets(0, 0, 20, 0));  // Added bottom padding

        ComboBox<String> chargerType = new ComboBox<>();
        chargerType.getItems().addAll("AC", "DC", "AC & DC");
        chargerType.setPromptText("Charger Type");
        chargerType.setPrefWidth(180);  // Wider combo boxes

        ComboBox<String> powerType = new ComboBox<>();
        powerType.getItems().addAll("Slow", "Fast", "Turbo");
        powerType.setPromptText("Power Level");
        powerType.setPrefWidth(180);

        ComboBox<String> labelType = new ComboBox<>();
        labelType.getItems().addAll("Public", "Private", "Free", "Premium");
        labelType.setPromptText("Station Label");
        labelType.setPrefWidth(180);

        CheckBox showAvailableOnly = new CheckBox("Show Available Only");
        showAvailableOnly.setSelected(true);
        showAvailableOnly.setOnAction(e -> filterStations());

        filters.getChildren().addAll(chargerType, powerType, labelType, showAvailableOnly);

        // Station List Panel
        stationList = new VBox(15);
        stationList.setPadding(new Insets(10));
        addAllStations();

        ScrollPane scrollPane = new ScrollPane(stationList);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: transparent;");
        scrollPane.setPrefHeight(640);  // Increased height to utilize larger space

        // Back Button
        Button backButton = new Button("← Back to Dashboard");
        backButton.setStyle("-fx-background-color: #cccccc; -fx-font-weight: bold; -fx-background-radius: 8;");
        backButton.setPrefWidth(200);  // Wider back button
        backButton.setOnAction(e -> {
            goToDashPage();
            searchStage.setScene(dashScene);
        });

        root.getChildren().addAll(title, filters, scrollPane, backButton);

        return root;
    }

    private void goToDashPage() {
        Dashboard dashboard = new Dashboard();
        dashboard.setDashStage(searchStage);
        dashScene = new Scene(dashboard.createSceneHBox(null), 1540, 790);  // Updated scene size
        dashboard.setDashScene(dashScene);
    }

    private void filterStations() {
        // 🔍 Stub logic for filtering
        System.out.println("Filtering based on dropdown values...");
    }

    private void addAllStations() {
        stationList.getChildren().addAll(
                createStationCard("Green Charge", "0.5 km", new String[]{"AC", "DC"}, 18, true),
                createStationCard("VoltUp Station", "0.8 km", new String[]{"DC"}, 14, false),
                createStationCard("EV Power Hub", "1.1 km", new String[]{"AC", "DC"}, 17, true),
                createStationCard("EcoCharge Point", "1.5 km", new String[]{"AC"}, 16, true),
                createStationCard("PowerEV Station", "2.1 km", new String[]{"DC"}, 15, true),  // Additional station
                createStationCard("QuickCharge Hub", "2.5 km", new String[]{"AC", "DC"}, 19, false)  // Additional station
        );
    }

    private VBox createStationCard(String name, String distance, String[] types, int cost, boolean available) {
        VBox card = new VBox(8);
        card.setPadding(new Insets(15));
        card.setStyle("-fx-background-color: white; -fx-background-radius: 12; -fx-border-radius: 12; -fx-border-color: #D0D0D0;");
        card.setEffect(new DropShadow(2.0, Color.LIGHTGRAY));
        card.setPrefWidth(1480);  // Wider cards to utilize larger space

        Label stationName = new Label(name);
        stationName.setFont(Font.font("Arial", 18));
        stationName.setStyle("-fx-font-weight: bold;");

        Label dist = new Label(distance);
        dist.setFont(Font.font(13));
        dist.setTextFill(Color.GRAY);

        HBox nameRow = new HBox(15, stationName, dist);
        nameRow.setAlignment(Pos.CENTER_LEFT);

        // Charger Type Tags
        HBox chargerTags = new HBox(8);
        for (String type : types) {
            Label tag = new Label(type);
            tag.setPadding(new Insets(3, 10, 3, 10));
            tag.setStyle("-fx-background-color: " + (type.equals("AC") ? "#B4F2C3" : "#D0E7FF") + "; -fx-background-radius: 6;");
            chargerTags.getChildren().add(tag);
        }

        Label price = new Label("Cost: ₹ " + cost + " / kWh");
        price.setFont(Font.font(14));

        Label availability = new Label(available ? "Available" : "No Slots");
        availability.setFont(Font.font(13));
        availability.setPadding(new Insets(4, 10, 4, 10));
        availability.setStyle(
                "-fx-background-radius: 5; -fx-text-fill: black; -fx-background-color: " +
                        (available ? "#D7FAD8;" : "#E0E0E0;")
        );

        HBox bottomRow = new HBox(20, price, availability);
        bottomRow.setAlignment(Pos.CENTER_LEFT);

        card.getChildren().addAll(nameRow, chargerTags, bottomRow);
        return card;
    }
}



























// package com.superx.View;

// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.Parent;
// import javafx.scene.Scene;
// import javafx.scene.control.*;
// import javafx.scene.effect.DropShadow;
// import javafx.scene.layout.*;
// import javafx.scene.paint.Color;
// import javafx.scene.text.Font;
// import javafx.stage.Stage;

// public class searchPage {

//     VBox stationList;
//     Scene searchScene,dashScene;
//     Stage searchStage;

//     public void setSearchScene(Scene searchScene) {
//         this.searchScene = searchScene;
//     }

//     public void setSearchStage(Stage searchStage) {
//         this.searchStage = searchStage;
//     }

//     public Parent createScreen() {
//         VBox root = new VBox(20);
//         root.setPadding(new Insets(30));
//         root.setStyle("-fx-background-color: #E6EFF4;");
//         root.setPrefSize(1360, 730);  // Set preferred size to match scene

//         // Title
//         Label title = new Label("🔋 EV Station Search");
//         title.setFont(Font.font("Arial", 30));

//         // Filters
//         HBox filters = new HBox(15);
//         filters.setAlignment(Pos.CENTER_LEFT);
//         filters.setPadding(new Insets(0, 0, 20, 0));  // Added bottom padding

//         ComboBox<String> chargerType = new ComboBox<>();
//         chargerType.getItems().addAll("AC", "DC", "AC & DC");
//         chargerType.setPromptText("Charger Type");
//         chargerType.setPrefWidth(180);  // Wider combo boxes

//         ComboBox<String> powerType = new ComboBox<>();
//         powerType.getItems().addAll("Slow", "Fast", "Turbo");
//         powerType.setPromptText("Power Level");
//         powerType.setPrefWidth(180);

//         ComboBox<String> labelType = new ComboBox<>();
//         labelType.getItems().addAll("Public", "Private", "Free", "Premium");
//         labelType.setPromptText("Station Label");
//         labelType.setPrefWidth(180);

//         CheckBox showAvailableOnly = new CheckBox("Show Available Only");
//         showAvailableOnly.setSelected(true);
//         showAvailableOnly.setOnAction(e -> filterStations());

//         filters.getChildren().addAll(chargerType, powerType, labelType, showAvailableOnly);

//         // Station List Panel
//         stationList = new VBox(15);
//         stationList.setPadding(new Insets(10));
//         addAllStations();

//         ScrollPane scrollPane = new ScrollPane(stationList);
//         scrollPane.setFitToWidth(true);
//         scrollPane.setStyle("-fx-background-color: transparent;");
//         scrollPane.setPrefHeight(580);  // Increased height to utilize space

//         // Back Button
//         Button backButton = new Button("← Back to Dashboard");
//         backButton.setStyle("-fx-background-color: #cccccc; -fx-font-weight: bold; -fx-background-radius: 8;");
//         backButton.setPrefWidth(200);  // Wider back button
//         backButton.setOnAction(e -> {
//             goToDashPage();
//             searchStage.setScene(dashScene);
//         });

//         root.getChildren().addAll(title, filters, scrollPane, backButton);

//         return root;
//     }

//     private void goToDashPage() {
//         Dashboard dashboard = new Dashboard();
//         dashboard.setDashStage(searchStage);
//         dashScene = new Scene(dashboard.createSceneHBox(null), 1360, 730);  // Updated scene size
//         dashboard.setDashScene(dashScene);
//     }

//     private void filterStations() {
//         // 🔍 Stub logic for filtering
//         System.out.println("Filtering based on dropdown values...");
//     }

//     private void addAllStations() {
//         stationList.getChildren().addAll(
//                 createStationCard("Green Charge", "0.5 km", new String[]{"AC", "DC"}, 18, true),
//                 createStationCard("VoltUp Station", "0.8 km", new String[]{"DC"}, 14, false),
//                 createStationCard("EV Power Hub", "1.1 km", new String[]{"AC", "DC"}, 17, true),
//                 createStationCard("EcoCharge Point", "1.5 km", new String[]{"AC"}, 16, true),
//                 createStationCard("PowerEV Station", "2.1 km", new String[]{"DC"}, 15, true),  // Additional station
//                 createStationCard("QuickCharge Hub", "2.5 km", new String[]{"AC", "DC"}, 19, false)  // Additional station
//         );
//     }

//     private VBox createStationCard(String name, String distance, String[] types, int cost, boolean available) {
//         VBox card = new VBox(8);
//         card.setPadding(new Insets(15));
//         card.setStyle("-fx-background-color: white; -fx-background-radius: 12; -fx-border-radius: 12; -fx-border-color: #D0D0D0;");
//         card.setEffect(new DropShadow(2.0, Color.LIGHTGRAY));
//         card.setPrefWidth(1300);  // Wider cards to utilize space

//         Label stationName = new Label(name);
//         stationName.setFont(Font.font("Arial", 18));
//         stationName.setStyle("-fx-font-weight: bold;");

//         Label dist = new Label(distance);
//         dist.setFont(Font.font(13));
//         dist.setTextFill(Color.GRAY);

//         HBox nameRow = new HBox(15, stationName, dist);
//         nameRow.setAlignment(Pos.CENTER_LEFT);

//         // Charger Type Tags
//         HBox chargerTags = new HBox(8);
//         for (String type : types) {
//             Label tag = new Label(type);
//             tag.setPadding(new Insets(3, 10, 3, 10));
//             tag.setStyle("-fx-background-color: " + (type.equals("AC") ? "#B4F2C3" : "#D0E7FF") + "; -fx-background-radius: 6;");
//             chargerTags.getChildren().add(tag);
//         }

//         Label price = new Label("Cost: ₹ " + cost + " / kWh");
//         price.setFont(Font.font(14));

//         Label availability = new Label(available ? "Available" : "No Slots");
//         availability.setFont(Font.font(13));
//         availability.setPadding(new Insets(4, 10, 4, 10));
//         availability.setStyle(
//                 "-fx-background-radius: 5; -fx-text-fill: black; -fx-background-color: " +
//                         (available ? "#D7FAD8;" : "#E0E0E0;")
//         );

//         HBox bottomRow = new HBox(20, price, availability);
//         bottomRow.setAlignment(Pos.CENTER_LEFT);

//         card.getChildren().addAll(nameRow, chargerTags, bottomRow);
//         return card;
//     }
// }