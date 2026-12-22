package com.devyani.Home;

import javafx.beans.property.SimpleStringProperty;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.cell.PropertyValueFactory;

public class TransactionHistoryPage {
    private Stage primaryStage;
    private Scene transactionHistoryScene, payToContactScene, scanScene;
    private ObservableList<TransactionRecord> transactionData;

    
    public void show(Stage stage) {
        this.primaryStage = stage;
        initializeTransactionData();
        transactionHistoryScene = buildTransactionHistoryScene();
        payToContactScene = buildPayToContactScene();
        scanScene = buildScanScene();

        primaryStage.setTitle("PayNova - Transaction History");
        primaryStage.setScene(transactionHistoryScene);
        primaryStage.setMaximized(true);
        primaryStage.setFullScreen(true);
        primaryStage.show();
    }

    private void initializeTransactionData() {
        transactionData = FXCollections.observableArrayList();
        
        // Add sample transaction data (oldest to newest)
        transactionData.addAll(
            new TransactionRecord("2024-01-15 14:30:25", "Grocery Store", "₹1,250", "Debited", "Payment", "Completed"),
            new TransactionRecord("2024-01-20 09:15:10", "Rahul Sharma", "₹500", "Credited", "Received", "Completed"),
            new TransactionRecord("2024-01-25 16:45:30", "Petrol Pump", "₹800", "Debited", "Payment", "Completed"),
            new TransactionRecord("2024-02-01 11:20:15", "Priya Patel", "₹1,000", "Credited", "Received", "Completed"),
            new TransactionRecord("2024-02-05 13:10:45", "Restaurant", "₹650", "Debited", "Payment", "Completed"),
            new TransactionRecord("2024-02-10 10:30:20", "Amit Kumar", "₹750", "Credited", "Received", "Completed"),
            new TransactionRecord("2024-02-15 15:25:35", "Shopping Mall", "₹2,100", "Debited", "Payment", "Completed"),
            new TransactionRecord("2024-02-20 08:45:50", "Sneha Joshi", "₹300", "Credited", "Received", "Completed"),
            new TransactionRecord("2024-02-25 12:15:25", "Medical Store", "₹450", "Debited", "Payment", "Completed"),
            new TransactionRecord("2024-03-01 14:20:10", "Prachi Nemane", "₹900", "Credited", "Received", "Completed"),
            new TransactionRecord("2024-03-05 16:30:45", "Coffee Shop", "₹180", "Debited", "Payment", "Completed"),
            new TransactionRecord("2024-03-10 09:50:30", "Devyani Gunjal", "₹1,500", "Credited", "Received", "Completed"),
            new TransactionRecord("2024-03-15 11:40:15", "Book Store", "₹320", "Debited", "Payment", "Completed"),
            new TransactionRecord("2024-03-20 13:25:40", "John Smith", "₹600", "Credited", "Received", "Completed"),
            new TransactionRecord("2024-03-25 15:10:55", "Movie Theater", "₹400", "Debited", "Payment", "Completed"),
            new TransactionRecord("2024-03-30 10:35:20", "Sarah Johnson", "₹850", "Credited", "Received", "Completed"),
            new TransactionRecord("2024-04-01 12:45:30", "Gym Membership", "₹1,200", "Debited", "Payment", "Completed"),
            new TransactionRecord("2024-04-05 14:20:15", "Mike Wilson", "₹700", "Credited", "Received", "Completed"),
            new TransactionRecord("2024-04-10 16:15:40", "Electronics Store", "₹3,500", "Debited", "Payment", "Completed"),
            new TransactionRecord("2024-04-15 09:30:25", "Emily Davis", "₹1,100", "Credited", "Received", "Completed"),
            new TransactionRecord("2024-04-20 11:55:50", "Pharmacy", "₹280", "Debited", "Payment", "Completed"),
            new TransactionRecord("2024-04-25 13:40:35", "David Brown", "₹950", "Credited", "Received", "Completed"),
            new TransactionRecord("2024-04-30 15:25:10", "Salon", "₹350", "Debited", "Payment", "Completed"),
            new TransactionRecord("2024-05-01 10:10:45", "Lisa Anderson", "₹650", "Credited", "Received", "Completed"),
            new TransactionRecord("2024-05-05 12:35:20", "Gas Station", "₹750", "Debited", "Payment", "Completed"),
            new TransactionRecord("2024-05-10 14:50:55", "Robert Taylor", "₹1,300", "Credited", "Received", "Completed"),
            new TransactionRecord("2024-05-15 16:20:30", "Clothing Store", "₹1,800", "Debited", "Payment", "Completed"),
            new TransactionRecord("2024-05-20 08:45:15", "Maria Garcia", "₹450", "Credited", "Received", "Completed"),
            new TransactionRecord("2024-05-25 10:30:40", "Bakery", "₹120", "Debited", "Payment", "Completed"),
            new TransactionRecord("2024-05-30 12:15:25", "James Wilson", "₹800", "Credited", "Received", "Completed"),
            new TransactionRecord("2024-06-01 14:40:50", "Hardware Store", "₹950", "Debited", "Payment", "Completed"),
            new TransactionRecord("2024-06-05 16:25:35", "Anna Thompson", "₹1,100", "Credited", "Received", "Completed"),
            new TransactionRecord("2024-06-10 09:50:20", "Laundry Service", "₹200", "Debited", "Payment", "Completed"),
            new TransactionRecord("2024-06-15 11:35:45", "Carlos Rodriguez", "₹750", "Credited", "Received", "Completed"),
            new TransactionRecord("2024-06-20 13:20:10", "Internet Bill", "₹1,500", "Debited", "Payment", "Completed"),
            new TransactionRecord("2024-06-25 15:05:35", "Sophie Martin", "₹600", "Credited", "Received", "Completed"),
            new TransactionRecord("2024-06-30 10:40:20", "Electricity Bill", "₹850", "Debited", "Payment", "Completed"),
            new TransactionRecord("2024-07-01 12:25:45", "Alex Johnson", "₹1,200", "Credited", "Received", "Completed"),
            new TransactionRecord("2024-07-05 14:10:30", "Water Bill", "₹300", "Debited", "Payment", "Completed"),
            new TransactionRecord("2024-07-10 16:35:15", "Emma Davis", "₹900", "Credited", "Received", "Completed"),
            new TransactionRecord("2024-07-15 08:20:40", "Mobile Recharge", "₹500", "Debited", "Payment", "Completed"),
            new TransactionRecord("2024-07-20 10:05:25", "Daniel Lee", "₹650", "Credited", "Received", "Completed"),
            new TransactionRecord("2024-07-25 11:50:50", "DTH Recharge", "₹400", "Debited", "Payment", "Completed"),
            new TransactionRecord("2024-07-30 13:35:35", "Olivia Brown", "₹1,100", "Credited", "Received", "Completed"),
            new TransactionRecord("2024-08-01 15:20:10", "Insurance Premium", "₹2,500", "Debited", "Payment", "Completed"),
            new TransactionRecord("2024-08-05 09:45:45", "William Smith", "₹800", "Credited", "Received", "Completed"),
            new TransactionRecord("2024-08-10 11:30:20", "School Fees", "₹3,000", "Debited", "Payment", "Completed"),
            new TransactionRecord("2024-08-15 13:15:55", "Isabella Garcia", "₹1,400", "Credited", "Received", "Completed"),
            new TransactionRecord("2024-08-20 15:00:30", "Car Service", "₹1,800", "Debited", "Payment", "Completed"),
            new TransactionRecord("2024-08-25 10:35:15", "Noah Martinez", "₹950", "Credited", "Received", "Completed"),
            new TransactionRecord("2024-08-30 12:20:40", "Home Repair", "₹2,200", "Debited", "Payment", "Completed"),
            new TransactionRecord("2024-09-01 14:05:25", "Ava Johnson", "₹1,300", "Credited", "Received", "Completed"),
            new TransactionRecord("2024-09-05 16:40:50", "Garden Supplies", "₹450", "Debited", "Payment", "Completed"),
            new TransactionRecord("2024-09-10 08:25:35", "Ethan Wilson", "₹700", "Credited", "Received", "Completed"),
            new TransactionRecord("2024-09-15 10:10:20", "Pet Food", "₹350", "Debited", "Payment", "Completed"),
            new TransactionRecord("2024-09-20 11:55:45", "Mia Anderson", "₹1,000", "Credited", "Received", "Completed"),
            new TransactionRecord("2024-09-25 13:40:10", "Furniture Store", "₹4,500", "Debited", "Payment", "Completed"),
            new TransactionRecord("2024-09-30 15:25:35", "Lucas Taylor", "₹1,600", "Credited", "Received", "Completed"),
            new TransactionRecord("2024-10-01 10:00:20", "Kitchen Appliances", "₹2,800", "Debited", "Payment", "Completed"),
            new TransactionRecord("2024-10-05 11:45:45", "Zoe Rodriguez", "₹1,200", "Credited", "Received", "Completed"),
            new TransactionRecord("2024-10-10 13:30:30", "Sports Equipment", "₹1,100", "Debited", "Payment", "Completed"),
            new TransactionRecord("2024-10-15 15:15:15", "Chloe Martin", "₹850", "Credited", "Received", "Completed"),
            new TransactionRecord("2024-10-20 09:50:40", "Jewelry Store", "₹5,000", "Debited", "Payment", "Completed"),
            new TransactionRecord("2024-10-25 11:35:25", "Aiden Thompson", "₹2,100", "Credited", "Received", "Completed"),
            new TransactionRecord("2024-10-30 13:20:50", "Watch Store", "₹3,200", "Debited", "Payment", "Completed"),
            new TransactionRecord("2024-11-01 15:05:35", "Layla Davis", "₹1,800", "Credited", "Received", "Completed"),
            new TransactionRecord("2024-11-05 10:40:20", "Shoe Store", "₹1,500", "Debited", "Payment", "Completed"),
            new TransactionRecord("2024-11-10 12:25:45", "Mason Wilson", "₹1,100", "Credited", "Received", "Completed"),
            new TransactionRecord("2024-11-15 14:10:30", "Optical Store", "₹2,300", "Debited", "Payment", "Completed"),
            new TransactionRecord("2024-11-20 16:35:15", "Scarlett Brown", "₹1,400", "Credited", "Received", "Completed"),
            new TransactionRecord("2024-11-25 08:20:40", "Dental Clinic", "₹1,800", "Debited", "Payment", "Completed"),
            new TransactionRecord("2024-11-30 10:05:25", "Sebastian Lee", "₹950", "Credited", "Received", "Completed"),
            new TransactionRecord("2024-12-01 11:50:50", "Hospital Bill", "₹8,500", "Debited", "Payment", "Completed"),
            new TransactionRecord("2024-12-05 13:35:35", "Victoria Garcia", "₹3,200", "Credited", "Received", "Completed"),
            new TransactionRecord("2024-12-10 15:20:10", "Pharmacy", "₹450", "Debited", "Payment", "Completed"),
            new TransactionRecord("2024-12-15 09:55:45", "Jackson Martinez", "₹1,100", "Credited", "Received", "Completed"),
            new TransactionRecord("2024-12-20 11:40:20", "Grocery Store", "₹1,800", "Debited", "Payment", "Completed"),
            new TransactionRecord("2024-12-25 13:25:55", "Sofia Johnson", "₹2,500", "Credited", "Received", "Completed"),
            new TransactionRecord("2024-12-30 15:10:30", "New Year Party", "₹1,200", "Debited", "Payment", "Completed")
        );
    }

