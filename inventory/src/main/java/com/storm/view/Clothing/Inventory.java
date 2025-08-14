package com.storm.view.Clothing;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.storm.controller.FireStoreController;
import com.storm.model.ClothingModel;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class Inventory {

    private FireStoreController controller = new FireStoreController();
    private TableView<ClothingItem> table;
    private ObservableList<ClothingItem> masterData = FXCollections.observableArrayList();

    public Node getView() {
        BorderPane root = new BorderPane();
        root.setPadding(new Insets(20));

        // Table setup
        table = new TableView<>();
        TableColumn<ClothingItem, String> snoCol = new TableColumn<>("S.No");
        snoCol.setCellValueFactory(cellData -> cellData.getValue().snoProperty());

        TableColumn<ClothingItem, String> nameCol = new TableColumn<>("Clothing shop Name");
        nameCol.setCellValueFactory(cellData -> cellData.getValue().itemIdProperty());

        TableColumn<ClothingItem, String> batchCol = new TableColumn<>("Batch ID");
        batchCol.setCellValueFactory(cellData -> cellData.getValue().itemNameProperty());

        TableColumn<ClothingItem, String> quantityCol = new TableColumn<>("Quantity");
        quantityCol.setCellValueFactory(cellData -> cellData.getValue().quantityProperty());

        TableColumn<ClothingItem, String> priceCol = new TableColumn<>("Price");
        priceCol.setCellValueFactory(cellData -> cellData.getValue().priceProperty());

        TableColumn<ClothingItem, String> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(cellData -> cellData.getValue().snoProperty());

        table.getColumns().addAll(snoCol, nameCol, batchCol, quantityCol, priceCol, statusCol);
        table.setItems(masterData);

        // Search Field
        TextField searchField = new TextField();
        searchField.setPromptText("Search by any field...");
        searchField.textProperty().addListener((obs, oldText, newText) -> {
            filterData(newText);
        });

        // Delete Button
        Button deleteBtn = new Button("Delete Stock");
        deleteBtn.setOnAction(e -> {
            ClothingItem selected = table.getSelectionModel().getSelectedItem();
            if (selected != null) {
                masterData.remove(selected);
            } else {
                new Alert(Alert.AlertType.WARNING, "No item selected to delete.", ButtonType.OK).showAndWait();
            }
        });

        HBox topBar = new HBox(10, searchField, deleteBtn);
        topBar.setPadding(new Insets(10));
        topBar.setAlignment(Pos.CENTER_LEFT);

        // Input fields
        TextField snoField = new TextField(); snoField.setPromptText("S.No");
        TextField nameField = new TextField(); nameField.setPromptText("Cloths Name");
        TextField batchField = new TextField(); batchField.setPromptText("Batch ID");
        TextField qtyField = new TextField(); qtyField.setPromptText("Quantity");
        TextField priceField = new TextField(); priceField.setPromptText("Price");
        TextField statusField = new TextField(); statusField.setPromptText("Status");

        Button addBtn = new Button("Add Stock");
        addBtn.setOnAction(e -> {
            Map<String, Object> productMap = new HashMap<>();
            productMap.put("S_No", snoField.getText());
            productMap.put("Colths_Name", nameField.getText());
            productMap.put("Batch_ID", batchField.getText());
            productMap.put("Quantity", qtyField.getText());
            productMap.put("Price", priceField.getText());
            productMap.put("Status", statusField.getText());

            try {
                controller.addData("Clothing", productMap);
            } catch (Exception exp) {
                exp.printStackTrace();
            }

            // Refresh data
            fetchAndDisplayData();

            // Clear fields
            snoField.clear();
            nameField.clear();
            batchField.clear();
            qtyField.clear();
            priceField.clear();
            statusField.clear();
        });

        VBox inputSection = new VBox(10,
                new HBox(10, snoField, nameField, batchField),
                new HBox(10, qtyField, priceField, statusField),
                addBtn
        );
        inputSection.setPadding(new Insets(15));
        inputSection.setAlignment(Pos.CENTER_LEFT);

        VBox content = new VBox(10, topBar, table, inputSection);
        root.setCenter(content);

        // Load existing data
        fetchAndDisplayData();

        return root;
    }

    private void fetchAndDisplayData() {
        new Thread(() -> {
            List<ClothingModel> clothingModels = controller.getClothingDataList("Clothing");

            if (clothingModels == null) {
                System.err.println("Failed to fetch data from Firestore.");
                return;
            }

            List<ClothingItem> updatedList = new ArrayList<>();
            for (ClothingModel clothModel : clothingModels) {
                if (clothModel != null) {
                    updatedList.add(new ClothingItem(
                            clothModel.getS_No(),
                            clothModel.getBatch_ID(),
                            clothModel.getColths_Name(),
                            clothModel.getQuantity(),
                            clothModel.getPrice()
                    ));
                }
            }

            Platform.runLater(() -> {
                masterData.setAll(updatedList);
                table.setItems(masterData);
            });
        }).start();
    }

    private void filterData(String keyword) {
        if (keyword == null || keyword.isEmpty()) {
            table.setItems(masterData);
            return;
        }

        ObservableList<ClothingItem> filtered = FXCollections.observableArrayList();
        String lowerKeyword = keyword.toLowerCase();

        for (ClothingItem item : masterData) {
            if (item.getSno().toLowerCase().contains(lowerKeyword) ||
                item.getItemName().toLowerCase().contains(lowerKeyword) ||
                item.getBatch().toLowerCase().contains(lowerKeyword) ||
                item.getQuantity().toLowerCase().contains(lowerKeyword) ||
                item.getPrice().toLowerCase().contains(lowerKeyword)) {
                filtered.add(item);
            }
        }

        table.setItems(filtered);
    }
}
