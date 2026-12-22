package com.devyani.Dao;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class facebook extends Application {

    @Override
    public void start(Stage primaryStage) {
        // Root layout
        StackPane root = new StackPane();
        root.setStyle("-fx-background-color: #3b5998;");

        // VBox for content alignment
        VBox vbox = new VBox(15);
        vbox.setAlignment(Pos.CENTER);

        // Facebook title
        Label fbLabel = new Label("facebook");
        fbLabel.setFont(Font.font("Arial", FontWeight.BOLD, 40));
        fbLabel.setTextFill(Color.WHITE);

        // TextFields
        TextField usernameField = new TextField();
        usernameField.setPromptText("Email or Phone");
        usernameField.setMaxWidth(300);

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");
        passwordField.setMaxWidth(300);

        // Login Button
        Button loginButton = new Button("Log In");
        loginButton.setPrefWidth(100);
        loginButton.setStyle("-fx-background-color: #29487d; -fx-text-fill: white; -fx-font-weight: bold;");

        // Back Button
        Button backButton = new Button("Back to Login");
        backButton.setPrefWidth(120);
        backButton.setStyle("-fx-background-color: #666; -fx-text-fill: white;");

        // Result Label
        Text resultLabel = new Text();
        resultLabel.setFill(Color.WHITE);
        resultLabel.setFont(Font.font("Arial", 12));

        // SetOnAction for the "Login" button to validate the credentials
        loginButton.setOnAction(event -> {
            String enteredUsername = usernameField.getText();
            String enteredPassword = passwordField.getText();

            if (enteredUsername.isEmpty() || enteredPassword.isEmpty()) {
                resultLabel.setText("Please enter both email/phone and password.");
            } else if (enteredUsername.equals("manasi.com") && enteredPassword.equals("pratiksha123")) {
                resultLabel.setText("Facebook login successful!");
                // You can add navigation to a dashboard or main page here
            } else {
                resultLabel.setText("Invalid credentials. Please try again.");
            }
        });

        // Back button functionality
        backButton.setOnAction(event -> {
            try {
                page2 mainLogin = new page2();
                Stage newStage = new Stage();
                mainLogin.start(newStage);
                primaryStage.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        // Add components to VBox
        vbox.getChildren().addAll(fbLabel, usernameField, passwordField, loginButton, resultLabel, backButton);
        root.getChildren().add(vbox);

        // Scene and stage setup
        Scene scene = new Scene(root, 1000, 700);
        primaryStage.setTitle("Facebook Login");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}