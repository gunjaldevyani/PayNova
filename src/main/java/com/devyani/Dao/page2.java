package com.devyani.Dao;


import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.Stop;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class page2 extends Application {

    @Override
    public void start(Stage primaryStage) {

        VBox root = new VBox(20);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);
        BackgroundFill backgroundFill = new BackgroundFill(
                new LinearGradient(0, 0, 0, 1, true, CycleMethod.NO_CYCLE,
                        new Stop(0, Color.DEEPSKYBLUE),
                        new Stop(1, Color.LIGHTBLUE)),
                CornerRadii.EMPTY, Insets.EMPTY);
        root.setBackground(new Background(backgroundFill));

        Label titleLabel = new Label("LOGIN");
        titleLabel.setFont(new Font("Arial", 30));
        titleLabel.setTextFill(Color.WHITE);

        TextField emailField = new TextField();
        emailField.setPromptText("Email");

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");

        CheckBox rememberMe = new CheckBox("Remember me");

        Button loginButton = new Button("LOGIN");
        loginButton.setStyle("-fx-background-color: purple; -fx-text-fill: white; -fx-font-weight: bold;");
        loginButton.setPrefWidth(200);
        // Login button functionality
        loginButton.setOnAction(e -> {
            String email = emailField.getText();
            String password = passwordField.getText();
            boolean remember = rememberMe.isSelected();
            if (email.isEmpty() || password.isEmpty()) {
                Alert alert = new Alert(Alert.AlertType.ERROR, "Please enter both email and password.", ButtonType.OK);
                alert.showAndWait();
            } else {
                // Dummy check: email = user, password = pass
                if (email.equals("user") && password.equals("pass")) {
                    Alert alert = new Alert(Alert.AlertType.INFORMATION, "Login successful! Remember me: " + remember, ButtonType.OK);
                    alert.showAndWait();
                    
                    // Navigate to client page after successful login
                    try {
                        Client Usepage = new Client();
                        Stage clientStage = new Stage();
                        // Usepage.start(clientStage);
                        primaryStage.close();
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                } else {
                    Alert alert = new Alert(Alert.AlertType.ERROR, "Invalid email or password.", ButtonType.OK);
                    alert.showAndWait();
                }
            }
        });

        Label orLoginWith = new Label("Or Login with");
        orLoginWith.setTextFill(Color.WHITE);

        Image facebookImage = new Image(getClass().getResourceAsStream("/assets/Face.png"));
        ImageView facebookIcon = new ImageView(facebookImage);
        facebookIcon.setFitHeight(24);
        facebookIcon.setFitWidth(24);

        Image googleImage = new Image(getClass().getResourceAsStream("/assets/guu2.png"));
        ImageView googleIcon = new ImageView(googleImage);
        googleIcon.setFitHeight(24);
        googleIcon.setFitWidth(24);

        Button fbButton = new Button();
        fbButton.setGraphic(facebookIcon);
        //facebook button size
        fbButton.setStyle(
                        "-fx-min-width: 80px; " +
                        "-fx-min-height: 40px; " +
                        "-fx-max-width: 80px; " +
                        "-fx-max-height: 40px; " +
                        "-fx-background-insets: 0; "
        );
        // Facebook button functionality
        fbButton.setOnAction(e -> {
            try {
                facebook fbLogin = new facebook();
                Stage fbStage = new Stage();
                fbLogin.start(fbStage);
                primaryStage.close();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        Button googleButton = new Button();
        googleButton.setGraphic(googleIcon);
        //google buuton size
        googleButton.setStyle(
                        "-fx-min-width: 80px; " +
                        "-fx-min-height: 40px; " +
                        "-fx-max-width: 80px; " +
                        "-fx-max-height: 40px; " +
                        "-fx-background-insets: 0; "
        );
        // Google button functionality
        googleButton.setOnAction(e -> {
            try {
                google2 googleLogin = new google2();
                Stage googleStage = new Stage();
                googleLogin.start(googleStage);
                primaryStage.close();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        HBox hBox = new HBox(20, fbButton, googleButton);
        hBox.setAlignment(Pos.CENTER);

        Label signupLabel = new Label("Not a member? Sign up now");
        signupLabel.setTextFill(Color.WHITE);
        // Make sign up label clickable
        signupLabel.setOnMouseClicked(e -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION, "Sign up clicked! (Show sign up form here)", ButtonType.OK);
            alert.showAndWait();
        });

        root.getChildren().addAll(
                titleLabel, emailField, passwordField,
                rememberMe, loginButton,
                orLoginWith, signupLabel, hBox
        );

        Scene scene = new Scene(root, 1000, 700);
        primaryStage.setTitle("Login Page");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    
}


