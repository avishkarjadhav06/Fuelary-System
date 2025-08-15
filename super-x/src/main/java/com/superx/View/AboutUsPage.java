package com.superx.View;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class AboutUsPage {

    Scene aboutUsScene, dashScene;
    Stage aboutUsStage;

    public void setAboutUsScene(Scene aboutUsScene) {
        this.aboutUsScene = aboutUsScene;
    }

    public void setAboutUsStage(Stage aboutUsStage) {
        this.aboutUsStage = aboutUsStage;
    }

    public HBox createScreen(Runnable back) {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #f8f9fa;");
        root.setPrefSize(1540, 790);  // Updated size

        HBox appBar = createAppBar(back);
        root.setTop(appBar);

        ScrollPane scrollPane = new ScrollPane();
        VBox content = createContent();
        scrollPane.setContent(content);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: transparent;");
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        root.setCenter(scrollPane);

        HBox mainContainer = new HBox(root);
        mainContainer.setStyle("-fx-background-color: #f8f9fa;");

        return mainContainer;
    }

    private HBox createAppBar(Runnable back) {
        HBox appBar = new HBox();
        appBar.setPrefHeight(80);  // Increased height
        appBar.setStyle("-fx-background-color: #2c3e50; -fx-padding: 20;");  // Increased padding
        appBar.setAlignment(Pos.CENTER_LEFT);

        Label fuelaryLabel = new Label("Fuelary");
        fuelaryLabel.setTextFill(Color.WHITE);
        fuelaryLabel.setFont(Font.font("Arial", FontWeight.BOLD, 28));  // Increased font size
        fuelaryLabel.setStyle("-fx-cursor: hand;");

        Label aboutUsLabel = new Label("About Us");
        aboutUsLabel.setTextFill(Color.WHITE);
        aboutUsLabel.setFont(Font.font("Arial", FontWeight.BOLD, 32));  // Increased font size

        Button backButton = new Button("← Back");
        backButton.setStyle("-fx-background-color: #070708ff; -fx-text-fill: white; " +
                "-fx-font-weight: bold; -fx-font-size: 16px; " +  // Increased font size
                "-fx-background-radius: 8; -fx-padding: 10 20;");  // Increased padding and radius
        backButton.setOnAction(e -> {
            System.out.println("Back button clicked - navigating to dashboard");
            goToDashboard();
            aboutUsStage.setScene(dashScene);
        });

        Region leftSpacer = new Region();
        Region rightSpacer = new Region();
        HBox.setHgrow(leftSpacer, Priority.ALWAYS);
        HBox.setHgrow(rightSpacer, Priority.ALWAYS);

        appBar.getChildren().addAll(fuelaryLabel, leftSpacer, aboutUsLabel, rightSpacer, backButton);

        return appBar;
    }

    private void goToDashboard() {
        Dashboard dashboard = new Dashboard();
        dashboard.setDashStage(aboutUsStage);
        dashScene = new Scene(dashboard.createSceneHBox(null), 1540, 790);  // Updated size
        dashboard.setDashScene(dashScene);
    }

    private VBox createContent() {
        VBox content = new VBox(50);  // Increased spacing
        content.setPadding(new Insets(60, 120, 60, 120));  // Increased padding
        content.setAlignment(Pos.TOP_CENTER);
        content.setMinWidth(1540);  // Updated width

        // Add company introduction box
        VBox introBox = new VBox(25);  // Increased spacing
        introBox.setAlignment(Pos.CENTER);
        introBox.setPrefWidth(1300);  // Increased width
        introBox.setMaxWidth(1300);   // Increased width
        introBox.setStyle("-fx-background-color: white; -fx-background-radius: 20; " +  // Increased radius
                        "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.15), 20, 0, 0, 5); " +  // Increased shadow
                        "-fx-border-color: #e9ecef; -fx-border-width: 1; -fx-border-radius: 20;");  // Increased radius
        introBox.setPadding(new Insets(40));  // Increased padding

        Label introTitle = new Label("Welcome to Fuelary");
        introTitle.setFont(Font.font("Arial", FontWeight.BOLD, 32));  // Increased font size
        introTitle.setTextFill(Color.web("#2c3e50"));

        Text introText = new Text("Fuelary is an innovative fuel management application designed to revolutionize " +
                                "the way you track and manage your fuel consumption. Our mission is to provide " +
                                "users with a seamless, intuitive experience that helps optimize fuel usage, " +
                                "reduce costs, and promote sustainable energy practices. Developed by a team of " +
                                "passionate engineers, Fuelary combines cutting-edge technology with user-centric " +
                                "design to deliver exceptional value to our customers.");
        introText.setWrappingWidth(1250);  // Increased width
        introText.setFont(Font.font("Arial", 16));  // Increased font size
        introText.setFill(Color.web("#34495e"));
        introText.setLineSpacing(3);  // Increased line spacing

        introBox.getChildren().addAll(introTitle, introText);

        VBox member1 = createTeamMember(
                "Shashi Bagal",
                "Founder (Core2web)",
                "The development of the Fuelary application has been deeply inspired and guided by our mentor and trainer, the founder of Core2web. With expertise in Java, JavaFX, Firebase, and Git, he has not only imparted technical knowledge but also instilled in us a strong foundation of discipline, innovation, and real-world application building. His vision for practical learning and continuous encouragement played a pivotal role in shaping our journey.  Fuelary stands as a testament to the skills and confidence we've gained through his mentorship.",
                "/Assets/Images/shashi_bagal.jpg"
        );
        member1.setAlignment(Pos.CENTER);

        Label teamTitle = new Label("Meet Our Team");
        teamTitle.setFont(Font.font("Arial", FontWeight.BOLD, 36));  // Increased font size
        teamTitle.setTextFill(Color.web("#2c3e50"));
        teamTitle.setStyle("-fx-padding: 0 0 30 0;");  // Increased padding

        // Create HBox for remaining team members
        HBox teamMembersHBox = new HBox(100);  // Increased spacing
        teamMembersHBox.setAlignment(Pos.CENTER);
        teamMembersHBox.setMinWidth(1300);  // Increased width

        VBox member2 = createTeamMember(
                "Avishkar Jadhav",
                "Software Engineer",
                "A visionary key architect of Fuelary, he played a crucial role in laying the foundation of the application. From initial brainstorming to backend architecture, he also handled the integration of Firebase—including authentication and database services. His sharp problem-solving skills and strong leadership helped drive the project forward with clarity and precision.",
                "/Assets/Images/aviskar_jadav.jpg"
        );

        VBox member3 = createTeamMember(
                "Amol Tupe",
                "Software Engineer",
                "With a strong eye for detail and design, he handle the core backend and frontend development of Fuelary. He transformed ideas into an interactive and user-friendly interface, ensuring the application was both visually appealing and functionally seamless across all screens.",
                "/Assets/Images/amol_tupe.png"
        );

        VBox member4 = createTeamMember(
                "Aadesh Landge",
                "Software Engineer",
                "Aadesh handled the API integration and Firebase integration, making Fuelary a dynamic, real-time application. His focus on stability, database connectivity, and feature development ensured the app performed efficiently and securely under all conditions.",
                "/Assets/Images/aadesh_landge.jpg"
        );

        // Add remaining team members to HBox
        teamMembersHBox.getChildren().addAll(member2, member3, member4);

        content.getChildren().addAll(introBox, member1, teamTitle, teamMembersHBox);

        return content;
    }

    private VBox createTeamMember(String name, String position, String description, String imagePath) {
        VBox memberBox = new VBox(25);  // Increased spacing
        memberBox.setAlignment(Pos.TOP_CENTER);
        memberBox.setPrefWidth(400);  // Increased width
        memberBox.setMaxWidth(400);   // Increased width
        memberBox.setStyle("-fx-background-color: white; -fx-background-radius: 20; " +  // Increased radius
                "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.15), 20, 0, 0, 5); " +  // Increased shadow
                "-fx-border-color: #e9ecef; -fx-border-width: 1; -fx-border-radius: 20;");  // Increased radius
        memberBox.setPadding(new Insets(40));  // Increased padding

        ImageView profileImage = new ImageView(new Image(imagePath));
        profileImage.setFitWidth(180);  // Increased size
        profileImage.setFitHeight(180);  // Increased size
        profileImage.setClip(new Circle(90, 90, 90));  // Increased radius

        VBox imageContainer = new VBox(profileImage);
        imageContainer.setAlignment(Pos.CENTER);

        Label nameLabel = new Label(name);
        nameLabel.setFont(Font.font("Arial", FontWeight.BOLD, 24));  // Increased font size
        nameLabel.setTextFill(Color.web("#2c3e50"));
        nameLabel.setAlignment(Pos.CENTER);

        Label positionLabel = new Label(position);
        positionLabel.setFont(Font.font("Arial", FontWeight.NORMAL, 16));  // Increased font size
        positionLabel.setTextFill(Color.web("#3498db"));
        positionLabel.setAlignment(Pos.CENTER);
        positionLabel.setStyle("-fx-padding: 0 0 15 0;");  // Increased padding

        Text descriptionText = new Text(description);
        descriptionText.setWrappingWidth(380);  // Increased width
        descriptionText.setFont(Font.font("Arial", 15));  // Increased font size
        descriptionText.setFill(Color.web("#34495e"));
        descriptionText.setLineSpacing(3);  // Increased line spacing

        memberBox.getChildren().addAll(imageContainer, nameLabel, positionLabel, descriptionText);

        return memberBox;
    }

    private String getInitials(String name) {
        String[] parts = name.split(" ");
        StringBuilder initials = new StringBuilder();
        for (String part : parts) {
            if (!part.isEmpty()) {
                initials.append(part.charAt(0));
            }
        }
        return initials.toString().toUpperCase();
    }
}


























