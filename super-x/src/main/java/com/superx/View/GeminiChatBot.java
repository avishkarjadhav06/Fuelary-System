package com.superx.View;

import javafx.animation.FadeTransition;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.SVGPath;
import javafx.stage.Stage;
import javafx.util.Duration;
import okhttp3.*;
import org.json.JSONObject;

import java.io.IOException;

public class GeminiChatBot {
    private static final String GEMINI_API_KEY = "AIzaSyBAwYWCea_MzmCU7qmjCAGKZ0Wc1stOK5g";
    private static final String GEMINI_URL = "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.0-flash:generateContent?key=" + GEMINI_API_KEY;

    private VBox chatBox;
    private TextField inputField;
    private Button sendButton;
    private ScrollPane scrollPane;
    private ProgressIndicator loadingIndicator;

    Scene chatScene,dashScene;
    Stage chatStage;

    public void setChatScene(Scene chatScene) {
        this.chatScene = chatScene;
    }

    public void setChatStage(Stage chatStage) {
        this.chatStage = chatStage;
    }

    public VBox createScreen() {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: linear-gradient(to bottom right, #fdfbfb, #ebedee);");

        chatBox = new VBox(10);
        chatBox.setPadding(new Insets(20));

        scrollPane = new ScrollPane(chatBox);
        scrollPane.setFitToWidth(true);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollPane.setStyle("-fx-background-color: transparent; -fx-background-insets: 0;");

        chatBox.heightProperty().addListener((obs, oldVal, newVal) -> scrollPane.setVvalue(1.0));
        root.setCenter(scrollPane);

        HBox inputBox = createInputArea();
        root.setBottom(inputBox);

        VBox container = new VBox(root);
        VBox.setVgrow(root, Priority.ALWAYS);

        Platform.runLater(() -> inputField.requestFocus());

        return container;
    }

    private HBox createInputArea() {
        inputField = new TextField();
        inputField.setPromptText("Ask me anything related to fuel...");
        inputField.setStyle("-fx-font-size: 14px; " +
                        "-fx-border-radius: 20; " +
                        "-fx-background-radius: 20; " +
                        "-fx-padding: 10 15; " +
                        "-fx-background-color: #e0f7fa; " +
                        "-fx-text-fill: black;");
        inputField.setFocusTraversable(true);
        HBox.setHgrow(inputField, Priority.ALWAYS);

        sendButton = new Button();

        SVGPath sendIcon = new SVGPath();
        sendIcon.setContent("M0 12l11 3.1 7-8.1-8.156 5.672-4.312-1.3-3 5.312zm0 0l4 9 9-11-13-2z");
        sendIcon.setFill(Color.WHITE);

        sendButton.setGraphic(sendIcon);
        sendButton.setStyle("-fx-background-color: #007aff; -fx-background-radius: 50;");
        sendButton.setPrefSize(45, 45);
        sendButton.setOnAction(e -> handleSend());

        sendButton.setOnMouseEntered(e -> sendButton.setStyle("-fx-background-color: #005ecb; -fx-background-radius: 50;"));
        sendButton.setOnMouseExited(e -> sendButton.setStyle("-fx-background-color: #007aff; -fx-background-radius: 50;"));

        Button back = new Button("Back");
        back.setMaxWidth(50);
        back.setAlignment(Pos.BASELINE_RIGHT);
        back.setTextFill(Color.BLACK);
       
        back.setOnAction(e -> {
            Dashboard dashboard = new Dashboard();
            dashboard.setDashStage(chatStage);
            dashScene = new Scene(dashboard.createSceneHBox(null), 1540, 790);  // Updated scene size
            dashboard.setDashScene(dashScene);
            chatStage.setScene(dashScene);
        });

        HBox inputBox = new HBox(10, inputField, sendButton, back);
        inputBox.setPadding(new Insets(15));
        inputBox.setAlignment(Pos.CENTER);
        inputBox.setStyle("-fx-background-color: #f4f6f8;");
        inputBox.setEffect(new DropShadow(10, Color.rgb(0, 0, 0, 0.05)));

        inputField.setFocusTraversable(true);

        return inputBox;
    }

    private void handleSend() {
        String userInput = inputField.getText().trim();
        String prompt = "You are a helpful assistant focused  on fuel-related information. " +
                "Provide accurate and concise answers about petrol, diesel, CNG, EV charging, and fuel stations. " +
                "give answers related to fuel and also vehicles related " +
                "Use simple, clear language for vehicle users. " +
                "Respond in a maximum of 5 lines unless more detail is necessary.\n\n" + userInput;
        if (userInput.isEmpty()) return;

        addMessage(userInput, true);
        inputField.clear();

        showLoading(true);

        new Thread(() -> {
            try {
                String reply = callGemini(prompt);
                Platform.runLater(() -> {
                    showLoading(false);
                    addMessage(reply, false);
                });
            } catch (Exception e) {
                e.printStackTrace();
                Platform.runLater(() -> {
                    showLoading(false);
                    addMessage("Error: Could not get a response. Please check your API key and network connection.", false);
                });
            }
        }).start();
    }

    private void addMessage(String text, boolean isUser) {
        Label messageLabel = new Label(text);
        messageLabel.setWrapText(true);
        messageLabel.setPadding(new Insets(10, 15, 10, 15));

        HBox messageContainer = new HBox(messageLabel);

        if (isUser) {
            messageLabel.setStyle("-fx-background-color: #007aff; -fx-text-fill: white; -fx-font-size: 14px; -fx-background-radius: 18 18 5 18;");
            messageContainer.setAlignment(Pos.CENTER_RIGHT);
        } else {
            messageLabel.setStyle("-fx-background-color: #e5e5ea; -fx-text-fill: black; -fx-font-size: 14px; -fx-background-radius: 18 18 18 5;");
            messageContainer.setAlignment(Pos.CENTER_LEFT);
        }

        messageContainer.setOpacity(0);
        chatBox.getChildren().add(messageContainer);

        FadeTransition ft = new FadeTransition(Duration.millis(500), messageContainer);
        ft.setToValue(1.0);
        ft.play();
    }

    private void showLoading(boolean show) {
        if (show) {
            loadingIndicator = new ProgressIndicator();
            loadingIndicator.setPrefSize(30, 30);
            HBox loadingContainer = new HBox(loadingIndicator);
            loadingContainer.setAlignment(Pos.CENTER_LEFT);
            loadingContainer.setPadding(new Insets(5, 0, 5, 0));
            chatBox.getChildren().add(loadingContainer);
        } else {
            if (loadingIndicator != null) {
                chatBox.getChildren().remove(chatBox.getChildren().size() - 1);
            }
        }
    }

    private String callGemini(String userInput) throws IOException {
        OkHttpClient client = new OkHttpClient();

        JSONObject content = new JSONObject();
        content.put("parts", new org.json.JSONArray().put(new JSONObject().put("text", userInput)));

        JSONObject requestBodyJson = new JSONObject();
        requestBodyJson.put("contents", new org.json.JSONArray().put(content));

        RequestBody body = RequestBody.create(
                requestBodyJson.toString(),
                MediaType.parse("application/json")
        );

        Request request = new Request.Builder()
                .url(GEMINI_URL)
                .post(body)
                .build();

        try (Response response = client.newCall(request).execute()) {
            if (!response.isSuccessful()) {
                String err = response.body().string();
                System.err.println("Gemini API Error: " + err);
                throw new IOException("API call failed with code: " + response.code() + " and body: " + err);
            }

            String responseBody = response.body().string();
            JSONObject json = new JSONObject(responseBody);

            return json
                    .getJSONArray("candidates")
                    .getJSONObject(0)
                    .getJSONObject("content")
                    .getJSONArray("parts")
                    .getJSONObject(0)
                    .getString("text")
                    .trim();
        }
    }
}