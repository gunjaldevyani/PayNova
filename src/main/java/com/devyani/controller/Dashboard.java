package com.devyani.controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.chart.*;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import javafx.stage.Stage;
import java.util.*;
import java.util.stream.Collectors;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.collections.transformation.FilteredList;

public class Dashboard{
    private final SimpleStringProperty businessName = new SimpleStringProperty("PayNova");
    private final ObservableList<String> sidebarLabels = FXCollections.observableArrayList(
            "Overview", "Order", "Refund", "Transaction"
    );
    private final Map<String, HBox> sidebarButtons = new HashMap<>();
    private final List<VBox> cardBoxes = new ArrayList<>();
    private HBox cardsRow;
    private VBox sidebar;
    private TextField search;
    private BorderPane root;
    private StackPane mainPane;
    private VBox mainContent;
    private Scene scene;
    private Stage primaryStage;

    // Sample customer list for Overview - now editable
    // Updated to store name, number, address
    public static class Customer {
        private final SimpleStringProperty name;
        private final SimpleStringProperty number;
        private final SimpleStringProperty address;
        // For demo: payment/order/refund/transaction data can be added here
        public Customer(String name, String number, String address) {
            this.name = new SimpleStringProperty(name);
            this.number = new SimpleStringProperty(number);
            this.address = new SimpleStringProperty(address);
        }
        public String getName() { return name.get(); }
        public String getNumber() { return number.get(); }
        public String getAddress() { return address.get(); }
        public void setName(String n) { name.set(n); }
        public void setNumber(String n) { number.set(n); }
        public void setAddress(String a) { address.set(a); }
    }
    private final ObservableList<Customer> customerList = FXCollections.observableArrayList(
            new Customer("Devyani Sunil Gunjal", "9876543210", "Pune, MH"),
            new Customer("Rahul Sharma", "9123456789", "Mumbai, MH"),
            new Customer("Priya Patel", "9988776655", "Ahmedabad, GJ"),
            new Customer("Amit Kumar", "9001122334", "Delhi, DL"),
            new Customer("Sneha Joshi", "9876501234", "Bangalore, KA")
    );

    public void start(Stage stage) {
        this.primaryStage = stage;
        root = new BorderPane();
        root.setStyle("-fx-background-color: linear-gradient(to bottom right, #5db8f0, #b2e0fc);");

        mainPane = new StackPane();
        mainPane.setPadding(new Insets(30));
        mainContent = buildMainContent();
        mainPane.getChildren().setAll(mainContent);

        // Sidebar
        sidebar = new VBox(30);
        sidebar.setPadding(new Insets(40, 0, 0, 0));
        sidebar.setPrefWidth(180);
        sidebar.setStyle("-fx-background-color: transparent;");
        sidebar.setAlignment(Pos.TOP_CENTER);
        // Add large PayNova text at the top
        Label payNovaLabel = new Label("PayNova");
        payNovaLabel.setFont(Font.font("Segoe UI", FontWeight.EXTRA_BOLD, 32));
        payNovaLabel.setTextFill(Color.web("#22223b"));
        VBox.setMargin(payNovaLabel, new Insets(0, 0, 20, 0));
        sidebar.getChildren().add(payNovaLabel);
        sidebar.getChildren().addAll(sidebarLabels.stream().map(this::sidebarBtn).collect(Collectors.toList()));

        root.setLeft(sidebar);
        root.setCenter(mainPane);

        scene = new Scene(root, 900, 600);
        stage.setTitle("PayNova Dashboard");
        stage.setScene(scene);
        stage.show();
    }

