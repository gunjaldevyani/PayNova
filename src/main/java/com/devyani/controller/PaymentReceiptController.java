package com.devyani.controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.*;
import javafx.stage.Stage;

public class PaymentReceiptController {

    public static class Product {
        private final SimpleStringProperty name;
        private final SimpleStringProperty count;
        private final SimpleStringProperty quantity;
        private final SimpleStringProperty unitPrice;
        private final SimpleStringProperty amount;
        public Product(String name, String count, String quantity, String unitPrice, String amount) {
            this.name = new SimpleStringProperty(name);
            this.count = new SimpleStringProperty(count);
            this.quantity = new SimpleStringProperty(quantity);
            this.unitPrice = new SimpleStringProperty(unitPrice);
            this.amount = new SimpleStringProperty(amount);
        }
        public String getName() { return name.get(); }
        public void setName(String value) { name.set(value); }
        public String getCount() { return count.get(); }
        public void setCount(String value) { count.set(value); }
        public String getQuantity() { return quantity.get(); }
        public void setQuantity(String value) { quantity.set(value); }
        public String getUnitPrice() { return unitPrice.get(); }
        public void setUnitPrice(String value) { unitPrice.set(value); }
        public String getAmount() { return amount.get(); }
        public void setAmount(String value) { amount.set(value); }
    }

    
    private final ObservableList<Product> products = FXCollections.observableArrayList(
        new Product("Shampoo", "1", "1", "50", "50"),
        new Product("Toothpaste", "2", "2", "30", "60"),
        new Product("Soap", "3", "3", "20", "60"),
        new Product("Doll", "4", "4", "100", "400")
    );

    private final SimpleStringProperty customerName = new SimpleStringProperty("Devyani Sunil Gunjal");
    private final SimpleStringProperty address = new SimpleStringProperty("At.Po.Sakheda Tq.Gangapur\ndist.Sambhajinagar");
    private final SimpleStringProperty mobile = new SimpleStringProperty("9876543210");
    private final SimpleStringProperty date = new SimpleStringProperty("Thursday, July 15, 2025");
    private final SimpleStringProperty paymentMethod = new SimpleStringProperty("Card");

    public void start(Stage stage) {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: linear-gradient(to bottom, #5db8f0, #b2e0fc);");

        HBox header = new HBox();
        header.setPadding(new Insets(20, 30, 10, 30));
        header.setSpacing(10);
        header.setAlignment(Pos.CENTER_LEFT);

        Button backBtn = new Button("<");
        Button forwardBtn = new Button(">");
        styleNavButton(backBtn);
        styleNavButton(forwardBtn);
        backBtn.setOnAction(e -> {
            try {
                com.devyani.Home.PaymentDashboard dashboard = new com.devyani.Home.PaymentDashboard();
                dashboard.start(stage);
            } catch (Exception ex) {
                showAlert("Could not go back to PaymentDashboard: " + ex.getMessage());
            }
        });
        forwardBtn.setOnAction(e -> showAlert("Forward button pressed!"));

        Label title = new Label("Payment Receipt");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 32));
        title.setTextFill(Color.web("#22223b"));
        HBox.setHgrow(title, Priority.ALWAYS);

        Rectangle leftBar = new Rectangle(120, 20, Color.web("#3d0066"));
        Rectangle rightBar = new Rectangle(120, 20, Color.web("#3d0066"));

        Region spacer1 = new Region();
        Region spacer2 = new Region();
        HBox.setHgrow(spacer1, Priority.ALWAYS);
        HBox.setHgrow(spacer2, Priority.ALWAYS);
        header.getChildren().addAll(backBtn, leftBar, spacer1, title, spacer2, rightBar, forwardBtn);

        
        GridPane infoGrid = new GridPane();
        infoGrid.setHgap(20);
        infoGrid.setVgap(10);
        infoGrid.setPadding(new Insets(20, 40, 10, 40));
        infoGrid.add(labelBold("Name"), 0, 0);
        
        TextField nameField = new TextField();
        nameField.textProperty().bindBidirectional(customerName);
        nameField.setFont(Font.font("Segoe UI", 14));
        nameField.setPrefWidth(250);
        infoGrid.add(nameField, 1, 0);
        infoGrid.add(labelBold("Address"), 0, 1);
        TextField addressField = new TextField();
        addressField.textProperty().bindBidirectional(address);
        addressField.setFont(Font.font("Segoe UI", 14));
        addressField.setPrefWidth(250);
        infoGrid.add(addressField, 1, 1);
        infoGrid.add(labelBold("Mobile No."), 0, 2);
        TextField mobileField = new TextField();
        mobileField.textProperty().bindBidirectional(mobile);
        mobileField.setFont(Font.font("Segoe UI", 14));
        mobileField.setPrefWidth(250);
        infoGrid.add(mobileField, 1, 2);
        infoGrid.add(labelBold("Date"), 0, 3);
        TextField dateField = new TextField();
        dateField.textProperty().bindBidirectional(date);
        dateField.setFont(Font.font("Segoe UI", 14));
        dateField.setPrefWidth(250);
        infoGrid.add(dateField, 1, 3);
        infoGrid.add(labelBold("Payment Method"), 0, 4);
        ComboBox<String> paymentBox = new ComboBox<>();
        paymentBox.getItems().addAll("Card", "Cash", "UPI", "Net Banking", "Cheque");
        paymentBox.valueProperty().bindBidirectional(paymentMethod);
        paymentBox.setPrefWidth(250);
        infoGrid.add(paymentBox, 1, 4);

        
        TableView<Product> table = new TableView<>(products);
        table.setEditable(true);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        table.setPrefHeight(200);
        TableColumn<Product, String> nameCol = new TableColumn<>("Product");
        nameCol.setCellValueFactory(data -> data.getValue().name);
        nameCol.setCellFactory(TextFieldTableCell.forTableColumn());
        nameCol.setOnEditCommit(e -> e.getRowValue().setName(e.getNewValue()));
        nameCol.setStyle("-fx-font-weight: bold; -fx-background-color: #bdbdbd;");
        TableColumn<Product, String> countCol = new TableColumn<>("Count");
        countCol.setCellValueFactory(data -> data.getValue().count);
        countCol.setCellFactory(TextFieldTableCell.forTableColumn());
        countCol.setOnEditCommit(e -> e.getRowValue().setCount(e.getNewValue()));
        TableColumn<Product, String> qtyCol = new TableColumn<>("Quantity");
        qtyCol.setCellValueFactory(data -> data.getValue().quantity);
        qtyCol.setCellFactory(TextFieldTableCell.forTableColumn());
        qtyCol.setOnEditCommit(e -> e.getRowValue().setQuantity(e.getNewValue()));
        TableColumn<Product, String> unitCol = new TableColumn<>("Unit Price");
        unitCol.setCellValueFactory(data -> data.getValue().unitPrice);
        unitCol.setCellFactory(TextFieldTableCell.forTableColumn());
        unitCol.setOnEditCommit(e -> e.getRowValue().setUnitPrice(e.getNewValue()));
        TableColumn<Product, String> amtCol = new TableColumn<>("Amount");
        amtCol.setCellValueFactory(data -> data.getValue().amount);
        amtCol.setCellFactory(TextFieldTableCell.forTableColumn());
        amtCol.setOnEditCommit(e -> e.getRowValue().setAmount(e.getNewValue()));
    
