package com.storm.view.Admin;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.scene.text.Font;

public class ElectronicsServicesPage {

    private VBox content;
    private TableView<Vendor> vendorsTable;
    private ObservableList<Vendor> vendorData;
    private FilteredList<Vendor> filteredData;

    public ElectronicsServicesPage() {
        content = new VBox(15);
        content.setPadding(new Insets(30));
        content.setStyle("-fx-background-color: #ecf0f1;");

        Label heading = new Label("🔌 Electronics Services Management");
        heading.setFont(Font.font(22));

        // Search Bar
        HBox searchBox = new HBox(10);
        Label searchLabel = new Label("Search:");
        TextField searchField = new TextField();
        searchField.setPromptText("Search anything...");
        searchBox.getChildren().addAll(searchLabel, searchField);

        // Table
        vendorsTable = new TableView<>();
        vendorData = FXCollections.observableArrayList();
        filteredData = new FilteredList<>(vendorData, p -> true);
        vendorsTable.setItems(filteredData);
        vendorsTable.setPlaceholder(new Label("No electronics vendors registered"));

        TableColumn<Vendor, String> idCol = new TableColumn<>("Vendor ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        idCol.setPrefWidth(120);

        TableColumn<Vendor, String> nameCol = new TableColumn<>("Vendor Name");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        nameCol.setPrefWidth(200);

        TableColumn<Vendor, String> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));
        statusCol.setPrefWidth(100);

        TableColumn<Vendor, Void> actionCol = new TableColumn<>("Toggle");
        actionCol.setPrefWidth(120);
        actionCol.setCellFactory(col -> new TableCell<>() {
            private final Button toggleBtn = new Button("Toggle");

            {
                toggleBtn.setStyle("-fx-background-color: #3498db; -fx-text-fill: white;");
                toggleBtn.setOnAction(e -> {
                    Vendor vendor = getTableView().getItems().get(getIndex());
                    vendor.toggleStatus();
                    vendorsTable.refresh();
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : toggleBtn);
            }
        });

        vendorsTable.getColumns().addAll(idCol, nameCol, statusCol, actionCol);
        vendorsTable.setPrefHeight(200);

        // Add Vendor Section
        Label addLabel = new Label("Add New Electronics Vendor");
        addLabel.setFont(Font.font(16));

        HBox form = new HBox(10);
        TextField nameField = new TextField();
        nameField.setPromptText("Vendor Name");

        Button addButton = new Button("Add Vendor");
        addButton.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white;");

        addButton.setOnAction(e -> {
            String name = nameField.getText().trim();
            if (!name.isEmpty()) {
                String id = "E" + (vendorData.size() + 1);
                Vendor vendor = new Vendor(id, name, "Active");
                vendorData.add(vendor);
                nameField.clear();
            } else {
                Alert alert = new Alert(Alert.AlertType.WARNING, "Please enter vendor name.");
                alert.showAndWait();
            }
        });

        form.getChildren().addAll(nameField, addButton);

        // Filter logic: all fields
        searchField.textProperty().addListener((obs, oldVal, newVal) -> {
            filteredData.setPredicate(vendor -> {
                if (newVal == null || newVal.isEmpty()) return true;
                String lower = newVal.toLowerCase();
                return vendor.getId().toLowerCase().contains(lower) ||
                       vendor.getName().toLowerCase().contains(lower) ||
                       vendor.getStatus().toLowerCase().contains(lower);
            });
        });

        content.getChildren().addAll(heading, searchBox, vendorsTable, addLabel, form);
    }

    public VBox getContent() {
        return content;
    }

    public static class Vendor {
        private String id;
        private String name;
        private String status;

        public Vendor(String id, String name, String status) {
            this.id = id;
            this.name = name;
            this.status = status;
        }

        public String getId() { return id; }
        public String getName() { return name; }
        public String getStatus() { return status; }

        public void toggleStatus() {
            this.status = this.status.equals("Active") ? "Inactive" : "Active";
        }
    }
}