    // Build the main dashboard content
    private VBox buildMainContent() {
        VBox mainContent = new VBox();
        mainContent.setStyle("-fx-background-radius: 24px; -fx-background-color: transparent;");
        mainContent.setPadding(new Insets(30, 30, 30, 30));
        mainContent.setSpacing(0);

        // Top bar: navigation, business name (editable), title, search
        HBox topBar = new HBox(16);
        topBar.setAlignment(Pos.CENTER_LEFT);

        Button backBtn = navBtn("<");
        Button forwardBtn = navBtn(">");
        backBtn.setOnAction(e -> showAlert("Back button clicked! (simulate navigation)", "Back"));
        forwardBtn.setOnAction(e -> showAlert("Forward button clicked! (simulate navigation)", "Forward"));

        TextField nameField = new TextField();
        nameField.textProperty().bindBidirectional(businessName);
        nameField.setFont(Font.font("Segoe UI", FontWeight.BOLD, 22));
        nameField.setPrefWidth(120);
        nameField.setStyle("-fx-background-radius: 8; -fx-background-color: #fff; -fx-border-color: #eee; -fx-border-radius: 8;");

        Label title = new Label("Collect Payments");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 28));
        title.setTextFill(Color.web("#22223b"));

        Region topSpacer = new Region();
        HBox.setHgrow(topSpacer, Priority.ALWAYS);

        search = new TextField();
        search.setPromptText("Search..");
        search.setFont(Font.font("Segoe UI", 16));
        search.setPrefWidth(260);
        search.setStyle("-fx-background-radius: 24; -fx-background-color: #fff; -fx-border-color: #eee; -fx-border-radius: 24;");
        search.textProperty().addListener((obs, oldVal, newVal) -> filterDashboard(newVal));

        topBar.getChildren().addAll(backBtn, forwardBtn, nameField, title, topSpacer, search);

        // Cards row
        cardsRow = new HBox(20);
        cardsRow.setPadding(new Insets(30, 0, 0, 0));
        cardsRow.setAlignment(Pos.CENTER_LEFT);
        cardBoxes.clear();
        VBox cardDue = card("Total Amount Due", "₹60, 032.00", "#ffb3b3", "\uD83D\uDD3A", () -> showGraphSection("Payment Due"));
        VBox cardReceived = card("Total Received", "₹63, 002.00", "#b3b3ff", "\uD83D\uDD3B", () -> showGraphSection("Payment Received"));
        cardBoxes.add(cardDue);
        cardBoxes.add(cardReceived);
        cardsRow.getChildren().setAll(cardBoxes);

        // Analytics and right-side cards
        HBox analyticsRow = new HBox(20);
        analyticsRow.setPadding(new Insets(30, 0, 0, 0));
        analyticsRow.setAlignment(Pos.TOP_LEFT);

        VBox analyticsBox = new VBox(10);
        analyticsBox.setPrefWidth(500);
        analyticsBox.setStyle("-fx-background-color: #f5f5f5; -fx-background-radius: 16; -fx-padding: 18;");
        Label analyticsTitle = new Label("Collection Analytics");
        analyticsTitle.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        analyticsTitle.setTextFill(Color.web("#22223b"));

        // Simple BarChart for analytics
        CategoryAxis xAxis = new CategoryAxis();
        xAxis.setLabel("");
        xAxis.setCategories(FXCollections.observableArrayList("Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug"));
        NumberAxis yAxis = new NumberAxis(0, 50000, 10000);
        yAxis.setLabel("");
        BarChart<String, Number> barChart = new BarChart<>(xAxis, yAxis);
        barChart.setLegendVisible(true);
        barChart.setTitle("");
        barChart.setPrefHeight(200);
        barChart.setCategoryGap(20);
        barChart.setBarGap(5);

        XYChart.Series<String, Number> headSeries = new XYChart.Series<>();
        headSeries.setName("Head");
        headSeries.getData().add(new XYChart.Data<>("Jan", 30000));
        headSeries.getData().add(new XYChart.Data<>("Feb", 0));
        headSeries.getData().add(new XYChart.Data<>("Mar", 0));

        XYChart.Series<String, Number> receivedSeries = new XYChart.Series<>();
        receivedSeries.setName("Received");
        receivedSeries.getData().add(new XYChart.Data<>("Jan", 40000));
        receivedSeries.getData().add(new XYChart.Data<>("Feb", 30000));
        receivedSeries.getData().add(new XYChart.Data<>("Mar", 0));

        barChart.getData().addAll(headSeries, receivedSeries);

        // Year dropdown
        ComboBox<String> yearBox = new ComboBox<>();
        yearBox.getItems().addAll("2025", "2024", "2023");
        yearBox.setValue("2025");
        yearBox.setStyle("-fx-background-radius: 8; -fx-background-color: #eee; -fx-font-weight: bold;");
        HBox analyticsHeader = new HBox(analyticsTitle, new Region(), yearBox);
        HBox.setHgrow(analyticsHeader.getChildren().get(1), Priority.ALWAYS);

        analyticsBox.getChildren().addAll(analyticsHeader, barChart);

        // Right-side cards
        VBox rightCards = new VBox(18);
        rightCards.setPrefWidth(260);
        VBox paymentVolume = infoCard("Payment Volume", "Till Last Month", "₹8,000.00", "", () -> showCustomerGraphDetail(customerList.get(0)));
        VBox refunds = infoCard("Refunds", "Till Last Month", "153", "4%", null);
        VBox paymentSource = infoCard("Payment Source", "Month", "", "", null);
        rightCards.getChildren().addAll(paymentVolume, refunds, paymentSource);

        analyticsRow.getChildren().addAll(analyticsBox, rightCards);

        // Main layout
        VBox mainLayout = new VBox(0, topBar, cardsRow, analyticsRow);
        mainContent.getChildren().add(mainLayout);
        return mainContent;
    }

    // Show customer list view for Overview with add/edit functionality and logo
    private void showCustomerListView() {
        VBox customerView = new VBox(20);
        customerView.setPadding(new Insets(40, 60, 40, 60));
        customerView.setAlignment(Pos.TOP_LEFT);
        customerView.setStyle("-fx-background-color: #e3f2fd; -fx-background-radius: 24;");

        // Top row: logo + back/forward buttons
        HBox topRow = new HBox(16);
        topRow.setAlignment(Pos.CENTER_LEFT);
        // Use logo from icons/paynova/logo.png
        ImageView logoView = new ImageView(new Image(getClass().getResource("/assets/logo.png").toExternalForm()));
        logoView.setFitHeight(48);
        logoView.setPreserveRatio(true);
        // Back/forward arrow buttons
        Button backBtn = new Button("←");
        backBtn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 22));
        backBtn.setStyle("-fx-background-color: #fff; -fx-text-fill: #3d0066; -fx-background-radius: 8; -fx-border-color: #eee; -fx-border-radius: 8;");
        backBtn.setPrefSize(48, 48);
        backBtn.setOnAction(e -> mainPane.getChildren().setAll(mainContent));
        Button forwardBtn = new Button("→");
        forwardBtn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 22));
        forwardBtn.setStyle("-fx-background-color: #fff; -fx-text-fill: #3d0066; -fx-background-radius: 8; -fx-border-color: #eee; -fx-border-radius: 8;");
        forwardBtn.setPrefSize(48, 48);
        forwardBtn.setOnAction(e -> showAlert("Forward button clicked! (simulate navigation)", "Forward"));
        topRow.getChildren().addAll(logoView, backBtn, forwardBtn);
        customerView.getChildren().add(topRow);

        // Title
        Label title = new Label("Customer List");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 28));
        title.setTextFill(Color.web("#22223b"));
        customerView.getChildren().add(title);

        // Search bar
        TextField searchField = new TextField();
        searchField.setPromptText("Search customer...");
        searchField.setPrefWidth(300);
        searchField.setStyle("-fx-background-radius: 8; -fx-background-color: #fff; -fx-border-color: #eee; -fx-border-radius: 8;");
        customerView.getChildren().add(searchField);

        // ListView for customers
        ListView<Customer> listView = new ListView<>(customerList);
        listView.setCellFactory(param -> new ListCell<Customer>() {
            @Override
            protected void updateItem(Customer item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                } else {
                    setText(item.getName() + " (" + item.getNumber() + ")");
                }
            }
        });
        listView.setPrefHeight(350);
        listView.setStyle("-fx-background-radius: 12; -fx-font-size: 18px;");
        customerView.getChildren().add(listView);

        // Filter customer list on search
        FilteredList<Customer> filteredData = new FilteredList<>(customerList, p -> true);
        searchField.textProperty().addListener((obs, oldVal, newVal) -> {
            String lower = newVal.toLowerCase();
            filteredData.setPredicate(c -> c.getName().toLowerCase().contains(lower) || c.getNumber().contains(lower) || c.getAddress().toLowerCase().contains(lower));
        });
        listView.setItems(filteredData);

        // Add/Edit/Delete buttons row
        HBox buttonRow = new HBox(10);
        buttonRow.setAlignment(Pos.CENTER_LEFT);
        Button addBtn = new Button("Add Customer");
        addBtn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        addBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-background-radius: 8; -fx-font-weight: bold;");
        addBtn.setOnAction(e -> showAddCustomerDialog(listView));
        Button editBtn = new Button("Edit Selected");
        editBtn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        editBtn.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white; -fx-background-radius: 8; -fx-font-weight: bold;");
        editBtn.setOnAction(e -> {
            Customer selected = listView.getSelectionModel().getSelectedItem();
            if (selected != null) {
                showEditCustomerDialog(selected, listView);
            } else {
                showAlert("Please select a customer to edit!", "Warning");
            }
        });
        Button deleteBtn = new Button("Delete Selected");
        deleteBtn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        deleteBtn.setStyle("-fx-background-color: #f44336; -fx-text-fill: white; -fx-background-radius: 8; -fx-font-weight: bold;");
        deleteBtn.setOnAction(e -> {
            Customer selected = listView.getSelectionModel().getSelectedItem();
            if (selected != null) {
                customerList.remove(selected);
                listView.getSelectionModel().clearSelection();
                showAlert("Customer '" + selected.getName() + "' deleted successfully!", "Success");
            } else {
                showAlert("Please select a customer to delete!", "Warning");
            }
        });
        buttonRow.getChildren().addAll(addBtn, editBtn, deleteBtn);
        customerView.getChildren().add(buttonRow);

        // On customer select, show details
        listView.setOnMouseClicked(e -> {
            Customer selected = listView.getSelectionModel().getSelectedItem();
            if (selected != null) {
                showCustomerDetailView(selected);
            }
        });

        mainPane.getChildren().setAll(customerView);
    }

    // Add Customer dialog
    private void showAddCustomerDialog(ListView<Customer> listView) {
        Stage dialog = new Stage();
        dialog.initModality(javafx.stage.Modality.APPLICATION_MODAL);
        dialog.setTitle("Add Customer");
        VBox dialogContent = new VBox(15);
        dialogContent.setPadding(new Insets(20));
        dialogContent.setAlignment(Pos.CENTER);
        TextField nameField = new TextField();
        nameField.setPromptText("Name");
        TextField numberField = new TextField();
        numberField.setPromptText("Number");
        TextField addressField = new TextField();
        addressField.setPromptText("Address");
        HBox buttons = new HBox(10);
        buttons.setAlignment(Pos.CENTER);
        Button saveBtn = new Button("Add");
        saveBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-background-radius: 8; -fx-font-weight: bold;");
        saveBtn.setOnAction(e -> {
            String name = nameField.getText().trim();
            String number = numberField.getText().trim();
            String address = addressField.getText().trim();
            if (!name.isEmpty() && !number.isEmpty() && !address.isEmpty()) {
                if (customerList.stream().anyMatch(c -> c.getName().equals(name))) {
                    showAlert("Customer already exists!", "Warning");
                } else {
                    customerList.add(new Customer(name, number, address));
                    listView.refresh();
                    dialog.close();
                    showAlert("Customer added successfully!", "Success");
                }
            } else {
                showAlert("Please fill all fields!", "Warning");
            }
        });
        Button cancelBtn = new Button("Cancel");
        cancelBtn.setStyle("-fx-background-color: #9e9e9e; -fx-text-fill: white; -fx-background-radius: 8; -fx-font-weight: bold;");
        cancelBtn.setOnAction(e -> dialog.close());
        buttons.getChildren().addAll(saveBtn, cancelBtn);
        dialogContent.getChildren().addAll(new Label("Add new customer:"), nameField, numberField, addressField, buttons);
        Scene dialogScene = new Scene(dialogContent, 350, 250);
        dialog.setScene(dialogScene);
        dialog.showAndWait();
    }

    // Show edit customer dialog
    private void showEditCustomerDialog(Customer customer, ListView<Customer> listView) {
        Stage dialog = new Stage();
        dialog.initModality(javafx.stage.Modality.APPLICATION_MODAL);
        dialog.setTitle("Edit Customer");

        VBox dialogContent = new VBox(15);
        dialogContent.setPadding(new Insets(20));
        dialogContent.setAlignment(Pos.CENTER);

        Label label = new Label("Edit customer name:");
        label.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));

        TextField editField = new TextField(customer.getName());
        editField.setPrefWidth(300);
        editField.setStyle("-fx-background-radius: 8; -fx-background-color: #fff; -fx-border-color: #eee; -fx-border-radius: 8;");

        HBox buttons = new HBox(10);
        buttons.setAlignment(Pos.CENTER);

        Button saveBtn = new Button("Save");
        saveBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-background-radius: 8; -fx-font-weight: bold;");
        saveBtn.setOnAction(e -> {
            String newName = editField.getText().trim();
            if (!newName.isEmpty() && !customerList.stream().anyMatch(c -> c.getName().equals(newName))) {
                customer.setName(newName);
                listView.refresh();
                dialog.close();
                showAlert("Customer name updated successfully!", "Success");
                showCustomerDetailView(customer);
            } else if (customerList.stream().anyMatch(c -> c.getName().equals(newName))) {
                showAlert("Customer name already exists!", "Warning");
            }
        });

        Button cancelBtn = new Button("Cancel");
        cancelBtn.setStyle("-fx-background-color: #9e9e9e; -fx-text-fill: white; -fx-background-radius: 8; -fx-font-weight: bold;");
        cancelBtn.setOnAction(e -> dialog.close());

        buttons.getChildren().addAll(saveBtn, cancelBtn);
        dialogContent.getChildren().addAll(label, editField, buttons);

        Scene dialogScene = new Scene(dialogContent, 350, 150);
        dialog.setScene(dialogScene);
        dialog.showAndWait();
    }

    // Update showCustomerDetailView to accept Customer object
    private void showCustomerDetailView(Customer customer) {
        VBox detailView = new VBox(24);
        detailView.setPadding(new Insets(40, 60, 40, 60));
        detailView.setAlignment(Pos.TOP_LEFT);
        detailView.setStyle("-fx-background-color: #e3f2fd; -fx-background-radius: 24;");

        // Back/forward buttons
        HBox navRow = new HBox(10);
        Button backBtn = navBtn("←");
        Button forwardBtn = navBtn("→");
        backBtn.setOnAction(e -> showCustomerListView());
        forwardBtn.setOnAction(e -> showAlert("Forward button clicked! (simulate navigation)", "Forward"));
        navRow.getChildren().addAll(backBtn, forwardBtn);
        navRow.setAlignment(Pos.CENTER_LEFT);
        detailView.getChildren().add(navRow);

        // Customer details
        Label nameLabel = new Label("Name: " + customer.getName());
        nameLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));
        Label numberLabel = new Label("Number: " + customer.getNumber());
        numberLabel.setFont(Font.font("Segoe UI", 18));
        Label addressLabel = new Label("Address: " + customer.getAddress());
        addressLabel.setFont(Font.font("Segoe UI", 18));
        VBox infoBox = new VBox(6, nameLabel, numberLabel, addressLabel);
        detailView.getChildren().add(infoBox);

        // Graph flow (clickable)
        VBox graphBox = new VBox(8);
        Label graphLabel = new Label("Payment Graph");
        graphLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
        graphLabel.setTextFill(Color.web("#22223b"));
        BarChart<String, Number> barChart = customerGraphChart();
        barChart.setOnMouseClicked(e -> showCustomerGraphDetail(customer));
        graphBox.getChildren().addAll(graphLabel, barChart);
        detailView.getChildren().add(graphBox);

    
        mainPane.getChildren().setAll(detailView);
    }

    // Show larger graph for customer
    private void showCustomerGraphDetail(Customer customer) {
        VBox graphView = new VBox(20);
        graphView.setPadding(new Insets(40, 60, 40, 60));
        graphView.setAlignment(Pos.TOP_LEFT);
        graphView.setStyle("-fx-background-color: #e3f2fd; -fx-background-radius: 24;");

        Button backBtn = navBtn("←");
        backBtn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 28));
        backBtn.setOnAction(e -> showCustomerDetailView(customer));
        Label title = new Label(customer.getName() + " - Payment Graph");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 28));
        title.setTextFill(Color.web("#22223b"));
        BarChart<String, Number> barChart = customerGraphChart();
        barChart.setPrefHeight(400);
        graphView.getChildren().addAll(new HBox(10, backBtn, title), barChart);
        mainPane.getChildren().setAll(graphView);
    }

    // Helper for customer graph
    private BarChart<String, Number> customerGraphChart() {
        CategoryAxis xAxis = new CategoryAxis();
        xAxis.setLabel("");
        xAxis.setCategories(FXCollections.observableArrayList("Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug"));
        NumberAxis yAxis = new NumberAxis(0, 20000, 5000);
        yAxis.setLabel("");
        BarChart<String, Number> barChart = new BarChart<>(xAxis, yAxis);
        barChart.setLegendVisible(true);
        barChart.setTitle("");
        barChart.setPrefHeight(220);
        barChart.setCategoryGap(20);
        barChart.setBarGap(5);
        XYChart.Series<String, Number> dueSeries = new XYChart.Series<>();
        dueSeries.setName("Payment Due");
        dueSeries.getData().add(new XYChart.Data<>("Jan", 4000));
        dueSeries.getData().add(new XYChart.Data<>("Feb", 6000));
        dueSeries.getData().add(new XYChart.Data<>("Mar", 2000));
        XYChart.Series<String, Number> receivedSeries = new XYChart.Series<>();
        receivedSeries.setName("Payment Received");
        receivedSeries.getData().add(new XYChart.Data<>("Jan", 5000));
        receivedSeries.getData().add(new XYChart.Data<>("Feb", 7000));
        receivedSeries.getData().add(new XYChart.Data<>("Mar", 3000));
        barChart.getData().addAll(dueSeries, receivedSeries);
        return barChart;
    }

    
    private void showOrderRefundInfo() {
        VBox orderView = new VBox(20);
        orderView.setPadding(new Insets(40, 60, 40, 60));
        orderView.setAlignment(Pos.TOP_LEFT);
        orderView.setStyle("-fx-background-color: #e3f2fd; -fx-background-radius: 24;");

        Button backBtn = navBtn("←");
        backBtn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 28));
        backBtn.setOnAction(e -> mainPane.getChildren().setAll(mainContent));
        Label title = new Label("Order Refund Information");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 28));
        title.setTextFill(Color.web("#22223b"));
        
        // Month selection for different graph flows
        HBox monthSelection = new HBox(10);
        monthSelection.setAlignment(Pos.CENTER_LEFT);
        Label monthLabel = new Label("Select Month:");
        monthLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        ComboBox<String> monthBox = new ComboBox<>();
        monthBox.getItems().addAll("January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December");
        monthBox.setValue("January");
        monthBox.setStyle("-fx-background-radius: 8; -fx-background-color: #fff; -fx-border-color: #eee; -fx-border-radius: 8;");
        
        monthSelection.getChildren().addAll(monthLabel, monthBox);
        
        // Refund information
        Label info = new Label("Refunds processed: 12\nPending refunds: 2\nTotal refund amount: ₹5,000\nAverage processing time: 3-5 business days");
        info.setFont(Font.font("Segoe UI", 18));
        info.setTextFill(Color.web("#22223b"));
        VBox.setMargin(info, new Insets(20, 0, 0, 0));
        
        // Refund graph that changes based on month selection
        VBox refundGraphBox = new VBox(10);
        Label graphTitle = new Label("Refund Trends");
        graphTitle.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
        graphTitle.setTextFill(Color.web("#22223b"));
        
        BarChart<String, Number> refundChart = createRefundChart("January");
        refundChart.setPrefHeight(250);
        
        // Update chart when month changes
        monthBox.setOnAction(e -> {
            String selectedMonth = monthBox.getValue();
            refundChart.getData().clear();
            refundChart.getData().addAll(createRefundData(selectedMonth));
        });
        
        refundGraphBox.getChildren().addAll(graphTitle, refundChart);
        
        // Add Payment Source info
        VBox paymentSource = infoCard("Payment Source", "Card", "", "", null);
        orderView.getChildren().addAll(new HBox(10, backBtn, title), monthSelection, info, refundGraphBox, paymentSource);
        mainPane.getChildren().setAll(orderView);
    }

    // Create refund chart with different data for different months
    private BarChart<String, Number> createRefundChart(String month) {
        CategoryAxis xAxis = new CategoryAxis();
        xAxis.setLabel("");
        xAxis.setCategories(FXCollections.observableArrayList("Week 1", "Week 2", "Week 3", "Week 4"));
        NumberAxis yAxis = new NumberAxis(0, 10000, 2000);
        yAxis.setLabel("");
        BarChart<String, Number> barChart = new BarChart<>(xAxis, yAxis);
        barChart.setLegendVisible(true);
        barChart.setTitle("");
        barChart.setCategoryGap(20);
        barChart.setBarGap(5);
        
        barChart.getData().addAll(createRefundData(month));
        return barChart;
    }

    // Create different refund data for different months
    private List<XYChart.Series<String, Number>> createRefundData(String month) {
        List<XYChart.Series<String, Number>> seriesList = new ArrayList<>();
        
        XYChart.Series<String, Number> processedSeries = new XYChart.Series<>();
        processedSeries.setName("Processed Refunds");
        
        XYChart.Series<String, Number> pendingSeries = new XYChart.Series<>();
        pendingSeries.setName("Pending Refunds");
        
        // Different data for different months
        switch (month) {
            case "January":
                processedSeries.getData().addAll(
                    new XYChart.Data<>("Week 1", 2500),
                    new XYChart.Data<>("Week 2", 1800),
                    new XYChart.Data<>("Week 3", 3200),
                    new XYChart.Data<>("Week 4", 2100)
                );
                pendingSeries.getData().addAll(
                    new XYChart.Data<>("Week 1", 500),
                    new XYChart.Data<>("Week 2", 300),
                    new XYChart.Data<>("Week 3", 800),
                    new XYChart.Data<>("Week 4", 400)
                );
                break;
            case "February":
                processedSeries.getData().addAll(
                    new XYChart.Data<>("Week 1", 1800),
                    new XYChart.Data<>("Week 2", 2200),
                    new XYChart.Data<>("Week 3", 1500),
                    new XYChart.Data<>("Week 4", 2800)
                );
                pendingSeries.getData().addAll(
                    new XYChart.Data<>("Week 1", 400),
                    new XYChart.Data<>("Week 2", 600),
                    new XYChart.Data<>("Week 3", 300),
                    new XYChart.Data<>("Week 4", 700)
                );
                break;
            case "March":
                processedSeries.getData().addAll(
                    new XYChart.Data<>("Week 1", 3000),
                    new XYChart.Data<>("Week 2", 2500),
                    new XYChart.Data<>("Week 3", 4000),
                    new XYChart.Data<>("Week 4", 3500)
                );
                pendingSeries.getData().addAll(
                    new XYChart.Data<>("Week 1", 800),
                    new XYChart.Data<>("Week 2", 600),
                    new XYChart.Data<>("Week 3", 1000),
                    new XYChart.Data<>("Week 4", 900)
                );
                break;
            default:
                // Default data for other months
                processedSeries.getData().addAll(
                    new XYChart.Data<>("Week 1", 2000),
                    new XYChart.Data<>("Week 2", 2000),
                    new XYChart.Data<>("Week 3", 2000),
                    new XYChart.Data<>("Week 4", 2000)
                );
                pendingSeries.getData().addAll(
                    new XYChart.Data<>("Week 1", 500),
                    new XYChart.Data<>("Week 2", 500),
                    new XYChart.Data<>("Week 3", 500),
                    new XYChart.Data<>("Week 4", 500)
                );
        }
        
        seriesList.add(processedSeries);
        seriesList.add(pendingSeries);
        return seriesList;
    }

    // Show transaction info
    private void showTransactionInfo() {
        VBox transactionView = new VBox(20);
        transactionView.setPadding(new Insets(40, 60, 40, 60));
        transactionView.setAlignment(Pos.TOP_LEFT);
        transactionView.setStyle("-fx-background-color: #e3f2fd; -fx-background-radius: 24;");

        Button backBtn = navBtn("←");
        backBtn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 28));
        backBtn.setOnAction(e -> mainPane.getChildren().setAll(mainContent));
        Label title = new Label("Transaction Information");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 28));
        title.setTextFill(Color.web("#22223b"));
        Label info = new Label("Total Transactions: 120\nSuccessful: 115\nFailed: 5\nTotal Volume: ₹1,20,000");
        info.setFont(Font.font("Segoe UI", 18));
        info.setTextFill(Color.web("#22223b"));
        VBox.setMargin(info, new Insets(20, 0, 0, 0));
        transactionView.getChildren().addAll(new HBox(10, backBtn, title), info);
        mainPane.getChildren().setAll(transactionView);
    }

    // Show graph flow for Settlement, Payment Due, Payment Received, Payment Volume
    private void showGraphSection(String section) {
        VBox graphView = new VBox(20);
        graphView.setPadding(new Insets(40, 60, 40, 60));
        graphView.setAlignment(Pos.TOP_LEFT);
        graphView.setStyle("-fx-background-color: #e3f2fd; -fx-background-radius: 24;");

        Button backBtn = navBtn("←");
        backBtn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 28));
        backBtn.setOnAction(e -> mainPane.getChildren().setAll(mainContent));
        Label title = new Label(section + " Graph Flow");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 28));
        title.setTextFill(Color.web("#22223b"));

        // BarChart for graph flow
        CategoryAxis xAxis = new CategoryAxis();
        xAxis.setLabel("");
        xAxis.setCategories(FXCollections.observableArrayList("Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug"));
        NumberAxis yAxis = new NumberAxis(0, 70000, 10000);
        yAxis.setLabel("");
        BarChart<String, Number> barChart = new BarChart<>(xAxis, yAxis);
        barChart.setLegendVisible(true);
        barChart.setTitle("");
        barChart.setPrefHeight(300);
        barChart.setCategoryGap(20);
        barChart.setBarGap(5);

        XYChart.Series<String, Number> dueSeries = new XYChart.Series<>();
        dueSeries.setName("Payment Due");
        dueSeries.getData().add(new XYChart.Data<>("Jan", 20000));
        dueSeries.getData().add(new XYChart.Data<>("Feb", 30000));
        dueSeries.getData().add(new XYChart.Data<>("Mar", 40000));
        XYChart.Series<String, Number> receivedSeries = new XYChart.Series<>();
        receivedSeries.setName("Payment Received");
        receivedSeries.getData().add(new XYChart.Data<>("Jan", 25000));
        receivedSeries.getData().add(new XYChart.Data<>("Feb", 35000));
        receivedSeries.getData().add(new XYChart.Data<>("Mar", 45000));
        barChart.getData().addAll(dueSeries, receivedSeries);

        graphView.getChildren().addAll(new HBox(10, backBtn, title), barChart);
        mainPane.getChildren().setAll(graphView);
    }

    // Show placeholder view for other sidebar icons
    private void showSectionView(String section) {
        if (section.equals("Settlement")) {
            showGraphSection("Settlement");
        } else if (section.equals("Order")) {
            showOrderRefundInfo();
        } else if (section.equals("Transaction")) {
            showTransactionInfo();
        } else {
            VBox sectionView = new VBox(20);
            sectionView.setPadding(new Insets(40, 60, 40, 60));
            sectionView.setAlignment(Pos.TOP_LEFT);
            sectionView.setStyle("-fx-background-color: #e3f2fd; -fx-background-radius: 24;");

            Button backBtn = navBtn("←");
            backBtn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 28));
            backBtn.setOnAction(e -> mainPane.getChildren().setAll(mainContent));
            Label title = new Label(section + " Section");
            title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 28));
            title.setTextFill(Color.web("#22223b"));
            Label info = new Label("This is the " + section + " section. Add your functionality here.");
            info.setFont(Font.font("Segoe UI", 18));
            info.setTextFill(Color.web("#22223b"));
            VBox.setMargin(info, new Insets(20, 0, 0, 0));
            sectionView.getChildren().addAll(new HBox(10, backBtn, title), info);
            mainPane.getChildren().setAll(sectionView);
        }
    }

    // Filter sidebar and cards based on search
    private void filterDashboard(String query) {
        String q = query.toLowerCase();
        // Sidebar
        List<HBox> filteredSidebar = sidebarLabels.stream()
                .filter(label -> label.toLowerCase().contains(q))
                .map(this::sidebarBtn)
                .collect(Collectors.toList());
        sidebar.getChildren().setAll(filteredSidebar);
        // Add large PayNova text at the top
        Label payNovaLabel = new Label("PayNova");
        payNovaLabel.setFont(Font.font("Segoe UI", FontWeight.EXTRA_BOLD, 32));
        payNovaLabel.setTextFill(Color.web("#22223b"));
        VBox.setMargin(payNovaLabel, new Insets(0, 0, 20, 0));
        sidebar.getChildren().add(0, payNovaLabel);
        // Cards
        cardsRow.getChildren().setAll(cardBoxes.stream()
                .filter(card -> ((Label)card.getChildren().get(1)).getText().toLowerCase().contains(q) ||
                        ((Label)card.getChildren().get(2)).getText().toLowerCase().contains(q))
                .collect(Collectors.toList()));
    }

    // Helper for navigation buttons
    private Button navBtn(String text) {
        Button btn = new Button(text);
        btn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
        btn.setStyle("-fx-background-color: #fff; -fx-text-fill: #3d0066; -fx-background-radius: 8; -fx-border-color: #eee; -fx-border-radius: 8;");
        btn.setPrefSize(40, 40);
        btn.addEventHandler(MouseEvent.MOUSE_ENTERED, e -> btn.setStyle(btn.getStyle() + "-fx-background-color: #e0e0ff;"));
        btn.addEventHandler(MouseEvent.MOUSE_EXITED, e -> btn.setStyle(btn.getStyle().replace("-fx-background-color: #e0e0ff;", "")));
        return btn;
    }

    // Helper for sidebar buttons
    private HBox sidebarBtn(String label) {
        String icon = getSidebarIcon(label);
        Label iconLabel = new Label(icon);
        iconLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 22));
        iconLabel.setTextFill(Color.web("#22223b"));
        Label textLabel = new Label(label);
        textLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        textLabel.setTextFill(Color.web("#22223b"));
        HBox box = new HBox(12, iconLabel, textLabel);
        box.setAlignment(Pos.CENTER_LEFT);
        box.setPadding(new Insets(8, 0, 8, 24));
        box.setStyle("-fx-background-radius: 8;");
        box.setOnMouseEntered(e -> box.setStyle("-fx-background-color: #e0f7fa; -fx-background-radius: 8;"));
        box.setOnMouseExited(e -> box.setStyle("-fx-background-radius: 8;"));
        box.setOnMouseClicked(e -> {
            if (label.equals("Overview")) {
                showCustomerListView();
            } else if (label.equals("Order")) {
                showOrderRefundInfo();
            } else if (label.equals("Transaction")) {
                showTransactionInfo();
            } else if (label.equals("Settlement")) {
                showGraphSection("Settlement");
            } else {
                showSectionView(label);
            }
        });
        sidebarButtons.put(label, box);
        return box;
    }

    // Helper for main cards (with click action)
    private VBox card(String title, String value, String color, String icon, Runnable onClick) {
        Label iconLabel = new Label(icon);
        iconLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 22));
        iconLabel.setTextFill(Color.web(color));
        Label titleLabel = new Label(title);
        titleLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        titleLabel.setTextFill(Color.web("#22223b"));
        Label valueLabel = new Label(value);
        valueLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 22));
        valueLabel.setTextFill(Color.web("#22223b"));
        VBox box = new VBox(6, iconLabel, titleLabel, valueLabel);
        box.setAlignment(Pos.CENTER_LEFT);
        box.setPadding(new Insets(16, 24, 16, 24));
        box.setStyle("-fx-background-color: #fff; -fx-background-radius: 12; -fx-effect: dropshadow(gaussian, #b0b0b0, 8, 0.1, 0, 2);");
        box.setOnMouseEntered(e -> box.setStyle("-fx-background-color: #e3f2fd; -fx-background-radius: 12; -fx-effect: dropshadow(gaussian, #b0b0b0, 8, 0.1, 0, 2);"));
        box.setOnMouseExited(e -> box.setStyle("-fx-background-color: #fff; -fx-background-radius: 12; -fx-effect: dropshadow(gaussian, #b0b0b0, 8, 0.1, 0, 2);"));
        if (onClick != null) box.setOnMouseClicked(e -> onClick.run());
        return box;
    }

    // Helper for info cards (with click action)
    private VBox infoCard(String title, String subtitle, String value, String percent, Runnable onClick) {
        Label titleLabel = new Label(title);
        titleLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        titleLabel.setTextFill(Color.web("#22223b"));
        Label subtitleLabel = new Label(subtitle);
        subtitleLabel.setFont(Font.font("Segoe UI", 13));
        subtitleLabel.setTextFill(Color.web("#3d0066"));
        VBox box = new VBox(4, titleLabel, subtitleLabel);
        if (!value.isEmpty()) {
            Label valueLabel = new Label(value);
            valueLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));
            valueLabel.setTextFill(Color.web("#22223b"));
            box.getChildren().add(valueLabel);
        }
        if (!percent.isEmpty()) {
            Label percentLabel = new Label(percent + " of total volume of this month.");
            percentLabel.setFont(Font.font("Segoe UI", 13));
            percentLabel.setTextFill(Color.web("#22223b"));
            box.getChildren().add(percentLabel);
        }
        box.setAlignment(Pos.CENTER_LEFT);
        box.setPadding(new Insets(16, 18, 16, 18));
        box.setStyle("-fx-background-color: #fff; -fx-background-radius: 12; -fx-effect: dropshadow(gaussian, #b0b0b0, 8, 0.1, 0, 2);");
        if (onClick != null) box.setOnMouseClicked(e -> onClick.run());
        return box;
    }

    
    private String getSidebarIcon(String label) {
        switch (label) {
            case "Overview": return "\uD83D\uDCC4";
            case "Order": return "\uD83D\uDCCB";
            case "Refund": return "\uD83D\uDD04";
            case "Transaction": return "\uD83D\uDCB3";
            default: return "";
        }
    }

    
    private void showAlert(String msg, String title) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION, msg, ButtonType.OK);
        alert.setHeaderText(null);
        alert.setTitle(title);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }

    private static void launch(String[] args) {
        
    }
}