// package com.superx.View;

// import javafx.application.Application;
// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.Scene;
// import javafx.scene.control.Button;
// import javafx.scene.control.Label;
// import javafx.scene.control.ScrollPane;
// import javafx.scene.image.Image;
// import javafx.scene.image.ImageView;
// import javafx.scene.layout.*;
// import javafx.scene.paint.Color;
// import javafx.scene.text.Font;
// import javafx.scene.text.FontWeight;
// import javafx.scene.text.Text;
// import javafx.stage.Stage;

// public class AboutUsPage {

//     Scene aboutUsScene,dashScene;
//     Stage aboutUsStage;

//     public void setAboutUsScene(Scene aboutUsScene) { 
//         this.aboutUsScene = aboutUsScene; 
//     }

//     public void setAboutUsStage(Stage aboutUsStage) { 
//         this.aboutUsStage = aboutUsStage; 
//     }

//     public HBox createScreen(Runnable back) {
//         // Create main container
//         BorderPane root = new BorderPane();
//         root.setStyle("-fx-background-color: #f8f9fa;");
//         root.setPrefSize(1370, 730);  // Set preferred size to match scene

//         // Create app bar with back button
//         HBox appBar = createAppBar(back);
//         root.setTop(appBar);

//         // Create content area with team members
//         ScrollPane scrollPane = new ScrollPane();
//         VBox content = createContent();
//         scrollPane.setContent(content);
//         scrollPane.setFitToWidth(true);
//         scrollPane.setStyle("-fx-background-color: transparent;");
//         scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
//         root.setCenter(scrollPane);