        table.getColumns().setAll(nameCol, countCol, qtyCol, unitCol, amtCol);
        table.setStyle("-fx-background-radius: 8; -fx-font-size: 15px;");

    
        Label totalLabel = new Label();
        totalLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
        totalLabel.setTextFill(Color.WHITE);
        totalLabel.setStyle("-fx-background-color: #3d0066; -fx-padding: 8 40 8 40; -fx-background-radius: 6;");
        updateTotalLabel(totalLabel);
        products.addListener((javafx.collections.ListChangeListener<Product>) c -> updateTotalLabel(totalLabel));
        amtCol.setOnEditCommit(e -> {
            e.getRowValue().setAmount(e.getNewValue());
            updateTotalLabel(totalLabel);
        });
        qtyCol.setOnEditCommit(e -> updateTotalLabel(totalLabel));
        unitCol.setOnEditCommit(e -> updateTotalLabel(totalLabel));
        nameCol.setOnEditCommit(e -> updateTotalLabel(totalLabel));
        countCol.setOnEditCommit(e -> updateTotalLabel(totalLabel));

        HBox totalRow = new HBox();
        totalRow.setAlignment(Pos.CENTER_RIGHT);
        totalRow.setPadding(new Insets(20, 0, 0, 0));
        totalRow.getChildren().add(totalLabel);

        
        Button addProductBtn = new Button("Add Product");
        addProductBtn.setStyle("-fx-background-color: #3d0066; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 6; -fx-padding: 6 18;");
        addProductBtn.setOnAction(e -> {
            products.add(new Product("New Product", "1", "1", "0", "0"));
        });
        Button removeProductBtn = new Button("Remove Product");
        removeProductBtn.setStyle("-fx-background-color: #d7263d; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 6; -fx-padding: 6 18;");
        removeProductBtn.setOnAction(e -> {
            Product selected = table.getSelectionModel().getSelectedItem();
            if (selected != null) {
                products.remove(selected);
            } else {
                showAlert("Please select a product to remove.");
            }
        });
        HBox buttonRow = new HBox(10, addProductBtn, removeProductBtn);
        buttonRow.setAlignment(Pos.CENTER_LEFT);

        VBox tableBox = new VBox(10);
        tableBox.setPadding(new Insets(20, 40, 20, 40));
        Label productsLabel = new Label("Products");
        productsLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));
        productsLabel.setTextFill(Color.web("#22223b"));
        tableBox.getChildren().addAll(productsLabel, table, buttonRow, totalRow);

        
        VBox centerBox = new VBox(10, infoGrid, new Separator(), tableBox);
        centerBox.setAlignment(Pos.TOP_CENTER);
        root.setTop(header);
        root.setCenter(centerBox);

        
        Scene scene = new Scene(root, 1300, 800);
        stage.setTitle("Payment Receipt");
        stage.setScene(scene);
        stage.setFullScreen(true);
        stage.show();
    }

    
    private void styleNavButton(Button btn) {
        btn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
        btn.setStyle("-fx-background-color: transparent; -fx-text-fill: #3d0066; -fx-cursor: hand;");
        btn.setPrefSize(40, 40);
    }

    private Label labelBold(String text) {
        Label l = new Label(text);
        l.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));
        l.setTextFill(Color.web("#22223b"));
        return l;
    }

    private Label labelNormal(String text) {
        Label l = new Label(text);
        l.setFont(Font.font("Segoe UI", 14));
        l.setTextFill(Color.web("#22223b"));
        l.setWrapText(true);
        return l;
    }

    
    private void showAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION, msg, ButtonType.OK);
        alert.setHeaderText(null);
        alert.setTitle("Navigation");
        alert.showAndWait();
    }

    
    private void updateTotalLabel(Label totalLabel) {
        int total = products.stream().mapToInt(p -> {
            try { return Integer.parseInt(p.getAmount()); } catch (Exception e) { return 0; }
        }).sum();
        totalLabel.setText("Total: ₹" + total);
    }

    public static void main(String[] args) {
        launch(args);
    }


    private static void launch(String[] args) {
       
    }


}