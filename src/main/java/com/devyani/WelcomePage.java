package com.devyani;

import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import javafx.stage.Stage;

public class WelcomePage{
    private Stage primaryStage;

    public void start(Stage stage) {
        this.primaryStage = stage;

        // Root background (full window)
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: linear-gradient(to bottom right, #3bb2f6, #b2e0fc);");

        // Main card
        VBox card = new VBox(30);
        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(40, 60, 40, 60));
        card.setStyle("-fx-background-radius: 18px; -fx-background-color: rgba(255,255,255,0.85);");

        // Title with red book logo to the right
        Label title = new Label("PayNova");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 44));
        title.setTextFill(Color.web("#111"));
        HBox logoRow = new HBox(18, title);
        logoRow.setAlignment(Pos.CENTER);

        // Buttons
        Button shopkeeperBtn = new Button("Use App as Shopkeeper");
        shopkeeperBtn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));
        shopkeeperBtn.setStyle("-fx-background-color: #228B22; -fx-text-fill: white; -fx-background-radius: 8;");
        shopkeeperBtn.setPrefWidth(400);
        shopkeeperBtn.setOnAction(e -> openShopkeeperPage());

        Button customerBtn = new Button("Use App as Customer");
        customerBtn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));
        customerBtn.setStyle("-fx-background-color: #228B22; -fx-text-fill: white; -fx-background-radius: 8;");
        customerBtn.setPrefWidth(400);
        customerBtn.setOnAction(e -> openCustomerPage());

        VBox btnBox = new VBox(24, shopkeeperBtn, customerBtn);
        btnBox.setAlignment(Pos.CENTER);

        card.getChildren().setAll(logoRow, btnBox);

        // Top bar: arrows
        HBox navBar = new HBox(10);
        navBar.setAlignment(Pos.CENTER_LEFT);
        Button backBtn = navBtn("\u25C0"); // ◀
        Button forwardBtn = navBtn("\u25B6"); // ▶
        navBar.getChildren().addAll(backBtn, forwardBtn);

        // Navigation actions
        backBtn.setOnAction(e -> showAlert("Back arrow clicked!"));
        forwardBtn.setOnAction(e -> openNextPage());

        // "Let's get started" label
        Label letsStart = new Label("Let's get started");
        letsStart.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
        letsStart.setStyle("-fx-background-color: #fff; -fx-background-radius: 6; -fx-padding: 6 12 6 12;");
        letsStart.setTranslateY(10);

        // Layout
        VBox mainBox = new VBox(letsStart, navBar, card);
        mainBox.setSpacing(18);
        mainBox.setAlignment(Pos.TOP_LEFT);
        mainBox.setPadding(new Insets(30, 0, 0, 30));

        root.setCenter(mainBox);

        Scene scene = new Scene(root, 1500, 800);
        stage.setScene(scene);
        stage.setTitle("PayNova - Welcome");
        stage.setFullScreen(true);
        stage.show();
    }

    private Button navBtn(String text) {
        Button btn = new Button(text);
        btn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 22));
        btn.setStyle("-fx-background-color: #fff; -fx-text-fill: #3d0066; -fx-background-radius: 8; -fx-border-color: #eee; -fx-border-radius: 8;");
        btn.setPrefSize(48, 48);
        return btn;
    }

    private void showAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION, msg, ButtonType.OK);
        alert.showAndWait();
    }

    // Shopkeeper Signup Page
    private void openShopkeeperPage() {
        BorderPane signupRoot = new BorderPane();
        signupRoot.setStyle("-fx-background-color: linear-gradient(to bottom right, #3bb2f6, #b2e0fc);");
        VBox form = new VBox(18);
        form.setAlignment(Pos.CENTER);
        form.setPadding(new Insets(40, 60, 40, 60));
        form.setStyle("-fx-background-radius: 18px; -fx-background-color: rgba(255,255,255,0.95);");
        Label title = new Label("Shopkeeper Signup");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 32));
        title.setTextFill(Color.web("#22223b"));
        TextField nameField = new TextField();
        nameField.setPromptText("Name");
        TextField emailField = new TextField();
        emailField.setPromptText("Email");
        PasswordField passField = new PasswordField();
        passField.setPromptText("Password");
        Button signupBtn = new Button("Sign Up");
        signupBtn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
        signupBtn.setStyle("-fx-background-color: #228B22; -fx-text-fill: white; -fx-background-radius: 8;");
        signupBtn.setOnAction(e -> showAlert("Signed up as Shopkeeper!"));
        Button backBtn = new Button("Back");
        backBtn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        backBtn.setStyle("-fx-background-color: #3bb2f6; -fx-text-fill: white; -fx-background-radius: 8;");
        backBtn.setOnAction(e -> start(primaryStage));
        form.getChildren().addAll(title, nameField, emailField, passField, signupBtn, backBtn);
        signupRoot.setCenter(form);
        Scene signupScene = new Scene(signupRoot, 900, 600);
        primaryStage.setScene(signupScene);
    }

    // Customer Signin Page
    private void openCustomerPage() {
        BorderPane signinRoot = new BorderPane();
        signinRoot.setStyle("-fx-background-color: linear-gradient(to bottom right, #3bb2f6, #b2e0fc);");
        VBox form = new VBox(18);
        form.setAlignment(Pos.CENTER);
        form.setPadding(new Insets(40, 60, 40, 60));
        form.setStyle("-fx-background-radius: 18px; -fx-background-color: rgba(255,255,255,0.95);");
        Label title = new Label("Customer Sign In");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 32));
        title.setTextFill(Color.web("#22223b"));
        TextField emailField = new TextField();
        emailField.setPromptText("Email");
        PasswordField passField = new PasswordField();
        passField.setPromptText("Password");
        Button signinBtn = new Button("Sign In");
        signinBtn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
        signinBtn.setStyle("-fx-background-color: #228B22; -fx-text-fill: white; -fx-background-radius: 8;");
        signinBtn.setOnAction(e -> showCustomerConfirmationPage(emailField.getText()));
        Button backBtn = new Button("Back");
        backBtn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        backBtn.setStyle("-fx-background-color: #3bb2f6; -fx-text-fill: white; -fx-background-radius: 8;");
        backBtn.setOnAction(e -> start(primaryStage));
        form.getChildren().addAll(title, emailField, passField, signinBtn, backBtn);
        signinRoot.setCenter(form);
        Scene signinScene = new Scene(signinRoot, 900, 600);
        primaryStage.setScene(signinScene);
    }

    // Customer confirmation page after sign in
    private void showCustomerConfirmationPage(String email) {
        BorderPane confirmRoot = new BorderPane();
        confirmRoot.setStyle("-fx-background-color: linear-gradient(to bottom right, #b2e0fc, #3bb2f6);");
        VBox vbox = new VBox(30);
        vbox.setAlignment(Pos.CENTER);
        Label msg = new Label("Welcome, " + email + "! Your sign in is confirmed.");
        msg.setFont(Font.font("Segoe UI", FontWeight.BOLD, 26));
        msg.setTextFill(Color.web("#22223b"));
        Button backBtn = new Button("Back to Welcome");
        backBtn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
        backBtn.setStyle("-fx-background-color: #228B22; -fx-text-fill: white; -fx-background-radius: 8;");
        backBtn.setOnAction(e -> start(primaryStage));
        vbox.getChildren().addAll(msg, backBtn);
        confirmRoot.setCenter(vbox);
        Scene confirmScene = new Scene(confirmRoot, 1000, 700);
        primaryStage.setScene(confirmScene);
    }

    private void openNextPage() {
        // Placeholder for next page
        BorderPane nextRoot = new BorderPane();
        nextRoot.setStyle("-fx-background-color: linear-gradient(to bottom right, #b2e0fc, #3bb2f6);");
        Label nextLabel = new Label("This is the next page!");
        nextLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 32));
        nextLabel.setTextFill(Color.web("#22223b"));
        Button goBackBtn = new Button("Go Back");
        goBackBtn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));
        goBackBtn.setStyle("-fx-background-color: #228B22; -fx-text-fill: white; -fx-background-radius: 8;");
        goBackBtn.setOnAction(e -> start(primaryStage));
        VBox vbox = new VBox(30, nextLabel, goBackBtn);
        vbox.setAlignment(Pos.CENTER);
        nextRoot.setCenter(vbox);
        Scene nextScene = new Scene(nextRoot, 1000, 700);
        primaryStage.setScene(nextScene);
    }

    public static void main(String[] args){
        launch(args);
    }

    private static void launch(String[] args) {

    }
}