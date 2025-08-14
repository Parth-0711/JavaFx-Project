package com.storm.view.pharma;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.print.PrinterJob;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class InvoiceGenerator {

    private TableView<Product> table;
    private ObservableList<Product> data;
    private TextField nameField, quantityField, priceField, customerNameField;
    private Label totalLabel;

    public Node getView() {
        VBox root = new VBox(10);
        root.setPadding(new Insets(20));

        // ========== INVOICE TITLE ==========
        Label invoiceTitle = new Label("INVOICE");
        invoiceTitle.setFont(Font.font("Arial", FontWeight.BOLD, 26));

        // ========== CUSTOMER INFO ==========
        HBox customerInfo = new HBox(20);
        customerNameField = new TextField();
        customerNameField.setPromptText("Customer Name");
        Label dateLabel = new Label("Date: 7 Aug 2025");
        Label invoiceNumber = new Label("Invoice #: INV-1001");
        customerInfo.getChildren().addAll(customerNameField, dateLabel, invoiceNumber);

        // ========== TABLE ==========
        table = new TableView<>();
        data = FXCollections.observableArrayList();
        table.setItems(data);

        TableColumn<Product, String> nameCol = new TableColumn<>("Product Name");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        nameCol.setMinWidth(150);

        TableColumn<Product, Integer> qtyCol = new TableColumn<>("Quantity");
        qtyCol.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        qtyCol.setMinWidth(100);

        TableColumn<Product, Double> priceCol = new TableColumn<>("Price");
        priceCol.setCellValueFactory(new PropertyValueFactory<>("price"));
        priceCol.setMinWidth(100);

        table.getColumns().addAll(nameCol, qtyCol, priceCol);

        // ========== TOTAL ==========
        totalLabel = new Label("Total: ₹0.00");
        totalLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));

        // ========== PRINTABLE CONTENT ONLY ==========
        VBox printableContent = new VBox(10);
        printableContent.getChildren().addAll(invoiceTitle, customerInfo, table, totalLabel);

        HBox inputBox = new HBox(10);
        nameField = new TextField();
        nameField.setPromptText("Product Name");
        quantityField = new TextField();
        quantityField.setPromptText("Quantity");
        priceField = new TextField();
        priceField.setPromptText("Price");

        Button addButton = new Button("Add Product");
        addButton.setOnAction(e -> addProduct());

        inputBox.getChildren().addAll(nameField, quantityField, priceField, addButton);

        Button deleteButton = new Button("Delete Selected");
        deleteButton.setOnAction(e -> deleteSelected());

        Button printButton = new Button("Print Invoice");
        printButton.setOnAction(e -> printInvoice(printableContent));

        HBox actionBox = new HBox(20, deleteButton, printButton);
        actionBox.setAlignment(Pos.CENTER_LEFT);
        actionBox.setPadding(new Insets(10, 0, 0, 0));

        // ========== COMBINE ALL ==========
        root.getChildren().addAll(printableContent, inputBox, actionBox);
        return root;
    }

    private void addProduct() {
        String name = nameField.getText().trim();
        String qtyStr = quantityField.getText().trim();
        String priceStr = priceField.getText().trim();

        if (name.isEmpty() || qtyStr.isEmpty() || priceStr.isEmpty())
            return;

        try {
            int quantity = Integer.parseInt(qtyStr);
            double price = Double.parseDouble(priceStr);

            data.add(new Product(name, quantity, price));
            nameField.clear();
            quantityField.clear();
            priceField.clear();
            updateTotal();
        } catch (NumberFormatException e) {
            System.out.println("Invalid input: " + e.getMessage());
        }
    }

    private void deleteSelected() {
        Product selected = table.getSelectionModel().getSelectedItem();
        if (selected != null) {
            data.remove(selected);
            updateTotal();
        }
    }

    private void updateTotal() {
        double total = 0;
        for (Product p : data) {
            total += p.getQuantity() * p.getPrice();
        }
        totalLabel.setText("Total: ₹" + String.format("%.2f", total));
    }

    private void printInvoice(Node printableNode) {
        PrinterJob job = PrinterJob.createPrinterJob();
        if (job != null && job.showPrintDialog(printableNode.getScene().getWindow())) {
            boolean success = job.printPage(printableNode);
            if (success) {
                job.endJob();
            }
        }
    }

    public static class Product {
        private final String name;
        private final int quantity;
        private final double price;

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
    }
}
