package com.superx.View;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.*;
import com.superx.Controller.AuthDatabase;
import com.superx.Controller.FirebaseConnection;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.*;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class LoginDetailPage {
    Stage primaryStage;
    Scene loginDetailScene;
    private ObservableList<UserLogin> userList = FXCollections.observableArrayList();

    public void setLoginDetailScene(Scene loginDetailScene) {
        this.loginDetailScene = loginDetailScene;
    }

    public void setPrimaryStage(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

    public BorderPane createScreen() {
        BorderPane root = new BorderPane();
        
        // Top Bar
        StackPane topBar = createTopBar();
        root.setTop(topBar);
        
        // Center Content
        VBox centerBox = createCenterBox();
        root.setCenter(centerBox);
        
        return root;
    }

    private StackPane createTopBar() {
        StackPane topBar = new StackPane();
        topBar.setPadding(new Insets(25));  // Increased padding
        topBar.setStyle("-fx-background-color: #0D47A1;");

        Label appName = new Label("Fuelary");
        appName.setFont(Font.font("Arial", 24));  // Larger font
        appName.setTextFill(Color.WHITE);
        appName.setStyle("-fx-font-weight: bold;");
        StackPane.setAlignment(appName, Pos.TOP_LEFT);
        StackPane.setMargin(appName, new Insets(0, 0, 0, 30));  // Increased margin

        Label title = new Label("Login Details");
        title.setFont(Font.font("Arial", 28));  // Larger font
        title.setTextFill(Color.WHITE);
        title.setStyle("-fx-font-weight: bold;");
        StackPane.setAlignment(title, Pos.CENTER);

        Button backButton = new Button("Back");
        backButton.setFont(Font.font("Arial", 16));  // Larger font
        backButton.setStyle("-fx-background-color: #FFFFFF; -fx-text-fill: #0D47A1; " +
                          "-fx-font-weight: bold; -fx-pref-width: 120; -fx-pref-height: 40;");  // Larger button
        StackPane.setAlignment(backButton, Pos.TOP_RIGHT);
        StackPane.setMargin(backButton, new Insets(0, 30, 0, 0));  // Increased margin
        backButton.setOnAction(e -> returnToAdminDashboard());

        topBar.getChildren().addAll(title, appName, backButton);
        return topBar;
    }

    private VBox createCenterBox() {
        VBox centerBox = new VBox(25);  // Increased spacing
        centerBox.setAlignment(Pos.TOP_CENTER);
        centerBox.setPadding(new Insets(40));  // Increased padding

        Label tableTitle = new Label("User Login Credentials");
        tableTitle.setFont(Font.font("Arial", 22));  // Larger font
        tableTitle.setStyle("-fx-font-weight: bold;");

        TableView<UserLogin> table = createLoginTable();
        centerBox.getChildren().addAll(tableTitle, table);
        
        return centerBox;
    }

    private TableView<UserLogin> createLoginTable() {
        TableView<UserLogin> table = new TableView<>();
        table.setPrefWidth(1100);  // Wider table
        table.setPrefHeight(550);  // Taller table
        table.setPlaceholder(new Label("Loading user data..."));
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        table.setStyle("-fx-font-size: 16px;");  // Larger font for table content

        // Columns
        TableColumn<UserLogin, String> nameCol = new TableColumn<>("User Name");
        nameCol.setCellValueFactory(data -> data.getValue().idProperty());
        nameCol.setPrefWidth(350);  // Wider column
        nameCol.setStyle("-fx-font-size: 16px;");  // Larger column header font

        TableColumn<UserLogin, String> emailCol = new TableColumn<>("Email ID");
        emailCol.setCellValueFactory(data -> data.getValue().emailProperty());
        emailCol.setPrefWidth(400);  // Wider column
        emailCol.setStyle("-fx-font-size: 16px;");

        TableColumn<UserLogin, String> typeCol = new TableColumn<>("User Type");
        typeCol.setCellValueFactory(data -> data.getValue().typeProperty());
        typeCol.setPrefWidth(350);  // Wider column
        typeCol.setStyle("-fx-font-size: 16px;");

        table.getColumns().addAll(nameCol, emailCol, typeCol);
        table.setRowFactory(tv -> {
            TableRow<UserLogin> row = new TableRow<>();
            row.setPrefHeight(45);  // Taller rows
            return row;
        });

        // Set the observable list to the table
        table.setItems(userList);
        
        // Load data from Firebase
        loadUserDataFromFirebase();
        
        return table;
    }

    private void loadUserDataFromFirebase() {
        // Clear existing data
        userList.clear();
        
        Firestore db = FirebaseConnection.getFirestore();
        ApiFuture<QuerySnapshot> future = db.collection("users").get();
        
        new Thread(() -> {
            try {
                List<QueryDocumentSnapshot> documents = future.get().getDocuments();
                List<UserLogin> tempList = new ArrayList<>();
                
                for (QueryDocumentSnapshot doc : documents) {
                    String id = doc.getId();
                    String email = doc.getString("email");
                    String type = doc.getString("type");
                    
                    if (id != null && email != null && type != null) {
                        tempList.add(new UserLogin(id, email, type));
                    }
                }
                
                // Update UI on JavaFX Application Thread
                javafx.application.Platform.runLater(() -> {
                    userList.addAll(tempList);
                    if (userList.isEmpty()) {
                        // If no data from Firebase, try AuthDatabase as fallback
                        loadFromAuthDatabase();
                    }
                });
                
            } catch (Exception e) {
                e.printStackTrace();
                // Fallback to AuthDatabase if Firebase fails
                javafx.application.Platform.runLater(() -> loadFromAuthDatabase());
            }
        }).start();
    }
    
    private void loadFromAuthDatabase() {
        try {
            List<Map<String, Object>> fetchedData = AuthDatabase.getAllUserData();
            userList.clear();
            
            for (Map<String, Object> user : fetchedData) {
                String username = (String) user.get("username");
                String email = (String) user.get("email");
                String type = (String) user.get("type");
                
                if (username != null && email != null && type != null) {
                    userList.add(new UserLogin(username, email, type));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void returnToAdminDashboard() {
        AdminDashboard adminDashboard = new AdminDashboard();
        adminDashboard.setPrimaryStage(primaryStage);
        Scene adminScene = new Scene(adminDashboard.createScreen(), 1540, 790);  // Adjusted size
        primaryStage.setScene(adminScene);
    }

    public static class UserLogin {
        private final StringProperty id;
        private final StringProperty email;
        private final StringProperty type;

        public UserLogin(String id, String email, String type) {
            this.id = new SimpleStringProperty(id);
            this.email = new SimpleStringProperty(email);
            this.type = new SimpleStringProperty(type);
        }

        public StringProperty idProperty() {
            return id;
        }

        public StringProperty emailProperty() {
            return email;
        }

        public StringProperty typeProperty() {
            return type;
        }
    }
}
























// package com.superx.View;

// import com.google.api.core.ApiFuture;
// import com.google.cloud.firestore.*;
// import com.superx.Controller.AuthDatabase;
// import com.superx.Controller.FirebaseConnection;
// import javafx.beans.property.SimpleStringProperty;
// import javafx.beans.property.StringProperty;
// import javafx.collections.*;
// import javafx.geometry.*;
// import javafx.scene.Scene;
// import javafx.scene.control.*;
// import javafx.scene.layout.*;
// import javafx.scene.paint.Color;
// import javafx.scene.text.Font;
// import javafx.stage.Stage;
// import java.util.ArrayList;
// import java.util.List;
// import java.util.Map;

// public class LoginDetailPage {
//     Stage primaryStage;
//     Scene loginDetailScene;
//     private ObservableList<UserLogin> userList = FXCollections.observableArrayList();

//     public void setLoginDetailScene(Scene loginDetailScene) {
//         this.loginDetailScene = loginDetailScene;
//     }

//     public void setPrimaryStage(Stage primaryStage) {
//         this.primaryStage = primaryStage;
//     }

//     public BorderPane createScreen() {
//         BorderPane root = new BorderPane();
        
//         // Top Bar
//         StackPane topBar = createTopBar();
//         root.setTop(topBar);
        
//         // Center Content
//         VBox centerBox = createCenterBox();
//         root.setCenter(centerBox);
        
//         return root;
//     }

//     private StackPane createTopBar() {
//         StackPane topBar = new StackPane();
//         topBar.setPadding(new Insets(25));  // Increased padding
//         topBar.setStyle("-fx-background-color: #0D47A1;");

//         Label appName = new Label("Fuelary");
//         appName.setFont(Font.font("Arial", 24));  // Larger font
//         appName.setTextFill(Color.WHITE);
//         appName.setStyle("-fx-font-weight: bold;");
//         StackPane.setAlignment(appName, Pos.TOP_LEFT);
//         StackPane.setMargin(appName, new Insets(0, 0, 0, 30));  // Increased margin

//         Label title = new Label("Login Details");
//         title.setFont(Font.font("Arial", 28));  // Larger font
//         title.setTextFill(Color.WHITE);
//         title.setStyle("-fx-font-weight: bold;");
//         StackPane.setAlignment(title, Pos.CENTER);

//         Button backButton = new Button("Back");
//         backButton.setFont(Font.font("Arial", 16));  // Larger font
//         backButton.setStyle("-fx-background-color: #FFFFFF; -fx-text-fill: #0D47A1; " +
//                           "-fx-font-weight: bold; -fx-pref-width: 120; -fx-pref-height: 40;");  // Larger button
//         StackPane.setAlignment(backButton, Pos.TOP_RIGHT);
//         StackPane.setMargin(backButton, new Insets(0, 30, 0, 0));  // Increased margin
//         backButton.setOnAction(e -> returnToAdminDashboard());

//         topBar.getChildren().addAll(title, appName, backButton);
//         return topBar;
//     }

//     private VBox createCenterBox() {
//         VBox centerBox = new VBox(25);  // Increased spacing
//         centerBox.setAlignment(Pos.TOP_CENTER);
//         centerBox.setPadding(new Insets(40));  // Increased padding

//         Label tableTitle = new Label("User Login Credentials");
//         tableTitle.setFont(Font.font("Arial", 22));  // Larger font
//         tableTitle.setStyle("-fx-font-weight: bold;");

//         TableView<UserLogin> table = createLoginTable();
//         centerBox.getChildren().addAll(tableTitle, table);
        
//         return centerBox;
//     }

//     private TableView<UserLogin> createLoginTable() {
//         TableView<UserLogin> table = new TableView<>();
//         table.setPrefWidth(1100);  // Wider table
//         table.setPrefHeight(550);  // Taller table
//         table.setPlaceholder(new Label("Loading user data..."));
//         table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
//         table.setStyle("-fx-font-size: 16px;");  // Larger font for table content

//         // Columns
//         TableColumn<UserLogin, String> nameCol = new TableColumn<>("User Name");
//         nameCol.setCellValueFactory(data -> data.getValue().idProperty());
//         nameCol.setPrefWidth(350);  // Wider column
//         nameCol.setStyle("-fx-font-size: 16px;");  // Larger column header font

//         TableColumn<UserLogin, String> emailCol = new TableColumn<>("Email ID");
//         emailCol.setCellValueFactory(data -> data.getValue().emailProperty());
//         emailCol.setPrefWidth(400);  // Wider column
//         emailCol.setStyle("-fx-font-size: 16px;");

//         TableColumn<UserLogin, String> typeCol = new TableColumn<>("User Type");
//         typeCol.setCellValueFactory(data -> data.getValue().typeProperty());
//         typeCol.setPrefWidth(350);  // Wider column
//         typeCol.setStyle("-fx-font-size: 16px;");

//         table.getColumns().addAll(nameCol, emailCol, typeCol);
//         table.setRowFactory(tv -> {
//             TableRow<UserLogin> row = new TableRow<>();
//             row.setPrefHeight(45);  // Taller rows
//             return row;
//         });

//         // Set the observable list to the table
//         table.setItems(userList);
        
//         // Load data from Firebase
//         loadUserDataFromFirebase();
        
//         return table;
//     }

//     private void loadUserDataFromFirebase() {
//         // Clear existing data
//         userList.clear();
        
//         Firestore db = FirebaseConnection.getFirestore();
//         ApiFuture<QuerySnapshot> future = db.collection("users").get();
        
//         new Thread(() -> {
//             try {
//                 List<QueryDocumentSnapshot> documents = future.get().getDocuments();
//                 List<UserLogin> tempList = new ArrayList<>();
                
//                 for (QueryDocumentSnapshot doc : documents) {
//                     String id = doc.getId();
//                     String email = doc.getString("email");
//                     String type = doc.getString("type");
                    
//                     if (id != null && email != null && type != null) {
//                         tempList.add(new UserLogin(id, email, type));
//                     }
//                 }
                
//                 // Update UI on JavaFX Application Thread
//                 javafx.application.Platform.runLater(() -> {
//                     userList.addAll(tempList);
//                     if (userList.isEmpty()) {
//                         // If no data from Firebase, try AuthDatabase as fallback
//                         loadFromAuthDatabase();
//                     }
//                 });
                
//             } catch (Exception e) {
//                 e.printStackTrace();
//                 // Fallback to AuthDatabase if Firebase fails
//                 javafx.application.Platform.runLater(() -> loadFromAuthDatabase());
//             }
//         }).start();
//     }
    
//     private void loadFromAuthDatabase() {
//         try {
//             List<Map<String, Object>> fetchedData = AuthDatabase.getAllUserData();
//             userList.clear();
            
//             for (Map<String, Object> user : fetchedData) {
//                 String username = (String) user.get("username");
//                 String email = (String) user.get("email");
//                 String type = (String) user.get("type");
                
//                 if (username != null && email != null && type != null) {
//                     userList.add(new UserLogin(username, email, type));
//                 }
//             }
//         } catch (Exception e) {
//             e.printStackTrace();
//         }
//     }

//     private void returnToAdminDashboard() {
//         AdminDashboard adminDashboard = new AdminDashboard();
//         adminDashboard.setPrimaryStage(primaryStage);
//         Scene adminScene = new Scene(adminDashboard.createScreen(), 1360, 730);  // Adjusted size
//         primaryStage.setScene(adminScene);
//     }

//     public static class UserLogin {
//         private final StringProperty id;
//         private final StringProperty email;
//         private final StringProperty type;

//         public UserLogin(String id, String email, String type) {
//             this.id = new SimpleStringProperty(id);
//             this.email = new SimpleStringProperty(email);
//             this.type = new SimpleStringProperty(type);
//         }

//         public StringProperty idProperty() {
//             return id;
//         }

//         public StringProperty emailProperty() {
//             return email;
//         }

//         public StringProperty typeProperty() {
//             return type;
//         }
//     }
// }