//         HBox mainContainer = new HBox(root);
//         mainContainer.setStyle("-fx-background-color: #f8f9fa;");
        
//         return mainContainer;
//     }

//     private HBox createAppBar(Runnable back) {
//         HBox appBar = new HBox();
//         appBar.setPrefHeight(70);
//         appBar.setStyle("-fx-background-color: #2c3e50; -fx-padding: 15;");
//         appBar.setAlignment(Pos.CENTER_LEFT);

//         // Fuelary logo/title in corner
//         Label fuelaryLabel = new Label("Fuelary");
//         fuelaryLabel.setTextFill(Color.WHITE);
//         fuelaryLabel.setFont(Font.font("Arial", FontWeight.BOLD, 24));
//         fuelaryLabel.setStyle("-fx-cursor: hand;");

//         // About Us title in center
//         Label aboutUsLabel = new Label("About Us");
//         aboutUsLabel.setTextFill(Color.WHITE);
//         aboutUsLabel.setFont(Font.font("Arial", FontWeight.BOLD, 28));

//         // Back button in the right corner
//         Button backButton = new Button("← Back");
//         backButton.setStyle("-fx-background-color: #070708ff; -fx-text-fill: white; " +
//                            "-fx-font-weight: bold; -fx-font-size: 12px; " +
//                            "-fx-background-radius: 5; -fx-padding: 8 15;");
//         backButton.setOnAction(e -> {
//             System.out.println("Back button clicked - navigating to dashboard");
            
//             goToDashboard();
//             aboutUsStage.setScene(dashScene);
//         });

