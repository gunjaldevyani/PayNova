package com.noovacore.Home;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class PaymentReceipt extends Application {

    private TableView<Product> table = new TableView<>();

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Payment Receipt");

        
        Label title = new Label("Payment Receipt");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        HBox topBox = new HBox(title);
        topBox.setAlignment(Pos.CENTER);
        topBox.setPadding(new Insets(10, 0, 10, 0));

        
        GridPane customerDetails = new GridPane();
        customerDetails.setPadding(new Insets(10));
        customerDetails.setHgap(10);
        customerDetails.setVgap(8);

        customerDetails.add(new Label("Name:"), 0, 0);
        customerDetails.add(new Label("Devyani Sunil Gunjal"), 1, 0);

        customerDetails.add(new Label("Address:"), 0, 1);
        customerDetails.add(new Label("At.Po.Sakheda Tq.Gangapur, dist.Sambhajinagar"), 1, 1);

        customerDetails.add(new Label("Date:"), 0, 2);
        customerDetails.add(new Label("Thursday, July 15, 2025"), 1, 2);

        customerDetails.add(new Label("Payment Method:"), 0, 3);
        Label paymentMethod = new Label("Card");
        paymentMethod.setStyle("-fx-background-color: yellow; -fx-padding: 3 6 3 6;");
        customerDetails.add(paymentMethod, 1, 3);

        TableColumn<Product, String> productNameCol = new TableColumn<>("Products");
        productNameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        productNameCol.setMinWidth(150);

        TableColumn<Product, Integer> quantityCol = new TableColumn<>("Quantity");
        quantityCol.setCellValueFactory(new PropertyValueFactory<>("quantity"));

        TableColumn<Product, Double> unitPriceCol = new TableColumn<>("Unit Price");
        unitPriceCol.setCellValueFactory(new PropertyValueFactory<>("unitPrice"));

        TableColumn<Product, Double> amountCol = new TableColumn<>("Amount");
        amountCol.setCellValueFactory(new PropertyValueFactory<>("amount"));

        table.getColumns().addAll(productNameCol, quantityCol, unitPriceCol, amountCol);

        table.getItems().addAll(
                new Product("Shampoo", 1, 50),
                new Product("Toothpaste", 2, 20),
                new Product("Soap", 3, 20),
                new Product("Doll", 3, 40)
        );

        
        Label totalLabel = new Label("Total: ₹" + calculateTotal());
        totalLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-background-color: purple; -fx-text-fill: white; -fx-padding: 5;");

        HBox totalBox = new HBox(totalLabel);
        totalBox.setAlignment(Pos.CENTER_RIGHT);
        totalBox.setPadding(new Insets(10));

        Button nextButton = new Button("Next");
        nextButton.setOnAction(e -> goToNextPage(primaryStage));

        HBox buttonBox = new HBox(nextButton);
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.setPadding(new Insets(10));

        
        BorderPane root = new BorderPane();
        root.setTop(topBox);
        root.setCenter(table);
        root.setLeft(customerDetails);
        root.setBottom(totalBox);

        BorderPane.setAlignment(buttonBox, Pos.CENTER);
        root.setBottom(buttonBox);

        Scene scene = new Scene(root, 700, 500);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private double calculateTotal() {
        return table.getItems().stream().mapToDouble(Product::getAmount).sum();
    }

    private void goToNextPage(Stage stage) {
        Label nextPage = new Label("This is the Next Page!");
        nextPage.setStyle("-fx-font-size: 20px;");
        Scene nextScene = new Scene(new HBox(nextPage), 400, 200);
        stage.setScene(nextScene);
    }

    public static void main(String[] args) {
        launch(args);
    }
}