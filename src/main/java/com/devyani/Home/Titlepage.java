package com.devyani.Home;

import javafx.application.Application;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.*;
import javafx.stage.Stage;
import javafx.animation.Timeline;
import javafx.animation.KeyFrame;
import javafx.util.Duration;

public class Titlepage extends Application {
     Stage primaryStage;
     Scene Titlepage,Usepage,PaymentDashboard,PaymentReceiptController,PaymentReminder;
    
    

    @Override
    public void start(Stage stage) {
        this.primaryStage = stage;
        Scene mainScene = buildMainScene();
        
        primaryStage.setTitle("PayNova - Let's Get Started");
        primaryStage.setScene(mainScene);
        primaryStage.setFullScreen(true);
        primaryStage.show();
    }

    // Helper method to load image safely
    private ImageView loadImage(String path, double width, double height) {
        ImageView imageView = new ImageView();
        try {
            Image image = new Image(getClass().getResourceAsStream(path));
            imageView.setImage(image);
            System.out.println("Successfully loaded image: " + path);
        } catch (Exception e) {
            System.out.println("Failed to load image: " + path + " - " + e.getMessage());
            // If image not found, create a gradient background as fallback
            imageView.setStyle("-fx-background-color: linear-gradient(to bottom right, #5db8f0, #b2e0fc);");
        }
        imageView.setFitWidth(width);
        imageView.setFitHeight(height);
        imageView.setPreserveRatio(false);
        return imageView;
    }

    // Helper method to load logo safely
    private ImageView loadLogo(double height) {
        ImageView logo = new ImageView();
        try {
            Image image = new Image(getClass().getResourceAsStream("/Icons/paynova.png"));
            logo.setImage(image);
            System.out.println("Successfully loaded PayNova logo");
        } catch (Exception e) {
            System.out.println("Failed to load logo: " + e.getMessage());
            // If logo not found, create a colored rectangle as fallback
            logo.setStyle("-fx-background-color: #e53935; -fx-background-radius: 20;");
        }
        logo.setFitHeight(height);
        logo.setPreserveRatio(true);
        return logo;
    }