//         // Use HBox with regions to center the About Us title and position back button on right
//         Region leftSpacer = new Region();
//         Region rightSpacer = new Region();
//         HBox.setHgrow(leftSpacer, Priority.ALWAYS);
//         HBox.setHgrow(rightSpacer, Priority.ALWAYS);

//         appBar.getChildren().addAll(fuelaryLabel, leftSpacer, aboutUsLabel, rightSpacer, backButton);

//         return appBar;
//     }

//     private void goToDashboard() {
//         Dashboard dashboard = new Dashboard();
//         dashboard.setDashStage(aboutUsStage);
//         dashScene = new Scene(dashboard.createSceneHBox(null), 1370, 730);  // Updated scene size
//         dashboard.setDashScene(dashScene);
//     }

//     private VBox createContent() {
//         VBox content = new VBox(40);
//         content.setPadding(new Insets(50, 100, 50, 100));  // Increased horizontal padding
//         content.setAlignment(Pos.TOP_CENTER);
//         content.setMinWidth(1370);

//         // Add company introduction box
//         VBox introBox = new VBox(20);
//         introBox.setAlignment(Pos.CENTER);
//         introBox.setPrefWidth(1170);
//         introBox.setMaxWidth(1170);
//         introBox.setStyle("-fx-background-color: white; -fx-background-radius: 15; " +
//                         "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.15), 15, 0, 0, 3); " +
//                         "-fx-border-color: #e9ecef; -fx-border-width: 1; -fx-border-radius: 15;");
//         introBox.setPadding(new Insets(30));

//         Label introTitle = new Label("Welcome to Fuelary");
//         introTitle.setFont(Font.font("Arial", FontWeight.BOLD, 28));
//         introTitle.setTextFill(Color.web("#2c3e50"));

//         Text introText = new Text("Fuelary is an innovative fuel management application designed to revolutionize " +
//                                 "the way you track and manage your fuel consumption. Our mission is to provide " +
//                                 "users with a seamless, intuitive experience that helps optimize fuel usage, " +
//                                 "reduce costs, and promote sustainable energy practices. Developed by a team of " +
//                                 "passionate engineers, Fuelary combines cutting-edge technology with user-centric " +
//                                 "design to deliver exceptional value to our customers.");
//         introText.setWrappingWidth(1100);
//         introText.setFont(Font.font("Arial", 14));
//         introText.setFill(Color.web("#34495e"));
//         introText.setLineSpacing(2);

//         introBox.getChildren().addAll(introTitle, introText);

//         // Add first team member above the "Meet Our Team" heading
//         VBox member1 = createTeamMember(
//             "Shashi Bagal",
//             "Founder (Core2web)",
//             "The development of the Fuelary application has been deeply inspired and guided by our mentor and trainer, the founder of Core2web. With expertise in Java, JavaFX, Firebase, and Git, he has not only imparted technical knowledge but also instilled in us a strong foundation of discipline, innovation, and real-world application building. His vision for practical learning and continuous encouragement played a pivotal role in shaping our journey.  Fuelary stands as a testament to the skills and confidence we've gained through his mentorship."
//         );
//         member1.setAlignment(Pos.CENTER);

//         // Add title section
//         Label teamTitle = new Label("Meet Our Team");
//         teamTitle.setFont(Font.font("Arial", FontWeight.BOLD, 32));
//         teamTitle.setTextFill(Color.web("#2c3e50"));
//         teamTitle.setStyle("-fx-padding: 0 0 20 0;");

//         // Create HBox for remaining team members
//         HBox teamMembersHBox = new HBox(80);
//         teamMembersHBox.setAlignment(Pos.CENTER);
//         teamMembersHBox.setMinWidth(1170);

//         // Team member 2 - CTO
//         VBox member2 = createTeamMember(
//             "Avishkar Jadhav",
//             "Software Engineer",
//             "A visionary key architect of Fuelary, he played a crucial role in laying the foundation of the application. From initial brainstorming to backend structure, his sharp problem-solving and leadership helped drive the project forward with clarity and direction."
//         );

//         // Team member 3 - Head of Operations
//         VBox member3 = createTeamMember(
//             "Amol Tupe",
//             "Software Engineer",
//             "With a strong eye for detail and design, he handle the core backend and frontend development of Fuelary. He transformed ideas into an interactive and user-friendly interface, ensuring the application was both visually appealing and functionally seamless across all screens."
//         );

