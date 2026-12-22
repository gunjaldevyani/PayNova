package com.devyani.Home;

import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.*;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.animation.Timeline;
import javafx.animation.KeyFrame;
import javafx.util.Duration;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.scene.control.cell.PropertyValueFactory;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.configuration.FirebaseController;
import com.configuration.FirebaseIntialization;
import com.google.cloud.firestore.QueryDocumentSnapshot;

public class PaymentDashboard {
    List<QueryDocumentSnapshot> documents;
    private Stage primaryStage;
    private TableView<Customer> customerTable;
    private TextField searchField;
    private ObservableList<Customer> customerData;
    private FilteredList<Customer> filteredData;
    private boolean isHeartLiked = true;
    private boolean isDarkTheme = true;
    private StackPane parentStackPane; // Added to store reference to the main stack pane

    public PaymentDashboard() {
        initializeCustomerData();
    }

    public void start(Stage stage) {
        this.primaryStage = stage;
        Scene mainScene = buildMainSceneWithTransactionButton();
        
        primaryStage.setTitle("PayNova - Payment Dashboard");
        primaryStage.setScene(mainScene);
        primaryStage.setMaximized(true);
        primaryStage.setFullScreen(true);
        primaryStage.show();
    }

    private Scene buildMainSceneWithTransactionButton() {
        VBox root = new VBox(0);
        root.setStyle("-fx-background-color: linear-gradient(to bottom, #1976d2, #ffffff);");

        // Shop name at the top
        HBox shopNameBar = new HBox();
        shopNameBar.setAlignment(Pos.CENTER);
        shopNameBar.setPadding(new Insets(10, 0, 0, 0));
        Label shopNameLabel = new Label("Daily Deals Store");
        shopNameLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 28));
        shopNameLabel.setTextFill(Color.web("#22223b"));
        shopNameBar.getChildren().add(shopNameLabel);

        // Top navigation bar
        HBox topNavBar = createTopNavigationBar();
        
        // Breadcrumbs
        HBox breadcrumbs = createBreadcrumbs();
        
        // Action bar
        HBox actionBar = createActionBar();
        
        // Main content area
        VBox mainContent = createMainContent();

        root.getChildren().addAll(shopNameBar, topNavBar, breadcrumbs, actionBar, mainContent);
        VBox.setVgrow(mainContent, Priority.ALWAYS);

        // StackPane to overlay the button
        parentStackPane = new StackPane(root);

        Button transactionHistoryBtn = new Button("Transaction History");
        transactionHistoryBtn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
        transactionHistoryBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-background-radius: 20; -fx-padding: 12 32; -fx-effect: dropshadow(gaussian, #333, 8, 0.2, 0, 2);");
        transactionHistoryBtn.setOnAction(e -> {
            try {
                com.devyani.Home.TransactionHistoryPage thp = new com.devyani.Home.TransactionHistoryPage();
                thp.show(primaryStage);
            } catch (Exception ex) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText("Could not open TransactionHistoryPage");
                alert.setContentText(ex.getMessage());
                alert.showAndWait();
            }
        });

        StackPane.setAlignment(transactionHistoryBtn, Pos.BOTTOM_RIGHT);
        StackPane.setMargin(transactionHistoryBtn, new Insets(0, 40, 40, 0));
        parentStackPane.getChildren().add(transactionHistoryBtn);

        return new Scene(parentStackPane, 1500, 800);
    }

    private HBox createTopNavigationBar() {
        HBox navBar = new HBox(20);
        navBar.setAlignment(Pos.CENTER_LEFT);
        navBar.setPadding(new Insets(15, 30, 15, 30));
        navBar.setStyle("-fx-background-color: white; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 2);");

        // Left side - Navigation and Logo
        HBox leftSection = new HBox(15);
        leftSection.setAlignment(Pos.CENTER_LEFT);

        // Back and Forward buttons
        Button backBtn = createExpensiveButton("Back", "Back");
        Button forwardBtn = createExpensiveButton("Forward", "Forward");
        
        backBtn.setOnAction(e -> {
            // Go back to Shopkeeper Dashboard
            try {
                com.devyani.Home.Usepage usepage = new com.devyani.Home.Usepage();
                usepage.start(primaryStage);
            } catch (Exception ex) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Navigation Error");
                alert.setHeaderText("Could not go back to Shopkeeper Dashboard");
                alert.setContentText(ex.getMessage());
                alert.showAndWait();
            }
        });
        
        forwardBtn.setOnAction(e -> {
            Timeline timeline = new Timeline();
            timeline.getKeyFrames().add(new KeyFrame(Duration.millis(300), event -> {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Navigation");
                alert.setHeaderText("Forward Button Clicked");
                alert.setContentText("This would navigate to the next page.");
                alert.showAndWait();
            }));
            timeline.play();
        });

        // PayNova Logo Only (No Text)
        HBox logoSection = new HBox(10);
        logoSection.setAlignment(Pos.CENTER_LEFT);
        
        // Load PayNova logo image
        ImageView logoImage = new ImageView();
        try {
            Image logoImg = new Image(getClass().getResourceAsStream("/Icons/paynova.png"));
            logoImage.setImage(logoImg);
            logoImage.setFitHeight(60);
            logoImage.setFitHeight(90);
            logoImage.setPreserveRatio(true);
        } catch (Exception e) {
            // Fallback to colored rectangle if image not found
            Rectangle logoRect = new Rectangle(60, 60);
            logoRect.setFill(Color.RED);
            logoRect.setArcWidth(5);
            logoRect.setArcHeight(5);
            logoImage = new ImageView();
            logoImage.setImage(null);
        }
        
        logoSection.getChildren().add(logoImage);

        // Status indicators
        Label availableLabel = new Label("Available for work");
        availableLabel.setStyle("-fx-text-fill: #4CAF50; -fx-font-weight: bold;");
        
        Button followBtn = new Button("Follow");
        followBtn.setStyle("-fx-background-color: transparent; -fx-text-fill: black; -fx-font-weight: bold; -fx-border-color: transparent; -fx-cursor: hand;");
        followBtn.setOnAction(e -> showFollowCustomersDialog());

        leftSection.getChildren().addAll(backBtn, forwardBtn, logoSection, availableLabel, followBtn);

        // Center - Search bar
        HBox centerSection = new HBox(10);
        centerSection.setAlignment(Pos.CENTER);
        
        searchField = new TextField();
        searchField.setPromptText("Search..");
        searchField.setPrefWidth(400);
        searchField.setStyle(
            "-fx-background-color: #f5f5f5;"
            + "-fx-background-radius: 25;"
            + "-fx-border-radius: 25;"
            + "-fx-padding: 12 20;"
            + "-fx-font-size: 14px;"
        );

        // Search icon
        Label searchIcon = new Label("🔍");
        searchIcon.setStyle("-fx-font-size: 16px;");
        
        centerSection.getChildren().addAll(searchIcon, searchField);

        // Right side - Action buttons
        HBox rightSection = new HBox(15);
        rightSection.setAlignment(Pos.CENTER_RIGHT);

        Button heartBtn = createIconButton("♡", "Like");
        heartBtn.setOnAction(e -> toggleHeartLike(heartBtn));
        
        Button bookmarkBtn = createIconButton("🔖", "Bookmark");
        Button getInTouchBtn = createExpensiveButton("Get in Touch", "Contact Us");
        getInTouchBtn.setStyle(getInTouchBtn.getStyle() + "-fx-background-color: #333; -fx-text-fill: white;");

        // Icons with functionality
        Button sunIcon = new Button("☀");
        sunIcon.setStyle("-fx-background-color: transparent; -fx-font-size: 16px; -fx-cursor: hand;");
        sunIcon.setOnAction(e -> toggleTheme());
        
        Button globeIcon = new Button("🌐");
        globeIcon.setStyle("-fx-background-color: transparent; -fx-font-size: 16px; -fx-cursor: hand;");
        globeIcon.setOnAction(e -> openWebsite());
        
        Button bellIcon = new Button("🔔");
        bellIcon.setStyle("-fx-background-color: transparent; -fx-font-size: 16px; -fx-cursor: hand;");
        bellIcon.setOnAction(e -> showNotifications());
        
        Button avatarIcon = new Button("A");
        avatarIcon.setStyle("-fx-background-color: #ddd; -fx-background-radius: 15; -fx-min-width: 30; -fx-min-height: 30; -fx-alignment: center; -fx-font-weight: bold; -fx-cursor: hand;");
        avatarIcon.setOnAction(e -> showUserProfile());

        rightSection.getChildren().addAll(heartBtn, bookmarkBtn, getInTouchBtn, sunIcon, globeIcon, bellIcon, avatarIcon);

        navBar.getChildren().addAll(leftSection, centerSection, rightSection);
        HBox.setHgrow(centerSection, Priority.ALWAYS);

        return navBar;
    }

    private HBox createBreadcrumbs() {
        HBox breadcrumbs = new HBox(10);
        breadcrumbs.setAlignment(Pos.CENTER_LEFT);
        breadcrumbs.setPadding(new Insets(15, 30, 15, 30));
        breadcrumbs.setStyle("-fx-background-color: transparent;");

        Button homeLabel = new Button("Homes");
        Button accountsLabel = new Button("Accounts");
        Button transactionLabel = new Button("Transaction");
        Button pendingLabel = new Button("Pending Payment");

        homeLabel.setStyle("-fx-background-color: transparent; -fx-text-fill: #666; -fx-cursor: hand; -fx-border-color: transparent; -fx-font-weight: bold;");
        accountsLabel.setStyle("-fx-background-color: transparent; -fx-text-fill: #666; -fx-cursor: hand; -fx-border-color: transparent; -fx-font-weight: bold;");
        transactionLabel.setStyle("-fx-background-color: transparent; -fx-text-fill: #666; -fx-cursor: hand; -fx-border-color: transparent; -fx-font-weight: bold;");
        pendingLabel.setStyle("-fx-background-color: transparent; -fx-text-fill: #4CAF50; -fx-cursor: hand; -fx-border-color: transparent; -fx-font-weight: bold;");

        homeLabel.setOnAction(e -> showHomePage());
        accountsLabel.setOnAction(e -> showAccountsPage());
        transactionLabel.setOnAction(e -> showTransactionPage());
        pendingLabel.setOnAction(e -> showPendingPaymentsPage());

        Label separator1 = new Label("/");
        Label separator2 = new Label("/");
        Label separator3 = new Label("/");

        separator1.setStyle("-fx-text-fill: #999;");
        separator2.setStyle("-fx-text-fill: #999;");
        separator3.setStyle("-fx-text-fill: #999;");

        breadcrumbs.getChildren().addAll(homeLabel, separator1, accountsLabel, separator2, transactionLabel, separator3, pendingLabel);

        return breadcrumbs;
    }

    private HBox createActionBar() {
        HBox actionBar = new HBox(20);
        actionBar.setAlignment(Pos.CENTER_LEFT);
        actionBar.setPadding(new Insets(15, 30, 15, 30));
        actionBar.setStyle("-fx-background-color: transparent;");

        // Date range button with date picker
        Button dateRangeBtn = createExpensiveButton("Jan 11 - July 02, 2025 📅", "Select Date Range");
        dateRangeBtn.setStyle(dateRangeBtn.getStyle() + "-fx-background-color: white; -fx-text-fill: #333;");
        dateRangeBtn.setOnAction(e -> showDateRangePicker(dateRangeBtn));

        // Export button
        Button exportBtn = createExpensiveButton("Export ⬆", "Export Data");
        exportBtn.setStyle(exportBtn.getStyle() + "-fx-background-color: white; -fx-text-fill: #333;");
        exportBtn.setOnAction(e -> exportAllData());

        // Add button
        Button addBtn = createExpensiveButton("+ Add", "Add New Customer");
        addBtn.setStyle(addBtn.getStyle() + "-fx-background-color: #4CAF50; -fx-text-fill: white;");
        addBtn.setOnAction(e -> {
            VBox form = null;
            try {
                form = getAddCustomerForm();
            } catch (Exception e1) {
                // TODO Auto-generated catch block
                e1.printStackTrace();
            }
            parentStackPane.getChildren().add(form);
        });

        actionBar.getChildren().addAll(dateRangeBtn, exportBtn);
        HBox.setHgrow(actionBar, Priority.ALWAYS);
        
        actionBar.getChildren().add(addBtn);

        return actionBar;
    }

    private VBox createMainContent() {
        VBox mainContent = new VBox(20);
        mainContent.setPadding(new Insets(20, 30, 30, 30));
        mainContent.setStyle("-fx-background-color: transparent;");

        // Search bar within content
        HBox searchSection = new HBox(10);
        searchSection.setAlignment(Pos.CENTER_LEFT);
        
        TextField contentSearchField = new TextField();
        contentSearchField.setPromptText("Search..");
        contentSearchField.setPrefWidth(300);
        contentSearchField.setStyle(
            "-fx-background-color: white;"
            + "-fx-background-radius: 20;"
            + "-fx-border-radius: 20;"
            + "-fx-padding: 10 15;"
            + "-fx-font-size: 14px;"
        );

        Label contentSearchIcon = new Label("🔍");
        contentSearchIcon.setStyle("-fx-font-size: 14px;");
        
        searchSection.getChildren().addAll(contentSearchIcon, contentSearchField);

        // Customer table
        customerTable = createCustomerTable();
        
        // Connect search functionality
        contentSearchField.textProperty().addListener((observable, oldValue, newValue) -> {
            filteredData.setPredicate(customer -> {
                if (newValue == null || newValue.isEmpty()) {
                    return true;
                }
                String lowerCaseFilter = newValue.toLowerCase();
                return customer.getName().toLowerCase().contains(lowerCaseFilter) ||
                       customer.getClientDetails().toLowerCase().contains(lowerCaseFilter) ||
                       customer.getStatus().toLowerCase().contains(lowerCaseFilter);
            });
        });

        mainContent.getChildren().addAll(searchSection, customerTable);
        VBox.setVgrow(customerTable, Priority.ALWAYS);

        return mainContent;
    }

    private TableView<Customer> createCustomerTable() {
        TableView<Customer> table = new TableView<>();
        table.setStyle("-fx-background-color: white; -fx-background-radius: 10;");

        // Create columns
        TableColumn<Customer, String> nameCol = new TableColumn<>("Name");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        nameCol.setPrefWidth(150);

        TableColumn<Customer, String> dateCol = new TableColumn<>("Date");
        dateCol.setCellValueFactory(new PropertyValueFactory<>("date"));
        dateCol.setPrefWidth(100);

        TableColumn<Customer, String> clientCol = new TableColumn<>("Client Details");
        clientCol.setCellValueFactory(new PropertyValueFactory<>("clientDetails"));
        clientCol.setPrefWidth(150);

        TableColumn<Customer, String> dueAmountCol = new TableColumn<>("Due Amount");
        dueAmountCol.setCellValueFactory(new PropertyValueFactory<>("dueAmount"));
        dueAmountCol.setPrefWidth(120);

        TableColumn<Customer, String> invoiceAmountCol = new TableColumn<>("Invoice Amount");
        invoiceAmountCol.setCellValueFactory(new PropertyValueFactory<>("invoiceAmount"));
        invoiceAmountCol.setPrefWidth(130);

        TableColumn<Customer, String> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));
        statusCol.setPrefWidth(120);
        statusCol.setCellFactory(column -> new TableCell<Customer, String>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setGraphic(null);
                } else {
                    Label label = new Label(item);
                    label.setStyle("-fx-background-radius: 10; -fx-padding: 5 10; -fx-font-size: 12px;");
                    
                    switch (item.toLowerCase()) {
                        case "partially paid":
                            label.setStyle(label.getStyle() + "-fx-background-color: #FFD700; -fx-text-fill: #333;");
                            break;
                        case "over due":
                            label.setStyle(label.getStyle() + "-fx-background-color: #FF6B6B; -fx-text-fill: white;");
                            break;
                        case "pending":
                            label.setStyle(label.getStyle() + "-fx-background-color: #9C27B0; -fx-text-fill: white;");
                            break;
                        default:
                            label.setStyle(label.getStyle() + "-fx-background-color: #4CAF50; -fx-text-fill: white;");
                    }
                    setGraphic(label);
                }
            }
        });

        TableColumn<Customer, Void> actionCol = new TableColumn<>("Action");
        actionCol.setPrefWidth(150);
        actionCol.setCellFactory(column -> new TableCell<Customer, Void>() {
            private final Button actionBtn = new Button("⋮");
            private final Button deleteBtn = new Button("🗑");
            
            {
                actionBtn.setStyle("-fx-background-color: transparent; -fx-font-size: 16px; -fx-cursor: hand;");
                deleteBtn.setStyle("-fx-background-color: #ff4444; -fx-text-fill: white; -fx-background-radius: 15; -fx-min-width: 30; -fx-min-height: 30; -fx-cursor: hand;");
                
                actionBtn.setOnAction(e -> {
                    Customer customer = getTableView().getItems().get(getIndex());
                    showActionMenu(customer, actionBtn);
                });
                
                deleteBtn.setOnAction(e -> {
                    Customer customer = getTableView().getItems().get(getIndex());
                    deleteCustomer(customer);
                });
            }
            
            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    HBox hbox = new HBox(5);
                    hbox.setAlignment(Pos.CENTER);
                    hbox.getChildren().addAll(actionBtn, deleteBtn);
                    setGraphic(hbox);
                }
            }
        });

        table.getColumns().addAll(nameCol, dateCol, clientCol, dueAmountCol, invoiceAmountCol, statusCol, actionCol);
        table.setItems(filteredData);

        // Style the table
        table.setStyle(table.getStyle() + 
            "-fx-table-cell-border-color: transparent;" +
            "-fx-table-header-border-color: #4CAF50;" +
            "-fx-table-header-background-color: #4CAF50;"
        );

        return table;
    }

    private void initializeCustomerData() {
        customerData = FXCollections.observableArrayList(
            new Customer("Devyani Gunjal", "27/12/2025", "ABC Corp", "$5,000", "$25,000", "Partially Paid"),
            new Customer("John Smith", "28/12/2025", "XYZ Ltd", "$3,500", "$15,000", "Paid"),
            new Customer("Sarah Johnson", "29/12/2025", "Tech Solutions", "$7,200", "$30,000", "Pending"),
            new Customer("Mike Wilson", "30/12/2025", "Global Corp", "$2,800", "$12,000", "Partially Paid"),
            new Customer("Emily Davis", "31/12/2025", "Innovation Inc", "$4,500", "$18,000", "Over Due"),
            new Customer("David Brown", "01/01/2026", "Future Tech", "$6,000", "$22,000", "Pending"),
            new Customer("Lisa Anderson", "02/01/2026", "Creative Agency", "$3,800", "$16,000", "Paid"),
            new Customer("Robert Taylor", "03/01/2026", "Digital Solutions", "$5,500", "$20,000", "Partially Paid")
        );
        
        filteredData = new FilteredList<>(customerData, p -> true);
    }

    private Button createExpensiveButton(String text, String tooltip) {
        Button btn = new Button(text);
        btn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 12));
        btn.setPrefSize(120, 35);
        btn.setStyle(
            "-fx-background-color: #f0f0f0;"
            + "-fx-text-fill: #333;"
            + "-fx-background-radius: 8;"
            + "-fx-border-color: #ddd;"
            + "-fx-border-radius: 8;"
            + "-fx-border-width: 1;"
            + "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 5, 0, 0, 2);"
        );

        // Hover effects
        btn.setOnMouseEntered(e -> {
            btn.setStyle(
                "-fx-background-color: #e3f2fd;"
                + "-fx-text-fill: #333;"
                + "-fx-background-radius: 8;"
                + "-fx-border-color: #2196f3;"
                + "-fx-border-radius: 8;"
                + "-fx-border-width: 1;"
                + "-fx-effect: dropshadow(gaussian, #2196f3, 8, 0.3, 0, 3);"
            );
        });

        btn.setOnMouseExited(e -> {
            btn.setStyle(
                "-fx-background-color: #f0f0f0;"
                + "-fx-text-fill: #333;"
                + "-fx-background-radius: 8;"
                + "-fx-border-color: #ddd;"
                + "-fx-border-radius: 8;"
                + "-fx-border-width: 1;"
                + "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 5, 0, 0, 2);"
            );
        });

        // Tooltip
        Tooltip tooltipObj = new Tooltip(tooltip);
        tooltipObj.setStyle(
            "-fx-background-color: #333;"
            + "-fx-text-fill: white;"
            + "-fx-background-radius: 5;"
            + "-fx-font-size: 11px;"
        );
        btn.setTooltip(tooltipObj);

        return btn;
    }

    private Button createIconButton(String icon, String tooltip) {
        Button btn = new Button(icon);
        btn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        btn.setPrefSize(40, 40);
        btn.setStyle(
            "-fx-background-color: transparent;"
            + "-fx-text-fill: #666;"
            + "-fx-background-radius: 20;"
            + "-fx-border-color: transparent;"
        );

        // Hover effects
        btn.setOnMouseEntered(e -> {
            btn.setStyle(
                "-fx-background-color: #f0f0f0;"
                + "-fx-text-fill: #333;"
                + "-fx-background-radius: 20;"
                + "-fx-border-color: transparent;"
            );
        });

        btn.setOnMouseExited(e -> {
            btn.setStyle(
                "-fx-background-color: transparent;"
                + "-fx-text-fill: #666;"
                + "-fx-background-radius: 20;"
                + "-fx-border-color: transparent;"
            );
        });

        // Tooltip
        Tooltip tooltipObj = new Tooltip(tooltip);
        tooltipObj.setStyle(
            "-fx-background-color: #333;"
            + "-fx-text-fill: white;"
            + "-fx-background-radius: 5;"
            + "-fx-font-size: 11px;"
        );
        btn.setTooltip(tooltipObj);

        return btn;
    }

    private void showActionMenu(Customer customer, Button button) {
        ContextMenu contextMenu = new ContextMenu();
        
        MenuItem editItem = new MenuItem("Edit Customer");
        MenuItem viewItem = new MenuItem("View Details");
        MenuItem paymentItem = new MenuItem("Process Payment");
        MenuItem exportItem = new MenuItem("Export Data");
        MenuItem paymentReceiptItem = new MenuItem("Payment Receipt");
        paymentReceiptItem.setOnAction(e -> {
            try {
                com.devyani.controller.PaymentReceiptController prc = new com.devyani.controller.PaymentReceiptController();
                prc.start(primaryStage);
            } catch (Exception ex) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText("Could not open PaymentReceiptController");
                alert.setContentText(ex.getMessage());
                alert.showAndWait();
            }
        });
        MenuItem paymentReminderItem = new MenuItem("Payment Reminder");
        paymentReminderItem.setOnAction(e -> {
            try {
                com.devyani.controller.PaymentReminder reminder = new com.devyani.controller.PaymentReminder();
                reminder.start(primaryStage);
            } catch (Exception ex) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText("Could not open PaymentReminder");
                alert.setContentText(ex.getMessage());
                alert.showAndWait();
            }
        });
        
        editItem.setOnAction(e -> editCustomer(customer));
        viewItem.setOnAction(e -> viewCustomerDetails(customer));
        paymentItem.setOnAction(e -> processPayment(customer));
        exportItem.setOnAction(e -> exportCustomerData(customer));
        
        contextMenu.getItems().addAll(editItem, viewItem, paymentItem, exportItem, paymentReceiptItem, paymentReminderItem);
        contextMenu.show(button, Side.BOTTOM, 0, 0);
    }

    private VBox getAddCustomerForm() throws Exception {
        VBox dialogContent = new VBox(20);
        dialogContent.setPadding(new Insets(25));
        dialogContent.setMaxWidth(500);
        dialogContent.setStyle(
            "-fx-background-color: white; -fx-background-radius: 10; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 20, 0, 0, 4);"
        );

        // Header
        Label headerLabel = new Label("Add New Customer");
        headerLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));
        headerLabel.setStyle("-fx-text-fill: #333;");

        // Form fields
        VBox formContainer = new VBox(15);

        VBox nameContainer = new VBox(5);
        Label nameLabel = new Label("Customer Name *");
        nameLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 12));
        nameLabel.setStyle("-fx-text-fill: #555;");
        TextField nameField = new TextField();
        nameField.setPromptText("Enter customer name");
        nameField.setStyle("-fx-background-radius: 5; -fx-padding: 10; -fx-font-size: 14;");
        nameContainer.getChildren().addAll(nameLabel, nameField);

        VBox clientContainer = new VBox(5);
        Label clientLabel = new Label("Client Details *");
        clientLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 12));
        clientLabel.setStyle("-fx-text-fill: #555;");
        TextField clientField = new TextField();
        clientField.setPromptText("Enter client details");
        clientField.setStyle("-fx-background-radius: 5; -fx-padding: 10; -fx-font-size: 14;");
        clientContainer.getChildren().addAll(clientLabel, clientField);

        VBox dueContainer = new VBox(5);
        Label dueLabel = new Label("Due Amount *");
        dueLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 12));
        dueLabel.setStyle("-fx-text-fill: #555;");
        TextField dueAmountField = new TextField();
        dueAmountField.setPromptText("Enter due amount (e.g., $5,000 or 5000)");
        dueAmountField.setStyle("-fx-background-radius: 5; -fx-padding: 10; -fx-font-size: 14;");
        dueContainer.getChildren().addAll(dueLabel, dueAmountField);

        VBox invoiceContainer = new VBox(5);
        Label invoiceLabel = new Label("Invoice Amount *");
        invoiceLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 12));
        invoiceLabel.setStyle("-fx-text-fill: #555;");
        TextField invoiceAmountField = new TextField();
        invoiceAmountField.setPromptText("Enter invoice amount (e.g., $25,000 or 25000)");
        invoiceAmountField.setStyle("-fx-background-radius: 5; -fx-padding: 10; -fx-font-size: 14;");
        invoiceContainer.getChildren().addAll(invoiceLabel, invoiceAmountField);

        VBox statusContainer = new VBox(5);
        Label statusLabel = new Label("Payment Status *");
        statusLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 12));
        statusLabel.setStyle("-fx-text-fill: #555;");
        ComboBox<String> statusCombo = new ComboBox<>();
        statusCombo.getItems().addAll("Pending", "Partially Paid", "Paid", "Over Due");
        statusCombo.setValue("Pending");
        statusCombo.setStyle("-fx-background-radius: 5; -fx-padding: 8; -fx-font-size: 14;");
        statusContainer.getChildren().addAll(statusLabel, statusCombo);

        formContainer.getChildren().addAll(nameContainer, clientContainer, dueContainer, invoiceContainer, statusContainer);

        documents = getAllDocuments("Customer_data");
        System.out.println(documents);

        Button saveBtn = new Button("Save");
        saveBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-background-radius: 5; -fx-padding: 10 20; -fx-font-weight: bold;");
        saveBtn.setOnAction(e -> {



            try {
                String nameString = nameField.getText().trim();
                String clientString = clientField.getText().trim();
                String dueamount = dueAmountField.getText().trim();
                String invoice = invoiceAmountField.getText().trim();
                String status = statusCombo.getValue();
                String currentDate = new SimpleDateFormat("dd/MM/yyyy").format(new Date());

                if (nameString.isEmpty()) {
                    showValidationError("Customer Name is required");
                    nameField.requestFocus();
                    return;
                }
                if (clientString.isEmpty()) {
                    showValidationError("Client Details is required");
                    clientField.requestFocus();
                    return;
                }
                if (dueamount.isEmpty()) {
                    showValidationError("Due Amount is required");
                    dueAmountField.requestFocus();
                    return;
                }
                if (invoice.isEmpty()) {
                    showValidationError("Invoice Amount is required");
                    invoiceAmountField.requestFocus();
                    return;
                }
                if (status == null) {
                    showValidationError("Payment Status is required");
                    statusCombo.requestFocus();
                    return;
                }

               if (!dueamount.startsWith("$") && !dueamount.matches("\\d+(\\.\\d{2})?")) {
    showValidationError("Due Amount should be in format: ,XXX or XXXX.XX");
    dueAmountField.requestFocus();
    return;
}

                if (!invoice.startsWith("$") && !invoice.matches("\\d+(\\.\\d{2})?")) {
    showValidationError("Invoice Amount should be in format: ,XXX or XXXX.XX");
    invoiceAmountField.requestFocus();
    return;
}


                if (!dueamount.startsWith("$")) dueamount = "$" + dueamount;
                if (!invoice.startsWith("$")) invoice = "$" + invoice;

                Map<String, Object> data = new HashMap<>();
                data.put("name", nameString);
                data.put("Client_detail", clientString);
                data.put("DueAmount", dueamount);
                data.put("Invoice", invoice);
                data.put("Payment_status", status);
                data.put("date", currentDate);
                data.put("created_at", new Date().getTime());

                FirebaseController firebaseController = new FirebaseController();
                try {
                    firebaseController.addUserToFirebase("Customer_data", nameString, data);
                } catch (Exception firebaseEx) {
                    System.err.println("Firebase save failed: " + firebaseEx.getMessage());
                }

                Customer newCustomer = new Customer(nameString, currentDate, clientString, dueamount, invoice, status);
                customerData.add(newCustomer);

                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Customer Saved Successfully");
                alert.setHeaderText("✓ Customer data has been saved!");
                alert.setContentText(
                    "Customer: " + nameString + "\n" +
                    "Client: " + clientString + "\n" +
                    "Due Amount: " + dueamount + "\n" +
                    "Invoice Amount: " + invoice + "\n" +
                    "Status: " + status + "\n" +
                    "Date: " + currentDate + "\n\n" +
                    "✓ Data saved successfully to local table and database"
                );
                // alert.showAndWait();

                parentStackPane.getChildren().remove(dialogContent); // Remove overlay

            } catch (Exception ex) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Save Error");
                alert.setHeaderText("Failed to save customer data");
                alert.setContentText("Error: " + ex.getMessage() + "\n\nPlease try again.");
                // alert.showAndWait();
            }
        });

        Button cancelBtn = new Button("Cancel");
        cancelBtn.setStyle("-fx-background-color: #f0f0f0; -fx-text-fill: #333; -fx-background-radius: 5; -fx-padding: 10 20; -fx-font-weight: bold;");
        cancelBtn.setOnAction(e -> parentStackPane.getChildren().remove(dialogContent));

        HBox buttonContainer = new HBox(15, cancelBtn, saveBtn);
        buttonContainer.setAlignment(Pos.CENTER_RIGHT);

        dialogContent.getChildren().addAll(headerLabel, formContainer, buttonContainer);

        return dialogContent;
    }

    public List<QueryDocumentSnapshot> getAllDocuments(String collectionName) throws Exception {
        return FirebaseIntialization.db
                .collection(collectionName)
                .get()
                .get()
                .getDocuments();
    }

    private void editCustomer(Customer customer) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Edit Customer");
        alert.setHeaderText("Edit Customer: " + customer.getName());
        alert.setContentText("This would open an edit dialog for " + customer.getName());
        alert.showAndWait();
    }

    private void viewCustomerDetails(Customer customer) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Customer Details");
        alert.setHeaderText("Customer: " + customer.getName());
        alert.setContentText(
            "Name: " + customer.getName() + "\n" +
            "Date: " + customer.getDate() + "\n" +
            "Client: " + customer.getClientDetails() + "\n" +
            "Due Amount: " + customer.getDueAmount() + "\n" +
            "Invoice Amount: " + customer.getInvoiceAmount() + "\n" +
            "Status: " + customer.getStatus()
        );
        alert.showAndWait();
    }

    private void processPayment(Customer customer) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Process Payment");
        alert.setHeaderText("Process Payment for: " + customer.getName());
        alert.setContentText("This would open a payment processing dialog for " + customer.getDueAmount());
        alert.showAndWait();
    }

    private void exportCustomerData(Customer customer) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Export Data");
        alert.setHeaderText("Export Data for: " + customer.getName());
        alert.setContentText("This would export the customer data to a file.");
        alert.showAndWait();
    }

    private void deleteCustomer(Customer customer) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Delete Customer");
        alert.setHeaderText("Delete Customer: " + customer.getName());
        alert.setContentText("Are you sure you want to delete this customer? This action cannot be undone.");

        alert.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                customerData.remove(customer);
            }
        });
    }

    private void showFollowCustomersDialog() {
        Stage dialog = new Stage();
        dialog.initModality(Modality.APPLICATION_MODAL);
        dialog.setTitle("Follow Customers");

        VBox dialogContent = new VBox(15);
        dialogContent.setPadding(new Insets(20));
        dialogContent.setStyle("-fx-background-color: white;");

        Label titleLabel = new Label("Follow Customers");
        titleLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));

        ListView<String> customerList = new ListView<>();
        customerList.getItems().addAll(
            "Devyani Gunjal - ABC Corp",
            "John Smith - XYZ Ltd", 
            "Sarah Johnson - Tech Solutions",
            "Mike Wilson - Global Corp",
            "Emily Davis - Innovation Inc"
        );

        Button followBtn = new Button("Follow Selected");
        followBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-background-radius: 5;");
        followBtn.setOnAction(e -> {
            String selected = customerList.getSelectionModel().getSelectedItem();
            if (selected != null) {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Follow Customer");
                alert.setHeaderText("Following Customer");
                alert.setContentText("You are now following: " + selected);
                alert.showAndWait();
            }
            dialog.close();
        });

        dialogContent.getChildren().addAll(titleLabel, customerList, followBtn);

        Scene dialogScene = new Scene(dialogContent, 400, 300);
        dialog.setScene(dialogScene);
        dialog.showAndWait();
    }

    private void toggleHeartLike(Button heartBtn) {
        isHeartLiked = !isHeartLiked;
        if (isHeartLiked) {
            heartBtn.setText("❤");
            heartBtn.setStyle(heartBtn.getStyle() + "-fx-text-fill: #ff4444;");
            showLikedCustomers();
        } else {
            heartBtn.setText("♡");
            heartBtn.setStyle(heartBtn.getStyle() + "-fx-text-fill: #666;");
        }
    }

    private void showLikedCustomers() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Liked Customers");
        alert.setHeaderText("Your Liked Customers");
        alert.setContentText("You have liked the following customers:\n\n" +
            "• Devyani Gunjal - ABC Corp\n" +
            "• John Smith - XYZ Ltd\n" +
            "• Sarah Johnson - Tech Solutions");
        alert.showAndWait();
    }

    private void toggleTheme() {
        isDarkTheme = !isDarkTheme;
        if (isDarkTheme) {
            primaryStage.getScene().getRoot().setStyle("-fx-background-color: linear-gradient(to bottom, #1a1a1a, #333333);");
        } else {
            primaryStage.getScene().getRoot().setStyle("-fx-background-color: linear-gradient(to bottom, #1976d2, #ffffff);");
        }
    }

    private void openWebsite() {
        try {
            java.awt.Desktop.getDesktop().browse(new java.net.URI("https://paynova.com"));
        } catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Website");
            alert.setHeaderText("PayNova Website");
            alert.setContentText("Opening PayNova website...");
            alert.showAndWait();
        }
    }

    private void showNotifications() {
        Stage dialog = new Stage();
        dialog.initModality(Modality.APPLICATION_MODAL);
        dialog.setTitle("Notifications");

        VBox dialogContent = new VBox(15);
        dialogContent.setPadding(new Insets(20));
        dialogContent.setStyle("-fx-background-color: white;");

        Label titleLabel = new Label("Notifications");
        titleLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));

        ListView<String> notificationList = new ListView<>();
        notificationList.getItems().addAll(
            "🔔 New payment received from ABC Corp",
            "⚠️ Payment overdue for XYZ Ltd",
            "✅ Invoice processed for Tech Solutions",
            "📧 New message from Global Corp",
            "💰 Payment reminder for Innovation Inc"
        );

        // Send notification section
        HBox sendSection = new HBox(10);
        sendSection.setAlignment(Pos.CENTER_LEFT);
        
        TextField newNotificationField = new TextField();
        newNotificationField.setPromptText("Type your notification message...");
        newNotificationField.setPrefWidth(250);
        newNotificationField.setStyle("-fx-background-radius: 15; -fx-padding: 8 12;");
        
        Button sendBtn = new Button("Send");
        sendBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-background-radius: 15; -fx-padding: 8 15;");
        sendBtn.setOnAction(e -> {
            if (!newNotificationField.getText().trim().isEmpty()) {
                notificationList.getItems().add("📤 " + newNotificationField.getText());
                newNotificationField.clear();
            }
        });

        sendSection.getChildren().addAll(newNotificationField, sendBtn);

        dialogContent.getChildren().addAll(titleLabel, notificationList, sendSection);

        Scene dialogScene = new Scene(dialogContent, 450, 400);
        dialog.setScene(dialogScene);
        dialog.showAndWait();
    }

    private void showUserProfile() {
        Stage dialog = new Stage();
        dialog.initModality(Modality.APPLICATION_MODAL);
        dialog.setTitle("User Profile");

        VBox dialogContent = new VBox(15);
        dialogContent.setPadding(new Insets(20));
        dialogContent.setStyle("-fx-background-color: white;");

        // Header with back button
        HBox headerSection = new HBox(15);
        headerSection.setAlignment(Pos.CENTER_LEFT);
        
        Button backBtn = new Button("← Back");
        backBtn.setStyle("-fx-background-color: transparent; -fx-text-fill: #666; -fx-border-color: transparent; -fx-cursor: hand; -fx-font-weight: bold;");
        backBtn.setOnAction(e -> dialog.close());
        
        Label titleLabel = new Label("User Profile");
        titleLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
        
        headerSection.getChildren().addAll(backBtn, titleLabel);

        Label nameLabel = new Label("Name: Admin User");
        Label emailLabel = new Label("Email: admin@paynova.com");
        Label roleLabel = new Label("Role: Administrator");
        Label lastLoginLabel = new Label("Last Login: " + LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));

        Button editProfileBtn = new Button("Edit Profile");
        editProfileBtn.setStyle("-fx-background-color: #2196f3; -fx-text-fill: white; -fx-background-radius: 5;");

        dialogContent.getChildren().addAll(headerSection, nameLabel, emailLabel, roleLabel, lastLoginLabel, editProfileBtn);

        Scene dialogScene = new Scene(dialogContent, 350, 280);
        dialog.setScene(dialogScene);
        dialog.showAndWait();
    }

    private void showHomePage() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Navigation");
        alert.setHeaderText("Home Page");
        alert.setContentText("This would navigate to the home dashboard.");
        alert.showAndWait();
    }

    private void showAccountsPage() {
        Stage dialog = new Stage();
        dialog.initModality(Modality.APPLICATION_MODAL);
        dialog.setTitle("Customer Accounts");

        VBox dialogContent = new VBox(15);
        dialogContent.setPadding(new Insets(20));
        dialogContent.setStyle("-fx-background-color: white;");

        Label titleLabel = new Label("Customer Accounts - Shop Purchases");
        titleLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));

        TableView<ShopAccount> accountTable = new TableView<>();
        
        // Create columns
        TableColumn<ShopAccount, String> customerCol = new TableColumn<>("Customer");
        customerCol.setCellValueFactory(new PropertyValueFactory<>("customerName"));
        customerCol.setPrefWidth(150);

        TableColumn<ShopAccount, String> itemCol = new TableColumn<>("Item Purchased");
        itemCol.setCellValueFactory(new PropertyValueFactory<>("itemPurchased"));
        itemCol.setPrefWidth(150);

        TableColumn<ShopAccount, String> amountCol = new TableColumn<>("Amount");
        amountCol.setCellValueFactory(new PropertyValueFactory<>("amount"));
        amountCol.setPrefWidth(100);

        TableColumn<ShopAccount, String> dateCol = new TableColumn<>("Purchase Date");
        dateCol.setCellValueFactory(new PropertyValueFactory<>("purchaseDate"));
        dateCol.setPrefWidth(120);

        TableColumn<ShopAccount, String> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));
        statusCol.setPrefWidth(100);

        accountTable.getColumns().addAll(customerCol, itemCol, amountCol, dateCol, statusCol);

        // Add sample shop account data
        ObservableList<ShopAccount> accountData = FXCollections.observableArrayList(
            new ShopAccount("Devyani Gunjal", "Premium Package", "$25,000", "27/12/2025", "Active"),
            new ShopAccount("John Smith", "Basic Package", "$15,000", "28/12/2025", "Active"),
            new ShopAccount("Sarah Johnson", "Enterprise Package", "$30,000", "29/12/2025", "Active"),
            new ShopAccount("Mike Wilson", "Starter Package", "$12,000", "30/12/2025", "Inactive"),
            new ShopAccount("Emily Davis", "Premium Package", "$18,000", "31/12/2025", "Active"),
            new ShopAccount("David Brown", "Basic Package", "$22,000", "01/01/2026", "Active"),
            new ShopAccount("Lisa Anderson", "Starter Package", "$16,000", "02/01/2026", "Active"),
            new ShopAccount("Robert Taylor", "Enterprise Package", "$20,000", "03/01/2026", "Active")
        );

        accountTable.setItems(accountData);
        accountTable.setPrefHeight(300);

        dialogContent.getChildren().addAll(titleLabel, accountTable);

        Scene dialogScene = new Scene(dialogContent, 650, 400);
        dialog.setScene(dialogScene);
        dialog.showAndWait();
    }

    private void showTransactionPage() {
        Stage dialog = new Stage();
        dialog.initModality(Modality.APPLICATION_MODAL);
        dialog.setTitle("Transaction History");

        VBox dialogContent = new VBox(15);
        dialogContent.setPadding(new Insets(20));
        dialogContent.setStyle("-fx-background-color: white;");

        Label titleLabel = new Label("Transaction History - All Customers");
        titleLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));

        TableView<Transaction> transactionTable = new TableView<>();
        
        // Create columns
        TableColumn<Transaction, String> customerCol = new TableColumn<>("Customer");
        customerCol.setCellValueFactory(new PropertyValueFactory<>("customerName"));
        customerCol.setPrefWidth(150);

        TableColumn<Transaction, String> dateCol = new TableColumn<>("Date");
        dateCol.setCellValueFactory(new PropertyValueFactory<>("date"));
        dateCol.setPrefWidth(100);

        TableColumn<Transaction, String> amountCol = new TableColumn<>("Amount");
        amountCol.setCellValueFactory(new PropertyValueFactory<>("amount"));
        amountCol.setPrefWidth(100);

        TableColumn<Transaction, String> typeCol = new TableColumn<>("Type");
        typeCol.setCellValueFactory(new PropertyValueFactory<>("type"));
        typeCol.setPrefWidth(100);

        TableColumn<Transaction, String> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));
        statusCol.setPrefWidth(100);

        transactionTable.getColumns().addAll(customerCol, dateCol, amountCol, typeCol, statusCol);

        // Add sample transaction data
        ObservableList<Transaction> transactionData = FXCollections.observableArrayList(
            new Transaction("Devyani Gunjal", "27/12/2025", "$5,000", "Payment", "Completed"),
            new Transaction("John Smith", "28/12/2025", "$3,500", "Invoice", "Pending"),
            new Transaction("Sarah Johnson", "29/12/2025", "$7,200", "Payment", "Completed"),
            new Transaction("Mike Wilson", "30/12/2025", "$2,800", "Refund", "Processing"),
            new Transaction("Emily Davis", "31/12/2025", "$4,500", "Payment", "Failed"),
            new Transaction("David Brown", "01/01/2026", "$6,000", "Invoice", "Completed"),
            new Transaction("Lisa Anderson", "02/01/2026", "$3,800", "Payment", "Completed"),
            new Transaction("Robert Taylor", "03/01/2026", "$5,500", "Payment", "Pending")
        );

        transactionTable.setItems(transactionData);
        transactionTable.setPrefHeight(300);

        dialogContent.getChildren().addAll(titleLabel, transactionTable);

        Scene dialogScene = new Scene(dialogContent, 600, 400);
        dialog.setScene(dialogScene);
        dialog.showAndWait();
    }

    private void showPendingPaymentsPage() {
        Stage dialog = new Stage();
        dialog.initModality(Modality.APPLICATION_MODAL);
        dialog.setTitle("Pending Payments Summary");

        VBox dialogContent = new VBox(15);
        dialogContent.setPadding(new Insets(20));
        dialogContent.setStyle("-fx-background-color: white;");

        Label titleLabel = new Label("Pending Payments Summary");
        titleLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));

        // Summary statistics
        VBox summaryBox = new VBox(10);
        summaryBox.setStyle("-fx-background-color: #f5f5f5; -fx-padding: 15; -fx-background-radius: 10;");
        
        Label totalPendingLabel = new Label("Total Pending Payments: 5");
        totalPendingLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        totalPendingLabel.setStyle("-fx-text-fill: #ff6b6b;");
        
        Label totalAmountLabel = new Label("Total Amount Pending: $25,000");
        totalAmountLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        totalAmountLabel.setStyle("-fx-text-fill: #ff6b6b;");
        
        Label overdueLabel = new Label("Overdue Payments: 2");
        overdueLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));
        overdueLabel.setStyle("-fx-text-fill: #ff4444;");
        
        summaryBox.getChildren().addAll(totalPendingLabel, totalAmountLabel, overdueLabel);

        // Pending payments list
        ListView<String> pendingList = new ListView<>();
        pendingList.getItems().addAll(
            "🔴 Devyani Gunjal - ABC Corp: $5,000 (Overdue)",
            "🟡 John Smith - XYZ Ltd: $3,500 (Due in 3 days)",
            "🟡 Sarah Johnson - Tech Solutions: $7,200 (Due in 5 days)",
            "🔴 Emily Davis - Innovation Inc: $4,500 (Overdue)",
            "🟡 Robert Taylor - Digital Solutions: $5,500 (Due in 1 week)"
        );

        dialogContent.getChildren().addAll(titleLabel, summaryBox, pendingList);

        Scene dialogScene = new Scene(dialogContent, 500, 400);
        dialog.setScene(dialogScene);
        dialog.showAndWait();
    }

    private void showDateRangePicker(Button dateBtn) {
        Stage dialog = new Stage();
        dialog.initModality(Modality.APPLICATION_MODAL);
        dialog.setTitle("Select Date Range");

        VBox dialogContent = new VBox(15);
        dialogContent.setPadding(new Insets(20));
        dialogContent.setStyle("-fx-background-color: white;");

        Label titleLabel = new Label("Select Date Range");
        titleLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));

        DatePicker startDate = new DatePicker();
        startDate.setValue(LocalDate.of(2025, 1, 11));
        startDate.setPromptText("Start Date");

        DatePicker endDate = new DatePicker();
        endDate.setValue(LocalDate.of(2025, 7, 2));
        endDate.setPromptText("End Date");

        Button applyBtn = new Button("Apply");
        applyBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-background-radius: 5;");
        applyBtn.setOnAction(e -> {
            String dateRange = startDate.getValue().format(DateTimeFormatter.ofPattern("MMM dd")) + 
                             " - " + endDate.getValue().format(DateTimeFormatter.ofPattern("MMM dd, yyyy"));
            dateBtn.setText(dateRange + " 📅");
            dialog.close();
        });

        dialogContent.getChildren().addAll(titleLabel, startDate, endDate, applyBtn);

        Scene dialogScene = new Scene(dialogContent, 300, 200);
        dialog.setScene(dialogScene);
        dialog.showAndWait();
    }

    private void exportAllData() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Export Data");
        alert.setHeaderText("Export Customer Data");
        alert.setContentText("Exporting all customer data to CSV file...\n\n" +
            "File: customers_export_" + LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd")) + ".csv\n" +
            "Location: Downloads folder");
        alert.showAndWait();
    }

    private void showValidationError(String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Validation Error");
        alert.setHeaderText("Please correct the following:");
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }

    private static void launch(String[] args) {
        // Implementation of launch if needed
    }

    // Customer data model
    public static class Customer {
        private final String name;
        private final String date;
        private final String clientDetails;
        private final String dueAmount;
        private final String invoiceAmount;
        private final String status;

        public Customer(String name, String date, String clientDetails, String dueAmount, String invoiceAmount, String status) {
            this.name = name;
            this.date = date;
            this.clientDetails = clientDetails;
            this.dueAmount = dueAmount;
            this.invoiceAmount = invoiceAmount;
            this.status = status;
        }

        // Getters
        public String getName() { return name; }
        public String getDate() { return date; }
        public String getClientDetails() { return clientDetails; }
        public String getDueAmount() { return dueAmount; }
        public String getInvoiceAmount() { return invoiceAmount; }
        public String getStatus() { return status; }
    }

    // Transaction data model
    public static class Transaction {
        private final String customerName;
        private final String date;
        private final String amount;
        private final String type;
        private final String status;

        public Transaction(String customerName, String date, String amount, String type, String status) {
            this.customerName = customerName;
            this.date = date;
            this.amount = amount;
            this.type = type;
            this.status = status;
        }

        // Getters
        public String getCustomerName() { return customerName; }
        public String getDate() { return date; }
        public String getAmount() { return amount; }
        public String getType() { return type; }
        public String getStatus() { return status; }
    }

    // Shop Account data model
    public static class ShopAccount {
        private final String customerName;
        private final String itemPurchased;
        private final String amount;
        private final String purchaseDate;
        private final String status;

        public ShopAccount(String customerName, String itemPurchased, String amount, String purchaseDate, String status) {
            this.customerName = customerName;
            this.itemPurchased = itemPurchased;
            this.amount = amount;
            this.purchaseDate = purchaseDate;
            this.status = status;
        }


        // Getters
        public String getCustomerName() { return customerName; }
        public String getItemPurchased() { return itemPurchased; }
        public String getAmount() { return amount; }
        public String getPurchaseDate() { return purchaseDate; }
        public String getStatus() { return status; }
    }
}