    private Scene buildMainScene() {
        // Main container 
        StackPane root = new StackPane();
        root.setStyle("-fx-background-color: #87CEEB;");
        
        // Background image 
        ImageView bgImage = new ImageView();
        try {
            // Load Background.png 
            Image image = new Image(getClass().getResourceAsStream("/assets/Background.png"));
            bgImage.setImage(image);
            bgImage.setOpacity(0.8); // Set transparency to 80% for better visibility over sky blue
            System.out.println("Successfully loaded Background.png background");
        } catch (Exception e) {
            System.out.println("Failed to load Background.png: " + e.getMessage());
            try {
                
                Image image = new Image(getClass().getResourceAsStream("/assets/image.png"));
                bgImage.setImage(image);
                bgImage.setOpacity(0.8);
                System.out.println("Successfully loaded image.png background as fallback");
            } catch (Exception e2) {
                System.out.println("Failed to load any background image: " + e2.getMessage());
                // Create a gradient background as final fallback
                bgImage.setStyle("-fx-background-color: linear-gradient(to bottom right, #667eea 0%, #764ba2 100%);");
            }
        }
        bgImage.setFitWidth(1000);
        bgImage.setFitHeight(700);
        bgImage.setPreserveRatio(false);
        
        // Animated gradient overlay
        Rectangle animatedOverlay = new Rectangle(1000, 700);
        animatedOverlay.setFill(Color.rgb(255, 255, 255, 0.1));
        animatedOverlay.setOpacity(0);

        // Main content container
        BorderPane mainContent = new BorderPane();
        mainContent.setStyle("-fx-background-color: transparent;");
        mainContent.setOpacity(0); // Start invisible for fade-in animation

        // Top-left navigation bar with rectangular expensive buttons - properly positioned
        HBox navBar = new HBox(10);
        navBar.setAlignment(Pos.TOP_LEFT);
        navBar.setPadding(new Insets(40, 20, 20, 20));
        navBar.setStyle("-fx-background-color: rgba(255,255,255,0.1); -fx-background-radius: 10;");

        Button backBtn = createRectangularExpensiveButton("←", "Back");
        Button forwardBtn = createRectangularExpensiveButton("→", "Forward");
        
        backBtn.setOnAction(e -> {
            // Timeline animation for back navigation
            Timeline timeline = new Timeline();
            timeline.getKeyFrames().add(new KeyFrame(Duration.millis(300), event -> {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Navigation");
                alert.setHeaderText("Back Button Clicked");
                alert.setContentText("This would navigate to the previous page.");
                alert.showAndWait();
            }));
            timeline.play();
        });
        
        forwardBtn.setOnAction(e -> {
            
            Timeline timeline = new Timeline();
            timeline.getKeyFrames().addAll(
                new KeyFrame(Duration.ZERO, event -> {
                    // Start fade out animation
                    mainContent.setOpacity(1);
                    animatedOverlay.setOpacity(0);
                }),
                new KeyFrame(Duration.millis(300), event -> {
                    mainContent.setOpacity(0);
                    animatedOverlay.setOpacity(0.3);
                }),
                new KeyFrame(Duration.millis(600), event -> {
                    // Navigate to next page
                    navigateToNextPage();
                })
            );
            timeline.play();
        });

        navBar.getChildren().addAll(backBtn, forwardBtn);

        // Center content area with PayNova logo perfectly centered
        VBox centerContent = new VBox(20);
        centerContent.setAlignment(Pos.CENTER);
        centerContent.setPadding(new Insets(40, 20, 20, 20));

        // PayNova logo only - perfectly centered
        ImageView paynovaLogo = loadLogo(600); 

        centerContent.getChildren().add(paynovaLogo);

        mainContent.setTop(navBar);
        mainContent.setCenter(centerContent);

        root.getChildren().addAll(bgImage, animatedOverlay, mainContent);

        // Add entrance animations
        addEntranceAnimations(mainContent, paynovaLogo, animatedOverlay);

        // Auto-navigate to Usepage after a delay
        Timeline autoNavigateTimeline = new Timeline();
        autoNavigateTimeline.getKeyFrames().addAll(
            new KeyFrame(Duration.ZERO, event -> {
                // Start with current page visible
                mainContent.setOpacity(1);
                animatedOverlay.setOpacity(0);
            }),
            new KeyFrame(Duration.millis(3000), event -> {
                // After 3 seconds, start fade out
                mainContent.setOpacity(1);
                animatedOverlay.setOpacity(0);
            }),
            new KeyFrame(Duration.millis(3300), event -> {
                mainContent.setOpacity(0);
                animatedOverlay.setOpacity(0.3);
            }),
            new KeyFrame(Duration.millis(3600), event -> {
                // Navigate to Usepage automatically
                navigateToNextPage();
            })
        );
        autoNavigateTimeline.setCycleCount(1);
        autoNavigateTimeline.play();

        return new Scene(root, 1300, 800);
    }

