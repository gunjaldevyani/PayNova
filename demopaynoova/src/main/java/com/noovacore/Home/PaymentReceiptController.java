package com.noovacore.Home;

import javafx.application.Application;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.*;
import javafx.stage.Stage;

public class PaymentReceiptController extends Application {
    @Override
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

        
        Label title = new Label("Payment Receipt");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 32));
        title.setTextFill(Color.web("#22223b"));
        HBox.setHgrow(title, Priority.ALWAYS);

        
        Rectangle leftBar = new Rectangle(120, 20, Color.web("#3d0066"));
        Rectangle rightBar = new Rectangle(120, 20, Color.web("#3d0066"));

    
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        header.getChildren().addAll(backBtn, leftBar, spacer, title, spacer, rightBar, forwardBtn);

    
        GridPane infoGrid = new GridPane();
        infoGrid.setHgap(20);
        infoGrid.setVgap(10);
        infoGrid.setPadding(new Insets(20, 40, 10, 40));

        infoGrid.add(labelBold("Name"), 0, 0);
        infoGrid.add(labelNormal("Devyani Sunil Gunjal"), 1, 0);
        infoGrid.add(labelBold("Address"), 0, 1);
        infoGrid.add(labelNormal("At.Po.Sakheda Tq.Gangapur\ndist.Sambhajinagar"), 1, 1);
        infoGrid.add(labelBold("Date"), 0, 2);
        infoGrid.add(labelNormal("Thursday, July 15, 2025"), 1, 2);
        infoGrid.add(labelBold("Payment Method"), 0, 3);

        Label cardLabel = new Label("Card");
        cardLabel.setStyle("-fx-background-color: #ffe066; -fx-padding: 2 12 2 12; -fx-font-weight: bold; -fx-border-radius: 4; -fx-background-radius: 4;");
        infoGrid.add(cardLabel, 1, 3);

       
        
        VBox tableBox = new VBox(10);
        tableBox.setPadding(new Insets(20, 40, 20, 40));
        Label productsLabel = new Label("Products");
        productsLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));
        productsLabel.setTextFill(Color.web("#22223b"));

        GridPane table = new GridPane();
        table.setHgap(10);
        table.setVgap(5);
        table.setPadding(new Insets(10, 0, 0, 0));

        
        
        table.add(tableHeader(""), 0, 0);
        table.add(tableHeader("Quantity"), 1, 0);
        table.add(tableHeader("Unit Price"), 2, 0);
        table.add(tableHeader("Amount"), 3, 0);

      
        
        addProductRow(table, 1, "Shampoo", "1", "50", "50");
        addProductRow(table, 2, "Toothpaste", "2", "30", "60");
        addProductRow(table, 3, "Soap", "3", "20", "60");
        addProductRow(table, 4, "Doll", "4", "100", "400");

       
        HBox totalRow = new HBox();
        totalRow.setAlignment(Pos.CENTER_RIGHT);
        totalRow.setPadding(new Insets(20, 0, 0, 0));
        Label totalLabel = new Label("Total");
        totalLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
        totalLabel.setTextFill(Color.WHITE);
        totalLabel.setStyle("-fx-background-color: #3d0066; -fx-padding: 8 40 8 40; -fx-background-radius: 6;");
        totalRow.getChildren().add(totalLabel);

        tableBox.getChildren().addAll(productsLabel, table, totalRow);

     
        VBox centerBox = new VBox(10, infoGrid, new Separator(), tableBox);
        centerBox.setAlignment(Pos.TOP_CENTER);

        root.setTop(header);
        root.setCenter(centerBox);

        
        Scene scene = new Scene(root, 900, 550);
        stage.setTitle("Payment Receipt");
        stage.setScene(scene);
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

    private Label tableHeader(String text) {
        Label l = new Label(text);
        l.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        l.setTextFill(Color.web("#444"));
        l.setStyle("-fx-background-color: #bdbdbd; -fx-padding: 6 18 6 18; -fx-background-radius: 4;");
        l.setAlignment(Pos.CENTER);
        l.setMaxWidth(Double.MAX_VALUE);
        return l;
    }

    private void addProductRow(GridPane table, int row, String product, String qty, String unit, String amt) {
        table.add(tableCell(product, true), 0, row);
        table.add(tableCell(qty, false), 1, row);
        table.add(tableCell(unit, false), 2, row);
        table.add(tableCell(amt, false), 3, row);
    }

    private Label tableCell(String text, boolean bold) {
        Label l = new Label(text);
        l.setFont(Font.font("Segoe UI", bold ? FontWeight.BOLD : FontWeight.NORMAL, 15));
        l.setTextFill(Color.web("#444"));
        l.setStyle("-fx-background-color: #bdbdbd; -fx-padding: 6 18 6 18; -fx-background-radius: 4;");
        l.setAlignment(Pos.CENTER_LEFT);
        l.setMaxWidth(Double.MAX_VALUE);
        return l;
    }

}

