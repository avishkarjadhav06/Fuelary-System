package com.superx.View;

import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class NewsPage {
    public void setNewsScene(Scene newsScene) { this.newsScene = newsScene; }
    public void setNewsStage(Stage newsStage) { this.newsStage = newsStage; }

    Scene newsScene, dashScene, reportScene, fleetScene, cngScene, SOSScene, settingsScene;
    Stage newsStage;
    VBox newsListVBox;
    private final String NEWS_API_KEY = "8a8046a67a284284a5467eceb437e6a3"; // Replace this

    public Parent createScreen(Runnable back) {
        VBox sidebar = new VBox(25);  // Increased spacing
        sidebar.setPrefWidth(250);    // Wider sidebar
        sidebar.setStyle("-fx-background-color: #0a2a6a;");
        sidebar.setPadding(new Insets(30));  // More padding
        sidebar.setAlignment(Pos.TOP_LEFT);

        Label appTitle = new Label("\u26FD Fuelary");
        appTitle.setFont(Font.font("Arial", FontWeight.BOLD, 22));  // Larger font
        appTitle.setTextFill(Color.WHITE);

        Label dashboardLabel = new Label("Dashboard");
        Label pumpStationLabel = new Label("CNG Pump Station");
        pumpStationLabel.setOnMouseClicked(e -> { goToGreenstnPage(); newsStage.setScene(cngScene); });
        Label newsLabel = new Label("News");
        Label emergencyLabel = new Label("Emergency/SOS");
        emergencyLabel.setOnMouseClicked(e -> { gotoSOSPage(); newsStage.setScene(SOSScene); });
        Label fleetOwnerLabel = new Label("Fleet Owner Dashboard");
        fleetOwnerLabel.setOnMouseClicked(e -> { gotoFleetOwnerPage(); newsStage.setScene(fleetScene); });
        Label reportLabel = new Label("Report");
        reportLabel.setOnMouseClicked(e -> { gotoReportPage(); newsStage.setScene(reportScene); });
        Label settingLabel = new Label("Setting");
        settingLabel.setOnMouseClicked(e -> { goToSettingsPage(); newsStage.setScene(settingsScene); });

        for (Label label : List.of(dashboardLabel, pumpStationLabel, newsLabel, emergencyLabel,
                fleetOwnerLabel, reportLabel, settingLabel)) {
            label.setFont(Font.font("Arial", 18));  // Larger font
            label.setTextFill(Color.WHITE);
            label.setPadding(new Insets(12, 0, 0, 0));  // More padding
        }

        dashboardLabel.setOnMouseClicked(e -> { gotoDashboard(); newsStage.setScene(dashScene); });

        sidebar.getChildren().addAll(appTitle, dashboardLabel, pumpStationLabel, newsLabel, emergencyLabel,
                fleetOwnerLabel, reportLabel, settingLabel);

        Label newsTitle = new Label("News");
        newsTitle.setFont(Font.font("Arial", FontWeight.BOLD, 32));  // Larger font

        ComboBox<String> categoryFilter = new ComboBox<>();
        categoryFilter.getItems().addAll("All", "Accident", "Price Update");
        categoryFilter.setValue("All");
        categoryFilter.setStyle("-fx-font-size: 16px;");  // Larger font
        categoryFilter.setPrefWidth(200);  // Wider combobox

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        HBox header = new HBox(newsTitle, spacer, categoryFilter);
        header.setAlignment(Pos.CENTER_LEFT);
        header.setPadding(new Insets(20, 30, 20, 30));  // More padding
        header.setSpacing(20);  // More spacing

        newsListVBox = new VBox(20);  // Increased spacing
        newsListVBox.setPadding(new Insets(20, 30, 30, 30));  // More padding
        
        // Create ScrollPane and add newsListVBox to it
        ScrollPane scrollPane = new ScrollPane(newsListVBox);
        scrollPane.setFitToWidth(true);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setStyle("-fx-background: #f5f5f5; -fx-border-color: #f5f5f5;");
        scrollPane.setPadding(new Insets(0));

        VBox rightPane = new VBox(header, scrollPane);
        rightPane.setStyle("-fx-background-color: #f5f5f5;");
        rightPane.setPrefWidth(1110);  // Wider content area

        HBox root = new HBox(sidebar, rightPane);

        // Load news initially
        fetchNews("All");

        categoryFilter.setOnAction(e -> fetchNews(categoryFilter.getValue()));

        return root;
    }

    private void fetchNews(String category) {
        new Thread(() -> {
            try {
                String query = category.equals("Accident") ? "accident maharashtra" :
                             category.equals("Price Update") ? "fuel price maharashtra" :
                             "fuel OR accident maharashtra";
                String urlStr = "https://newsapi.org/v2/everything?q=" +
                        query.replace(" ", "%20") +
                        "&language=en&sortBy=publishedAt&apiKey=" + NEWS_API_KEY;

                URL url = new URL(urlStr);
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("GET");

                BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                String inputLine;
                StringBuilder response = new StringBuilder();

                while ((inputLine = in.readLine()) != null) {
                    response.append(inputLine);
                }
                in.close();

                JSONObject json = new JSONObject(response.toString());
                JSONArray articles = json.getJSONArray("articles");

                List<NewsItem> newsList = new ArrayList<>();
                for (int i = 0; i < Math.min(10, articles.length()); i++) {
                    JSONObject article = articles.getJSONObject(i);
                    String title = article.getString("title");
                    String desc = article.optString("description", "");
                    newsList.add(new NewsItem(category, title, desc));
                }

                Platform.runLater(() -> updateNewsCards(newsList, category));

            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();
    }

    private void goToSettingsPage() {
        SettingsPage settingsPage = new SettingsPage();
        settingsPage.setSettingsStage(newsStage);
        settingsScene = new Scene(settingsPage.createScreen(null),  1540,790);  // Adjusted size
    }

    private void gotoSOSPage() {
        SOSPage sosPage = new SOSPage();
        sosPage.setSOSPageStage(newsStage);
        SOSScene = new Scene(sosPage.createScreen(null),  1540,790);  // Adjusted size
    }

    private void goToGreenstnPage() {
        Greenstn greenstn = new Greenstn();
        greenstn.setCngStage(newsStage);
        cngScene = new Scene(greenstn.createScreen(),  1540,790);  // Adjusted size
    }

    private void gotoFleetOwnerPage() {
        FleetOwner fleetOwner = new FleetOwner();
        fleetOwner.setFleetStage(newsStage);
        fleetScene = new Scene(fleetOwner.createScreen(null),  1540,790);  // Adjusted size
        fleetOwner.setFleetScene(fleetScene);
    }

    private void gotoReportPage() {
       ReportPage reportPage = new ReportPage();
       reportPage.setReportStage(newsStage);
       reportScene = new Scene(reportPage.createScreen(null),  1540,790);  // Adjusted size
       reportPage.setReportScene(reportScene);
    }

    private void gotoDashboard() {
        Dashboard dashboard = new Dashboard();
        dashboard.setDashStage(newsStage);
        dashScene = new Scene(dashboard.createSceneHBox(this::goback), 1540,790);  // Adjusted size
        dashboard.setDashScene(dashScene);
    }

    private void goback() {}

    private void updateNewsCards(List<NewsItem> allNews, String category) {
        newsListVBox.getChildren().clear();
        for (NewsItem news : allNews) {
            newsListVBox.getChildren().add(createNewsCard(news));
        }
    }

    private VBox createNewsCard(NewsItem news) {
        Label tag = new Label(news.category);
        tag.setFont(Font.font("Arial", FontWeight.BOLD, 14));  // Larger font
        tag.setTextFill(Color.WHITE);
        tag.setPadding(new Insets(4, 15, 4, 15));  // More padding
        tag.setStyle("-fx-background-radius: 10;" +  // Larger radius
                (news.category.equalsIgnoreCase("Accident") ?
                        "-fx-background-color: #f97316;" :
                        "-fx-background-color: #22c55e;"));

        Label title = new Label(news.title);
        title.setFont(Font.font("Arial", FontWeight.BOLD, 20));  // Larger font
        title.setWrapText(true);
        Label desc = new Label(news.description);
        desc.setFont(Font.font("Arial", 16));  // Larger font
        desc.setTextFill(Color.GRAY);
        desc.setWrapText(true);

        VBox card = new VBox(10, tag, title, desc);  // More spacing
        card.setPadding(new Insets(20));  // More padding
        card.setStyle("-fx-background-color: white; -fx-background-radius: 15;");  // Larger radius
        card.setMaxWidth(1050);  // Wider cards
        return card;
    }

    static class NewsItem {
        String category;
        String title;
        String description;

        NewsItem(String category, String title, String description) {
            this.category = category;
            this.title = title;
            this.description = description;
        }
    }
}