package com.devyani.controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import javafx.stage.Stage;
import javafx.print.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.cell.PropertyValueFactory;
import com.devyani.Home.Thankyou;

public class AllPaymentReceipt {
    private Stage primaryStage;
    private Scene receiptListScene, receiptDetailScene;
    private ObservableList<PaymentReceipt> receiptData;
    private int currentReceiptIndex = 0;

    // Remove @Override since AllPaymentReceipt does not extend Application
    public void start(Stage stage) {
        this.primaryStage = stage;
        initializeReceiptData();
        receiptListScene = buildReceiptListScene();
        receiptDetailScene = buildReceiptDetailScene();

        primaryStage.setTitle("PayNova - All Payment Receipts");
        primaryStage.setScene(receiptListScene);
        primaryStage.setMaximized(true);
        primaryStage.setFullScreen(true);
        primaryStage.show();
    }

    private void initializeReceiptData() {
        receiptData = FXCollections.observableArrayList();
        
        // Add sample receipt data (oldest to newest) - All payments completed
        receiptData.addAll(
            new PaymentReceipt("RCP-001", "2024-01-15 14:30:25", "Rahul Sharma", "₹1,250", "Grocery Store", "Completed", "Cash", "All items purchased"),
            new PaymentReceipt("RCP-002", "2024-01-20 09:15:10", "Priya Patel", "₹500", "Personal Transfer", "Completed", "UPI", "Lunch payment"),
            new PaymentReceipt("RCP-003", "2024-01-25 16:45:30", "Amit Kumar", "₹800", "Petrol Pump", "Completed", "Card", "Fuel payment"),
            new PaymentReceipt("RCP-004", "2024-02-01 11:20:15", "Sneha Joshi", "₹1,000", "Restaurant", "Completed", "UPI", "Dinner payment"),
            new PaymentReceipt("RCP-005", "2024-02-05 13:10:45", "Prachi Nemane", "₹650", "Shopping Mall", "Completed", "Card", "Clothing purchase"),
            new PaymentReceipt("RCP-006", "2024-02-10 10:30:20", "John Smith", "₹750", "Medical Store", "Completed", "Cash", "Medicine purchase"),
            new PaymentReceipt("RCP-007", "2024-02-15 15:25:35", "Sarah Johnson", "₹2,100", "Electronics Store", "Completed", "Card", "Mobile phone"),
            new PaymentReceipt("RCP-008", "2024-02-20 08:45:50", "Mike Wilson", "₹300", "Coffee Shop", "Completed", "UPI", "Coffee and snacks"),
            new PaymentReceipt("RCP-009", "2024-02-25 12:15:25", "Emily Davis", "₹450", "Book Store", "Completed", "Cash", "Textbooks"),
            new PaymentReceipt("RCP-010", "2024-03-01 14:20:10", "David Brown", "₹900", "Movie Theater", "Completed", "Card", "Movie tickets"),
            new PaymentReceipt("RCP-011", "2024-03-05 16:30:45", "Lisa Anderson", "₹1,200", "Gym Membership", "Completed", "UPI", "Monthly membership"),
            new PaymentReceipt("RCP-012", "2024-03-10 09:50:30", "Robert Taylor", "₹700", "Gas Station", "Completed", "Card", "Fuel payment"),
            new PaymentReceipt("RCP-013", "2024-03-15 11:40:15", "Maria Garcia", "₹1,800", "Clothing Store", "Completed", "UPI", "Winter clothes"),
            new PaymentReceipt("RCP-014", "2024-03-20 13:25:40", "James Wilson", "₹950", "Hardware Store", "Completed", "Cash", "Tools and equipment"),
            new PaymentReceipt("RCP-015", "2024-03-25 15:10:55", "Anna Thompson", "₹1,100", "Laundry Service", "Completed", "UPI", "Dry cleaning"),
            new PaymentReceipt("RCP-016", "2024-03-30 10:35:20", "Carlos Rodriguez", "₹1,500", "Internet Bill", "Completed", "Card", "Monthly internet bill"),
            new PaymentReceipt("RCP-017", "2024-04-01 12:45:30", "Sophie Martin", "₹600", "Electricity Bill", "Completed", "UPI", "Monthly electricity"),
            new PaymentReceipt("RCP-018", "2024-04-05 14:20:15", "Alex Johnson", "₹850", "Water Bill", "Completed", "Card", "Monthly water bill"),
            new PaymentReceipt("RCP-019", "2024-04-10 16:15:40", "Emma Davis", "₹1,300", "Mobile Recharge", "Completed", "UPI", "Prepaid recharge"),
            new PaymentReceipt("RCP-020", "2024-04-15 09:30:25", "Daniel Lee", "₹400", "DTH Recharge", "Completed", "Card", "TV recharge"),
            new PaymentReceipt("RCP-021", "2024-04-20 11:55:50", "Olivia Brown", "₹2,500", "Insurance Premium", "Completed", "UPI", "Health insurance"),
            new PaymentReceipt("RCP-022", "2024-04-25 13:40:35", "William Smith", "₹3,000", "School Fees", "Completed", "Card", "Annual school fees"),
            new PaymentReceipt("RCP-023", "2024-04-30 15:25:10", "Isabella Garcia", "₹1,800", "Car Service", "Completed", "UPI", "Car maintenance"),
            new PaymentReceipt("RCP-024", "2024-05-01 10:10:45", "Noah Martinez", "₹2,200", "Home Repair", "Completed", "Card", "Plumbing work"),
            new PaymentReceipt("RCP-025", "2024-05-05 12:35:20", "Ava Johnson", "₹1,300", "Garden Supplies", "Completed", "UPI", "Plants and soil"),
            new PaymentReceipt("RCP-026", "2024-05-10 14:50:55", "Ethan Wilson", "₹700", "Pet Food", "Completed", "Cash", "Pet supplies"),
            new PaymentReceipt("RCP-027", "2024-05-15 16:20:30", "Mia Anderson", "₹4,500", "Furniture Store", "Completed", "Card", "Sofa set"),
            new PaymentReceipt("RCP-028", "2024-05-20 08:45:15", "Lucas Taylor", "₹2,800", "Kitchen Appliances", "Completed", "UPI", "Microwave oven"),
            new PaymentReceipt("RCP-029", "2024-05-25 10:30:40", "Zoe Rodriguez", "₹1,100", "Sports Equipment", "Completed", "Card", "Gym equipment"),
            new PaymentReceipt("RCP-030", "2024-05-30 12:15:25", "Chloe Martin", "₹5,000", "Jewelry Store", "Completed", "UPI", "Gold necklace"),
            new PaymentReceipt("RCP-031", "2024-06-01 14:40:50", "Aiden Thompson", "₹3,200", "Watch Store", "Completed", "Card", "Luxury watch"),
            new PaymentReceipt("RCP-032", "2024-06-05 16:25:35", "Layla Davis", "₹1,500", "Shoe Store", "Completed", "UPI", "Running shoes"),
            new PaymentReceipt("RCP-033", "2024-06-10 09:50:20", "Mason Wilson", "₹2,300", "Optical Store", "Completed", "Card", "Eyeglasses"),
            new PaymentReceipt("RCP-034", "2024-06-15 11:35:45", "Scarlett Brown", "₹1,800", "Dental Clinic", "Completed", "UPI", "Dental treatment"),
            new PaymentReceipt("RCP-035", "2024-06-20 13:20:10", "Sebastian Lee", "₹8,500", "Hospital Bill", "Completed", "Card", "Medical treatment"),
            new PaymentReceipt("RCP-036", "2024-06-25 15:05:35", "Victoria Garcia", "₹450", "Pharmacy", "Completed", "UPI", "Prescription medicines"),
            new PaymentReceipt("RCP-037", "2024-06-30 10:40:20", "Jackson Martinez", "₹1,800", "Grocery Store", "Completed", "Cash", "Weekly groceries"),
            new PaymentReceipt("RCP-038", "2024-07-01 12:25:45", "Sofia Johnson", "₹2,500", "Restaurant", "Completed", "Card", "Family dinner"),
            new PaymentReceipt("RCP-039", "2024-07-05 14:10:30", "Henry Wilson", "₹1,200", "Movie Theater", "Completed", "UPI", "Movie tickets"),
            new PaymentReceipt("RCP-040", "2024-07-10 16:35:15", "Luna Davis", "₹900", "Coffee Shop", "Completed", "Cash", "Coffee and cake"),
            new PaymentReceipt("RCP-041", "2024-07-15 08:20:40", "Leo Brown", "₹1,600", "Book Store", "Completed", "Card", "Novels and magazines"),
            new PaymentReceipt("RCP-042", "2024-07-20 10:05:25", "Nora Garcia", "₹750", "Petrol Pump", "Completed", "UPI", "Fuel payment"),
            new PaymentReceipt("RCP-043", "2024-07-25 11:50:50", "Felix Rodriguez", "₹1,400", "Shopping Mall", "Completed", "Card", "Electronics"),
            new PaymentReceipt("RCP-044", "2024-07-30 13:35:35", "Ivy Thompson", "₹2,800", "Furniture Store", "Completed", "UPI", "Bed frame"),
            new PaymentReceipt("RCP-045", "2024-08-01 15:20:10", "Kai Anderson", "₹1,100", "Hardware Store", "Completed", "Cash", "DIY tools"),
            new PaymentReceipt("RCP-046", "2024-08-05 09:45:45", "Ruby Wilson", "₹950", "Laundry Service", "Completed", "Card", "Dry cleaning"),
            new PaymentReceipt("RCP-047", "2024-08-10 11:30:20", "Axel Davis", "₹1,700", "Internet Bill", "Completed", "UPI", "Monthly internet"),
            new PaymentReceipt("RCP-048", "2024-08-15 13:15:55", "Hazel Brown", "₹650", "Electricity Bill", "Completed", "Card", "Monthly electricity"),
            new PaymentReceipt("RCP-049", "2024-08-20 15:00:30", "Finn Garcia", "₹850", "Water Bill", "Completed", "UPI", "Monthly water"),
            new PaymentReceipt("RCP-050", "2024-08-25 10:35:15", "Willow Rodriguez", "₹1,200", "Mobile Recharge", "Completed", "Cash", "Prepaid recharge"),
            new PaymentReceipt("RCP-051", "2024-08-30 12:20:40", "River Thompson", "₹500", "DTH Recharge", "Completed", "Card", "TV recharge"),
            new PaymentReceipt("RCP-052", "2024-09-01 14:05:25", "Sky Anderson", "₹3,500", "Insurance Premium", "Completed", "UPI", "Life insurance"),
            new PaymentReceipt("RCP-053", "2024-09-05 16:40:50", "Ocean Wilson", "₹4,000", "School Fees", "Completed", "Card", "Annual fees"),
            new PaymentReceipt("RCP-054", "2024-09-10 08:25:35", "Forest Davis", "₹2,100", "Car Service", "Completed", "UPI", "Car repair"),
            new PaymentReceipt("RCP-055", "2024-09-15 10:10:20", "Meadow Brown", "₹1,800", "Home Repair", "Completed", "Cash", "Electrical work"),
            new PaymentReceipt("RCP-056", "2024-09-20 11:55:45", "Storm Garcia", "₹1,300", "Garden Supplies", "Completed", "Card", "Garden tools"),
            new PaymentReceipt("RCP-057", "2024-09-25 13:40:10", "Thunder Rodriguez", "₹800", "Pet Food", "Completed", "UPI", "Pet supplies"),
            new PaymentReceipt("RCP-058", "2024-09-30 15:25:35", "Lightning Thompson", "₹6,000", "Furniture Store", "Completed", "Cash", "Dining table"),
            new PaymentReceipt("RCP-059", "2024-10-01 10:00:20", "Rain Anderson", "₹3,800", "Kitchen Appliances", "Completed", "Card", "Refrigerator"),
            new PaymentReceipt("RCP-060", "2024-10-05 11:45:45", "Cloud Wilson", "₹1,500", "Sports Equipment", "Completed", "UPI", "Tennis racket"),
            new PaymentReceipt("RCP-061", "2024-10-10 13:30:30", "Sun Davis", "₹7,500", "Jewelry Store", "Completed", "Cash", "Diamond ring"),
            new PaymentReceipt("RCP-062", "2024-10-15 15:15:15", "Moon Brown", "₹4,200", "Watch Store", "Completed", "Card", "Smart watch"),
            new PaymentReceipt("RCP-063", "2024-10-20 09:50:40", "Star Garcia", "₹2,000", "Shoe Store", "Completed", "UPI", "Formal shoes"),
            new PaymentReceipt("RCP-064", "2024-10-25 11:35:25", "Galaxy Rodriguez", "₹2,800", "Optical Store", "Completed", "Cash", "Contact lenses"),
            new PaymentReceipt("RCP-065", "2024-10-30 13:20:50", "Nebula Thompson", "₹2,500", "Dental Clinic", "Completed", "Card", "Dental surgery"),
            new PaymentReceipt("RCP-066", "2024-11-01 15:05:35", "Comet Anderson", "₹12,000", "Hospital Bill", "Completed", "UPI", "Surgery payment"),
            new PaymentReceipt("RCP-067", "2024-11-05 10:40:20", "Meteor Wilson", "₹600", "Pharmacy", "Completed", "Cash", "Medicines"),
            new PaymentReceipt("RCP-068", "2024-11-10 12:25:45", "Asteroid Davis", "₹2,200", "Grocery Store", "Completed", "Card", "Monthly groceries"),
            new PaymentReceipt("RCP-069", "2024-11-15 14:10:30", "Planet Brown", "₹3,500", "Restaurant", "Completed", "UPI", "Wedding anniversary"),
            new PaymentReceipt("RCP-070", "2024-11-20 16:35:15", "Solar Garcia", "₹1,800", "Movie Theater", "Completed", "Cash", "Movie tickets"),
            new PaymentReceipt("RCP-071", "2024-11-25 08:20:40", "Lunar Rodriguez", "₹1,100", "Coffee Shop", "Completed", "Card", "Coffee and snacks"),
            new PaymentReceipt("RCP-072", "2024-11-30 10:05:25", "Cosmic Thompson", "₹2,000", "Book Store", "Completed", "UPI", "Educational books"),
            new PaymentReceipt("RCP-073", "2024-12-01 11:50:50", "Universal Anderson", "₹900", "Petrol Pump", "Completed", "Cash", "Fuel payment"),
            new PaymentReceipt("RCP-074", "2024-12-05 13:35:35", "Infinite Wilson", "₹3,200", "Shopping Mall", "Completed", "Card", "Christmas shopping"),
            new PaymentReceipt("RCP-075", "2024-12-10 15:20:10", "Eternal Davis", "₹4,500", "Furniture Store", "Completed", "UPI", "Christmas tree"),
            new PaymentReceipt("RCP-076", "2024-12-15 09:55:45", "Timeless Brown", "₹1,700", "Hardware Store", "Completed", "Cash", "Home improvement"),
            new PaymentReceipt("RCP-077", "2024-12-20 11:40:20", "Endless Garcia", "₹1,200", "Laundry Service", "Completed", "Card", "Dry cleaning"),
            new PaymentReceipt("RCP-078", "2024-12-25 13:25:55", "Limitless Rodriguez", "₹2,000", "Internet Bill", "Completed", "UPI", "Annual internet"),
            new PaymentReceipt("RCP-079", "2024-12-28 15:10:30", "Boundless Thompson", "₹800", "Electricity Bill", "Completed", "Cash", "Monthly electricity"),
            new PaymentReceipt("RCP-080", "2024-12-30 10:45:15", "Unlimited Anderson", "₹1,500", "New Year Party", "Completed", "Card", "Party expenses")
        );
    }

