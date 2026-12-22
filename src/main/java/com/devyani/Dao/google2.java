package com.devyani.Dao;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import javafx.stage.Stage;

public class google2 extends Application {

    @Override
    public void start(Stage primaryStage) {
        VBox root = new VBox(15);
        root.setAlignment(Pos.TOP_CENTER);
        root.setPadding(new Insets(30));

        // Google Logo
        Text googleLogo = new Text("Google");
        googleLogo.setFont(Font.font("Arial", FontWeight.BOLD, 30));
        googleLogo.setFill(Color.web("#4285F4"));

        // Title
        //Text title = new Text("One account. All of Google.");
        //title.setFont(Font.font("Arial", FontWeight.NORMAL, 22));

        //Text subTitle = new Text("Sign in to continue to Gmail");
        //subTitle.setFont(Font.font("Arial", FontWeight.NORMAL, 14));
        //subTitle.setFill(Color.GRAY);

        // Login Box
        VBox loginBox = new VBox(10);
        loginBox.setPadding(new Insets(20));
        loginBox.setStyle("-fx-background-color: #f1f1f1; -fx-border-color: #ccc;");
        loginBox.setAlignment(Pos.CENTER);

        // User Icon Placeholder
        ImageView userIcon = new ImageView("https://www.gstatic.com/images/branding/product/1x/avatar_circle_blue_512dp.png");
        userIcon.setFitHeight(60);
        userIcon.setFitWidth(60);

        // Email Field
        TextField emailField = new TextField();
        emailField.setPromptText("Email");
        emailField.setMaxWidth(250);

        // Password Field
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");
        passwordField.setMaxWidth(250);

        // Sign In Button
        Button signInBtn = new Button("Sign in");
        signInBtn.setMaxWidth(80);
        //signInBtn.setStyle("-fx-background-color: #4285F4; -fx-text-fill: white;");

        // ✅ Set On Action for Sign In Button
        signInBtn.setOnAction(e -> {
            String email = emailField.getText();
            String password = passwordField.getText();

            // You can replace this with login logic
            System.out.println("Email: " + email);
            System.out.println("Password: " + password);
        });

        // Stay signed in & Help Link
        HBox options = new HBox(10);
        CheckBox staySigned = new CheckBox("Stay signed in");
        Hyperlink helpLink = new Hyperlink("Need help?");
        options.getChildren().addAll(staySigned, helpLink);
        options.setAlignment(Pos.CENTER);
        options.setPadding(new Insets(0, 10, 0, 10));

        // Add to loginBox
        loginBox.getChildren().addAll(userIcon, emailField, passwordField, signInBtn, options);

        // Create Account Link
        Hyperlink createAccount = new Hyperlink("Create an account");

        // Add all to root
        root.getChildren().addAll(googleLogo,loginBox, createAccount);

        Scene scene = new Scene(root, 1000, 700);
        primaryStage.setTitle("Google Sign In");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

   
}