    private Button createRectangularExpensiveButton(String symbol, String tooltip) {
        Button btn = new Button(symbol);
        btn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 24));
        btn.setPrefSize(80, 50); // Rectangular shape
        btn.setStyle(
            "-fx-background-color: rgba(255,255,255,0.9);"
            + "-fx-text-fill: #3d0066;"
            + "-fx-background-radius: 8;" 
            + "-fx-border-color: #e0e0e0;"
            + "-fx-border-radius: 8;"
            + "-fx-border-width: 2;"
            + "-fx-effect: dropshadow(gaussian, #b0b0b0, 12, 0.3, 0, 4);"
        );

        // Hover effects
        btn.setOnMouseEntered(e -> {
            btn.setStyle(
                "-fx-background-color: #e3f2fd;"
                + "-fx-text-fill: #3d0066;"
                + "-fx-background-radius: 8;"
                + "-fx-border-color: #2196f3;"
                + "-fx-border-radius: 8;"
                + "-fx-border-width: 2;"
                + "-fx-effect: dropshadow(gaussian, #2196f3, 15, 0.4, 0, 6);"
            );
        });

        btn.setOnMouseExited(e -> {
            btn.setStyle(
                "-fx-background-color: rgba(255,255,255,0.9);"
                + "-fx-text-fill: #3d0066;"
                + "-fx-background-radius: 8;"
                + "-fx-border-color: #e0e0e0;"
                + "-fx-border-radius: 8;"
                + "-fx-border-width: 2;"
                + "-fx-effect: dropshadow(gaussian, #b0b0b0, 12, 0.3, 0, 4);"
            );
        });

        // Click effect
        btn.setOnMousePressed(e -> {
            btn.setStyle(
                "-fx-background-color: #bbdefb;"
                + "-fx-text-fill: #3d0066;"
                + "-fx-background-radius: 8;"
                + "-fx-border-color: #1976d2;"
                + "-fx-border-radius: 8;"
                + "-fx-border-width: 2;"
                + "-fx-effect: dropshadow(gaussian, #1976d2, 8, 0.2, 0, 2);"
            );
        });

        btn.setOnMouseReleased(e -> {
            btn.setStyle(
                "-fx-background-color: #e3f2fd;"
                + "-fx-text-fill: #3d0066;"
                + "-fx-background-radius: 8;"
                + "-fx-border-color: #2196f3;"
                + "-fx-border-radius: 8;"
                + "-fx-border-width: 2;"
                + "-fx-effect: dropshadow(gaussian, #2196f3, 15, 0.4, 0, 6);"
            );
        });

        // Tooltip
        Tooltip tooltipObj = new Tooltip(tooltip);
        tooltipObj.setStyle(
            "-fx-background-color: #333333;"
            + "-fx-text-fill: white;"
            + "-fx-background-radius: 8;"
            + "-fx-font-size: 12px;"
        );
        btn.setTooltip(tooltipObj);

        return btn;
    }

    // Method to navigate to next page
    private void navigateToNextPage() {
        try {
            // Create and show the next page (Usepage)
            Usepage usePage = new Usepage();
            Stage newStage = new Stage();
            usePage.start(newStage);
            primaryStage.close(); // Close current stage
        } catch (Exception e) {
            System.out.println("Error navigating to next page: " + e.getMessage());
            // Fallback to alert
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Navigation");
            alert.setHeaderText("Next Page");
            alert.setContentText("This would navigate to the Usepage.");
            alert.showAndWait();
        }
    }

    // Method to add entrance animations
    private void addEntranceAnimations(BorderPane mainContent, ImageView paynovaLogo, Rectangle animatedOverlay) {
        // Create timeline for entrance animations
        Timeline entranceTimeline = new Timeline();
        
        // Fade in main content only
        entranceTimeline.getKeyFrames().addAll(
            new KeyFrame(Duration.ZERO, event -> {
                mainContent.setOpacity(0);
            }),
            new KeyFrame(Duration.millis(500), event -> {
                mainContent.setOpacity(1);
            })
        );
        
        // Add easing for smooth animations
        entranceTimeline.setCycleCount(1);
        entranceTimeline.play();
        
        // Add floating animation to the overlay
        Timeline floatingTimeline = new Timeline();
        floatingTimeline.getKeyFrames().addAll(
            new KeyFrame(Duration.ZERO, event -> animatedOverlay.setOpacity(0.05)),
            new KeyFrame(Duration.millis(2000), event -> animatedOverlay.setOpacity(0.15)),
            new KeyFrame(Duration.millis(4000), event -> animatedOverlay.setOpacity(0.05))
        );
        floatingTimeline.setCycleCount(Timeline.INDEFINITE);
        floatingTimeline.play();
    }
    public void initializeUsepage(){
    
    }

    public static void main(String[] args) {
        launch(args);
    }
}
