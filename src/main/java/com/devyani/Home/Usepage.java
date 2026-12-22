package com.devyani.Home;

import javafx.beans.property.SimpleStringProperty;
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

import com.configuration.FirebaseController;
import com.devyani.controller.Auth;
import javafx.animation.KeyFrame;
import javafx.util.Duration;

public class Usepage  {
    private Stage primaryStage;
    private Scene welcomeScene, mobileScene, otpScene, dashboardScene, shopkeeperSignupScene, shopkeeperDashboardScene;
    private String enteredPhone = "";
    private Scene paymentMethodScene; // Add this field
    // Add scenes for each payment method
    private Scene phonePeScene, gpayScene, cardScene, cashScene, upiScene;
    // Add a field for the scanner scene
    private Scene scannerScene;
    // Add a field for the contact list and bank transfer scenes
    private Scene contactListScene, bankTransferScene;



    public void start(Stage stage) {
        this.primaryStage = stage;
        welcomeScene = buildWelcomeScene();
        mobileScene = buildMobileScene();
        otpScene = buildOtpScene();
        dashboardScene = buildDashboardScene("Devyani Sunil Gunjal", "Pune, MH", "9876543210");
        shopkeeperSignupScene = buildShopkeeperSignupScene();
        shopkeeperDashboardScene = buildShopkeeperDashboardScene(); // Initialize the new scene
        paymentMethodScene = buildPaymentMethodScene(); // Initialize payment method scene
        // Initialize payment method detail scenes
        phonePeScene = buildPaymentDetailScene("PhonePe");
        gpayScene = buildPaymentDetailScene("GPay");
        cardScene = buildPaymentDetailScene("Card");
        cashScene = buildPaymentDetailScene("Cash");
        upiScene = buildPaymentDetailScene("UPI");
        scannerScene = buildScannerScene(); // Add scanner scene
        contactListScene = buildContactListScene();
        bankTransferScene = buildBankTransferScene();

        primaryStage.setTitle("PayNova");
        primaryStage.setScene(welcomeScene);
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
            System.out.println("Successfully loaded logo");
        } catch (Exception e) {
            System.out.println("Failed to load logo: " + e.getMessage());
            // If logo not found, create a colored rectangle as fallback
            logo.setStyle("-fx-background-color: #e53935; -fx-background-radius: 20;");
        }
        logo.setFitHeight(400);
        logo.setPreserveRatio(true);
        return logo;
    }

    // 1. Welcome Page
    private Scene buildWelcomeScene() {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: linear-gradient(to bottom right, #5db8f0, #b2e0fc);");

        // Top bar with back/forward - positioned in top-left corner
        HBox navBar = new HBox(20);
        navBar.setAlignment(Pos.TOP_LEFT);
        navBar.setPadding(new Insets(20));
        Button backBtn = expensiveNavBtn("←");
        Button forwardBtn = expensiveNavBtn("→");
        navBar.getChildren().addAll(backBtn, forwardBtn);

        // Center content with logo and buttons
        VBox centerContent = new VBox(10); // Reduced spacing to bring logo and buttons closer
        centerContent.setAlignment(Pos.CENTER);
        centerContent.setPadding(new Insets(20, 40, 40, 40)); // Reduced top padding to move everything up

        // Large Logo only - increased to much bigger size
        ImageView logo = loadLogo(800);

        // Buttons container - positioned closer to logo
        VBox buttonContainer = new VBox(10); // Reduced spacing between buttons
        buttonContainer.setAlignment(Pos.CENTER);
        buttonContainer.setTranslateY(-150); // Much closer to the logo

        Button shopkeeperBtn = new Button("Use App as Shopkeeper");
        shopkeeperBtn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 22));
        shopkeeperBtn.setPrefWidth(400);
        shopkeeperBtn.setPrefHeight(60);
        shopkeeperBtn.setStyle("-fx-background-color: rgba(34,139,34,0.85); -fx-text-fill: white; -fx-background-radius: 18; -fx-font-size: 22px; -fx-font-weight: bold; -fx-effect: dropshadow(gaussian, #b0b0b0, 12, 0.2, 0, 2);");
        shopkeeperBtn.setOnAction(e -> primaryStage.setScene(shopkeeperSignupScene));

        Button customerBtn = new Button("Use App as Customer");
        customerBtn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 22));
        customerBtn.setPrefWidth(400);
        customerBtn.setPrefHeight(60);
        customerBtn.setStyle("-fx-background-color: rgba(34,139,34,0.85); -fx-text-fill: white; -fx-background-radius: 18; -fx-font-size: 22px; -fx-font-weight: bold; -fx-effect: dropshadow(gaussian, #b0b0b0, 12, 0.2, 0, 2);");
        customerBtn.setOnAction(e -> primaryStage.setScene(mobileScene));

        buttonContainer.getChildren().addAll(shopkeeperBtn, customerBtn);
        centerContent.getChildren().addAll(logo, buttonContainer);

        root.setTop(navBar);
        root.setCenter(centerContent);
        return new Scene(root, 1500, 800);
    }

    // 2. Mobile Number Page (with background image, no text, big logo)
    private Scene buildMobileScene() {
        StackPane root = new StackPane();

        // Background image - use assets/image.png as fallback
        ImageView bg = loadImage("/assets/background.jpg", 1500, 800);
        // Add a semi-transparent overlay to make text more readable
        Rectangle overlay = new Rectangle(1200, 800);
        overlay.setFill(Color.rgb(255, 255, 255, 0.3)); // Semi-transparent white overlay

        VBox content = new VBox(10); // Reduced spacing to bring logo and content closer
        content.setAlignment(Pos.TOP_CENTER);
        content.setPadding(new Insets(20, 40, 40, 40)); // Reduced top padding to move everything up

        // Top nav
        HBox navBar = new HBox(10);
        navBar.setAlignment(Pos.TOP_LEFT);
        Button backBtn = expensiveNavBtn("Back");
        Button forwardBtn = expensiveNavBtn("Previous");
        backBtn.setOnAction(e -> primaryStage.setScene(welcomeScene));
        navBar.getChildren().addAll(backBtn, forwardBtn);

        // Large logo only - increased to much bigger size
        ImageView logo = loadLogo(500);

        // Phone input container with glassmorphism effect - positioned closer to logo
        VBox phoneContainer = new VBox(10);
        phoneContainer.setAlignment(Pos.CENTER);
        phoneContainer.setPadding(new Insets(25));
        phoneContainer.setStyle(
            "-fx-background-color: rgba(255,255,255,0.8);"
            + "-fx-background-radius: 20;"
            + "-fx-effect: dropshadow(gaussian, #b0b0b0, 15, 0.3, 0, 5);"
        );
        phoneContainer.setTranslateY(-130); // Reduced upward movement to keep closer to logo

        // Phone input row
        HBox phoneRow = new HBox(20);
        phoneRow.setAlignment(Pos.CENTER);
        phoneRow.setPadding(new Insets(20, 0, 0, 0));
        Label countryCode = new Label("+91");
        countryCode.setFont(Font.font("Segoe UI", FontWeight.BOLD, 22));
        countryCode.setTextFill(Color.web("#22223b"));
        TextField phoneField = new TextField();
        phoneField.setPromptText("Enter your phone number");
        phoneField.setFont(Font.font("Segoe UI", 20));
        phoneField.setPrefWidth(250);
        phoneField.setStyle("-fx-background-radius: 10; -fx-border-radius: 10;");
        
        // Add validation for mobile number (10 digits only)
        phoneField.textProperty().addListener((observable, oldValue, newValue) -> {
            // Remove non-digit characters
            String digitsOnly = newValue.replaceAll("[^0-9]", "");
            
            // Limit to 10 digits
            if (digitsOnly.length() > 10) {
                digitsOnly = digitsOnly.substring(0, 10);
            }
            
            // Update field if value changed
            if (!digitsOnly.equals(newValue)) {
                phoneField.setText(digitsOnly);
            }
        });
        
        phoneRow.getChildren().addAll(countryCode, phoneField);

        // Get Started button
        Button getStartedBtn = new Button("Get Started");
        getStartedBtn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 22));
        getStartedBtn.setStyle("-fx-background-color: #e53935; -fx-text-fill: white; -fx-background-radius: 14; -fx-font-size: 22px; -fx-effect: dropshadow(gaussian, #b0b0b0, 10, 0.2, 0, 2);");
        getStartedBtn.setPrefWidth(200);
        getStartedBtn.setOnAction(e -> {
            String phoneNumber = phoneField.getText().trim();
            if (phoneNumber.isEmpty()) {
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("Warning");
                alert.setHeaderText("Phone Number Required");
                alert.setContentText("Please enter your phone number to continue.");
                //alert.showAndWait();
            } else if (phoneNumber.length() != 10) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Invalid Phone Number");
                alert.setHeaderText("Phone Number Must Be 10 Digits");
                alert.setContentText("Please enter a valid 10-digit phone number.");
                //alert.showAndWait();
            } else {
                enteredPhone = phoneNumber;
                primaryStage.setScene(otpScene);
            }
        });

        // Info text
        Label info1 = new Label("One platform for all your business needs");
        info1.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));
        info1.setTextFill(Color.web("#22223b"));
        Label info2 = new Label("Manage Digital Bahi Khata | Send Payment Reminders for easy collection");
        info2.setFont(Font.font("Segoe UI", 16));
        info2.setTextFill(Color.web("#e53935"));

        phoneContainer.getChildren().addAll(phoneRow, getStartedBtn, info1, info2);

        content.getChildren().addAll(navBar, logo, phoneContainer);

        root.getChildren().addAll(bg, overlay, content);
        return new Scene(root, 1500, 700);
    }

    // 3. OTP Page
    private Scene buildOtpScene() {
        StackPane root = new StackPane();

        // Background image - use assets/image.png as fallback
        ImageView bg = loadImage("/assets/background.jpg", 1200, 800);
        // Add a semi-transparent overlay to make text more readable
        Rectangle overlay = new Rectangle(1200, 800);
        overlay.setFill(Color.rgb(255, 255, 255, 0.3)); // Semi-transparent white overlay

        VBox content = new VBox(15); // Reduced spacing to bring logo and content closer
        content.setAlignment(Pos.TOP_CENTER);
        content.setPadding(new Insets(60, 0, 0, 0)); // Reduced top padding to move everything up

        // Top nav
        HBox navBar = new HBox(10);
        navBar.setAlignment(Pos.TOP_LEFT);
        Button backBtn = expensiveNavBtn("←");
        Button forwardBtn = expensiveNavBtn("→");
        backBtn.setOnAction(e -> primaryStage.setScene(mobileScene));
        navBar.getChildren().addAll(backBtn, forwardBtn);

        // Large logo only - increased to much bigger size
        ImageView logo = loadLogo(500);

        // OTP container with glassmorphism effect - positioned closer to logo
        VBox otpContainer = new VBox(25);
        otpContainer.setAlignment(Pos.CENTER);
        otpContainer.setPadding(new Insets(25));
        otpContainer.setStyle(
            "-fx-background-color: rgba(255,255,255,0.8);"
            + "-fx-background-radius: 20;"
            + "-fx-effect: dropshadow(gaussian, #b0b0b0, 15, 0.3, 0, 5);"
        );
        otpContainer.setTranslateY(-150); // Reduced upward movement to keep closer to logo

        Label otpPrompt = new Label("Enter OTP sent to +91 " + enteredPhone);
        otpPrompt.setFont(Font.font("Segoe UI", FontWeight.BOLD, 24));
        otpPrompt.setTextFill(Color.web("#22223b"));

        // Timer label
        Label timerLabel = new Label("Time remaining: 3:00");
        timerLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
        timerLabel.setTextFill(Color.web("#e53935"));

        TextField otpField = new TextField();
        otpField.setPromptText("Enter OTP");
        otpField.setFont(Font.font("Segoe UI", 20));
        otpField.setPrefWidth(200);
        otpField.setStyle("-fx-background-radius: 10; -fx-border-radius: 10;");
        
        // Add validation for OTP (4 digits only)
        otpField.textProperty().addListener((observable, oldValue, newValue) -> {
            // Remove non-digit characters
            String digitsOnly = newValue.replaceAll("[^0-9]", "");
            
            // Limit to 4 digits
            if (digitsOnly.length() > 4) {
                digitsOnly = digitsOnly.substring(0, 4);
            }
            
            // Update field if value changed
            if (!digitsOnly.equals(newValue)) {
                otpField.setText(digitsOnly);
            }
        });

        // Generate a fixed 4-digit OTP
        String generatedOTP = "3015";
        System.out.println("OTP for " + enteredPhone + ": " + generatedOTP);

        Button verifyBtn = new Button("Verify & Continue");
        verifyBtn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 22));
        verifyBtn.setStyle("-fx-background-color: #e53935; -fx-text-fill: white; -fx-background-radius: 14; -fx-font-size: 22px; -fx-effect: dropshadow(gaussian, #b0b0b0, 10, 0.2, 0, 2);");
        verifyBtn.setPrefWidth(220);
        verifyBtn.setOnAction(e -> {
            String enteredOTP = otpField.getText().trim();
            if (enteredOTP.isEmpty()) {
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("Warning");
                alert.setHeaderText("OTP Required");
                alert.setContentText("Please enter the OTP to continue.");
                alert.showAndWait();
            } else if (enteredOTP.length() != 4) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Invalid OTP");
                alert.setHeaderText("OTP Must Be 4 Digits");
                alert.setContentText("Please enter a valid 4-digit OTP.");
                alert.showAndWait();
            } else if (!enteredOTP.equals(generatedOTP)) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Incorrect OTP");
                alert.setHeaderText("OTP Verification Failed");
                alert.setContentText("The OTP you entered is incorrect. Please try again.");
                alert.showAndWait();
            } else {
                Alert successAlert = new Alert(Alert.AlertType.INFORMATION);
                successAlert.setTitle("Success");
                successAlert.setHeaderText("OTP Verified Successfully");
                successAlert.setContentText("Welcome to PayNova!");
                successAlert.showAndWait();
                primaryStage.setScene(dashboardScene);
            }
        });

        // Timer functionality
        final int[] timeRemaining = {180}; // 3 minutes = 180 seconds

        // Resend OTP button
        Button resendBtn = new Button("Resend OTP");
        resendBtn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        resendBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-background-radius: 10; -fx-font-size: 16px; -fx-effect: dropshadow(gaussian, #b0b0b0, 8, 0.2, 0, 2);");
        resendBtn.setPrefWidth(150);
        resendBtn.setOnAction(e -> {
            // Reset timer
            timeRemaining[0] = 180;
            timerLabel.setText("Time remaining: 3:00");
            timerLabel.setTextFill(Color.web("#e53935"));
            
            // Re-enable verify button
            verifyBtn.setDisable(false);
            verifyBtn.setText("Verify & Continue");
            verifyBtn.setStyle("-fx-background-color: #e53935; -fx-text-fill: white; -fx-background-radius: 14; -fx-font-size: 22px; -fx-effect: dropshadow(gaussian, #b0b0b0, 10, 0.2, 0, 2);");
            
            // Clear OTP field
            otpField.clear();
            
            // Show confirmation
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("OTP Resent");
            alert.setHeaderText("New OTP Sent");
            alert.setContentText("A new OTP has been sent to +91 " + enteredPhone + "\nOTP: " + generatedOTP);
            alert.showAndWait();
        });

        Timeline timer = new Timeline();
        timer.getKeyFrames().add(new KeyFrame(Duration.seconds(1), event -> {
            timeRemaining[0]--;
            int minutes = timeRemaining[0] / 60;
            int seconds = timeRemaining[0] % 60;
            timerLabel.setText(String.format("Time remaining: %d:%02d", minutes, seconds));
            
            if (timeRemaining[0] <= 0) {
                timer.stop();
                timerLabel.setText("Time expired!");
                timerLabel.setTextFill(Color.web("#e53935"));
                verifyBtn.setDisable(true);
                verifyBtn.setText("OTP Expired");
                verifyBtn.setStyle("-fx-background-color: #cccccc; -fx-text-fill: #666666; -fx-background-radius: 14; -fx-font-size: 22px;");
                
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("OTP Expired");
                alert.setHeaderText("Time Limit Exceeded");
                alert.setContentText("The OTP has expired. Please request a new OTP.");
                // alert.showAndWait();
            }
        }));
        timer.setCycleCount(Timeline.INDEFINITE);
        timer.play();

        otpContainer.getChildren().addAll(otpPrompt, timerLabel, otpField, verifyBtn, resendBtn);

        content.getChildren().addAll(navBar, logo, otpContainer);

        root.getChildren().addAll(bg, overlay, content);
        return new Scene(root, 1300, 800);
    }

    // 4. Shopkeeper Sign Up/Login Page
    private Scene buildShopkeeperSignupScene() {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: linear-gradient(to bottom right, #5db8f0, #b2e0fc);");

        // Top bar with back/forward navigation only
        HBox navBar = new HBox(10);
        navBar.setAlignment(Pos.TOP_LEFT);
        navBar.setPadding(new Insets(20));
        
        Button backBtn = expensiveNavBtn("←");
        backBtn.setOnAction(e -> primaryStage.setScene(welcomeScene));
        Button forwardBtn = expensiveNavBtn("→");
        
        navBar.getChildren().addAll(backBtn, forwardBtn);

        // Center content with logo and sign-up form
        VBox centerContent = new VBox(20);
        centerContent.setAlignment(Pos.TOP_CENTER);
        centerContent.setPadding(new Insets(20, 40, 40, 40));

        // PayNova Title only (no logo)
        VBox logoTitleBox = new VBox(10);
        logoTitleBox.setAlignment(Pos.CENTER);
        
        Label title = new Label("Sign Up to PayNova");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 32));
        title.setTextFill(Color.web("#22223b"));
        
        logoTitleBox.getChildren().addAll(title);

        // Sign-up form
        VBox formBox = new VBox(25);
        formBox.setAlignment(Pos.CENTER);
        formBox.setPadding(new Insets(40));
        formBox.setPrefWidth(500);
        formBox.setStyle(
            "-fx-background-color: rgba(255,255,255,0.95);"
            + "-fx-background-radius: 20;"
            + "-fx-effect: dropshadow(gaussian, #b0b0b0, 20, 0.4, 0, 8);"
        );

        // Username/Email field
        VBox usernameBox = new VBox(10);
        Label usernameLabel = new Label("Username or email address");
        usernameLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        usernameLabel.setTextFill(Color.web("#333"));
        
        TextField usernameField = new TextField();
        usernameField.setPromptText("Enter your username or email");
        usernameField.setFont(Font.font("Segoe UI", 16));
        usernameField.setPrefHeight(50);
        usernameField.setStyle(
            "-fx-background-color: white;"
            + "-fx-background-radius: 10;"
            + "-fx-border-color: #ddd;"
            + "-fx-border-radius: 10;"
            + "-fx-border-width: 1;"
            + "-fx-padding: 15 20;"
        ); 
        
        usernameBox.getChildren().addAll(usernameLabel, usernameField);

        // Password field with forgot password link
        VBox passwordBox = new VBox(10);
        HBox passwordHeader = new HBox();
        passwordHeader.setAlignment(Pos.CENTER_LEFT);
        HBox.setHgrow(passwordHeader, Priority.ALWAYS);
        
        Label passwordLabel = new Label("Password");
        passwordLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        passwordLabel.setTextFill(Color.web("#333"));
        
        Hyperlink forgotPasswordLink = new Hyperlink("Forget password?");
        forgotPasswordLink.setFont(Font.font("Segoe UI", 14));
        forgotPasswordLink.setStyle("-fx-text-fill: #1976d2;");
        forgotPasswordLink.setOnAction(e -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Forgot Password");
            alert.setHeaderText("Password Recovery");
            alert.setContentText("A password reset link will be sent to your email address.");
            alert.showAndWait();
        });
        
        passwordHeader.getChildren().addAll(passwordLabel, forgotPasswordLink);
        HBox.setHgrow(forgotPasswordLink, Priority.ALWAYS);
        passwordHeader.setAlignment(Pos.CENTER_LEFT);
        
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Enter your password");
        passwordField.setFont(Font.font("Segoe UI", 16));
        passwordField.setPrefHeight(50);
        passwordField.setStyle(
            "-fx-background-color: white;"
            + "-fx-background-radius: 10;"
            + "-fx-border-color: #ddd;"
            + "-fx-border-radius: 10;"
            + "-fx-border-width: 1;"
            + "-fx-padding: 15 20;"
        );
        
        passwordBox.getChildren().addAll(passwordHeader, passwordField);

        // Sign Up button
        FirebaseController auth = new FirebaseController();
        Button signUpBtn = new Button("Sign Up");
        Label resultLabel = new Label();
        signUpBtn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
        signUpBtn.setPrefWidth(400);
        signUpBtn.setPrefHeight(55);
        signUpBtn.setStyle(
            "-fx-background-color: #4CAF50;"
            + "-fx-text-fill: white;"
            + "-fx-background-radius: 10;"
            + "-fx-effect: dropshadow(gaussian, #b0b0b0, 10, 0.3, 0, 3);"
        );
        signUpBtn.setOnAction(e -> {
            String username = usernameField.getText();
            
            String password = passwordField.getText();
            boolean success =  auth.createUserWithAuth(username, password);
            System.out.println("succes "+success);
            resultLabel.setText(success? "Login Successfully": "Login Failed");

            if (username.isEmpty() || password.isEmpty()) {
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("Warning");
                alert.setHeaderText("Missing Information");
                alert.setContentText("Please fill in both username/email and password fields.");
                alert.showAndWait();
            } else if (password.length() < 6) {
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("Weak Password");
                alert.setHeaderText("Password Too Short");
                alert.setContentText("Password must be at least 6 characters long.");
                alert.showAndWait();
            } else if (!isValidEmail(username)) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Invalid Email");
                alert.setHeaderText("Incorrect Email Format");
                alert.setContentText("Please enter a valid email address (e.g., user@example.com).");
                alert.showAndWait();
            } else {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Success");
                alert.setHeaderText("Account Created");
                alert.setContentText("Welcome to PayNova! Your shopkeeper account has been created successfully.");
                alert.showAndWait();
                // Navigate to shopkeeper dashboard
                primaryStage.setScene(shopkeeperDashboardScene);
            }
        });

        // Google Sign In button
        Button googleSignInBtn = new Button("Sign in with Google");
        googleSignInBtn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        googleSignInBtn.setPrefWidth(400);
        googleSignInBtn.setPrefHeight(50);
        googleSignInBtn.setStyle(
            "-fx-background-color: white;"
            + "-fx-text-fill: #333;"
            + "-fx-background-radius: 10;"
            + "-fx-border-color: #ddd;"
            + "-fx-border-radius: 10;"
            + "-fx-border-width: 1;"
            + "-fx-effect: dropshadow(gaussian, #b0b0b0, 6, 0.2, 0, 2);"
        );
        googleSignInBtn.setOnAction(e -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Google Sign In");
            alert.setHeaderText("Google Authentication");
            alert.setContentText("This would open Google OAuth for authentication.");
            alert.showAndWait();
        });

        // Don't have account link
        HBox accountLinkBox = new HBox(5);
        accountLinkBox.setAlignment(Pos.CENTER);
        Label noAccountLabel = new Label("Don't have an account?");
        noAccountLabel.setFont(Font.font("Segoe UI", 16));
        noAccountLabel.setTextFill(Color.web("#666"));
        
        Hyperlink signUpLink = new Hyperlink("sign up");
        signUpLink.setFont(Font.font("Segoe UI", 16));
        signUpLink.setStyle("-fx-text-fill: #1976d2;");
        signUpLink.setOnAction(e -> {
            // This could toggle between sign up and sign in modes
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Sign Up");
            alert.setHeaderText("Create New Account");
            alert.setContentText("You are already on the sign up page!");
            alert.showAndWait();
        });
        
        accountLinkBox.getChildren().addAll(noAccountLabel, signUpLink);

        formBox.getChildren().addAll(usernameBox, passwordBox, signUpBtn, googleSignInBtn, accountLinkBox);
        centerContent.getChildren().addAll(logoTitleBox, formBox);

        root.setTop(navBar);
        root.setCenter(centerContent);
        return new Scene(root, 1300, 800);
    }

    // 5. Customer Dashboard Page (Khatabook style)
    private Scene buildDashboardScene(String name, String address, String contact) {
        StackPane root = new StackPane();

        // Background image - use assets/image.png as fallback
        ImageView bg = loadImage("/assets/background.jpg", 1200, 800);
        // Add a semi-transparent overlay to make text more readable
        Rectangle overlay = new Rectangle(1500, 800);
        overlay.setFill(Color.rgb(255, 255, 255, 0.2)); // Lighter overlay for dashboard

        BorderPane main = new BorderPane();
        main.setStyle("-fx-background-color: transparent;");

        VBox content = new VBox(20);
        content.setAlignment(Pos.TOP_CENTER);
        content.setPadding(new Insets(20));

        // Navigation
        HBox navBar = new HBox(10);
        navBar.setAlignment(Pos.TOP_LEFT);
        Button backBtn = expensiveNavBtn("←");
        Button forwardBtn = expensiveNavBtn("→");
        backBtn.setOnAction(e -> primaryStage.setScene(otpScene));
        navBar.getChildren().addAll(backBtn, forwardBtn);

        // Payment Method Button (top-right)
        Button paymentMethodBtn = new Button("Payment Method");
        paymentMethodBtn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
        paymentMethodBtn.setStyle("-fx-background-color: #1976d2; -fx-text-fill: white; -fx-background-radius: 10; -fx-effect: dropshadow(gaussian, #b0b0b0, 8, 0.2, 0, 2);");
        paymentMethodBtn.setPrefWidth(180);
        paymentMethodBtn.setPrefHeight(45);
        paymentMethodBtn.setOnAction(e -> primaryStage.setScene(paymentMethodScene));

        HBox topBar = new HBox();
        topBar.setAlignment(Pos.TOP_RIGHT);
        topBar.setPadding(new Insets(10, 30, 0, 0));
        topBar.getChildren().add(paymentMethodBtn);

        // Payment Method Button (bottom center)
        // Button paymentMethodBtnBottom = new Button("Payment Method");
        // paymentMethodBtnBottom.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
        // paymentMethodBtnBottom.setStyle("-fx-background-color: #1976d2; -fx-text-fill: white; -fx-background-radius: 10; -fx-effect: dropshadow(gaussian, #b0b0b0, 8, 0.2, 0, 2);");
        // paymentMethodBtnBottom.setPrefWidth(220);
        // paymentMethodBtnBottom.setPrefHeight(50);
        // paymentMethodBtnBottom.setOnAction(e -> primaryStage.setScene(paymentMethodScene));
        // HBox bottomBar = new HBox(paymentMethodBtnBottom);
        // bottomBar.setAlignment(Pos.CENTER);
        // bottomBar.setPadding(new Insets(0, 0, 30, 0));


        VBox customerCard = new VBox(10);
        customerCard.setAlignment(Pos.TOP_LEFT);
        customerCard.setPadding(new Insets(25));
        customerCard.setPrefWidth(300);
        customerCard.setStyle(
            "-fx-background-color: rgba(255,255,255,0.9);"
            + "-fx-background-radius: 20;"
            + "-fx-effect: dropshadow(gaussian, #b0b0b0, 16, 0.2, 0, 4);"
        );

        Label nameLabel = new Label("Name: " + name);
        nameLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 22));
        nameLabel.setTextFill(Color.web("#22223b"));

        Label addressLabel = new Label("Address: " + address);
        addressLabel.setFont(Font.font("Segoe UI", 18));
        addressLabel.setTextFill(Color.web("#22223b"));

        Label contactLabel = new Label("Contact: " + contact);
        contactLabel.setFont(Font.font("Segoe UI", 18));
        contactLabel.setTextFill(Color.web("#22223b"));

        customerCard.getChildren().addAll(nameLabel, addressLabel, contactLabel);

        
        VBox filterCard = new VBox(15);
        filterCard.setAlignment(Pos.TOP_LEFT);
        filterCard.setPadding(new Insets(25));
        filterCard.setPrefWidth(300);
        filterCard.setStyle(
            "-fx-background-color: rgba(255,255,255,0.9);"
            + "-fx-background-radius: 20;"
            + "-fx-effect: dropshadow(gaussian, #b0b0b0, 16, 0.2, 0, 4);"
        );

        Label filterTitle = new Label("Filter Payments");
        filterTitle.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));
        filterTitle.setTextFill(Color.web("#e53935"));

        HBox yearRow = new HBox(10);
        yearRow.setAlignment(Pos.CENTER_LEFT);
        Label yearLabel = new Label("Year:");
        yearLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        ComboBox<String> yearCombo = new ComboBox<>();
        yearCombo.getItems().addAll("2024", "2023", "2022", "2021");
        yearCombo.setValue("2024");
        yearCombo.setPrefWidth(100);
        yearRow.getChildren().addAll(yearLabel, yearCombo);

        HBox monthRow = new HBox(10);
        monthRow.setAlignment(Pos.CENTER_LEFT);
        Label monthLabel = new Label("Month:");
        monthLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        ComboBox<String> monthCombo = new ComboBox<>();
        monthCombo.getItems().addAll("January", "February", "March", "April", "May", "June", 
                                   "July", "August", "September", "October", "November", "December");
        monthCombo.setValue("June");
        monthCombo.setPrefWidth(120);
        monthRow.getChildren().addAll(monthLabel, monthCombo);

        Button filterBtn = new Button("Check Payments");
        filterBtn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        filterBtn.setStyle("-fx-background-color: #e53935; -fx-text-fill: white; -fx-background-radius: 10;");
        filterBtn.setPrefWidth(150);
        filterBtn.setOnAction(e -> {
            String selectedYear = yearCombo.getValue();
            String selectedMonth = monthCombo.getValue();
            updateTotalDue(selectedYear, selectedMonth);
            showPaymentDetails(selectedYear, selectedMonth);
        });

        filterCard.getChildren().addAll(filterTitle, yearRow, monthRow, filterBtn);

      
        VBox dueCard = new VBox(15);
        dueCard.setAlignment(Pos.TOP_LEFT);
        dueCard.setPadding(new Insets(25));
        dueCard.setPrefWidth(400);
        dueCard.setStyle(
            "-fx-background-color: rgba(255,255,255,0.9);"
            + "-fx-background-radius: 20;"
            + "-fx-effect: dropshadow(gaussian, #b0b0b0, 16, 0.2, 0, 4);"
        );

        Label dueTitle = new Label("Payment Due");
        dueTitle.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));
        dueTitle.setTextFill(Color.web("#e53935"));

        
        Label totalDueLabel = new Label("Total Due: ₹1,650");
        totalDueLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
        totalDueLabel.setTextFill(Color.web("#e53935"));

        TableView<PaymentDue> dueTable = new TableView<>();
        dueTable.setPrefHeight(150);
        dueTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        TableColumn<PaymentDue, String> dateCol = new TableColumn<>("Date");
        dateCol.setCellValueFactory(data -> data.getValue().dateProperty());

        TableColumn<PaymentDue, String> descCol = new TableColumn<>("Description");
        descCol.setCellValueFactory(data -> data.getValue().descProperty());

        TableColumn<PaymentDue, String> amountCol = new TableColumn<>("Amount");
        amountCol.setCellValueFactory(data -> data.getValue().amountProperty());

        dueTable.getColumns().addAll(dateCol, descCol, amountCol);
        
        dueTable.getItems().addAll(
            new PaymentDue("2024-06-01", "Groceries", "₹1,200"),
            new PaymentDue("2024-06-05", "Snacks", "₹300"),
            new PaymentDue("2024-06-10", "Stationery", "₹150"),
            new PaymentDue("2024-06-15", "Milk & Bread", "₹200"),
            new PaymentDue("2024-06-20", "Vegetables", "₹450"),
            new PaymentDue("2024-06-25", "Fruits", "₹350")
        );

        dueCard.getChildren().addAll(dueTitle, totalDueLabel, dueTable);

        
        VBox receivedCard = new VBox(15);
        receivedCard.setAlignment(Pos.TOP_LEFT);
        receivedCard.setPadding(new Insets(25));
        receivedCard.setPrefWidth(400);
        receivedCard.setStyle(
            "-fx-background-color: rgba(255,255,255,0.9);"
            + "-fx-background-radius: 20;"
            + "-fx-effect: dropshadow(gaussian, #b0b0b0, 16, 0.2, 0, 4);"
        );

        Label receivedTitle = new Label("Received Payments");
        receivedTitle.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));
        receivedTitle.setTextFill(Color.web("#4CAF50"));

        TableView<ReceivedPayment> receivedTable = new TableView<>();
        receivedTable.setPrefHeight(150);
        receivedTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        TableColumn<ReceivedPayment, String> recDateCol = new TableColumn<>("Date");
        recDateCol.setCellValueFactory(data -> data.getValue().dateProperty());

        TableColumn<ReceivedPayment, String> recDescCol = new TableColumn<>("Description");
        recDescCol.setCellValueFactory(data -> data.getValue().descProperty());

        TableColumn<ReceivedPayment, String> recAmountCol = new TableColumn<>("Amount");
        recAmountCol.setCellValueFactory(data -> data.getValue().amountProperty());

        receivedTable.getColumns().addAll(recDateCol, recDescCol, recAmountCol);

        receivedTable.getItems().addAll(
            new ReceivedPayment("2024-05-15", "Rice & Dal", "₹800"),
            new ReceivedPayment("2024-05-20", "Vegetables", "₹450"),
            new ReceivedPayment("2024-05-25", "Fruits", "₹300"),
            new ReceivedPayment("2024-05-30", "Milk & Bread", "₹200"),
            new ReceivedPayment("2024-06-05", "Groceries", "₹1,200"),
            new ReceivedPayment("2024-06-10", "Snacks", "₹300"),
            new ReceivedPayment("2024-06-15", "Stationery", "₹150"),
            new ReceivedPayment("2024-06-20", "Household Items", "₹500"),
            new ReceivedPayment("2024-06-25", "Beverages", "₹250"),
            new ReceivedPayment("2024-06-30", "Personal Care", "₹400")
        );

       
        VBox totalCard = new VBox(15);
        totalCard.setAlignment(Pos.TOP_LEFT);
        totalCard.setPadding(new Insets(25));
        totalCard.setPrefWidth(300);
        totalCard.setStyle(
            "-fx-background-color: rgba(76,175,80,0.9);"
            + "-fx-background-radius: 20;"
            + "-fx-effect: dropshadow(gaussian, #b0b0b0, 16, 0.2, 0, 4);"
        );

        Label totalTitle = new Label("Total Amount");
        totalTitle.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));
        totalTitle.setTextFill(Color.WHITE);

        Label totalAmount = new Label("₹4,550");
        totalAmount.setFont(Font.font("Segoe UI", FontWeight.EXTRA_BOLD, 32));
        totalAmount.setTextFill(Color.WHITE);

        Label totalLabel = new Label("Total Received This Month");
        totalLabel.setFont(Font.font("Segoe UI", 14));
        totalLabel.setTextFill(Color.WHITE);

        totalCard.getChildren().addAll(totalTitle, totalAmount, totalLabel);

        receivedCard.getChildren().addAll(receivedTitle, receivedTable);

        
        HBox topRow = new HBox(20);
        topRow.setAlignment(Pos.CENTER);
        topRow.getChildren().addAll(customerCard, filterCard);

        HBox bottomRow = new HBox(20);
        bottomRow.setAlignment(Pos.CENTER);
        bottomRow.getChildren().addAll(dueCard, receivedCard, totalCard);

        content.getChildren().addAll(topRow, bottomRow);

        main.setTop(navBar);
        main.setCenter(content);
        // main.setBottom(bottomBar); // Add the bottom button to the dashboard

        // Add the payment method button to the right corner (overlay)
        root.getChildren().addAll(bg, overlay, main, topBar);
        StackPane.setAlignment(topBar, Pos.TOP_RIGHT);
        return new Scene(root, 1300, 800);
    }

    // 6. Shopkeeper Dashboard Page (Newly added)
    private Scene buildShopkeeperDashboardScene() {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: linear-gradient(to bottom right, #5db8f0, #b2e0fc);");

        // Top bar with back/forward navigation only
        HBox navBar = new HBox(10);
        navBar.setAlignment(Pos.TOP_LEFT);
        navBar.setPadding(new Insets(20));
        
        Button backBtn = expensiveNavBtn("←");
        backBtn.setOnAction(e -> primaryStage.setScene(welcomeScene));
        Button forwardBtn = expensiveNavBtn("→");
        
        navBar.getChildren().addAll(backBtn, forwardBtn);

        // Center content with logo and sign-up form
        VBox centerContent = new VBox(20);
        centerContent.setAlignment(Pos.TOP_CENTER);
        centerContent.setPadding(new Insets(20, 40, 40, 40));

        // PayNova Title only (no logo)
        VBox logoTitleBox = new VBox(10);
        logoTitleBox.setAlignment(Pos.CENTER);
        
        Label title = new Label("Shopkeeper Dashboard");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 32));
        title.setTextFill(Color.web("#22223b"));
        
        logoTitleBox.getChildren().addAll(title);

        // Dashboard content (placeholder)
        VBox dashboardContent = new VBox(20);
        dashboardContent.setAlignment(Pos.TOP_CENTER);
        dashboardContent.setPadding(new Insets(20));
        dashboardContent.setStyle("-fx-background-color: rgba(255,255,255,0.9); -fx-background-radius: 20; -fx-effect: dropshadow(gaussian, #b0b0b0, 15, 0.3, 0, 5);");

        Label welcomeMessage = new Label("Welcome to your Shopkeeper Dashboard!");
        welcomeMessage.setFont(Font.font("Segoe UI", FontWeight.BOLD, 24));
        welcomeMessage.setTextFill(Color.web("#22223b"));

        // Remove old shop name, add new shop name
        Label shopName = new Label("Shop Name: Daily Deals Store");
        shopName.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));
        shopName.setTextFill(Color.web("#22223b"));

        Label shopAddress = new Label("Shop Address: Pune, MH");
        shopAddress.setFont(Font.font("Segoe UI", 18));
        shopAddress.setTextFill(Color.web("#22223b"));

        Label shopContact = new Label("Shop Contact: 9876543210");
        shopContact.setFont(Font.font("Segoe UI", 18));
        shopContact.setTextFill(Color.web("#22223b"));

        Label shopEmail = new Label("Shop Email: info@devyani.com");
        shopEmail.setFont(Font.font("Segoe UI", 16));
        shopEmail.setTextFill(Color.web("#333"));

        // View List button
        Button viewListBtn = new Button("View List");
        viewListBtn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
        viewListBtn.setStyle("-fx-background-color: #1976d2; -fx-text-fill: white; -fx-background-radius: 10;");
        viewListBtn.setPrefWidth(180);
        viewListBtn.setOnAction(e -> {
            try {
                com.devyani.Home.PaymentDashboard paymentDashboard = new com.devyani.Home.PaymentDashboard();
                paymentDashboard.start(primaryStage);
            } catch (Exception ex) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText("Could not open PaymentDashboard");
                alert.setContentText(ex.getMessage());
                alert.showAndWait();
            }
        });

        // Transaction History button
        Button transactionHistoryBtn = new Button("Transaction History");
        transactionHistoryBtn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
        transactionHistoryBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-background-radius: 10;");
        transactionHistoryBtn.setPrefWidth(220);
        transactionHistoryBtn.setOnAction(e -> {
            try {
                com.devyani.Home.TransactionHistoryPage thp = new com.devyani.Home.TransactionHistoryPage();
                thp.show(primaryStage); // Use show instead of start, assuming show(Stage) is defined
            } catch (Exception ex) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText("Could not open TransactionHistoryPage");
                alert.setContentText(ex.getMessage());
                alert.showAndWait();
            }
        });

        dashboardContent.getChildren().addAll(welcomeMessage, shopName, shopAddress, shopContact, shopEmail, viewListBtn, transactionHistoryBtn);

        // Add more dashboard content here as needed

        centerContent.getChildren().addAll(logoTitleBox, dashboardContent);

        root.setTop(navBar);
        root.setCenter(centerContent);
        return new Scene(root, 1500, 800);
    }

    
    public static class PaymentDue {
        private final SimpleStringProperty date;
        private final SimpleStringProperty desc;
        private final SimpleStringProperty amount;
        public PaymentDue(String date, String desc, String amount) {
            this.date = new SimpleStringProperty(date);
            this.desc = new SimpleStringProperty(desc);
            this.amount = new SimpleStringProperty(amount);
        }
        public SimpleStringProperty dateProperty() { return date; }
        public SimpleStringProperty descProperty() { return desc; }
        public SimpleStringProperty amountProperty() { return amount; }
    }

   
    public static class ReceivedPayment {
        private final SimpleStringProperty date;
        private final SimpleStringProperty desc;
        private final SimpleStringProperty amount;
        public ReceivedPayment(String date, String desc, String amount) {
            this.date = new SimpleStringProperty(date);
            this.desc = new SimpleStringProperty(desc);
            this.amount = new SimpleStringProperty(amount);
        }
        public SimpleStringProperty dateProperty() { return date; }
        public SimpleStringProperty descProperty() { return desc; }
        public SimpleStringProperty amountProperty() { return amount; }
    }

    
    private Button expensiveNavBtn(String text) {
        Button btn = new Button(text);
        btn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 26));
        btn.setStyle(
            "-fx-background-color: rgba(255,255,255,0.7);"
            + "-fx-text-fill: #3d0066;"
            + "-fx-background-radius: 16;"
            + "-fx-border-color: #eee;"
            + "-fx-border-radius: 16;"
            + "-fx-effect: dropshadow(gaussian, #b0b0b0, 8, 0.2, 0, 2);"
        );
        btn.setPrefSize(60, 60);
        btn.setOnMouseEntered(e -> btn.setStyle(
            "-fx-background-color: #e3f2fd;"
            + "-fx-text-fill: #3d0066;"
            + "-fx-background-radius: 16;"
            + "-fx-border-color: #eee;"
            + "-fx-border-radius: 16;"
            + "-fx-effect: dropshadow(gaussian, #b0b0b0, 12, 0.3, 0, 4);"
        ));
        btn.setOnMouseExited(e -> btn.setStyle(
            "-fx-background-color: rgba(255,255,255,0.7);"
            + "-fx-text-fill: #3d0066;"
            + "-fx-background-radius: 16;"
            + "-fx-border-color: #eee;"
            + "-fx-border-radius: 16;"
            + "-fx-effect: dropshadow(gaussian, #b0b0b0, 8, 0.2, 0, 2);"
        ));
        return btn;
    }

    
    private void showPaymentDetails(String year, String month) {
        Stage paymentStage = new Stage();
        paymentStage.setTitle("Payment Details - " + month + " " + year);
        
        VBox root = new VBox(20);
        root.setAlignment(Pos.TOP_CENTER);
        root.setPadding(new Insets(30));
        root.setStyle("-fx-background-color: linear-gradient(to bottom right, #f8fafc, #b2e0fc);");

        Label title = new Label("Payment Details for " + month + " " + year);
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 24));
        title.setTextFill(Color.web("#22223b"));

      
        VBox customerToShopkeeper = new VBox(15);
        customerToShopkeeper.setAlignment(Pos.TOP_LEFT);
        customerToShopkeeper.setPadding(new Insets(20));
        customerToShopkeeper.setStyle(
            "-fx-background-color: rgba(255,255,255,0.9);"
            + "-fx-background-radius: 15;"
            + "-fx-effect: dropshadow(gaussian, #b0b0b0, 10, 0.2, 0, 2);"
        );

        Label customerTitle = new Label("Payments from You to Shopkeeper");
        customerTitle.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
        customerTitle.setTextFill(Color.web("#e53935"));

        TableView<PaymentDetail> customerTable = new TableView<>();
        customerTable.setPrefHeight(200);
        customerTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        TableColumn<PaymentDetail, String> cDateCol = new TableColumn<>("Date");
        cDateCol.setCellValueFactory(data -> data.getValue().dateProperty());

        TableColumn<PaymentDetail, String> cDescCol = new TableColumn<>("Description");
        cDescCol.setCellValueFactory(data -> data.getValue().descProperty());

        TableColumn<PaymentDetail, String> cAmountCol = new TableColumn<>("Amount");
        cAmountCol.setCellValueFactory(data -> data.getValue().amountProperty());

        customerTable.getColumns().addAll(cDateCol, cDescCol, cAmountCol);
        
        customerTable.getItems().addAll(
            new PaymentDetail("2024-06-01", "Rice & Dal", "₹800"),
            new PaymentDetail("2024-06-05", "Vegetables", "₹450"),
            new PaymentDetail("2024-06-10", "Fruits", "₹300"),
            new PaymentDetail("2024-06-15", "Milk & Bread", "₹200"),
            new PaymentDetail("2024-06-20", "Groceries", "₹1,200"),
            new PaymentDetail("2024-06-25", "Snacks", "₹300"),
            new PaymentDetail("2024-06-30", "Stationery", "₹150"),
            new PaymentDetail("2024-07-01", "Household Items", "₹500"),
            new PaymentDetail("2024-07-05", "Beverages", "₹250"),
            new PaymentDetail("2024-07-10", "Personal Care", "₹400")
        );

        Label customerTotal = new Label("Total Paid: ₹4,550");
        customerTotal.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        customerTotal.setTextFill(Color.web("#e53935"));

        customerToShopkeeper.getChildren().addAll(customerTitle, customerTable, customerTotal);

        
        VBox shopkeeperToCustomer = new VBox(15);
        shopkeeperToCustomer.setAlignment(Pos.TOP_LEFT);
        shopkeeperToCustomer.setPadding(new Insets(20));
        shopkeeperToCustomer.setStyle(
            "-fx-background-color: rgba(255,255,255,0.9);"
            + "-fx-background-radius: 15;"
            + "-fx-effect: dropshadow(gaussian, #b0b0b0, 10, 0.2, 0, 2);"
        );

        Label shopkeeperTitle = new Label("Payments from Shopkeeper to You");
        shopkeeperTitle.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
        shopkeeperTitle.setTextFill(Color.web("#4CAF50"));

        TableView<PaymentDetail> shopkeeperTable = new TableView<>();
        shopkeeperTable.setPrefHeight(200);
        shopkeeperTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        TableColumn<PaymentDetail, String> sDateCol = new TableColumn<>("Date");
        sDateCol.setCellValueFactory(data -> data.getValue().dateProperty());

        TableColumn<PaymentDetail, String> sDescCol = new TableColumn<>("Description");
        sDescCol.setCellValueFactory(data -> data.getValue().descProperty());

        TableColumn<PaymentDetail, String> sAmountCol = new TableColumn<>("Amount");
        sAmountCol.setCellValueFactory(data -> data.getValue().amountProperty());

        shopkeeperTable.getColumns().addAll(sDateCol, sDescCol, sAmountCol);
        
        shopkeeperTable.getItems().addAll(
            new PaymentDetail("2024-06-02", "Refund - Damaged Items", "₹100"),
            new PaymentDetail("2024-06-08", "Discount - Loyalty", "₹50"),
            new PaymentDetail("2024-06-12", "Cashback", "₹25"),
            new PaymentDetail("2024-06-18", "Festival Discount", "₹200"),
            new PaymentDetail("2024-06-22", "Referral Bonus", "₹150"),
            new PaymentDetail("2024-06-28", "Seasonal Offer", "₹75"),
            new PaymentDetail("2024-07-02", "Bulk Purchase Discount", "₹300"),
            new PaymentDetail("2024-07-08", "Customer Appreciation", "₹100"),
            new PaymentDetail("2024-07-12", "Weekend Special", "₹125"),
            new PaymentDetail("2024-07-15", "Early Payment Bonus", "₹80")
        );

        Label shopkeeperTotal = new Label("Total Received: ₹1,205");
        shopkeeperTotal.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        shopkeeperTotal.setTextFill(Color.web("#4CAF50"));

        shopkeeperToCustomer.getChildren().addAll(shopkeeperTitle, shopkeeperTable, shopkeeperTotal);

        // Summary
        VBox summary = new VBox(10);
        summary.setAlignment(Pos.CENTER);
        summary.setPadding(new Insets(20));
        summary.setStyle(
            "-fx-background-color: rgba(76,175,80,0.9);"
            + "-fx-background-radius: 15;"
            + "-fx-effect: dropshadow(gaussian, #b0b0b0, 10, 0.2, 0, 2);"
        );

        Label summaryTitle = new Label("Payment Summary");
        summaryTitle.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));
        summaryTitle.setTextFill(Color.WHITE);

        Label totalPaid = new Label("Total Paid: ₹4,550");
        totalPaid.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        totalPaid.setTextFill(Color.WHITE);

        Label totalReceived = new Label("Total Received: ₹1,205");
        totalReceived.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        totalReceived.setTextFill(Color.WHITE);

        Label netAmount = new Label("Net Amount: ₹3,345 (You owe)");
        netAmount.setFont(Font.font("Segoe UI", FontWeight.EXTRA_BOLD, 18));
        netAmount.setTextFill(Color.WHITE);

        Label transactionCount = new Label("Total Transactions: 20");
        transactionCount.setFont(Font.font("Segoe UI", 14));
        transactionCount.setTextFill(Color.WHITE);

        summary.getChildren().addAll(summaryTitle, totalPaid, totalReceived, netAmount, transactionCount);

        // Close button
        Button closeBtn = new Button("Close");
        closeBtn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        closeBtn.setStyle("-fx-background-color: #e53935; -fx-text-fill: white; -fx-background-radius: 10;");
        closeBtn.setPrefWidth(120);
        closeBtn.setOnAction(e -> paymentStage.close());

        root.getChildren().addAll(title, customerToShopkeeper, shopkeeperToCustomer, summary, closeBtn);

        Scene scene = new Scene(root, 1500, 800);
        paymentStage.setScene(scene);
        paymentStage.show();
    }

    // PaymentDetail class for detailed payment tables
    public static class PaymentDetail {
        private final SimpleStringProperty date;
        private final SimpleStringProperty desc;
        private final SimpleStringProperty amount;
        public PaymentDetail(String date, String desc, String amount) {
            this.date = new SimpleStringProperty(date);
            this.desc = new SimpleStringProperty(desc);
            this.amount = new SimpleStringProperty(amount);
        }
        public SimpleStringProperty dateProperty() { return date; }
        public SimpleStringProperty descProperty() { return desc; }
        public SimpleStringProperty amountProperty() { return amount; }
    }

    // Method to update total due amount based on selected year and month
    private void updateTotalDue(String year, String month) {
    
        double totalDue = 0.0;
        
        switch (month) {
            case "January":
                totalDue = 1200.0;
                break;
            case "February":
                totalDue = 950.0;
                break;
            case "March":
                totalDue = 1100.0;
                break;
            case "April":
                totalDue = 1300.0;
                break;
            case "May":
                totalDue = 1450.0;
                break;
            case "June":
                totalDue = 1650.0;
                break;
            case "July":
                totalDue = 1400.0;
                break;
            case "August":
                totalDue = 1250.0;
                break;
            case "September":
                totalDue = 1350.0;
                break;
            case "October":
                totalDue = 1500.0;
                break;
            case "November":
                totalDue = 1600.0;
                break;
            case "December":
                totalDue = 1800.0;
                break;
        }
        
        // Show updated total in an alert
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Total Due Updated");
        alert.setHeaderText("Payment Summary for " + month + " " + year);
        alert.setContentText("Total Due Amount: ₹" + String.format("%.0f", totalDue));
        alert.showAndWait();
    }

    // Helper method to validate email format
    private boolean isValidEmail(String email) {
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
        return email.matches(emailRegex);
    }

    // 7. Payment Method Scene
    private Scene buildPaymentMethodScene() {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: linear-gradient(to bottom right, #f8fafc, #b2e0fc);");

        // Top bar with back button
        HBox navBar = new HBox(10);
        navBar.setAlignment(Pos.TOP_LEFT);
        navBar.setPadding(new Insets(20));
        Button backBtn = expensiveNavBtn("←");
        backBtn.setOnAction(e -> primaryStage.setScene(dashboardScene));
        navBar.getChildren().add(backBtn);

        VBox centerContent = new VBox(30);
        centerContent.setAlignment(Pos.TOP_CENTER);
        centerContent.setPadding(new Insets(40, 40, 40, 40));

        Label title = new Label("Select Payment Method");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 32));
        title.setTextFill(Color.web("#22223b"));

        // Payment method buttons
        HBox paymentOptions = new HBox(30);
        paymentOptions.setAlignment(Pos.CENTER);

        Button phonePeBtn = new Button("PhonePe");
        phonePeBtn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));
        phonePeBtn.setStyle("-fx-background-color: #5b2d91; -fx-text-fill: white; -fx-background-radius: 12;");
        phonePeBtn.setPrefSize(180, 60);
        phonePeBtn.setOnAction(e -> primaryStage.setScene(phonePeScene));

        Button gpayBtn = new Button("GPay");
        gpayBtn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));
        gpayBtn.setStyle("-fx-background-color: #4285f4; -fx-text-fill: white; -fx-background-radius: 12;");
        gpayBtn.setPrefSize(180, 60);
        gpayBtn.setOnAction(e -> primaryStage.setScene(gpayScene));

        Button cardBtn = new Button("Card");
        cardBtn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));
        cardBtn.setStyle("-fx-background-color: #009688; -fx-text-fill: white; -fx-background-radius: 12;");
        cardBtn.setPrefSize(180, 60);
        cardBtn.setOnAction(e -> primaryStage.setScene(cardScene));

        Button cashBtn = new Button("Cash");
        cashBtn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));
        cashBtn.setStyle("-fx-background-color: #ff9800; -fx-text-fill: white; -fx-background-radius: 12;");
        cashBtn.setPrefSize(180, 60);
        cashBtn.setOnAction(e -> primaryStage.setScene(cashScene));

        Button upiBtn = new Button("UPI");
        upiBtn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));
        upiBtn.setStyle("-fx-background-color: #43a047; -fx-text-fill: white; -fx-background-radius: 12;");
        upiBtn.setPrefSize(180, 60);
        upiBtn.setOnAction(e -> primaryStage.setScene(upiScene));

        // Add more payment methods as needed
        paymentOptions.getChildren().addAll(phonePeBtn, gpayBtn, cardBtn, cashBtn, upiBtn);

        // Info label
        Label info = new Label("Choose your preferred payment method to proceed with the transaction.");
        info.setFont(Font.font("Segoe UI", 18));
        info.setTextFill(Color.web("#666"));

        centerContent.getChildren().addAll(title, paymentOptions, info);

        root.setTop(navBar);
        root.setCenter(centerContent);
        return new Scene(root, 1500, 800);
    }

    // Generic Payment Method Detail Scene
    private Scene buildPaymentDetailScene(String methodName) {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: linear-gradient(to bottom right, #f8fafc, #b2e0fc);");

        // Top bar with back button
        HBox navBar = new HBox(10);
        navBar.setAlignment(Pos.TOP_LEFT);
        navBar.setPadding(new Insets(20));
        Button backBtn = expensiveNavBtn("←");
        backBtn.setOnAction(e -> primaryStage.setScene(paymentMethodScene));
        navBar.getChildren().add(backBtn);

        VBox centerContent = new VBox(30);
        centerContent.setAlignment(Pos.TOP_CENTER);
        centerContent.setPadding(new Insets(40, 40, 40, 40));

        Label title = new Label(methodName + " Payment");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 32));
        title.setTextFill(Color.web("#22223b"));
        centerContent.getChildren().add(title);

        // Transaction History Button
        Button historyBtn = new Button("See Transaction History");
        historyBtn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        historyBtn.setStyle("-fx-background-color: #1976d2; -fx-text-fill: white; -fx-background-radius: 10;");
        historyBtn.setOnAction(e -> showPaymentDetails("2024", "June")); // Example: show June 2024

        // Thank You navigation
        Runnable goToThankYou = () -> {
            try {
                com.devyani.Home.Thankyou thankyou = new com.devyani.Home.Thankyou();
                thankyou.start(primaryStage);
            } catch (Exception ex) {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Thank You");
                alert.setHeaderText("Payment Successful");
                alert.setContentText("Thank you for your payment!");
                alert.showAndWait();
            }
        };

        if (methodName.equals("PhonePe") || methodName.equals("GPay")) {
            // PhonePe and GPay UI (no logo, person field above buttons)
            HBox personBox = new HBox(10);
            personBox.setAlignment(Pos.CENTER);
            Label personLabel = new Label("Which person you pay the payment:");
            personLabel.setFont(Font.font("Segoe UI", 18));
            TextField personField = new TextField();
            personField.setPromptText("Enter name or number");
            personField.setFont(Font.font("Segoe UI", 18));
            personField.setPrefWidth(220);
            personBox.getChildren().addAll(personLabel, personField);

            VBox options = new VBox(18);
            options.setAlignment(Pos.CENTER_LEFT);
            options.setPadding(new Insets(10, 0, 0, 0));

            Button scanQR = new Button("Scan any QR code");
            scanQR.setPrefWidth(320);
            scanQR.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
            scanQR.setStyle("-fx-background-color: #5db8f0; -fx-text-fill: white; -fx-background-radius: 10;");
            scanQR.setOnAction(e -> primaryStage.setScene(scannerScene)); // Go to scanner scene

            Button payAnyone = new Button("Pay Anyone");
            payAnyone.setPrefWidth(320);
            payAnyone.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
            payAnyone.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-background-radius: 10;");
            payAnyone.setOnAction(e -> primaryStage.setScene(contactListScene));

            Button bankTransfer = new Button("Bank Transfer");
            bankTransfer.setPrefWidth(320);
            bankTransfer.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
            bankTransfer.setStyle("-fx-background-color: #1976d2; -fx-text-fill: white; -fx-background-radius: 10;");
            bankTransfer.setOnAction(e -> primaryStage.setScene(bankTransferScene));

            options.getChildren().addAll(scanQR, payAnyone, bankTransfer);

            centerContent.getChildren().addAll(personBox, options, historyBtn);
        } else if (methodName.equals("Card")) {
            // Card Payment UI (no logo)
            VBox cardBox = new VBox(16);
            cardBox.setAlignment(Pos.CENTER);
            cardBox.setPadding(new Insets(10, 0, 0, 0));

            TextField cardNumber = new TextField();
            cardNumber.setPromptText("Card Number");
            cardNumber.setFont(Font.font("Segoe UI", 18));
            cardNumber.setPrefWidth(320);

            HBox expiryCvvBox = new HBox(10);
            TextField expiry = new TextField();
            expiry.setPromptText("MM/YY");
            expiry.setFont(Font.font("Segoe UI", 18));
            expiry.setPrefWidth(100);
            TextField cvv = new TextField();
            cvv.setPromptText("CVV");
            cvv.setFont(Font.font("Segoe UI", 18));
            cvv.setPrefWidth(80);
            expiryCvvBox.getChildren().addAll(expiry, cvv);

            TextField nameOnCard = new TextField();
            nameOnCard.setPromptText("Name on Card");
            nameOnCard.setFont(Font.font("Segoe UI", 18));
            nameOnCard.setPrefWidth(320);

            Button payBtn = new Button("Pay Now");
            payBtn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
            payBtn.setStyle("-fx-background-color: #009688; -fx-text-fill: white; -fx-background-radius: 10;");
            payBtn.setPrefWidth(180);
            payBtn.setOnAction(e -> {
                try {
                    com.devyani.Home.Thankyou thankyou = new com.devyani.Home.Thankyou();
                    thankyou.start(primaryStage);
                } catch (Exception ex) {
                    Alert alert = new Alert(Alert.AlertType.INFORMATION);
                    alert.setTitle("Thank You");
                    alert.setHeaderText("Payment Successful");
                    alert.setContentText("Thank you for your payment!");
                    alert.showAndWait();
                }
            });

            Button backBtnCard = new Button("Back");
            backBtnCard.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
            backBtnCard.setStyle("-fx-background-color: #e53935; -fx-text-fill: white; -fx-background-radius: 10;");
            backBtnCard.setPrefWidth(120);
            backBtnCard.setOnAction(e -> primaryStage.setScene(paymentMethodScene));

            cardBox.getChildren().addAll(cardNumber, expiryCvvBox, nameOnCard, payBtn, backBtnCard, historyBtn);
            centerContent.getChildren().add(cardBox);
        } else if (methodName.equals("Cash")) {
            // Cash Payment UI (no logo)
            VBox cashBox = new VBox(16);
            cashBox.setAlignment(Pos.CENTER);
            cashBox.setPadding(new Insets(10, 0, 0, 0));

            TextField amount = new TextField();
            amount.setPromptText("Amount");
            amount.setFont(Font.font("Segoe UI", 18));
            amount.setPrefWidth(220);

            TextField recipient = new TextField();
            recipient.setPromptText("Recipient Name");
            recipient.setFont(Font.font("Segoe UI", 18));
            recipient.setPrefWidth(220);

            Button confirmBtn = new Button("Done");
            confirmBtn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
            confirmBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-background-radius: 10;");
            confirmBtn.setPrefWidth(180);
            confirmBtn.setOnAction(e -> {
                try {
                    com.devyani.Home.Thankyou thankyou = new com.devyani.Home.Thankyou();
                    thankyou.start(primaryStage);
                } catch (Exception ex) {
                    Alert alert = new Alert(Alert.AlertType.INFORMATION);
                    alert.setTitle("Thank You");
                    alert.setHeaderText("Payment Successful");
                    alert.setContentText("Thank you for your payment!");
                    alert.showAndWait();
                }
            });

            Button backBtnCash = new Button("Back");
            backBtnCash.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
            backBtnCash.setStyle("-fx-background-color: #e53935; -fx-text-fill: white; -fx-background-radius: 10;");
            backBtnCash.setPrefWidth(120);
            backBtnCash.setOnAction(e -> primaryStage.setScene(paymentMethodScene));

            cashBox.getChildren().addAll(amount, recipient, confirmBtn, backBtnCash, historyBtn);
            centerContent.getChildren().add(cashBox);
        } else if (methodName.equals("UPI")) {
            // UPI Payment UI (no logo)
            VBox upiBox = new VBox(16);
            upiBox.setAlignment(Pos.CENTER);
            upiBox.setPadding(new Insets(10, 0, 0, 0));

            TextField upiId = new TextField();
            upiId.setPromptText("UPI ID");
            upiId.setFont(Font.font("Segoe UI", 18));
            upiId.setPrefWidth(220);

            TextField amount = new TextField();
            amount.setPromptText("Amount");
            amount.setFont(Font.font("Segoe UI", 18));
            amount.setPrefWidth(220);

            Button payBtn = new Button("Done");
            payBtn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
            payBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-background-radius: 10;");
            payBtn.setPrefWidth(180);
            payBtn.setOnAction(e -> {
                try {
                    com.devyani.Home.Thankyou thankyou = new com.devyani.Home.Thankyou();
                    thankyou.start(primaryStage);
                } catch (Exception ex) {
                    Alert alert = new Alert(Alert.AlertType.INFORMATION);
                    alert.setTitle("Thank You");
                    alert.setHeaderText("Payment Successful");
                    alert.setContentText("Thank you for your payment!");
                    alert.showAndWait();
                }
            });

            Button backBtnUpi = new Button("Back");
            backBtnUpi.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
            backBtnUpi.setStyle("-fx-background-color: #e53935; -fx-text-fill: white; -fx-background-radius: 10;");
            backBtnUpi.setPrefWidth(120);
            backBtnUpi.setOnAction(e -> primaryStage.setScene(paymentMethodScene));

            upiBox.getChildren().addAll(upiId, amount, payBtn, backBtnUpi, historyBtn);
            centerContent.getChildren().add(upiBox);
        } else {
            
            ImageView logo = loadLogo(180);
            logo.setPreserveRatio(true);
            centerContent.getChildren().add(0, logo);

            Label details = new Label("This is the payment page for " + methodName );
            details.setFont(Font.font("Segoe UI", 20));
            details.setTextFill(Color.web("#666"));
            details.setWrapText(true);
            details.setAlignment(Pos.CENTER);
            centerContent.getChildren().addAll(details, historyBtn);
        }

        root.setTop(navBar);
        root.setCenter(centerContent);
        return new Scene(root, 1500, 800);
    }

    // Simulated Scanner Scene
    private Scene buildScannerScene() {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: linear-gradient(to bottom right, #f8fafc, #b2e0fc);");

        // Top bar with back button
        HBox navBar = new HBox(10);
        navBar.setAlignment(Pos.TOP_LEFT);
        navBar.setPadding(new Insets(20));
        Button backBtn = expensiveNavBtn("←");
        backBtn.setOnAction(e -> primaryStage.setScene(paymentMethodScene));
        navBar.getChildren().add(backBtn);

        VBox centerContent = new VBox(30);
        centerContent.setAlignment(Pos.CENTER);
        centerContent.setPadding(new Insets(60, 40, 40, 40));

        Label title = new Label("Scan QR Code");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 32));
        title.setTextFill(Color.web("#22223b"));

        // Simulated scanner area (rectangle)
        StackPane scannerBox = new StackPane();
        scannerBox.setPrefSize(300, 300);
        Rectangle scanRect = new Rectangle(300, 300);
        scanRect.setArcWidth(30);
        scanRect.setArcHeight(30);
        scanRect.setFill(Color.rgb(220, 220, 220, 0.5));
        scanRect.setStroke(Color.web("#1976d2"));
        scanRect.setStrokeWidth(4);
        Label scanText = new Label("[Simulated QR Scanner]");
        scanText.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));
        scanText.setTextFill(Color.web("#1976d2"));
        scannerBox.getChildren().addAll(scanRect, scanText);

        // Done button
        Button doneBtn = new Button("Done");
        doneBtn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));
        doneBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-background-radius: 10;");
        doneBtn.setPrefWidth(180);
        doneBtn.setOnAction(e -> {
            try {
                com.devyani.Home.Thankyou thankyou = new com.devyani.Home.Thankyou();
                thankyou.start(primaryStage);
            } catch (Exception ex) {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Thank You");
                alert.setHeaderText("Payment Successful");
                alert.setContentText("Thank you for your payment!");
                alert.showAndWait();
            }
        });

        centerContent.getChildren().addAll(title, scannerBox, doneBtn);
        root.setTop(navBar);
        root.setCenter(centerContent);
        return new Scene(root, 1300, 800);
    }

    // Contact List Scene for 'Pay Anyone'
    private Scene buildContactListScene() {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: linear-gradient(to bottom right, #f8fafc, #b2e0fc);");

        // Top bar with back button
        HBox navBar = new HBox(10);
        navBar.setAlignment(Pos.TOP_LEFT);
        navBar.setPadding(new Insets(20));
        Button backBtn = expensiveNavBtn("←");
        backBtn.setOnAction(e -> primaryStage.setScene(paymentMethodScene));
        navBar.getChildren().add(backBtn);

        VBox centerContent = new VBox(20);
        centerContent.setAlignment(Pos.TOP_CENTER);
        centerContent.setPadding(new Insets(40, 40, 40, 40));


        //centerContent.getChildren().addAll(title, contactList, doneBtn);
        root.setTop(navBar);
        root.setCenter(centerContent);
        return new Scene(root, 1500, 800);
    }

    // Bank Transfer Scene
    private Scene buildBankTransferScene() {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: linear-gradient(to bottom right, #f8fafc, #b2e0fc);");

        // Top bar with back button
        HBox navBar = new HBox(10);
        navBar.setAlignment(Pos.TOP_LEFT);
        navBar.setPadding(new Insets(20));
        Button backBtn = expensiveNavBtn("←");
        backBtn.setOnAction(e -> primaryStage.setScene(paymentMethodScene));
        navBar.getChildren().add(backBtn);

        VBox centerContent = new VBox(20);
        centerContent.setAlignment(Pos.TOP_CENTER);
        centerContent.setPadding(new Insets(40, 40, 40, 40));

        Label title = new Label("Bank Transfer");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 28));
        title.setTextFill(Color.web("#22223b"));

        TextField accountNo = new TextField();
        accountNo.setPromptText("Account Number");
        accountNo.setFont(Font.font("Segoe UI", 18));
        accountNo.setPrefWidth(260);

        TextField ifsc = new TextField();
        ifsc.setPromptText("IFSC Code");
        ifsc.setFont(Font.font("Segoe UI", 18));
        ifsc.setPrefWidth(180);

        TextField amount = new TextField();
        amount.setPromptText("Amount");
        amount.setFont(Font.font("Segoe UI", 18));
        amount.setPrefWidth(120);

        Button doneBtn = new Button("Done");
        doneBtn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
        doneBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-background-radius: 10;");
        doneBtn.setPrefWidth(180);
        doneBtn.setOnAction(e -> {
            try {
                com.devyani.Home.Thankyou thankyou = new com.devyani.Home.Thankyou();
                thankyou.start(primaryStage);
            } catch (Exception ex) {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Thank You");
                alert.setHeaderText("Payment Successful");
                alert.setContentText("Thank you for your payment!");
                alert.showAndWait();
            }
        });

        centerContent.getChildren().addAll(title, accountNo, ifsc, amount, doneBtn);
        root.setTop(navBar);
        root.setCenter(centerContent);
        return new Scene(root, 1500, 800);
    }

    public static void main(String[] args) {
        launch(args);
    }

    private static void launch(String[] args) {

    }

    // Add a public getter for shopkeeperDashboardScene
    public Scene getShopkeeperDashboardScene() {
        return shopkeeperDashboardScene;
    }
}
