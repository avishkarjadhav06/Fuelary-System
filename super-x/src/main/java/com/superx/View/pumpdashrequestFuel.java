package com.superx.View;

import com.superx.Model.RequestDataStore;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class pumpdashrequestFuel {

    private Stage statusStage;
    private Runnable returnToPumpRegistration;

    public void setStatusStage(Stage stage) {
        this.statusStage = stage;
    }

    public void setReturnToPumpRegistration(Runnable returnAction) {
        this.returnToPumpRegistration = returnAction;
    }

    public Parent createScreen() {
        BorderPane root = new BorderPane();
        root.setPadding(new Insets(30));  // Increased padding
        root.setStyle("-fx-background-color: #F9F9F9;");

        VBox contentBox = new VBox(30);  // Increased spacing
        contentBox.setPadding(new Insets(40));  // Increased padding
        contentBox.setStyle("-fx-background-color: white; -fx-background-radius: 15; -fx-effect: dropshadow(two-pass-box, rgba(0,0,0,0.1), 15, 0, 0, 6);");  // Enhanced shadow
        contentBox.setAlignment(Pos.TOP_CENTER);

        Text header = new Text("Incoming SOS Requests");
        header.setFont(Font.font("Arial", 28));  // Larger font
        header.setFill(Color.DARKSLATEGRAY);

        TextArea requestDetails = new TextArea();
        requestDetails.setEditable(false);
        requestDetails.setPrefSize(800, 400);  // Larger text area
        requestDetails.setWrapText(true);
        requestDetails.setStyle("-fx-font-size: 16px;");  // Larger font

        Button refreshBtn = new Button("Check for New Request");
        refreshBtn.setStyle("-fx-font-size: 16px; -fx-pref-width: 250; -fx-pref-height: 45;");  // Larger button
        refreshBtn.setOnAction(e -> {
            requestDetails.setText(RequestDataStore.getFormattedRequest());
        });

        Button approveBtn = new Button("Approve Request");
        approveBtn.setStyle("-fx-background-color: green; -fx-text-fill: white; -fx-font-size: 16px; -fx-pref-width: 250; -fx-pref-height: 45;");  // Larger button
        approveBtn.setOnAction(e -> {
            RequestDataStore.approveRequest();
            Alert alert = new Alert(Alert.AlertType.INFORMATION, "Request Approved. User will be notified.");
            alert.show();
            requestDetails.setText(RequestDataStore.getFormattedRequest());
        });

        Button backButton = new Button("Back to Pump Registration");
        backButton.setStyle("-fx-background-color: #1B2430; -fx-text-fill: white; -fx-font-size: 16px; -fx-pref-width: 250; -fx-pref-height: 45;");  // Larger button
        backButton.setOnAction(e -> {
            if (returnToPumpRegistration != null) {
                returnToPumpRegistration.run();
            }
        });

        contentBox.getChildren().addAll(header, requestDetails, refreshBtn, approveBtn, backButton);
        root.setCenter(contentBox);

        return root;
    }
}


















// package com.superx.View;

// import com.superx.Model.RequestDataStore;
// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.Parent;
// import javafx.scene.control.*;
// import javafx.scene.layout.*;
// import javafx.scene.paint.Color;
// import javafx.scene.text.Font;
// import javafx.scene.text.Text;
// import javafx.stage.Stage;

// public class pumpdashrequestFuel {

//     private Stage statusStage;
//     private Runnable returnToPumpRegistration;

//     public void setStatusStage(Stage stage) {
//         this.statusStage = stage;
//     }

//     public void setReturnToPumpRegistration(Runnable returnAction) {
//         this.returnToPumpRegistration = returnAction;
//     }

//     public Parent createScreen() {
//         BorderPane root = new BorderPane();
//         root.setPadding(new Insets(30));  // Increased padding
//         root.setStyle("-fx-background-color: #F9F9F9;");

//         VBox contentBox = new VBox(30);  // Increased spacing
//         contentBox.setPadding(new Insets(40));  // Increased padding
//         contentBox.setStyle("-fx-background-color: white; -fx-background-radius: 15; -fx-effect: dropshadow(two-pass-box, rgba(0,0,0,0.1), 15, 0, 0, 6);");  // Enhanced shadow
//         contentBox.setAlignment(Pos.TOP_CENTER);

//         Text header = new Text("Incoming SOS Requests");
//         header.setFont(Font.font("Arial", 28));  // Larger font
//         header.setFill(Color.DARKSLATEGRAY);

//         TextArea requestDetails = new TextArea();
//         requestDetails.setEditable(false);
//         requestDetails.setPrefSize(800, 400);  // Larger text area
//         requestDetails.setWrapText(true);
//         requestDetails.setStyle("-fx-font-size: 16px;");  // Larger font

//         Button refreshBtn = new Button("Check for New Request");
//         refreshBtn.setStyle("-fx-font-size: 16px; -fx-pref-width: 250; -fx-pref-height: 45;");  // Larger button
//         refreshBtn.setOnAction(e -> {
//             requestDetails.setText(RequestDataStore.getFormattedRequest());
//         });

//         Button approveBtn = new Button("Approve Request");
//         approveBtn.setStyle("-fx-background-color: green; -fx-text-fill: white; -fx-font-size: 16px; -fx-pref-width: 250; -fx-pref-height: 45;");  // Larger button
//         approveBtn.setOnAction(e -> {
//             RequestDataStore.approveRequest();
//             Alert alert = new Alert(Alert.AlertType.INFORMATION, "Request Approved. User will be notified.");
//             alert.show();
//             requestDetails.setText(RequestDataStore.getFormattedRequest());
//         });

//         Button backButton = new Button("Back to Pump Registration");
//         backButton.setStyle("-fx-background-color: #1B2430; -fx-text-fill: white; -fx-font-size: 16px; -fx-pref-width: 250; -fx-pref-height: 45;");  // Larger button
//         backButton.setOnAction(e -> {
//             if (returnToPumpRegistration != null) {
//                 returnToPumpRegistration.run();
//             }
//         });

//         contentBox.getChildren().addAll(header, requestDetails, refreshBtn, approveBtn, backButton);
//         root.setCenter(contentBox);

//         return root;
//     }
// }