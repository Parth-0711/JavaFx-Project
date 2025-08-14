package com.storm.view.Electronic;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;

public class Customers {

    public Node getView() {
        BorderPane layout = new BorderPane();
        layout.setPadding(new Insets(20));
        layout.setStyle("-fx-background-color: #fdfefe;");

        Label title = new Label("🧾 Customer Pending Details");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        TableView<Customer> table = new TableView<>();

        TableColumn<Customer, String> nameCol = new TableColumn<>("Customer Name");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        nameCol.setMinWidth(200);

        TableColumn<Customer, Double> pendingCol = new TableColumn<>("Pending Amount (₹)");
        pendingCol.setCellValueFactory(new PropertyValueFactory<>("pendingAmount"));
        pendingCol.setMinWidth(150);

        table.getColumns().addAll(nameCol, pendingCol);

        
        table.getItems().addAll(
            new Customer("parth", 250.0),
            new Customer("shubham", 0.0),
            new Customer("chaitanya", 130.0)
        );

        VBox center = new VBox(15, title, table);
        center.setAlignment(Pos.TOP_LEFT);
        center.setPadding(new Insets(10));

        layout.setCenter(center);

        return layout;
    }

    public static class Customer {
        private String name;
        private double pendingAmount;

        public Customer(String name, double pendingAmount) {
            this.name = name;
            this.pendingAmount = pendingAmount;
        }

        public String getName() { return name; }
        public double getPendingAmount() { return pendingAmount; }
    }
}

