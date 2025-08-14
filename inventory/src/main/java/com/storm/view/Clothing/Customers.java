package com.storm.view.Clothing;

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

public class Customers {

    private VBox root;
    private TableView<Customer> table;
    private ObservableList<Customer> data;
    private TextField nameField, contactField, dateField;
    private HBox inputBox;

    public Node getView() {
        root = new VBox(10);
        root.setPadding(new Insets(20));

        Label heading = new Label("Customer Details");
        heading.setFont(Font.font("Arial", FontWeight.BOLD, 24));

        // Table
        table = new TableView<>();
        data = FXCollections.observableArrayList();
        table.setItems(data);

        TableColumn<Customer, String> nameCol = new TableColumn<>("Name");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        nameCol.setMinWidth(150);

        TableColumn<Customer, String> contactCol = new TableColumn<>("Contact");
        contactCol.setCellValueFactory(new PropertyValueFactory<>("contact"));
        contactCol.setMinWidth(150);

        TableColumn<Customer, String> dateCol = new TableColumn<>("Purchase Date");
        dateCol.setCellValueFactory(new PropertyValueFactory<>("date"));
        dateCol.setMinWidth(120);

        table.getColumns().addAll(nameCol, contactCol, dateCol);

        // Input
        inputBox = new HBox(10);
        nameField = new TextField();
        nameField.setPromptText("Customer Name");

        contactField = new TextField();
        contactField.setPromptText("Contact");

        dateField = new TextField();
        dateField.setPromptText("Date (e.g. 22 Jul 2025)");

        Button addBtn = new Button("Add Customer");
        addBtn.setOnAction(e -> addCustomer());

        inputBox.getChildren().addAll(nameField, contactField, dateField, addBtn);
        inputBox.setAlignment(Pos.CENTER_LEFT);

        // Delete + Print
        Button deleteBtn = new Button("Delete Selected");
        deleteBtn.setOnAction(e -> deleteSelected());

        Button printBtn = new Button("Print Details");
        printBtn.setOnAction(e -> printTable());

        HBox actionBox = new HBox(15, deleteBtn, printBtn);
        actionBox.setAlignment(Pos.CENTER_LEFT);

        root.getChildren().addAll(heading, inputBox, table, actionBox);
        return root;
    }

    private void addCustomer() {
        String name = nameField.getText().trim();
        String contact = contactField.getText().trim();
        String date = dateField.getText().trim();

        if (name.isEmpty() || contact.isEmpty() || date.isEmpty()) return;

        data.add(new Customer(name, contact, date));
        nameField.clear();
        contactField.clear();
        dateField.clear();
    }

    private void deleteSelected() {
        Customer selected = table.getSelectionModel().getSelectedItem();
        if (selected != null) {
            data.remove(selected);
        }
    }

    private void printTable() {
        inputBox.setVisible(false); // Hide inputs during print
        PrinterJob job = PrinterJob.createPrinterJob();
        if (job != null && job.showPrintDialog(root.getScene().getWindow())) {
            if (job.printPage(root)) {
                job.endJob();
            }
        }
        inputBox.setVisible(true);
    }

    public static class Customer {
        private final String name;
        private final String contact;
        private final String date;

        public Customer(String name, String contact, String date) {
            this.name = name;
            this.contact = contact;
            this.date = date;
        }

        public String getName() { return name; }
        public String getContact() { return contact; }
        public String getDate() { return date; }
    }
}