//         // Team member 4 - Lead Developer
//         VBox member4 = createTeamMember(
//             "Aadesh Landge",
//             "Software Engineer",
//             "Aadesh handled the API integration and Firebase integration, making Fuelary a dynamic, real-time application. His focus on stability, database connectivity, and feature development ensured the app performed efficiently and securely under all conditions."
//         );

//         // Add remaining team members to HBox
//         teamMembersHBox.getChildren().addAll(member2, member3, member4);

//         content.getChildren().addAll( member1,introBox, teamTitle, teamMembersHBox);

//         return content;
//     }

//     private VBox createTeamMember(String name, String position, String description) {
//         VBox memberBox = new VBox(20);
//         memberBox.setAlignment(Pos.TOP_CENTER);
//         memberBox.setPrefWidth(350);  // Adjusted width to fit 3 in a row
//         memberBox.setMaxWidth(350);   // Adjusted width to fit 3 in a row
//         memberBox.setStyle("-fx-background-color: white; -fx-background-radius: 15; " +
//                           "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.15), 15, 0, 0, 3); " +
//                           "-fx-border-color: #e9ecef; -fx-border-width: 1; -fx-border-radius: 15;");
//         memberBox.setPadding(new Insets(30));

//         // Profile image placeholder
//         VBox imageContainer = new VBox();
//         imageContainer.setPrefSize(150, 150);
//         imageContainer.setMaxSize(150, 150);
//         imageContainer.setMinSize(150, 150);
//         imageContainer.setStyle("-fx-background-color: linear-gradient(to bottom, #3498db, #2980b9); " +
//                                "-fx-background-radius: 75; " +
//                                "-fx-border-color: #ecf0f1; " +
//                                "-fx-border-width: 4; " +
//                                "-fx-border-radius: 75;");
//         imageContainer.setAlignment(Pos.CENTER);

//         // Add initials to image placeholder
//         String initials = getInitials(name);
//         Label initialsLabel = new Label(initials);
//         initialsLabel.setTextFill(Color.WHITE);
//         initialsLabel.setFont(Font.font("Arial", FontWeight.BOLD, 30));
//         imageContainer.getChildren().add(initialsLabel);

//         // Name label
//         Label nameLabel = new Label(name);
//         nameLabel.setFont(Font.font("Arial", FontWeight.BOLD, 20));
//         nameLabel.setTextFill(Color.web("#2c3e50"));
//         nameLabel.setAlignment(Pos.CENTER);

//         // Position label
//         Label positionLabel = new Label(position);
//         positionLabel.setFont(Font.font("Arial", FontWeight.NORMAL, 14));
//         positionLabel.setTextFill(Color.web("#3498db"));
//         positionLabel.setAlignment(Pos.CENTER);
//         positionLabel.setStyle("-fx-padding: 0 0 10 0;");

//         // Description text
//         Text descriptionText = new Text(description);
//         descriptionText.setWrappingWidth(300);  // Adjusted width
//         descriptionText.setFont(Font.font("Arial", 13));
//         descriptionText.setFill(Color.web("#34495e"));
//         descriptionText.setLineSpacing(2);

//         memberBox.getChildren().addAll(imageContainer, nameLabel, positionLabel, descriptionText);

//         return memberBox;
//     }

//     private String getInitials(String name) {
//         String[] parts = name.split(" ");
//         StringBuilder initials = new StringBuilder();
//         for (String part : parts) {
//             if (!part.isEmpty()) {
//                 initials.append(part.charAt(0));
//             }
//         }
//         return initials.toString().toUpperCase();
//     }
// }






















// package com.superx.View;

// import javafx.application.Application;
// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.Scene;
// import javafx.scene.control.Button;
// import javafx.scene.control.Label;
// import javafx.scene.control.ScrollPane;
// import javafx.scene.image.Image;
// import javafx.scene.image.ImageView;
// import javafx.scene.layout.*;
// import javafx.scene.paint.Color;
// import javafx.scene.text.Font;
// import javafx.scene.text.FontWeight;
// import javafx.scene.text.Text;
// import javafx.stage.Stage;

// public class AboutUsPage {

//     Scene aboutUsScene,dashScene;
//     Stage aboutUsStage;