    // 1. Main Transaction History Scene
    private Scene buildTransactionHistoryScene() {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: linear-gradient(to bottom right, #5db8f0, #b2e0fc);");

        // Top navigation bar
        HBox navBar = new HBox(20);
        navBar.setAlignment(Pos.CENTER_LEFT);
        navBar.setPadding(new Insets(15, 30, 15, 30));
        navBar.setStyle("-fx-background-color: white; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 2);");

        // Back and Forward buttons
        Button backBtn = createNavButton("←", "Back");
        Button forwardBtn = createNavButton("→", "Forward");
        
        backBtn.setOnAction(e -> {
            try {
                com.devyani.Home.PaymentDashboard dashboard = new com.devyani.Home.PaymentDashboard();
                dashboard.start(primaryStage);
            } catch (Exception ex) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Navigation Error");
                alert.setHeaderText("Could not go back to Payment Dashboard");
                alert.setContentText(ex.getMessage());
                alert.showAndWait();
            }
        });
        
        forwardBtn.setOnAction(e -> {
            try {
                com.devyani.Home.Usepage usepage = new com.devyani.Home.Usepage();
                // Show the Shopkeeper Dashboard scene directly
                primaryStage.setScene(usepage.getShopkeeperDashboardScene());
            } catch (Exception ex) {
                // Fallback: launch the dashboard via start()
                try {
                    com.devyani.Home.Usepage usepage = new com.devyani.Home.Usepage();
                    usepage.start(primaryStage);
                } catch (Exception ex2) {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Navigation Error");
                    alert.setHeaderText("Could not go back to Shopkeeper Dashboard");
                    alert.setContentText(ex2.getMessage());
                    alert.showAndWait();
                }
            }
        });

        // PayNova Logo
        ImageView logo = loadLogo(100);
        Label title = new Label("Transaction History");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 24));
        title.setTextFill(Color.web("#22223b"));

        navBar.getChildren().addAll(backBtn, forwardBtn, logo, title);

        // Transaction table
        VBox tableContainer = new VBox(20);
        tableContainer.setPadding(new Insets(20, 30, 30, 30));
        tableContainer.setStyle("-fx-background-color: transparent;");

        // Summary cards
        HBox summaryCards = new HBox(20);
        summaryCards.setAlignment(Pos.CENTER);

        VBox totalSpentCard = createSummaryCard("Total Spent", "₹45,680", "#e53935");
        VBox totalReceivedCard = createSummaryCard("Total Received", "₹38,950", "#4CAF50");
        VBox totalTransactionsCard = createSummaryCard("Total Transactions", "75", "#2196f3");

        summaryCards.getChildren().addAll(totalSpentCard, totalReceivedCard, totalTransactionsCard);

        // Transaction table
        TableView<TransactionRecord> transactionTable = createTransactionTable();

        tableContainer.getChildren().addAll(summaryCards, transactionTable);
        VBox.setVgrow(transactionTable, Priority.ALWAYS);

        root.setTop(navBar);
        root.setCenter(tableContainer);
        return new Scene(root, 1500, 800);
    }

    // 2. Pay to Contact Scene
    private Scene buildPayToContactScene() {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: linear-gradient(to bottom right, #5db8f0, #b2e0fc);");

        // Navigation
        HBox navBar = new HBox(20);
        navBar.setAlignment(Pos.CENTER_LEFT);
        navBar.setPadding(new Insets(15, 30, 15, 30));
        navBar.setStyle("-fx-background-color: white; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 2);");

        Button backBtn = createNavButton("←", "Back");
        backBtn.setOnAction(e -> primaryStage.setScene(transactionHistoryScene));
        
        ImageView logo = loadLogo(80);
        Label title = new Label("Pay to Contact");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 24));
        title.setTextFill(Color.web("#22223b"));

        navBar.getChildren().addAll(backBtn, logo, title);

        // Contact list
        VBox contactContainer = new VBox(20);
        contactContainer.setPadding(new Insets(30));
        contactContainer.setAlignment(Pos.TOP_CENTER);

        Label contactTitle = new Label("Select Contact to Pay");
        contactTitle.setFont(Font.font("Segoe UI", FontWeight.BOLD, 28));
        contactTitle.setTextFill(Color.web("#22223b"));

        // Contact list
        ListView<Contact> contactList = new ListView<>();
        contactList.setPrefHeight(500);
        contactList.setStyle("-fx-background-color: white; -fx-background-radius: 15; -fx-effect: dropshadow(gaussian, #b0b0b0, 15, 0.3, 0, 5);");

        ObservableList<Contact> contacts = FXCollections.observableArrayList(
            new Contact("Rahul Sharma", "+91 98765 43210", "rahul@email.com"),
            new Contact("Priya Patel", "+91 87654 32109", "priya@email.com"),
            new Contact("Amit Kumar", "+91 76543 21098", "amit@email.com"),
            new Contact("Sneha Joshi", "+91 65432 10987", "sneha@email.com"),
            new Contact("Prachi Nemane", "+91 54321 09876", "prachi@email.com"),
            new Contact("John Smith", "+91 43210 98765", "john@email.com"),
            new Contact("Sarah Johnson", "+91 32109 87654", "sarah@email.com"),
            new Contact("Mike Wilson", "+91 21098 76543", "mike@email.com"),
            new Contact("Emily Davis", "+91 10987 65432", "emily@email.com"),
            new Contact("David Brown", "+91 09876 54321", "david@email.com")
        );

        contactList.setItems(contacts);
        contactList.setCellFactory(param -> new ListCell<Contact>() {
            @Override
            protected void updateItem(Contact contact, boolean empty) {
                super.updateItem(contact, empty);
                if (empty || contact == null) {
                    setGraphic(null);
                } else {
                    VBox contactBox = new VBox(5);
                    contactBox.setPadding(new Insets(15));
                    contactBox.setStyle("-fx-background-color: #f8f9fa; -fx-background-radius: 10;");

                    Label nameLabel = new Label(contact.getName());
                    nameLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
                    nameLabel.setTextFill(Color.web("#22223b"));

                    Label phoneLabel = new Label(contact.getPhone());
                    phoneLabel.setFont(Font.font("Segoe UI", 14));
                    phoneLabel.setTextFill(Color.web("#666"));

                    Label emailLabel = new Label(contact.getEmail());
                    emailLabel.setFont(Font.font("Segoe UI", 12));
                    emailLabel.setTextFill(Color.web("#999"));

                    contactBox.getChildren().addAll(nameLabel, phoneLabel, emailLabel);
                    setGraphic(contactBox);
                }
            }
        });

        contactList.setOnMouseClicked(e -> {
            Contact selected = contactList.getSelectionModel().getSelectedItem();
            if (selected != null) {
                showPaymentDialog(selected);
            }
        });

        contactContainer.getChildren().addAll(contactTitle, contactList);

        root.setTop(navBar);
        root.setCenter(contactContainer);
        return new Scene(root, 1500, 800);
    }

    // 3. Scan QR Scene
    private Scene buildScanScene() {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: linear-gradient(to bottom right, #5db8f0, #b2e0fc);");

        // Navigation
        HBox navBar = new HBox(20);
        navBar.setAlignment(Pos.CENTER_LEFT);
        navBar.setPadding(new Insets(15, 30, 15, 30));
        navBar.setStyle("-fx-background-color: white; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 2);");

        Button backBtn = createNavButton("←", "Back");
        backBtn.setOnAction(e -> primaryStage.setScene(transactionHistoryScene));
        
        ImageView logo = loadLogo(80);
        Label title = new Label("Scan QR Code");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 24));
        title.setTextFill(Color.web("#22223b"));

        navBar.getChildren().addAll(backBtn, logo, title);

        // Scan content
        VBox scanContainer = new VBox(30);
        scanContainer.setPadding(new Insets(50));
        scanContainer.setAlignment(Pos.CENTER);

        Label scanTitle = new Label("Scan QR Code to Pay");
        scanTitle.setFont(Font.font("Segoe UI", FontWeight.BOLD, 32));
        scanTitle.setTextFill(Color.web("#22223b"));

        // QR Scanner placeholder
        VBox scannerBox = new VBox(20);
        scannerBox.setAlignment(Pos.CENTER);
        scannerBox.setPadding(new Insets(40));
        scannerBox.setPrefSize(300, 300);
        scannerBox.setStyle("-fx-background-color: white; -fx-background-radius: 20; -fx-effect: dropshadow(gaussian, #b0b0b0, 20, 0.4, 0, 8);");

        Label scannerIcon = new Label("📱");
        scannerIcon.setFont(Font.font("Arial", 80));
        scannerIcon.setStyle("-fx-text-fill: #2196f3;");

        Label scannerText = new Label("QR Scanner Active");
        scannerText.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
        scannerText.setTextFill(Color.web("#666"));

        Label scannerHint = new Label("Point camera at QR code");
        scannerHint.setFont(Font.font("Segoe UI", 14));
        scannerHint.setTextFill(Color.web("#999"));

        scannerBox.getChildren().addAll(scannerIcon, scannerText, scannerHint);

        // Scan buttons
        HBox scanButtons = new HBox(20);
        scanButtons.setAlignment(Pos.CENTER);

        Button uploadBtn = createActionButton("Upload QR", "📁");
        uploadBtn.setOnAction(e -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Upload QR");
            alert.setHeaderText("QR Code Upload");
            alert.setContentText("This would open file picker to upload QR code image.");
            alert.showAndWait();
        });

        Button generateBtn = createActionButton("Generate QR", "🔄");
        generateBtn.setOnAction(e -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Generate QR");
            alert.setHeaderText("QR Code Generation");
            alert.setContentText("This would generate a QR code for receiving payments.");
            alert.showAndWait();
        });

        scanButtons.getChildren().addAll(uploadBtn, generateBtn);

        scanContainer.getChildren().addAll(scanTitle, scannerBox, scanButtons);

        root.setTop(navBar);
        root.setCenter(scanContainer);
        return new Scene(root, 1300, 800);
    }

    // Helper methods
    private ImageView loadLogo(double height) {
        ImageView logo = new ImageView();
        try {
            Image image = new Image(getClass().getResourceAsStream("/Icons/paynova.png"));
            logo.setImage(image);
        } catch (Exception e) {
            logo.setStyle("-fx-background-color: #e53935; -fx-background-radius: 20;");
        }
        logo.setFitHeight(height);
        logo.setPreserveRatio(true);
        return logo;
    }

    private Button createNavButton(String text, String tooltip) {
        Button btn = new Button(text);
        btn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));
        btn.setPrefSize(50, 50);
        btn.setStyle(
            "-fx-background-color: #f0f0f0;"
            + "-fx-text-fill: #333;"
            + "-fx-background-radius: 25;"
            + "-fx-border-color: #ddd;"
            + "-fx-border-radius: 25;"
            + "-fx-border-width: 1;"
            + "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 5, 0, 0, 2);"
        );

        btn.setOnMouseEntered(e -> {
            btn.setStyle(
                "-fx-background-color: #e3f2fd;"
                + "-fx-text-fill: #333;"
                + "-fx-background-radius: 25;"
                + "-fx-border-color: #2196f3;"
                + "-fx-border-radius: 25;"
                + "-fx-border-width: 1;"
                + "-fx-effect: dropshadow(gaussian, #2196f3, 8, 0.3, 0, 3);"
            );
        });

        btn.setOnMouseExited(e -> {
            btn.setStyle(
                "-fx-background-color: #f0f0f0;"
                + "-fx-text-fill: #333;"
                + "-fx-background-radius: 25;"
                + "-fx-border-color: #ddd;"
                + "-fx-border-radius: 25;"
                + "-fx-border-width: 1;"
                + "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 5, 0, 0, 2);"
            );
        });

        Tooltip tooltipObj = new Tooltip(tooltip);
        btn.setTooltip(tooltipObj);

        return btn;
    }

    private Button createActionButton(String text, String icon) {
        Button btn = new Button(icon + " " + text);
        btn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        btn.setPrefSize(150, 50);
        btn.setStyle(
            "-fx-background-color: white;"
            + "-fx-text-fill: #333;"
            + "-fx-background-radius: 10;"
            + "-fx-border-color: #ddd;"
            + "-fx-border-radius: 10;"
            + "-fx-border-width: 1;"
            + "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 8, 0, 0, 3);"
        );

        btn.setOnMouseEntered(e -> {
            btn.setStyle(
                "-fx-background-color: #e3f2fd;"
                + "-fx-text-fill: #333;"
                + "-fx-background-radius: 10;"
                + "-fx-border-color: #2196f3;"
                + "-fx-border-radius: 10;"
                + "-fx-border-width: 1;"
                + "-fx-effect: dropshadow(gaussian, #2196f3, 12, 0.4, 0, 4);"
            );
        });

        btn.setOnMouseExited(e -> {
            btn.setStyle(
                "-fx-background-color: white;"
                + "-fx-text-fill: #333;"
                + "-fx-background-radius: 10;"
                + "-fx-border-color: #ddd;"
                + "-fx-border-radius: 10;"
                + "-fx-border-width: 1;"
                + "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 8, 0, 0, 3);"
            );
        });

        return btn;
    }

    private VBox createSummaryCard(String title, String value, String color) {
        VBox card = new VBox(10);
        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(20));
        card.setPrefSize(200, 120);
        card.setStyle(
            "-fx-background-color: white;"
            + "-fx-background-radius: 15;"
            + "-fx-effect: dropshadow(gaussian, #b0b0b0, 15, 0.3, 0, 5);"
        );

        Label titleLabel = new Label(title);
        titleLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        titleLabel.setTextFill(Color.web("#666"));

        Label valueLabel = new Label(value);
        valueLabel.setFont(Font.font("Segoe UI", FontWeight.EXTRA_BOLD, 24));
        valueLabel.setTextFill(Color.web(color));

        card.getChildren().addAll(titleLabel, valueLabel);
        return card;
    }

    private TableView<TransactionRecord> createTransactionTable() {
        TableView<TransactionRecord> table = new TableView<>();
        table.setStyle("-fx-background-color: white; -fx-background-radius: 15; -fx-effect: dropshadow(gaussian, #b0b0b0, 15, 0.3, 0, 5);");

        // Date and Time column
        TableColumn<TransactionRecord, String> dateTimeCol = new TableColumn<>("Date & Time");
        dateTimeCol.setCellValueFactory(new PropertyValueFactory<>("dateTime"));
        dateTimeCol.setPrefWidth(150);

        // Contact/Description column
        TableColumn<TransactionRecord, String> contactCol = new TableColumn<>("Contact/Description");
        contactCol.setCellValueFactory(new PropertyValueFactory<>("contact"));
        contactCol.setPrefWidth(200);

        // Amount column
        TableColumn<TransactionRecord, String> amountCol = new TableColumn<>("Amount");
        amountCol.setCellValueFactory(new PropertyValueFactory<>("amount"));
        amountCol.setPrefWidth(120);

        // Type column
        TableColumn<TransactionRecord, String> typeCol = new TableColumn<>("Type");
        typeCol.setCellValueFactory(new PropertyValueFactory<>("type"));
        typeCol.setPrefWidth(100);
        typeCol.setCellFactory(column -> new TableCell<TransactionRecord, String>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setGraphic(null);
                } else {
                    Label label = new Label(item);
                    label.setStyle("-fx-background-radius: 10; -fx-padding: 5 10; -fx-font-size: 12px;");
                    
                    if ("Debited".equals(item)) {
                        label.setStyle(label.getStyle() + "-fx-background-color: #ffebee; -fx-text-fill: #e53935;");
                    } else {
                        label.setStyle(label.getStyle() + "-fx-background-color: #e8f5e8; -fx-text-fill: #4CAF50;");
                    }
                    setGraphic(label);
                }
            }
        });

        // Category column
        TableColumn<TransactionRecord, String> categoryCol = new TableColumn<>("Category");
        categoryCol.setCellValueFactory(new PropertyValueFactory<>("category"));
        categoryCol.setPrefWidth(120);

        // Status column
        TableColumn<TransactionRecord, String> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));
        statusCol.setPrefWidth(100);
        statusCol.setCellFactory(column -> new TableCell<TransactionRecord, String>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setGraphic(null);
                } else {
                    Label label = new Label(item);
                    label.setStyle("-fx-background-radius: 10; -fx-padding: 5 10; -fx-font-size: 12px; -fx-background-color: #e8f5e8; -fx-text-fill: #4CAF50;");
                    setGraphic(label);
                }
            }
        });

        table.getColumns().addAll(dateTimeCol, contactCol, amountCol, typeCol, categoryCol, statusCol);
        table.setItems(transactionData);

        return table;
    }

    private void showFilterDialog() {
        Stage dialog = new Stage();
        dialog.initModality(Modality.APPLICATION_MODAL);
        dialog.setTitle("Filter Transactions");

        VBox dialogContent = new VBox(20);
        dialogContent.setPadding(new Insets(30));
        dialogContent.setStyle("-fx-background-color: white;");

        Label titleLabel = new Label("Filter Transactions");
        titleLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));

        // Date range
        VBox dateBox = new VBox(10);
        Label dateLabel = new Label("Date Range:");
        dateLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));
        
        DatePicker startDate = new DatePicker();
        startDate.setPromptText("Start Date");
        DatePicker endDate = new DatePicker();
        endDate.setPromptText("End Date");
        
        dateBox.getChildren().addAll(dateLabel, startDate, endDate);

        // Transaction type
        VBox typeBox = new VBox(10);
        Label typeLabel = new Label("Transaction Type:");
        typeLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));
        
        ComboBox<String> typeCombo = new ComboBox<>();
        typeCombo.getItems().addAll("All", "Debited", "Credited");
        typeCombo.setValue("All");
        
        typeBox.getChildren().addAll(typeLabel, typeCombo);

        // Amount range
        VBox amountBox = new VBox(10);
        Label amountLabel = new Label("Amount Range:");
        amountLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));
        
        TextField minAmount = new TextField();
        minAmount.setPromptText("Minimum Amount");
        TextField maxAmount = new TextField();
        maxAmount.setPromptText("Maximum Amount");
        
        amountBox.getChildren().addAll(amountLabel, minAmount, maxAmount);

        // Apply button
        Button applyBtn = new Button("Apply Filter");
        applyBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-background-radius: 8;");
        applyBtn.setOnAction(e -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Filter Applied");
            alert.setHeaderText("Transaction Filter");
            alert.setContentText("Filter has been applied to the transaction list.");
            alert.showAndWait();
            dialog.close();
        });

        dialogContent.getChildren().addAll(titleLabel, dateBox, typeBox, amountBox, applyBtn);

        Scene dialogScene = new Scene(dialogContent, 400, 500);
        dialog.setScene(dialogScene);
        dialog.showAndWait();
    }

    private void showPaymentDialog(Contact contact) {
        Stage dialog = new Stage();
        dialog.initModality(Modality.APPLICATION_MODAL);
        dialog.setTitle("Pay to " + contact.getName());

        VBox dialogContent = new VBox(20);
        dialogContent.setPadding(new Insets(30));
        dialogContent.setStyle("-fx-background-color: white;");

        Label titleLabel = new Label("Pay to " + contact.getName());
        titleLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));

        Label contactInfo = new Label(contact.getPhone() + "\n" + contact.getEmail());
        contactInfo.setFont(Font.font("Segoe UI", 14));
        contactInfo.setTextFill(Color.web("#666"));

        TextField amountField = new TextField();
        amountField.setPromptText("Enter amount");
        amountField.setFont(Font.font("Segoe UI", 16));
        amountField.setPrefHeight(45);

        TextArea noteField = new TextArea();
        noteField.setPromptText("Add a note (optional)");
        noteField.setPrefRowCount(3);
        noteField.setWrapText(true);

        Button payBtn = new Button("Pay Now");
        payBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-background-radius: 8; -fx-font-size: 16px;");
        payBtn.setPrefHeight(45);
        payBtn.setOnAction(e -> {
            String amount = amountField.getText().trim();
            if (amount.isEmpty()) {
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("Warning");
                alert.setHeaderText("Amount Required");
                alert.setContentText("Please enter an amount to pay.");
                alert.showAndWait();
            } else {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Payment Successful");
                alert.setHeaderText("Payment Sent");
                alert.setContentText("₹" + amount + " has been sent to " + contact.getName());
                alert.showAndWait();
                dialog.close();
                primaryStage.setScene(transactionHistoryScene);
            }
        });

        dialogContent.getChildren().addAll(titleLabel, contactInfo, amountField, noteField, payBtn);

        Scene dialogScene = new Scene(dialogContent, 400, 500);
        dialog.setScene(dialogScene);
        dialog.showAndWait();
    }

    // Data classes
    public static class TransactionRecord {
        private final SimpleStringProperty dateTime;
        private final SimpleStringProperty contact;
        private final SimpleStringProperty amount;
        private final SimpleStringProperty type;
        private final SimpleStringProperty category;
        private final SimpleStringProperty status;

        public TransactionRecord(String dateTime, String contact, String amount, String type, String category, String status) {
            this.dateTime = new SimpleStringProperty(dateTime);
            this.contact = new SimpleStringProperty(contact);
            this.amount = new SimpleStringProperty(amount);
            this.type = new SimpleStringProperty(type);
            this.category = new SimpleStringProperty(category);
            this.status = new SimpleStringProperty(status);
        }

        public SimpleStringProperty dateTimeProperty() { return dateTime; }
        public SimpleStringProperty contactProperty() { return contact; }
        public SimpleStringProperty amountProperty() { return amount; }
        public SimpleStringProperty typeProperty() { return type; }
        public SimpleStringProperty categoryProperty() { return category; }
        public SimpleStringProperty statusProperty() { return status; }
    }

    public static class Contact {
        private final String name;
        private final String phone;
        private final String email;

        public Contact(String name, String phone, String email) {
            this.name = name;
            this.phone = phone;
            this.email = email;
        }

        public String getName() { return name; }
        public String getPhone() { return phone; }
        public String getEmail() { return email; }

        @Override
        public String toString() {
            return name;
        }
    }

    public static void main(String[] args) {
        javafx.application.Application.launch(args);
    }
} 