    // 1. Receipt List Scene
    private Scene buildReceiptListScene() {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: linear-gradient(to bottom right, #5db8f0, #b2e0fc);");

        // Top navigation bar
        HBox navBar = new HBox(20);
        navBar.setAlignment(Pos.CENTER_LEFT);
        navBar.setPadding(new Insets(15, 30, 15, 30));
        navBar.setStyle("-fx-background-color: white; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 2);");

        // PayNova Logo
        ImageView logo = loadLogo(120);
        Label title = new Label("All Payment Receipts");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 24));
        title.setTextFill(Color.web("#22223b"));

        // Thank You button
        Button thankYouBtn = createActionButton("Thank You", "🎉");
        thankYouBtn.setOnAction(e -> openThankYouPage());

        navBar.getChildren().addAll(logo, title, thankYouBtn);

        // Receipt table
        VBox tableContainer = new VBox(20);
        tableContainer.setPadding(new Insets(20, 30, 30, 30));
        tableContainer.setStyle("-fx-background-color: transparent;");

        // Summary cards
        HBox summaryCards = new HBox(20);
        summaryCards.setAlignment(Pos.CENTER);

        VBox totalReceiptsCard = createSummaryCard("Total Receipts", "80", "#2196f3");
        VBox totalAmountCard = createSummaryCard("Total Amount", "₹2,45,680", "#4CAF50");
        VBox completedPaymentsCard = createSummaryCard("Completed Payments", "80", "#4CAF50");
        VBox pendingPaymentsCard = createSummaryCard("Pending Payments", "0", "#e53935");

