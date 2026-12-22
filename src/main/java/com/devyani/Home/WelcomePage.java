package com.devyani.Home;

import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import javafx.stage.Stage;
import javafx.beans.property.SimpleStringProperty;

public class WelcomePage {
    private Stage primaryStage;

    // Remove @Override since WelcomePage does not extend Application
    public void start(Stage stage) {
        this.primaryStage = stage;
        showWelcomePage();
    }

    private void showWelcomePage() {
        VBox root = new VBox(30);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(40));
        root.setStyle("-fx-background-color: linear-gradient(to bottom right, #5db8f0, #b2e0fc);");

        // Logo only (no title)
        ImageView logo = new ImageView(new Image(getClass().getResourceAsStream("/icons/paynova.png")));
        logo.setFitHeight(150);
        logo.setPreserveRatio(true);

        VBox logoBox = new VBox(logo);
        logoBox.setAlignment(Pos.CENTER);

        // Buttons
        Button shopkeeperBtn = new Button("Use App as Shopkeeper");
        shopkeeperBtn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 22));
        shopkeeperBtn.setStyle("-fx-background-color: #228B22; -fx-text-fill: white; -fx-background-radius: 8;");
        shopkeeperBtn.setPrefWidth(400);

        Button customerBtn = new Button("Use App as Customer");
        customerBtn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 22));
        customerBtn.setStyle("-fx-background-color: #228B22; -fx-text-fill: white; -fx-background-radius: 8;");
        customerBtn.setPrefWidth(400);
        customerBtn.setOnAction(e -> showCustomerLoginPage());

        root.getChildren().addAll(logoBox, shopkeeperBtn, customerBtn);

        Scene scene = new Scene(root, 1500, 800);
        primaryStage.setScene(scene);
        primaryStage.setTitle("PayNova");
        primaryStage.setFullScreen(true);
        primaryStage.show();
    }

    private void showCustomerLoginPage() {
        VBox root = new VBox(30);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(40));
        root.setStyle("-fx-background-color: linear-gradient(to bottom right, #f8fafc, #b2e0fc);");

        Label prompt = new Label("Enter your phone number");
        prompt.setFont(Font.font("Segoe UI", FontWeight.BOLD, 24));
        prompt.setTextFill(Color.web("#111"));

        HBox phoneRow = new HBox(10);
        phoneRow.setAlignment(Pos.CENTER);
        Label countryCode = new Label("+91");
        countryCode.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));
        TextField phoneField = new TextField();
        phoneField.setPromptText("Enter your phone number");
        phoneField.setFont(Font.font("Segoe UI", 20));
        phoneField.setPrefWidth(250);
        phoneRow.getChildren().addAll(countryCode, phoneField);

        Button getStartedBtn = new Button("Get Started");
        getStartedBtn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 22));
        getStartedBtn.setStyle("-fx-background-color: #e53935; -fx-text-fill: white; -fx-background-radius: 8;");
        getStartedBtn.setPrefWidth(200);
        getStartedBtn.setOnAction(e -> showCustomerDashboardPage(phoneField.getText()));

        root.getChildren().addAll(prompt, phoneRow, getStartedBtn);

        Scene scene = new Scene(root, 1500, 800);
        primaryStage.setScene(scene);
    }

    private void showCustomerDashboardPage(String phone) {
        VBox root = new VBox(30);
        root.setAlignment(Pos.TOP_CENTER);
        root.setPadding(new Insets(40));
        root.setStyle("-fx-background-color: #fff;");

        // Demo customer info (replace with real data as needed)
        String customerName = "Rahul Sharma";
        String address = "Mumbai, MH";
        String contact = phone.isEmpty() ? "9123456789" : phone;

        Label nameLabel = new Label(customerName);
        nameLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 32));
        nameLabel.setTextFill(Color.web("#22223b"));

        Label addressLabel = new Label("Address: " + address);
        addressLabel.setFont(Font.font("Segoe UI", 20));
        addressLabel.setTextFill(Color.web("#22223b"));

        Label contactLabel = new Label("Contact: " + contact);
        contactLabel.setFont(Font.font("Segoe UI", 20));
        contactLabel.setTextFill(Color.web("#22223b"));

        // Payment due table
        Label dueTitle = new Label("Payment Due");
        dueTitle.setFont(Font.font("Segoe UI", FontWeight.BOLD, 24));
        dueTitle.setTextFill(Color.web("#e53935"));

        TableView<PaymentDue> table = new TableView<>();
        table.setPrefWidth(500);

        TableColumn<PaymentDue, String> dateCol = new TableColumn<>("Date");
        dateCol.setCellValueFactory(data -> data.getValue().dateProperty());

        TableColumn<PaymentDue, String> descCol = new TableColumn<>("Description");
        descCol.setCellValueFactory(data -> data.getValue().descProperty());

        TableColumn<PaymentDue, String> amountCol = new TableColumn<>("Amount");
        amountCol.setCellValueFactory(data -> data.getValue().amountProperty());

        table.getColumns().addAll(dateCol, descCol, amountCol);

        // Demo data
        table.getItems().addAll(
            new PaymentDue("2024-06-01", "Groceries", "₹1,200"),
            new PaymentDue("2024-06-05", "Stationery", "₹300"),
            new PaymentDue("2024-06-10", "Snacks", "₹150")
        );

        root.getChildren().addAll(nameLabel, addressLabel, contactLabel, dueTitle, table);

        Scene scene = new Scene(root, 1500, 800);
        primaryStage.setScene(scene);
    }

    // Helper class for payment due table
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

    public static void main(String[] args) {
        launch(args);
    }

    private static void launch(String[] args) {
        
    }
}
