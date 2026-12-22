package com.devyani.controller;

import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import java.io.File;

public class PaymentReminder  {
    private StackPane mainPane;
    private VBox mainContent;
    private Scene scene;
    private Stage primaryStage;
    private final String[] customers = {"Devyani Sunil Gunjal", "Rahul Sharma", "Priya Patel", "Amit Kumar", "Sneha Joshi", "Prachi Nemane"};
    private ImageView scannerImgView; 

    public void start(Stage stage) {
        this.primaryStage = stage;
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #cccccc;");

        mainPane = new StackPane();
        mainPane.setPadding(new Insets(30));
        mainContent = buildMainContent();
        mainPane.getChildren().setAll(mainContent);
        root.setCenter(mainPane);

        scene = new Scene(root, 1300, 800);
        stage.setTitle("Payment Reminder");
        stage.setScene(scene);
        stage.setFullScreen(true);
        stage.show();
    }

    private VBox buildMainContent() {
        VBox mainContent = new VBox();
        mainContent.setStyle("-fx-background-radius: 24px; -fx-background-color: linear-gradient(to bottom right, #5db8f0, #b2e0fc);");
        mainContent.setPadding(new Insets(30, 30, 30, 30));
        mainContent.setSpacing(0);

    
        ImageView logoView = new ImageView(new Image(getClass().getResourceAsStream("/icons/paynova.png")));
        logoView.setFitHeight(90);
        logoView.setPreserveRatio(true);
        VBox.setMargin(logoView, new Insets(0, 0, 20, 0));
        mainContent.getChildren().add(logoView);

        HBox topBar = new HBox(16);
        topBar.setAlignment(Pos.CENTER_LEFT);
        Button backBtn = iconArrowButton("\u25C0"); 
        Button forwardBtn = iconArrowButton("\u25B6"); 
        backBtn.setOnAction(e -> {
            try {
                com.devyani.Home.PaymentDashboard dashboard = new com.devyani.Home.PaymentDashboard();
                dashboard.start(primaryStage);
            } catch (Exception ex) {
                showAlert("Could not go back to PaymentDashboard: " + ex.getMessage());
            }
        });
        forwardBtn.setOnAction(e -> showAlert("Forward navigation not implemented yet."));
        topBar.getChildren().addAll(backBtn, forwardBtn);

        
        HBox centerRow = new HBox(40);
        centerRow.setAlignment(Pos.CENTER);

        
        VBox leftBox = new VBox();
        leftBox.setAlignment(Pos.CENTER);
        leftBox.setPrefWidth(350);
        ImageView phoneImg = iconImageView("/Icons/mobile.png", 180);
        leftBox.getChildren().add(phoneImg);

        
        VBox rightBox = new VBox(30);
        rightBox.setAlignment(Pos.CENTER_LEFT);

        
        Label titleLabel = new Label("PAYMENT REMINDER");
        titleLabel.setFont(Font.font("Segoe UI", FontWeight.EXTRA_BOLD, 38));
        titleLabel.setTextFill(Color.web("#111"));
        HBox titleRow = new HBox(10, titleLabel);
        titleRow.setAlignment(Pos.CENTER_LEFT);

        
        Label notifyText = new Label("You have a pending payment. Please pay now, set a reminder, or send a payment reminder to a customer.");
        notifyText.setFont(Font.font("Segoe UI", 18));
        notifyText.setTextFill(Color.web("#22223b"));

        
        HBox customerRow = new HBox(10);
        customerRow.setAlignment(Pos.CENTER_LEFT);
        Label customerLabel = new Label("Select Customer:");
        customerLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        ComboBox<String> customerBox = new ComboBox<>();
        customerBox.getItems().addAll(customers);
        customerBox.setValue(customers[0]);
        Button sendReminderBtn = new Button("Send Payment Reminder");
        sendReminderBtn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        sendReminderBtn.setStyle("-fx-background-color: #3d0066; -fx-text-fill: white; -fx-background-radius: 8;");
        sendReminderBtn.setOnAction(e -> showAlert("Payment reminder sent to: " + customerBox.getValue()));
        customerRow.getChildren().addAll(customerLabel, customerBox, sendReminderBtn);

        
        Button remindBtn = new Button("Remind me later");
        remindBtn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));
        remindBtn.setStyle("-fx-background-color: #228B22; -fx-text-fill: white; -fx-background-radius: 8;");
        remindBtn.setPrefWidth(300);
        remindBtn.setOnAction(e -> showReminderOptionsPage());

        rightBox.getChildren().addAll(titleRow, notifyText, customerRow, remindBtn);
        centerRow.getChildren().addAll(leftBox, rightBox);
        mainContent.getChildren().setAll(topBar, centerRow);
        return mainContent;
    }

    private ImageView iconImageView(String path, double size) {
        ImageView iv = new ImageView(new Image(getClass().getResourceAsStream(path)));
        iv.setFitHeight(size);
        iv.setPreserveRatio(true);
        return iv;
    }

    private Button iconArrowButton(String arrow) {
        Button btn = new Button(arrow);
        btn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 28));
        btn.setStyle("-fx-background-color: #fff; -fx-text-fill: #3d0066; -fx-background-radius: 8; -fx-border-color: #eee; -fx-border-radius: 8;");
        btn.setPrefSize(48, 48);
        return btn;
    }

    
    private void showScannerPage() {
        VBox scannerView = new VBox(30);
        scannerView.setPadding(new Insets(60, 60, 60, 60));
        scannerView.setAlignment(Pos.TOP_CENTER);
        scannerView.setStyle("-fx-background-color: #e3f2fd; -fx-background-radius: 24;");
        Button backBtn = iconArrowButton("\u25C0"); 
        backBtn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 28));
        backBtn.setOnAction(e -> mainPane.getChildren().setAll(mainContent));
        Label title = new Label("Scan to Pay");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 32));
        title.setTextFill(Color.web("#22223b"));
        
        if (scannerImgView == null) {
            try {
                scannerImgView = new ImageView(new Image(getClass().getResourceAsStream("/scanner/scan.png")));
                scannerImgView.setFitHeight(220);
                scannerImgView.setFitWidth(220);
                scannerImgView.setPreserveRatio(true);
            } catch (Exception ex) {
                scannerImgView = new ImageView();
                scannerImgView.setImage(null);
            }
        }
    
        Button uploadBtn = new Button("Upload Scanner");
        uploadBtn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
        uploadBtn.setStyle("-fx-background-color: #3d0066; -fx-text-fill: white; -fx-background-radius: 8;");
        uploadBtn.setOnAction(e -> {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Select Scanner Image");
            fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg", "*.gif")
            );
            File selectedFile = fileChooser.showOpenDialog(primaryStage);
            if (selectedFile != null) {
                scannerImgView.setImage(new Image(selectedFile.toURI().toString()));
                scannerImgView.setFitHeight(120);
                scannerImgView.setFitWidth(120);
                scannerImgView.setPreserveRatio(true);
            }
        });
        scannerView.getChildren().setAll(new HBox(10, backBtn, title), scannerImgView, uploadBtn);
        mainPane.getChildren().setAll(scannerView);
    }

    private void showReminderOptionsPage() {
        VBox reminderView = new VBox(30);
        reminderView.setPadding(new Insets(60, 60, 60, 60));
        reminderView.setAlignment(Pos.TOP_CENTER);
        reminderView.setStyle("-fx-background-color: #e3f2fd; -fx-background-radius: 24;");
        Button backBtn = iconArrowButton("\u25C0"); 
        backBtn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 28));
        backBtn.setOnAction(e -> mainPane.getChildren().setAll(mainContent));
        Label title = new Label("Set Reminder");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 32));
        title.setTextFill(Color.web("#22223b"));
        Label info = new Label("Choose when to be reminded:");
        info.setFont(Font.font("Segoe UI", 20));
        info.setTextFill(Color.web("#22223b"));
        ComboBox<String> reminderBox = new ComboBox<>();
        reminderBox.getItems().addAll("In 1 hour", "In 3 hours", "Tomorrow", "Next week");
        reminderBox.setValue("Tomorrow");
        reminderBox.setPrefWidth(220);
        Button setBtn = new Button("Set Reminder");
        setBtn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));
        setBtn.setStyle("-fx-background-color: #228B22; -fx-text-fill: white; -fx-background-radius: 8;");
        setBtn.setOnAction(e -> showAlert("Reminder set for: " + reminderBox.getValue()));
        reminderView.getChildren().setAll(new HBox(10, backBtn, title), info, reminderBox, setBtn);
        mainPane.getChildren().setAll(reminderView);
    }

    private void showAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION, msg, ButtonType.OK);
        alert.setHeaderText(null);
        alert.setTitle("Info");
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }

    private static void launch(String[] args) {
        
    }
}
