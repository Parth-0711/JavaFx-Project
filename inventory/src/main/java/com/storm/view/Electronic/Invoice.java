package com.storm.view.Electronic;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class Invoice {

    public Node getView() {
        BorderPane root = new BorderPane();
        root.setPadding(new Insets(20));

        Label customerName = new Label("Customer: John Doe");
        customerName.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        HBox topBox = new HBox(customerName);
        topBox.setAlignment(Pos.CENTER_LEFT);
        topBox.setPadding(new Insets(10, 0, 20, 0));

        TableView<Product> table = new TableView<>();

        TableColumn<Product, String> nameCol = new TableColumn<>("Product Name");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        nameCol.setMinWidth(150);

        TableColumn<Product, Integer> qtyCol = new TableColumn<>("Quantity");
        qtyCol.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        qtyCol.setMinWidth(100);

        TableColumn<Product, Double> priceCol = new TableColumn<>("Price");
        priceCol.setCellValueFactory(new PropertyValueFactory<>("price"));
        priceCol.setMinWidth(100);

        TableColumn<Product, Double> totalCol = new TableColumn<>("Total");
        totalCol.setCellValueFactory(new PropertyValueFactory<>("total"));
        totalCol.setMinWidth(100);

        table.getColumns().addAll(nameCol, qtyCol, priceCol, totalCol);

        table.getItems().addAll(
                new Product("Refrigarator", 2, 50000.0),
                new Product("AC", 1, 8000.0));

        Label totalLabel = new Label("Total Amount: ₹1300.00");
        totalLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");
        HBox bottomBox = new HBox(totalLabel);
        bottomBox.setAlignment(Pos.CENTER_RIGHT);
        bottomBox.setPadding(new Insets(20, 0, 0, 0));

        VBox centerBox = new VBox(10, table, bottomBox);

        root.setTop(topBox);
        root.setCenter(centerBox);

        return root;
    }

    public static class Product {
        private String name;
        private int quantity;
        private double price;

        public Product(String name, int quantity, double price) {
            this.name = name;
            this.quantity = quantity;
            this.price = price;
        }

        public String getName() {
            return name;
        }

        public int getQuantity() {
            return quantity;
        }

        public double getPrice() {
            return price;
        }

        public double getTotal() {
            return quantity * price;
        }
    }
}