//     public void setAboutUsScene(Scene aboutUsScene) { 
//         this.aboutUsScene = aboutUsScene; 
//     }

//     public void setAboutUsStage(Stage aboutUsStage) { 
//         this.aboutUsStage = aboutUsStage; 
//     }

//     public HBox createScreen(Runnable back) {
//         // Create main container
//         BorderPane root = new BorderPane();
//         root.setStyle("-fx-background-color: #f8f9fa;");

//         // Create app bar with back button
//         HBox appBar = createAppBar(back);
//         root.setTop(appBar);

//         // Create content area with team members
//         ScrollPane scrollPane = new ScrollPane();
//         VBox content = createContent();
//         scrollPane.setContent(content);
//         scrollPane.setFitToWidth(true);
//         scrollPane.setStyle("-fx-background-color: transparent;");
//         scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
//         root.setCenter(scrollPane);

//         HBox mainContainer = new HBox(root);
//         mainContainer.setStyle("-fx-background-color: #f8f9fa;");
        
//         return mainContainer;
//     }

//     private HBox createAppBar(Runnable back) {
//         HBox appBar = new HBox();
//         appBar.setPrefHeight(70);
//         appBar.setStyle("-fx-background-color: #2c3e50; -fx-padding: 15;");
//         appBar.setAlignment(Pos.CENTER_LEFT);

//         // Fuelary logo/title in corner
//         Label fuelaryLabel = new Label("Fuelary");
//         fuelaryLabel.setTextFill(Color.WHITE);
//         fuelaryLabel.setFont(Font.font("Arial", FontWeight.BOLD, 24));
//         fuelaryLabel.setStyle("-fx-cursor: hand;");

//         // About Us title in center
//         Label aboutUsLabel = new Label("About Us");
//         aboutUsLabel.setTextFill(Color.WHITE);
//         aboutUsLabel.setFont(Font.font("Arial", FontWeight.BOLD, 28));

//         // Back button in the right corner
//         Button backButton = new Button("← Back");
//         backButton.setStyle("-fx-background-color: #070708ff; -fx-text-fill: white; " +
//                            "-fx-font-weight: bold; -fx-font-size: 12px; " +
//                            "-fx-background-radius: 5; -fx-padding: 8 15;");
//         backButton.setOnAction(e -> {
//             System.out.println("Back button clicked - navigating to dashboard");
            
//             goToDashboard();
//             aboutUsStage.setScene(dashScene);
//         });

//         // Use HBox with regions to center the About Us title and position back button on right
//         Region leftSpacer = new Region();
//         Region rightSpacer = new Region();
//         HBox.setHgrow(leftSpacer, Priority.ALWAYS);
//         HBox.setHgrow(rightSpacer, Priority.ALWAYS);

//         appBar.getChildren().addAll(fuelaryLabel, leftSpacer, aboutUsLabel, rightSpacer, backButton);

//         return appBar;
//     }

//     private void goToDashboard() {
//         Dashboard dashboard = new Dashboard();
//         dashboard.setDashStage(aboutUsStage);
//         dashScene = new Scene(dashboard.createSceneHBox(null),1360,730);
//         dashboard.setDashScene(dashScene);
//     }

//     private VBox createContent() {
//         VBox content = new VBox(40);
//         content.setPadding(new Insets(50));
//         content.setAlignment(Pos.TOP_CENTER);

//         // Add title section
//         Label teamTitle = new Label("Meet Our Team");
//         teamTitle.setFont(Font.font("Arial", FontWeight.BOLD, 32));
//         teamTitle.setTextFill(Color.web("#2c3e50"));
//         teamTitle.setStyle("-fx-padding: 0 0 20 0;");

//         // Create grid for team members (2x2)
//         GridPane teamGrid = new GridPane();
//         teamGrid.setHgap(50);
//         teamGrid.setVgap(50);
//         teamGrid.setAlignment(Pos.CENTER);

//         // Team member 1 - CEO
//         VBox member1 = createTeamMember(
//             "Shashi Bagal",
//             "Founder (Core2web)",
//             "The development of the Fuelary application has been deeply inspired and guided by our mentor and trainer, the founder of Core2web. With expertise in Java, JavaFX, Firebase, and Git, he has not only imparted technical knowledge but also instilled in us a strong foundation of discipline, innovation, and real-world application building. His vision for practical learning and continuous encouragement played a pivotal role in shaping our journey.  Fuelary stands as a testament to the skills and confidence we’ve gained through his mentorship."
//         );

