package com.devyani.Home;

import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.*;
import javafx.scene.text.*;
import javafx.stage.Stage;
import javafx.animation.*;
import javafx.util.Duration;
import javafx.scene.effect.*;
import javafx.scene.shape.Circle;
import javafx.scene.control.Alert.AlertType;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Thankyou {
    private Stage primaryStage;
    private Scene mainScene, feedbackScene, loyaltyScene, surveyScene, aboutUsScene;
    private double customerRating = 5.0;
    private String customerName = "";
    private String transactionAmount = "";
    private String shopName = "PayNova Premium Store";

    public void start(Stage stage) {
        this.primaryStage = stage;
        initializeScenes();
        
        primaryStage.setTitle("PayNova - Thank You for Your Visit");
        primaryStage.setScene(mainScene);
        primaryStage.setMaximized(true);
        primaryStage.setFullScreen(true);
        primaryStage.show();
        
        // Start animations
        startWelcomeAnimation();
    }

    private void initializeScenes() {
        mainScene = buildMainThankYouScene();
        feedbackScene = buildFeedbackScene();
        loyaltyScene = buildLoyaltyScene();
        surveyScene = buildSurveyScene();
        aboutUsScene = buildAboutUsScene();
    }

    // Main Thank You Scene
    private Scene buildMainThankYouScene() {
        BorderPane root = new BorderPane();
        
        // Premium gradient background
        LinearGradient gradient = new LinearGradient(
            0, 0, 1, 1, true, CycleMethod.NO_CYCLE,
            new Stop(0, Color.web("#1a1a2e")),
            new Stop(0.3, Color.web("#16213e")),
            new Stop(0.7, Color.web("#0f3460")),
            new Stop(1, Color.web("#533483"))
        );
        root.setBackground(new Background(new BackgroundFill(gradient, CornerRadii.EMPTY, Insets.EMPTY)));

        // Animated background particles
        Pane particleContainer = createAnimatedParticles();
        root.getChildren().add(particleContainer);

        // Top section with logo and title
        VBox topSection = new VBox(20);
        topSection.setAlignment(Pos.CENTER);
        topSection.setPadding(new Insets(40, 20, 20, 20));

        // Large PayNova Logo without glow or animation
        ImageView logo = loadLogo(150);
        // Remove glow and animation
        // logo.setEffect(createGlowEffect(Color.web("#00d4ff"), 30));
        // RotateTransition logoRotate = new RotateTransition(Duration.seconds(20), logo);
        // logoRotate.setByAngle(360);
        // logoRotate.setCycleCount(Animation.INDEFINITE);
        // logoRotate.setInterpolator(Interpolator.LINEAR);
        // logoRotate.play();

        Label thankYouTitle = new Label("THANK YOU!");
        thankYouTitle.setFont(Font.font("Segoe UI", FontWeight.EXTRA_BOLD, 48));
        thankYouTitle.setTextFill(Color.web("#ffffff"));
        thankYouTitle.setEffect(createGlowEffect(Color.web("#00d4ff"), 20));

        Label subtitle = new Label("for choosing PayNova Premium Store");
        subtitle.setFont(Font.font("Segoe UI", FontWeight.LIGHT, 24));
        subtitle.setTextFill(Color.web("#b8c5d6"));

        topSection.getChildren().addAll(logo, thankYouTitle, subtitle);

        // Center content
        VBox centerContent = new VBox(30);
        centerContent.setAlignment(Pos.CENTER);
        centerContent.setPadding(new Insets(40));

        // Transaction summary card
        VBox transactionCard = createTransactionCard();

        // Action buttons (remove Loyalty and Quick Survey)
        HBox actionButtons = new HBox(30);
        actionButtons.setAlignment(Pos.CENTER);

        Button feedbackBtn = createPremiumButton("📝 Share Feedback", "Provide your valuable feedback");
        // Button loyaltyBtn = createPremiumButton("🎁 Loyalty Program", "Join our premium loyalty program");
        // Button surveyBtn = createPremiumButton("📊 Quick Survey", "Help us improve our services");
        Button homeBtn = createPremiumButton("🏠 Return Home", "Go back to main menu");
        Button aboutUsBtn = createPremiumButton("ℹ️ About Us", "About our project and team");

        feedbackBtn.setOnAction(e -> primaryStage.setScene(feedbackScene));
        // loyaltyBtn.setOnAction(e -> primaryStage.setScene(loyaltyScene));
        // surveyBtn.setOnAction(e -> primaryStage.setScene(surveyScene));
        homeBtn.setOnAction(e -> showExitDialog());
        aboutUsBtn.setOnAction(e -> primaryStage.setScene(aboutUsScene));

        // Remove Transaction History button from here
        actionButtons.getChildren().setAll(feedbackBtn, aboutUsBtn, homeBtn);

        centerContent.getChildren().addAll(transactionCard, actionButtons);

        // Bottom section with additional info
        VBox bottomSection = new VBox(15);
        bottomSection.setAlignment(Pos.CENTER);
        bottomSection.setPadding(new Insets(20));

        Label visitAgain = new Label("We look forward to serving you again!");
        visitAgain.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));
        visitAgain.setTextFill(Color.web("#ffffff"));

        Label contactInfo = new Label("📞 Contact: +91 98765 43210 | 📧 Email: premium@paynova.com");
        contactInfo.setFont(Font.font("Segoe UI", 16));
        contactInfo.setTextFill(Color.web("#b8c5d6"));

        Label address = new Label("📍 Address: Premium Plaza, Business District, Mumbai - 400001");
        address.setFont(Font.font("Segoe UI", 16));
        address.setTextFill(Color.web("#b8c5d6"));

        bottomSection.getChildren().addAll(visitAgain, contactInfo, address);

        root.setTop(topSection);
        root.setCenter(centerContent);
        root.setBottom(bottomSection);

        return new Scene(root, 1500, 800);
    }

    // Feedback Scene
    private Scene buildFeedbackScene() {
        BorderPane root = new BorderPane();
        
        // Premium gradient background
        LinearGradient gradient = new LinearGradient(
            0, 0, 1, 1, true, CycleMethod.NO_CYCLE,
            new Stop(0, Color.web("#1a1a2e")),
            new Stop(0.5, Color.web("#16213e")),
            new Stop(1, Color.web("#0f3460"))
        );
        root.setBackground(new Background(new BackgroundFill(gradient, CornerRadii.EMPTY, Insets.EMPTY)));

        // Navigation bar
        HBox navBar = new HBox(20);
        navBar.setAlignment(Pos.CENTER_LEFT);
        navBar.setPadding(new Insets(20, 30, 20, 30));
        navBar.setStyle("-fx-background-color: rgba(255,255,255,0.1); -fx-background-radius: 15;");

        Button backBtn = createNavButton("← Back", "Return to thank you page");
        backBtn.setOnAction(e -> primaryStage.setScene(mainScene));

        ImageView logo = loadLogo(80);
        Label title = new Label("Customer Feedback");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 28));
        title.setTextFill(Color.web("#ffffff"));

        navBar.getChildren().addAll(backBtn, logo, title);

        // Feedback form
        VBox feedbackForm = new VBox(25);
        feedbackForm.setAlignment(Pos.CENTER);
        feedbackForm.setPadding(new Insets(40));
        feedbackForm.setMaxWidth(800);

        // Rating section
        VBox ratingSection = createRatingSection();

        // Feedback text area
        VBox feedbackSection = new VBox(15);
        feedbackSection.setAlignment(Pos.CENTER_LEFT);
        feedbackSection.setPadding(new Insets(30));
        feedbackSection.setStyle("-fx-background-color: rgba(255,255,255,0.1); -fx-background-radius: 15;");

        Label feedbackLabel = new Label("Share Your Experience");
        feedbackLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 24));
        feedbackLabel.setTextFill(Color.web("#ffffff"));

        TextArea feedbackText = new TextArea();
        feedbackText.setPromptText("Tell us about your experience...");
        feedbackText.setPrefRowCount(5);
        feedbackText.setStyle(
            "-fx-background-color: rgba(255,255,255,0.9);"
            + "-fx-text-fill: #333;"
            + "-fx-font-size: 16px;"
            + "-fx-background-radius: 10;"
            + "-fx-padding: 15;"
        );

        feedbackSection.getChildren().addAll(feedbackLabel, feedbackText);

        // Submit button
        Button submitBtn = createPremiumButton("Submit Feedback", "Share your valuable feedback");
        submitBtn.setOnAction(e -> {
            showFeedbackSubmitted();
            primaryStage.setScene(mainScene);
        });

        feedbackForm.getChildren().addAll(ratingSection, feedbackSection, submitBtn);

        root.setTop(navBar);
        root.setCenter(feedbackForm);
        return new Scene(root, 1500,800);
    }

    // Loyalty Program Scene
    private Scene buildLoyaltyScene() {
        BorderPane root = new BorderPane();
        
        // Premium gradient background
        LinearGradient gradient = new LinearGradient(
            0, 0, 1, 1, true, CycleMethod.NO_CYCLE,
            new Stop(0, Color.web("#2c1810")),
            new Stop(0.5, Color.web("#4a1c1c")),
            new Stop(1, Color.web("#8b4513"))
        );
        root.setBackground(new Background(new BackgroundFill(gradient, CornerRadii.EMPTY, Insets.EMPTY)));

        // Navigation bar
        HBox navBar = new HBox(20);
        navBar.setAlignment(Pos.CENTER_LEFT);
        navBar.setPadding(new Insets(20, 30, 20, 30));
        navBar.setStyle("-fx-background-color: rgba(255,255,255,0.1); -fx-background-radius: 15;");

        Button backBtn = createNavButton("← Back", "Return to thank you page");
        backBtn.setOnAction(e -> primaryStage.setScene(mainScene));

        ImageView logo = loadLogo(80);
        Label title = new Label("Premium Loyalty Program");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 28));
        title.setTextFill(Color.web("#ffffff"));

        navBar.getChildren().addAll(backBtn, logo, title);

        // Loyalty content
        VBox loyaltyContent = new VBox(30);
        loyaltyContent.setAlignment(Pos.CENTER);
        loyaltyContent.setPadding(new Insets(40));

        // Benefits cards
        HBox benefitsCards = new HBox(20);
        benefitsCards.setAlignment(Pos.CENTER);

        VBox card1 = createBenefitCard("🎁 Exclusive Rewards", "Earn points on every purchase", "Get 10% cashback on premium items");
        VBox card2 = createBenefitCard("⭐ VIP Treatment", "Priority customer service", "Skip queues and get special attention");
        VBox card3 = createBenefitCard("🎯 Personalized Offers", "Custom deals just for you", "Receive tailored promotions and discounts");

        benefitsCards.getChildren().addAll(card1, card2, card3);

        // Join button
        Button joinBtn = createPremiumButton("Join Premium Loyalty", "Become a VIP member");
        joinBtn.setOnAction(e -> {
            showLoyaltyJoined();
            primaryStage.setScene(mainScene);
        });

        loyaltyContent.getChildren().addAll(benefitsCards, joinBtn);

        root.setTop(navBar);
        root.setCenter(loyaltyContent);
        return new Scene(root, 1500, 800);
    }

    // Survey Scene
    private Scene buildSurveyScene() {
        BorderPane root = new BorderPane();
        
        // Premium gradient background
        LinearGradient gradient = new LinearGradient(
            0, 0, 1, 1, true, CycleMethod.NO_CYCLE,
            new Stop(0, Color.web("#1e3c72")),
            new Stop(0.5, Color.web("#2a5298")),
            new Stop(1, Color.web("#7b68ee"))
        );
        root.setBackground(new Background(new BackgroundFill(gradient, CornerRadii.EMPTY, Insets.EMPTY)));

        // Navigation bar
        HBox navBar = new HBox(20);
        navBar.setAlignment(Pos.CENTER_LEFT);
        navBar.setPadding(new Insets(20, 30, 20, 30));
        navBar.setStyle("-fx-background-color: rgba(255,255,255,0.1); -fx-background-radius: 15;");

        Button backBtn = createNavButton("← Back", "Return to thank you page");
        backBtn.setOnAction(e -> primaryStage.setScene(mainScene));

        ImageView logo = loadLogo(80);
        Label title = new Label("Customer Survey");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 28));
        title.setTextFill(Color.web("#ffffff"));

        navBar.getChildren().addAll(backBtn, logo, title);

        // Survey form
        VBox surveyForm = new VBox(25);
        surveyForm.setAlignment(Pos.CENTER);
        surveyForm.setPadding(new Insets(40));
        surveyForm.setMaxWidth(900);

        // Survey questions
        VBox question1 = createSurveyQuestion("How did you hear about us?", 
            new String[]{"Social Media", "Friend Recommendation", "Advertisement", "Walk-in", "Online Search"});
        
        VBox question2 = createSurveyQuestion("What products interest you most?", 
            new String[]{"Electronics", "Fashion", "Home & Living", "Beauty", "Sports", "Books"});
        
        VBox question3 = createSurveyQuestion("How likely are you to recommend us?", 
            new String[]{"Very Likely", "Likely", "Neutral", "Unlikely", "Very Unlikely"});

        // Submit button
        Button submitBtn = createPremiumButton("Submit Survey", "Help us improve");
        submitBtn.setOnAction(e -> {
            showSurveySubmitted();
            primaryStage.setScene(mainScene);
        });

        surveyForm.getChildren().addAll(question1, question2, question3, submitBtn);

        root.setTop(navBar);
        root.setCenter(surveyForm);
        return new Scene(root, 1500, 800);
    }

    private Scene buildAboutUsScene() {
        StackPane stack = new StackPane();
        // Background image with blur
        ImageView bgImage = new ImageView();
        try {
            Image bg = new Image(getClass().getResourceAsStream("/assets/core2web.png"));
            bgImage.setImage(bg);
        } catch (Exception e) {
            // If image not found, do nothing
        }
        bgImage.setFitWidth(800);
        bgImage.setFitHeight(900);
        bgImage.setPreserveRatio(false);
        bgImage.setOpacity(0.55);
        bgImage.setEffect(new javafx.scene.effect.GaussianBlur(40));

        VBox root = new VBox(25);
        root.setAlignment(Pos.TOP_CENTER);
        root.setPadding(new Insets(40, 40, 40, 40));
        // Remove gradient, make VBox background transparent
        root.setStyle("-fx-background-color: transparent;");

        // Title at the very top
        Label title = new Label("THANK YOU");
        title.setFont(Font.font("Segoe UI", FontWeight.EXTRA_BOLD, 40));
        title.setTextFill(Color.web("#880050ff"));
        title.setEffect(createGlowEffect(Color.web("#880050ff"), 20));

        VBox.setMargin(title, new Insets(0, 0, 10, 0));

        // Add image after THANK YOU text
        ImageView sirImage = new ImageView();
        try {
            Image image = new Image(getClass().getResourceAsStream("/assets/shashi sir.jpg"));
            sirImage.setImage(image);
        } catch (Exception e) {
            // If image not found, show nothing
        }
        sirImage.setFitHeight(180);
        sirImage.setPreserveRatio(true);
        VBox.setMargin(sirImage, new Insets(0, 0, 10, 0));

        // Shashi Sir label (no head text)
        Label head = new Label("Teacher: Shashi Sir");
        head.setFont(Font.font("Segoe UI", FontWeight.BOLD, 22));
        head.setTextFill(Color.web("#3867d6"));
        head.setAlignment(Pos.CENTER);

        // Mentor
        Label mentor = new Label("Mentor: Manasi Jadhav");
        mentor.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
        mentor.setTextFill(Color.web("#880050ff"));
        mentor.setAlignment(Pos.CENTER);

        // About Core2Web
        Label about = new Label(
            "Core2Web Classes is a place where learning meets innovation.\n" +
            "With expert mentors and a collaborative environment, we turn ideas into reality.\n" +
            "Thank you for providing us the platform and support to grow and succeed!"
        );
        about.setFont(Font.font("Segoe UI", 16));
        about.setTextFill(Color.web("#060683ff"));
        about.setWrapText(true);
        about.setAlignment(Pos.CENTER);

        // Members
        Label membersTitle = new Label("Project Members:");
        membersTitle.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
        membersTitle.setTextFill(Color.web("#880050ff"));
        membersTitle.setAlignment(Pos.CENTER);

        Label members = new Label(
            "Prachi Nemane\nDevyani Gunjal\n"
        );
        members.setFont(Font.font("Segoe UI", FontWeight.BOLD, 15));
        members.setTextFill(Color.web("#880050ff"));
        members.setAlignment(Pos.CENTER);

        Button backBtn = createPremiumButton("← Back", "Return to Thank You page");
        backBtn.setOnAction(e -> primaryStage.setScene(mainScene));

        root.getChildren().setAll(title, sirImage, head, mentor, about, membersTitle, members, backBtn);
        stack.getChildren().addAll(bgImage, root);
        return new Scene(stack, 1500, 800);
    }

    // Helper methods
    private ImageView loadLogo(double height) {
        ImageView logo = new ImageView();
        try {
            Image image = new Image(getClass().getResourceAsStream("/Icons/paynova.png"));
            logo.setImage(image);
        } catch (Exception e) {
            logo.setStyle("-fx-background-color: #00d4ff; -fx-background-radius: 20;");
        }
        logo.setFitHeight(height);
        logo.setPreserveRatio(true);
        return logo;
    }

    private Glow createGlowEffect(Color color, double radius) {
        Glow glow = new Glow();
        glow.setLevel(radius);
        return glow;
    }

    private Pane createAnimatedParticles() {
        Pane container = new Pane();
        container.setMouseTransparent(true);
        
        for (int i = 0; i < 50; i++) {
            Circle particle = new Circle(2, Color.web("#00d4ff", 0.3));
            particle.setLayoutX(Math.random() * 1400);
            particle.setLayoutY(Math.random() * 900);
            
            TranslateTransition move = new TranslateTransition(Duration.seconds(10 + Math.random() * 10), particle);
            move.setByY(-1000);
            move.setCycleCount(Animation.INDEFINITE);
            move.setInterpolator(Interpolator.LINEAR);
            move.play();
            
            container.getChildren().add(particle);
        }
        
        return container;
    }

    private VBox createTransactionCard() {
        VBox card = new VBox(20);
        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(30));
        card.setStyle(
            "-fx-background-color: rgba(255,255,255,0.1);"
            + "-fx-background-radius: 20;"
            + "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 20, 0, 0, 10);"
        );

        Label cardTitle = new Label("Transaction Summary");
        cardTitle.setFont(Font.font("Segoe UI", FontWeight.BOLD, 24));
        cardTitle.setTextFill(Color.web("#ffffff"));

        Label amount = new Label("₹2,500.00");
        amount.setFont(Font.font("Segoe UI", FontWeight.EXTRA_BOLD, 36));
        amount.setTextFill(Color.web("#00d4ff"));

        Label status = new Label("✓ Payment Successful");
        status.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
        status.setTextFill(Color.web("#4CAF50"));

        Label date = new Label("Date: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd MMM yyyy, HH:mm")));
        date.setFont(Font.font("Segoe UI", 16));
        date.setTextFill(Color.web("#b8c5d6"));

        card.getChildren().addAll(cardTitle, amount, status, date);
        return card;
    }

    private Button createPremiumButton(String text, String tooltip) {
        Button btn = new Button(text);
        btn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        btn.setPrefSize(200, 60);
        btn.setStyle(
            "-fx-background-color: linear-gradient(to right, #00d4ff, #0099cc);"
            + "-fx-text-fill: white;"
            + "-fx-background-radius: 30;"
            + "-fx-effect: dropshadow(gaussian, rgba(0,212,255,0.3), 10, 0, 0, 5);"
        );

        btn.setOnMouseEntered(e -> {
            btn.setStyle(
                "-fx-background-color: linear-gradient(to right, #0099cc, #00d4ff);"
                + "-fx-text-fill: white;"
                + "-fx-background-radius: 30;"
                + "-fx-effect: dropshadow(gaussian, rgba(0,212,255,0.5), 15, 0, 0, 8);"
            );
        });

        btn.setOnMouseExited(e -> {
            btn.setStyle(
                "-fx-background-color: linear-gradient(to right, #00d4ff, #0099cc);"
                + "-fx-text-fill: white;"
                + "-fx-background-radius: 30;"
                + "-fx-effect: dropshadow(gaussian, rgba(0,212,255,0.3), 10, 0, 0, 5);"
            );
        });

        Tooltip tooltipObj = new Tooltip(tooltip);
        btn.setTooltip(tooltipObj);

        return btn;
    }

    private Button createNavButton(String text, String tooltip) {
        Button btn = new Button(text);
        btn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        btn.setPrefSize(120, 50);
        btn.setStyle(
            "-fx-background-color: rgba(255,255,255,0.2);"
            + "-fx-text-fill: white;"
            + "-fx-background-radius: 25;"
            + "-fx-border-color: rgba(255,255,255,0.3);"
            + "-fx-border-radius: 25;"
            + "-fx-border-width: 1;"
        );

        btn.setOnMouseEntered(e -> {
            btn.setStyle(
                "-fx-background-color: rgba(255,255,255,0.3);"
                + "-fx-text-fill: white;"
                + "-fx-background-radius: 25;"
                + "-fx-border-color: rgba(255,255,255,0.5);"
                + "-fx-border-radius: 25;"
                + "-fx-border-width: 1;"
            );
        });

        btn.setOnMouseExited(e -> {
            btn.setStyle(
                "-fx-background-color: rgba(255,255,255,0.2);"
                + "-fx-text-fill: white;"
                + "-fx-background-radius: 25;"
                + "-fx-border-color: rgba(255,255,255,0.3);"
                + "-fx-border-radius: 25;"
                + "-fx-border-width: 1;"
            );
        });

        Tooltip tooltipObj = new Tooltip(tooltip);
        btn.setTooltip(tooltipObj);

        return btn;
    }

    private VBox createRatingSection() {
        VBox ratingSection = new VBox(15);
        ratingSection.setAlignment(Pos.CENTER);
        ratingSection.setPadding(new Insets(30));
        ratingSection.setStyle("-fx-background-color: rgba(255,255,255,0.1); -fx-background-radius: 15;");

        Label ratingLabel = new Label("Rate Your Experience");
        ratingLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 24));
        ratingLabel.setTextFill(Color.web("#ffffff"));

        HBox stars = new HBox(10);
        stars.setAlignment(Pos.CENTER);

        for (int i = 1; i <= 5; i++) {
            Label star = new Label("★");
            star.setFont(Font.font("Segoe UI", 40));
            star.setTextFill(Color.web("#ffd700"));
            star.setStyle("-fx-cursor: hand;");
            
            final int starIndex = i;
            star.setOnMouseClicked(e -> {
                customerRating = starIndex;
                updateStars(stars, starIndex);
            });
            
            stars.getChildren().add(star);
        }

        ratingSection.getChildren().addAll(ratingLabel, stars);
        return ratingSection;
    }

    private void updateStars(HBox stars, int selectedStar) {
        for (int i = 0; i < stars.getChildren().size(); i++) {
            Label star = (Label) stars.getChildren().get(i);
            if (i < selectedStar) {
                star.setTextFill(Color.web("#ffd700"));
            } else {
                star.setTextFill(Color.web("#666666"));
            }
        }
    }

    private VBox createBenefitCard(String title, String subtitle, String description) {
        VBox card = new VBox(15);
        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(25));
        card.setPrefSize(250, 200);
        card.setStyle(
            "-fx-background-color: rgba(255,255,255,0.1);"
            + "-fx-background-radius: 15;"
            + "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 10, 0, 0, 5);"
        );

        Label titleLabel = new Label(title);
        titleLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));
        titleLabel.setTextFill(Color.web("#ffd700"));

        Label subtitleLabel = new Label(subtitle);
        subtitleLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        subtitleLabel.setTextFill(Color.web("#ffffff"));

        Label descLabel = new Label(description);
        descLabel.setFont(Font.font("Segoe UI", 14));
        descLabel.setTextFill(Color.web("#b8c5d6"));
        descLabel.setWrapText(true);
        descLabel.setTextAlignment(TextAlignment.CENTER);

        card.getChildren().addAll(titleLabel, subtitleLabel, descLabel);
        return card;
    }

    private VBox createSurveyQuestion(String question, String[] options) {
        VBox questionBox = new VBox(15);
        questionBox.setAlignment(Pos.CENTER_LEFT);
        questionBox.setPadding(new Insets(25));
        questionBox.setStyle("-fx-background-color: rgba(255,255,255,0.1); -fx-background-radius: 15;");

        Label questionLabel = new Label(question);
        questionLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));
        questionLabel.setTextFill(Color.web("#ffffff"));

        ComboBox<String> optionsCombo = new ComboBox<>();
        optionsCombo.getItems().addAll(options);
        optionsCombo.setValue(options[0]);
        optionsCombo.setPrefWidth(300);
        optionsCombo.setStyle(
            "-fx-background-color: rgba(255,255,255,0.9);"
            + "-fx-text-fill: #333;"
            + "-fx-font-size: 16px;"
            + "-fx-background-radius: 10;"
        );

        questionBox.getChildren().addAll(questionLabel, optionsCombo);
        return questionBox;
    }

    private void startWelcomeAnimation() {
        // Add welcome animation effects
        FadeTransition fadeIn = new FadeTransition(Duration.seconds(2), mainScene.getRoot());
        fadeIn.setFromValue(0);
        fadeIn.setToValue(1);
        fadeIn.play();
    }

    private void showFeedbackSubmitted() {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("Feedback Submitted");
        alert.setHeaderText("Thank You!");
        alert.setContentText("Your feedback has been submitted successfully. We value your opinion!");
        alert.showAndWait();
    }

    private void showLoyaltyJoined() {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("Welcome to Premium Loyalty!");
        alert.setHeaderText("Congratulations!");
        alert.setContentText("You are now a member of our Premium Loyalty Program. Enjoy exclusive benefits!");
        alert.showAndWait();
    }

    private void showSurveySubmitted() {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("Survey Completed");
        alert.setHeaderText("Thank You!");
        alert.setContentText("Your survey responses have been recorded. Your input helps us improve!");
        alert.showAndWait();
    }

    private void showExitDialog() {
        Alert alert = new Alert(AlertType.CONFIRMATION);
        alert.setTitle("Exit Application");
        alert.setHeaderText("Are you sure you want to exit?");
        alert.setContentText("Thank you for visiting PayNova Premium Store!");

        ButtonType yesButton = new ButtonType("Yes, Exit");
        ButtonType noButton = new ButtonType("No, Stay");
        alert.getButtonTypes().setAll(yesButton, noButton);

        alert.showAndWait().ifPresent(response -> {
            if (response == yesButton) {
                primaryStage.close();
            }
        });
    }

    public static void main(String[] args) {
        launch(args);
    }

    private static void launch(String[] args) {
        
    }
}

