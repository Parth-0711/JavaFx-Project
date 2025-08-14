package com.storm.view.Admin;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.scene.text.Font;

public class PharmaceuticalServicesAdminPage {

    private ObservableList<PharmaClient> data;
    private TableView<PharmaClient> table;

    public VBox getContent() {
        VBox layout = new VBox(15);
        layout.setPadding(new Insets(30));
        layout.setStyle("-fx-background-color: #ecf0f1;");

        Label heading = new Label("🏥 Manage Pharmaceutical Services");
        heading.setFont(new Font(20));

        data = FXCollections.observableArrayList(
                new PharmaClient("Alpha Pharma", "alpha@pharma.com", "Active"),
                new PharmaClient("HealWell Inc.", "support@healwell.com", "Inactive"),
                new PharmaClient("MediPlus", "contact@mediplus.org", "Active")
        );

        table = new TableView<>(data);
        table.setPrefHeight(300);

        TableColumn<PharmaClient, String> nameCol = new TableColumn<>("Client Name");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));

        TableColumn<PharmaClient, String> emailCol = new TableColumn<>("Email");
        emailCol.setCellValueFactory(new PropertyValueFactory<>("email"));

        TableColumn<PharmaClient, String> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));

        table.getColumns().addAll(nameCol, emailCol, statusCol);

        // Search Bar
        TextField searchField = new TextField();
        searchField.setPromptText("Search by name...");
        searchField.textProperty().addListener((obs, oldText, newText) -> {
            table.setItems(data.filtered(client -> client.getName().toLowerCase().contains(newText.toLowerCase())));
        });

        // Add Form
        TextField nameInput = new TextField();
        nameInput.setPromptText("Client Name");

        TextField emailInput = new TextField();
        emailInput.setPromptText("Email");

        Button addButton = new Button("Add Client");
        addButton.setStyle("-fx-background-color: #3498db; -fx-text-fill: white;");
        addButton.setOnAction(e -> {
            String name = nameInput.getText();
            String email = emailInput.getText();
            if (!name.isEmpty() && !email.isEmpty()) {
                data.add(new PharmaClient(name, email, "Active"));
                nameInput.clear();
                emailInput.clear();
            }
        });

        Button deleteButton = new Button("Delete Selected");
        deleteButton.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white;");
        deleteButton.setOnAction(e -> {
            PharmaClient selected = table.getSelectionModel().getSelectedItem();
            if (selected != null) {
                data.remove(selected);
            }
        });

        Button toggleStatusBtn = new Button("Toggle Status");
        toggleStatusBtn.setStyle("-fx-background-color: #9b59b6; -fx-text-fill: white;");
        toggleStatusBtn.setOnAction(e -> {
            PharmaClient selected = table.getSelectionModel().getSelectedItem();
            if (selected != null) {
                selected.setStatus(selected.getStatus().equals("Active") ? "Inactive" : "Active");
                table.refresh();
            }
        });

        HBox formBox = new HBox(10, nameInput, emailInput, addButton);
        formBox.setAlignment(Pos.CENTER_LEFT);

        HBox actionBar = new HBox(10, deleteButton, toggleStatusBtn);
        actionBar.setAlignment(Pos.CENTER_LEFT);

        layout.getChildren().addAll(heading, searchField, table, formBox, actionBar);
        return layout;
        
    }
}