//         // Team member 2 - CTO
//         VBox member2 = createTeamMember(
//             "Avishkar Jadhav",
//             "Software Engineer",
//             "A visionary key architect of Fuelary, he played a crucial role in laying the foundation of the application. From initial brainstorming to backend structure, his sharp problem-solving and leadership helped drive the project forward with clarity and direction.."
//         );

//         // Team member 3 - Head of Operations
//         VBox member3 = createTeamMember(
//             "Amol Tupe",
//             "Software Engineer",
//             "With a strong eye for detail and design, he handle the core backend and frontend development of Fuelary. He transformed ideas into an interactive and user-friendly interface, ensuring the application was both visually appealing and functionally seamless across all screens."
//         );

//         // Team member 4 - Lead Developer
//         VBox member4 = createTeamMember(
//             "Aadesh Landge",
//             "Software Engineer",
//             "Aadesh handled the API integration and Firebase integration, making Fuelary a dynamic, real-time application. His focus on stability, database connectivity, and feature development ensured the app performed efficiently and securely under all conditions."
//         );

//         // Add team members to grid
//         teamGrid.add(member1, 0, 0);
//         teamGrid.add(member2, 1, 0);
//         teamGrid.add(member3, 0, 1);
//         teamGrid.add(member4, 1, 1);

//         content.getChildren().addAll(teamTitle, teamGrid);

//         return content;
//     }

//     private VBox createTeamMember(String name, String position, String description) {
//         VBox memberBox = new VBox(20);
//         memberBox.setAlignment(Pos.TOP_CENTER);
//         memberBox.setPrefWidth(400);
//         memberBox.setMaxWidth(400);
//         memberBox.setStyle("-fx-background-color: white; -fx-background-radius: 15; " +
//                           "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.15), 15, 0, 0, 3); " +
//                           "-fx-border-color: #e9ecef; -fx-border-width: 1; -fx-border-radius: 15;");
//         memberBox.setPadding(new Insets(30));

//         // Profile image placeholder
//         VBox imageContainer = new VBox();
//         imageContainer.setPrefSize(150, 150);
//         imageContainer.setMaxSize(150, 150);
//         imageContainer.setMinSize(150, 150);
//         imageContainer.setStyle("-fx-background-color: linear-gradient(to bottom, #3498db, #2980b9); " +
//                                "-fx-background-radius: 75; " +
//                                "-fx-border-color: #ecf0f1; " +
//                                "-fx-border-width: 4; " +
//                                "-fx-border-radius: 75;");
//         imageContainer.setAlignment(Pos.CENTER);

//         // Add initials to image placeholder
//         String initials = getInitials(name);
//         Label initialsLabel = new Label(initials);
//         initialsLabel.setTextFill(Color.WHITE);
//         initialsLabel.setFont(Font.font("Arial", FontWeight.BOLD, 30));
//         imageContainer.getChildren().add(initialsLabel);

//         // Name label
//         Label nameLabel = new Label(name);
//         nameLabel.setFont(Font.font("Arial", FontWeight.BOLD, 20));
//         nameLabel.setTextFill(Color.web("#2c3e50"));
//         nameLabel.setAlignment(Pos.CENTER);

//         // Position label
//         Label positionLabel = new Label(position);
//         positionLabel.setFont(Font.font("Arial", FontWeight.NORMAL, 14));
//         positionLabel.setTextFill(Color.web("#3498db"));
//         positionLabel.setAlignment(Pos.CENTER);
//         positionLabel.setStyle("-fx-padding: 0 0 10 0;");

//         // Description text
//         Text descriptionText = new Text(description);
//         descriptionText.setWrappingWidth(340);
//         descriptionText.setFont(Font.font("Arial", 13));
//         descriptionText.setFill(Color.web("#34495e"));
//         descriptionText.setLineSpacing(2);

//         memberBox.getChildren().addAll(imageContainer, nameLabel, positionLabel, descriptionText);

//         return memberBox;
//     }

//     private String getInitials(String name) {
//         String[] parts = name.split(" ");
//         StringBuilder initials = new StringBuilder();
//         for (String part : parts) {
//             if (!part.isEmpty()) {
//                 initials.append(part.charAt(0));
//             }
//         }
//         return initials.toString().toUpperCase();
//     }
// }