        summaryCards.getChildren().addAll(totalReceiptsCard, totalAmountCard, completedPaymentsCard, pendingPaymentsCard);

        // Receipt table
        TableView<PaymentReceipt> receiptTable = createReceiptTable();

        tableContainer.getChildren().addAll(summaryCards, receiptTable);
        VBox.setVgrow(receiptTable, Priority.ALWAYS);

        root.setTop(navBar);
        root.setCenter(tableContainer);
        return new Scene(root, 1300, 800);
    }

    // 2. Receipt Detail Scene
    private Scene buildReceiptDetailScene() {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: linear-gradient(to bottom right, #5db8f0, #b2e0fc);");

        // Navigation bar
        HBox navBar = new HBox(20);
        navBar.setAlignment(Pos.CENTER_LEFT);
        navBar.setPadding(new Insets(15, 30, 15, 30));
        navBar.setStyle("-fx-background-color: white; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 2);");

        // Back and Forward buttons
        Button backBtn = createNavButton("←", "Previous Receipt");
        Button forwardBtn = createNavButton("→", "Next Receipt");
        
        backBtn.setOnAction(e -> {
            if (currentReceiptIndex > 0) {
                currentReceiptIndex--;
                updateReceiptDetail();
            } else {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Navigation");
                alert.setHeaderText("First Receipt");
                alert.setContentText("This is the first receipt in the list.");
                alert.showAndWait();
            }
        });
        
        forwardBtn.setOnAction(e -> {
            if (currentReceiptIndex < receiptData.size() - 1) {
                currentReceiptIndex++;
                updateReceiptDetail();
            } else {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Navigation");
                alert.setHeaderText("Last Receipt");
                alert.setContentText("This is the last receipt in the list.");
                alert.showAndWait();
            }
        });

        // PayNova Logo
        ImageView logo = loadLogo(120);
        Label title = new Label("Payment Receipt Details");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 24));
        title.setTextFill(Color.web("#22223b"));

        // Print button
        Button printBtn = createActionButton("Print Receipt", "🖨️");
        printBtn.setOnAction(e -> printReceipt());

        navBar.getChildren().addAll(backBtn, forwardBtn, logo, title, printBtn);

        // Receipt detail content
        VBox receiptContainer = new VBox(30);
        receiptContainer.setPadding(new Insets(30));
        receiptContainer.setAlignment(Pos.TOP_CENTER);

        // Receipt content will be updated dynamically
        receiptContainer.setId("receiptContainer");

        root.setTop(navBar);
        root.setCenter(receiptContainer);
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

    private TableView<PaymentReceipt> createReceiptTable() {
        TableView<PaymentReceipt> table = new TableView<>();
        table.setStyle("-fx-background-color: white; -fx-background-radius: 15; -fx-effect: dropshadow(gaussian, #b0b0b0, 15, 0.3, 0, 5);");

        // Receipt ID column
        TableColumn<PaymentReceipt, String> receiptIdCol = new TableColumn<>("Receipt ID");
        receiptIdCol.setCellValueFactory(new PropertyValueFactory<>("receiptId"));
        receiptIdCol.setPrefWidth(120);

        // Date and Time column
        TableColumn<PaymentReceipt, String> dateTimeCol = new TableColumn<>("Date & Time");
        dateTimeCol.setCellValueFactory(new PropertyValueFactory<>("dateTime"));
        dateTimeCol.setPrefWidth(150);

        // Customer Name column
        TableColumn<PaymentReceipt, String> customerCol = new TableColumn<>("Customer Name");
        customerCol.setCellValueFactory(new PropertyValueFactory<>("customerName"));
        customerCol.setPrefWidth(150);

        // Amount column
        TableColumn<PaymentReceipt, String> amountCol = new TableColumn<>("Amount");
        amountCol.setCellValueFactory(new PropertyValueFactory<>("amount"));
        amountCol.setPrefWidth(120);

        // Merchant column
        TableColumn<PaymentReceipt, String> merchantCol = new TableColumn<>("Merchant");
        merchantCol.setCellValueFactory(new PropertyValueFactory<>("merchant"));
        merchantCol.setPrefWidth(150);

        // Status column
        TableColumn<PaymentReceipt, String> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));
        statusCol.setPrefWidth(100);
        statusCol.setCellFactory(column -> new TableCell<PaymentReceipt, String>() {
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

        // Payment Method column
        TableColumn<PaymentReceipt, String> methodCol = new TableColumn<>("Payment Method");
        methodCol.setCellValueFactory(new PropertyValueFactory<>("paymentMethod"));
        methodCol.setPrefWidth(120);

        // View Receipt column
        TableColumn<PaymentReceipt, String> viewReceiptCol = new TableColumn<>("View Receipt");
        viewReceiptCol.setPrefWidth(120);
        viewReceiptCol.setCellFactory(column -> new TableCell<PaymentReceipt, String>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    Button viewBtn = new Button("👁️ View");
                    viewBtn.setStyle(
                        "-fx-background-color: #2196f3;"
                        + "-fx-text-fill: white;"
                        + "-fx-background-radius: 8;"
                        + "-fx-font-size: 12px;"
                        + "-fx-padding: 5 10;"
                    );
                    viewBtn.setOnMouseEntered(e -> {
                        viewBtn.setStyle(
                            "-fx-background-color: #1976d2;"
                            + "-fx-text-fill: white;"
                            + "-fx-background-radius: 8;"
                            + "-fx-font-size: 12px;"
                            + "-fx-padding: 5 10;"
                        );
                    });
                    viewBtn.setOnMouseExited(e -> {
                        viewBtn.setStyle(
                            "-fx-background-color: #2196f3;"
                            + "-fx-text-fill: white;"
                            + "-fx-background-radius: 8;"
                            + "-fx-font-size: 12px;"
                            + "-fx-padding: 5 10;"
                        );
                    });
                    
                    viewBtn.setOnAction(e -> {
                        PaymentReceipt receipt = getTableView().getItems().get(getIndex());
                        if (receipt != null) {
                            currentReceiptIndex = receiptData.indexOf(receipt);
                            primaryStage.setScene(receiptDetailScene);
                            updateReceiptDetail();
                        }
                    });
                    
                    setGraphic(viewBtn);
                }
            }
        });

        table.getColumns().addAll(receiptIdCol, dateTimeCol, customerCol, amountCol, merchantCol, statusCol, methodCol, viewReceiptCol);
        table.setItems(receiptData);

        // Double click to view receipt details
        table.setOnMouseClicked(e -> {
            if (e.getClickCount() == 2) {
                PaymentReceipt selected = table.getSelectionModel().getSelectedItem();
                if (selected != null) {
                    currentReceiptIndex = receiptData.indexOf(selected);
                    primaryStage.setScene(receiptDetailScene);
                    updateReceiptDetail();
                }
            }
        });

        return table;
    }

    private void updateReceiptDetail() {
        if (currentReceiptIndex >= 0 && currentReceiptIndex < receiptData.size()) {
            PaymentReceipt receipt = receiptData.get(currentReceiptIndex);
            
            VBox receiptContainer = (VBox) receiptDetailScene.lookup("#receiptContainer");
            receiptContainer.getChildren().clear();

            // Receipt header
            VBox receiptHeader = new VBox(10);
            receiptHeader.setAlignment(Pos.CENTER);
            receiptHeader.setPadding(new Insets(20));
            receiptHeader.setStyle("-fx-background-color: white; -fx-background-radius: 15; -fx-effect: dropshadow(gaussian, #b0b0b0, 15, 0.3, 0, 5);");

            Label receiptTitle = new Label("PAYMENT RECEIPT");
            receiptTitle.setFont(Font.font("Segoe UI", FontWeight.BOLD, 28));
            receiptTitle.setTextFill(Color.web("#22223b"));

            Label receiptId = new Label("Receipt ID: " + receipt.getReceiptId());
            receiptId.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
            receiptId.setTextFill(Color.web("#666"));

            Label dateTime = new Label("Date & Time: " + receipt.getDateTime());
            dateTime.setFont(Font.font("Segoe UI", 16));
            dateTime.setTextFill(Color.web("#666"));

            receiptHeader.getChildren().addAll(receiptTitle, receiptId, dateTime);

            // Receipt details
            VBox receiptDetails = new VBox(15);
            receiptDetails.setAlignment(Pos.CENTER);
            receiptDetails.setPadding(new Insets(30));
            receiptDetails.setStyle("-fx-background-color: white; -fx-background-radius: 15; -fx-effect: dropshadow(gaussian, #b0b0b0, 15, 0.3, 0, 5);");

            // Customer details
            VBox customerSection = new VBox(10);
            customerSection.setAlignment(Pos.CENTER_LEFT);
            customerSection.setPadding(new Insets(20));
            customerSection.setStyle("-fx-background-color: #f8f9fa; -fx-background-radius: 10;");

            Label customerTitle = new Label("CUSTOMER DETAILS");
            customerTitle.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));
            customerTitle.setTextFill(Color.web("#22223b"));

            Label customerName = new Label("Name: " + receipt.getCustomerName());
            customerName.setFont(Font.font("Segoe UI", 16));
            customerName.setTextFill(Color.web("#333"));

            customerSection.getChildren().addAll(customerTitle, customerName);

            // Payment details
            VBox paymentSection = new VBox(10);
            paymentSection.setAlignment(Pos.CENTER_LEFT);
            paymentSection.setPadding(new Insets(20));
            paymentSection.setStyle("-fx-background-color: #f8f9fa; -fx-background-radius: 10;");

            Label paymentTitle = new Label("PAYMENT DETAILS");
            paymentTitle.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));
            paymentTitle.setTextFill(Color.web("#22223b"));

            Label amount = new Label("Amount: " + receipt.getAmount());
            amount.setFont(Font.font("Segoe UI", FontWeight.BOLD, 24));
            amount.setTextFill(Color.web("#4CAF50"));

            Label merchant = new Label("Merchant: " + receipt.getMerchant());
            merchant.setFont(Font.font("Segoe UI", 16));
            merchant.setTextFill(Color.web("#333"));

            Label paymentMethod = new Label("Payment Method: " + receipt.getPaymentMethod());
            paymentMethod.setFont(Font.font("Segoe UI", 16));
            paymentMethod.setTextFill(Color.web("#333"));

            Label status = new Label("Status: " + receipt.getStatus());
            status.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
            status.setTextFill(Color.web("#4CAF50"));

            Label description = new Label("Description: " + receipt.getDescription());
            description.setFont(Font.font("Segoe UI", 16));
            description.setTextFill(Color.web("#333"));

            paymentSection.getChildren().addAll(paymentTitle, amount, merchant, paymentMethod, status, description);

            // Receipt footer
            VBox receiptFooter = new VBox(10);
            receiptFooter.setAlignment(Pos.CENTER);
            receiptFooter.setPadding(new Insets(20));
            receiptFooter.setStyle("-fx-background-color: #f8f9fa; -fx-background-radius: 10;");

            Label footerText = new Label("Thank you for your payment!\nThis receipt serves as proof of your completed transaction.");
            footerText.setFont(Font.font("Segoe UI", 14));
            footerText.setTextFill(Color.web("#666"));
            footerText.setAlignment(Pos.CENTER);

            Label currentReceipt = new Label("Receipt " + (currentReceiptIndex + 1) + " of " + receiptData.size());
            currentReceipt.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
            currentReceipt.setTextFill(Color.web("#333"));

            receiptFooter.getChildren().addAll(footerText, currentReceipt);

            receiptDetails.getChildren().addAll(customerSection, paymentSection, receiptFooter);
            receiptContainer.getChildren().addAll(receiptHeader, receiptDetails);
        }
    }

    private void printReceipt() {
        if (currentReceiptIndex >= 0 && currentReceiptIndex < receiptData.size()) {
            PaymentReceipt receipt = receiptData.get(currentReceiptIndex);
            
            // Create print dialog
            PrinterJob job = PrinterJob.createPrinterJob();
            if (job != null) {
                boolean success = job.showPrintDialog(primaryStage);
                if (success) {
                    // Create printable content
                    VBox printContent = createPrintableReceipt(receipt);
                    
                    // Print the receipt
                    boolean printed = job.showPageSetupDialog(primaryStage);
                    if (printed) {
                        printContent.setStyle("-fx-background-color: white;");
                        Scene printScene = new Scene(printContent);
                        job.printPage(printScene.getRoot());
                        job.endJob();
                        
                        Alert alert = new Alert(Alert.AlertType.INFORMATION);
                        alert.setTitle("Print Successful");
                        alert.setHeaderText("Receipt Printed");
                        alert.setContentText("Receipt " + receipt.getReceiptId() + " has been printed successfully.");
                        alert.showAndWait();
                    }
                }
                job.endJob();
            }
        }
    }

    private VBox createPrintableReceipt(PaymentReceipt receipt) {
        VBox printContent = new VBox(20);
        printContent.setPadding(new Insets(40));
        printContent.setStyle("-fx-background-color: white;");

        // Header
        Label header = new Label("PAYMENT RECEIPT");
        header.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        header.setAlignment(Pos.CENTER);

        // Receipt details
        VBox details = new VBox(10);
        details.setAlignment(Pos.TOP_LEFT);

        Label receiptId = new Label("Receipt ID: " + receipt.getReceiptId());
        Label dateTime = new Label("Date & Time: " + receipt.getDateTime());
        Label customerName = new Label("Customer: " + receipt.getCustomerName());
        Label amount = new Label("Amount: " + receipt.getAmount());
        Label merchant = new Label("Merchant: " + receipt.getMerchant());
        Label paymentMethod = new Label("Payment Method: " + receipt.getPaymentMethod());
        Label status = new Label("Status: " + receipt.getStatus());
        Label description = new Label("Description: " + receipt.getDescription());

        details.getChildren().addAll(receiptId, dateTime, customerName, amount, merchant, paymentMethod, status, description);

        // Footer
        Label footer = new Label("Thank you for your payment!\nThis receipt serves as proof of your completed transaction.");
        footer.setAlignment(Pos.CENTER);

        printContent.getChildren().addAll(header, details, footer);
        return printContent;
    }

    // Data class
    public static class PaymentReceipt {
        private final SimpleStringProperty receiptId;
        private final SimpleStringProperty dateTime;
        private final SimpleStringProperty customerName;
        private final SimpleStringProperty amount;
        private final SimpleStringProperty merchant;
        private final SimpleStringProperty status;
        private final SimpleStringProperty paymentMethod;
        private final SimpleStringProperty description;

        public PaymentReceipt(String receiptId, String dateTime, String customerName, String amount, 
                            String merchant, String status, String paymentMethod, String description) {
            this.receiptId = new SimpleStringProperty(receiptId);
            this.dateTime = new SimpleStringProperty(dateTime);
            this.customerName = new SimpleStringProperty(customerName);
            this.amount = new SimpleStringProperty(amount);
            this.merchant = new SimpleStringProperty(merchant);
            this.status = new SimpleStringProperty(status);
            this.paymentMethod = new SimpleStringProperty(paymentMethod);
            this.description = new SimpleStringProperty(description);
        }

        public SimpleStringProperty receiptIdProperty() { return receiptId; }
        public SimpleStringProperty dateTimeProperty() { return dateTime; }
        public SimpleStringProperty customerNameProperty() { return customerName; }
        public SimpleStringProperty amountProperty() { return amount; }
        public SimpleStringProperty merchantProperty() { return merchant; }
        public SimpleStringProperty statusProperty() { return status; }
        public SimpleStringProperty paymentMethodProperty() { return paymentMethod; }
        public SimpleStringProperty descriptionProperty() { return description; }

        public String getReceiptId() { return receiptId.get(); }
        public String getDateTime() { return dateTime.get(); }
        public String getCustomerName() { return customerName.get(); }
        public String getAmount() { return amount.get(); }
        public String getMerchant() { return merchant.get(); }
        public String getStatus() { return status.get(); }
        public String getPaymentMethod() { return paymentMethod.get(); }
        public String getDescription() { return description.get(); }
    }

    private void openThankYouPage() {
        try {
            // Create a new stage for the Thank You page
            Stage thankYouStage = new Stage();
            Thankyou thankYouApp = new Thankyou();
            thankYouApp.start(thankYouStage);
            
            // Close the current receipt window
            primaryStage.close();
        } catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("Unable to open Thank You page");
            alert.setContentText("Please try again later.");
            alert.showAndWait();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }

    private static void launch(String[] args) {
    }

}
