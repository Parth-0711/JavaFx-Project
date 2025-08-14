// package com.storm.view.pharma;

// import java.util.HashMap;
// import java.util.Map;

// import com.storm.controller.FireStoreController;

// import javafx.collections.FXCollections;
// import javafx.collections.ObservableList;
// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.Node;
// import javafx.scene.control.*;
// import javafx.scene.layout.*;

// public class Inventory {

//     private FireStoreController controller = new FireStoreController();

//     private TableView<MedicineItem> table;
//     private ObservableList<MedicineItem> masterData;

//     public Node getView() {
//         BorderPane root = new BorderPane();
//         root.setPadding(new Insets(20));

//         // Table setup
//         table = new TableView<>();
//         TableColumn<MedicineItem, String> snoCol = new TableColumn<>("S.No");
//         snoCol.setCellValueFactory(cellData -> cellData.getValue().snoProperty());

//         TableColumn<MedicineItem, String> nameCol = new TableColumn<>("Medicine Name");
//         nameCol.setCellValueFactory(cellData -> cellData.getValue().nameProperty());

//         TableColumn<MedicineItem, String> batchCol = new TableColumn<>("Batch ID");
//         batchCol.setCellValueFactory(cellData -> cellData.getValue().batchProperty());

//         TableColumn<MedicineItem, String> expiryCol = new TableColumn<>("Expiry");
//         expiryCol.setCellValueFactory(cellData -> cellData.getValue().expiryProperty());

//         TableColumn<MedicineItem, String> quantityCol = new TableColumn<>("Quantity");
//         quantityCol.setCellValueFactory(cellData -> cellData.getValue().quantityProperty());

//         TableColumn<MedicineItem, String> priceCol = new TableColumn<>("Price");
//         priceCol.setCellValueFactory(cellData -> cellData.getValue().priceProperty());

//         TableColumn<MedicineItem, String> statusCol = new TableColumn<>("Status");
//         statusCol.setCellValueFactory(cellData -> cellData.getValue().statusProperty());

//         table.getColumns().addAll(snoCol, nameCol, batchCol, expiryCol, quantityCol, priceCol, statusCol);

//         // Sample data
//         // masterData = FXCollections.observableArrayList(
//         //         new MedicineItem("1", "Paracetamol", "B101", "2025-12-31", "50", "20", "Available"),
//         //         new MedicineItem("2", "Amoxicillin", "B102", "2024-11-15", "30", "25", "Low Stock"),
//         //         new MedicineItem("3", "Ibuprofen", "B103", "2026-01-10", "20", "18", "Available")
//         // );
//         // table.setItems(masterData);

//         // Search Field
//         TextField searchField = new TextField();
//         searchField.setPromptText("Search by any field...");
//         searchField.textProperty().addListener((obs, oldText, newText) -> {
//             filterData(newText);
//         });

//         // Delete Button
//         Button deleteBtn = new Button("Delete Stock");
//         deleteBtn.setOnAction(e -> {
//             MedicineItem selected = table.getSelectionModel().getSelectedItem();
//             if (selected != null) {
//                 masterData.remove(selected);
//             } else {
//                 new Alert(Alert.AlertType.WARNING, "No item selected to delete.", ButtonType.OK).showAndWait();
//             }
//         });

//         HBox topBar = new HBox(10, searchField, deleteBtn);
//         topBar.setPadding(new Insets(10));
//         topBar.setAlignment(Pos.CENTER_LEFT);

//         // Input fields
//         TextField snoField = new TextField(); snoField.setPromptText("S.No");
//         TextField nameField = new TextField(); nameField.setPromptText("Medicine Name");
//         TextField batchField = new TextField(); batchField.setPromptText("Batch ID");
//         TextField expiryField = new TextField(); expiryField.setPromptText("Expiry Date");
//         TextField qtyField = new TextField(); qtyField.setPromptText("Quantity");
//         TextField priceField = new TextField(); priceField.setPromptText("Price");
//         TextField statusField = new TextField(); statusField.setPromptText("Status");

//         Button addBtn = new Button("Add Stock");
//         addBtn.setOnAction(e -> {
//              Map<String,Object> productMap = new HashMap<>();
//             productMap.put("S_No", snoField.getText());
//             productMap.put("Medicine_Name", nameField.getText());
//             productMap.put("Batch_ID", batchField.getText());
//              productMap.put("Expiry_date", expiryField.getText());
//             productMap.put("Quantity", qtyField.getText());
//             productMap.put("Price", priceField.getText());
//             productMap.put("Status", statusField.getText());
           
      
//             try {
//             controller.addData("Pharmaceuticals", productMap);
//             }catch(Exception exp) {
//                 exp.printStackTrace();
//             }
//             MedicineItem item = new MedicineItem(
//                     snoField.getText(),
//                     nameField.getText(),
//                     batchField.getText(),
//                     expiryField.getText(),
//                     qtyField.getText(),
//                     priceField.getText(),
//                     statusField.getText()
//             );
//             masterData.add(item);
//             snoField.clear(); nameField.clear(); batchField.clear(); expiryField.clear();
//             qtyField.clear(); priceField.clear(); statusField.clear();
//         });

//         VBox inputSection = new VBox(10,
//                 new HBox(10, snoField, nameField, batchField),
//                 new HBox(10, expiryField, qtyField, priceField, statusField),
//                 addBtn
//         );
//         inputSection.setPadding(new Insets(15));
//         inputSection.setAlignment(Pos.CENTER_LEFT);

//         VBox content = new VBox(10, topBar, table, inputSection);
//         root.setCenter(content);

//         return root;
//     }

//     private void filterData(String keyword) {
//         if (keyword == null || keyword.isEmpty()) {
//             table.setItems(masterData);
//             return;
//         }

//         ObservableList<MedicineItem> filtered = FXCollections.observableArrayList();
//         String lowerKeyword = keyword.toLowerCase();

//         for (MedicineItem item : masterData) {
//             if (item.getSno().toLowerCase().contains(lowerKeyword) ||
//                 item.getName().toLowerCase().contains(lowerKeyword) ||
//                 item.getBatch().toLowerCase().contains(lowerKeyword) ||
//                 item.getExpiry().toLowerCase().contains(lowerKeyword) ||
//                 item.getQuantity().toLowerCase().contains(lowerKeyword) ||
//                 item.getPrice().toLowerCase().contains(lowerKeyword) ||
//                 item.getStatus().toLowerCase().contains(lowerKeyword)) {
//                 filtered.add(item);
//             }
//         }

//         table.setItems(filtered);
//     }
// }











package com.storm.view.pharma;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.storm.controller.FireStoreController;
import com.storm.model.PharmaModel;


import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class Inventory {

    private FireStoreController controller = new FireStoreController();

    private TableView<MedicineItem> table;
    private ObservableList<MedicineItem> masterData = FXCollections.observableArrayList(); // ✅ Initialized

    public Node getView() {
        BorderPane root = new BorderPane();
        root.setPadding(new Insets(20));

        // Table setup
        table = new TableView<>();
        TableColumn<MedicineItem, String> snoCol = new TableColumn<>("S.No");
        snoCol.setCellValueFactory(cellData -> cellData.getValue().snoProperty());

        TableColumn<MedicineItem, String> nameCol = new TableColumn<>("Medicine Name");
        nameCol.setCellValueFactory(cellData -> cellData.getValue().nameProperty());

        TableColumn<MedicineItem, String> batchCol = new TableColumn<>("Batch ID");
        batchCol.setCellValueFactory(cellData -> cellData.getValue().batchProperty());

        TableColumn<MedicineItem, String> expiryCol = new TableColumn<>("Expiry");
        expiryCol.setCellValueFactory(cellData -> cellData.getValue().expiryProperty());

        TableColumn<MedicineItem, String> quantityCol = new TableColumn<>("Quantity");
        quantityCol.setCellValueFactory(cellData -> cellData.getValue().quantityProperty());

        TableColumn<MedicineItem, String> priceCol = new TableColumn<>("Price");
        priceCol.setCellValueFactory(cellData -> cellData.getValue().priceProperty());

        TableColumn<MedicineItem, String> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(cellData -> cellData.getValue().statusProperty());

        table.getColumns().addAll(snoCol, nameCol, batchCol, expiryCol, quantityCol, priceCol, statusCol);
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
            MedicineItem selected = table.getSelectionModel().getSelectedItem();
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
        TextField nameField = new TextField(); nameField.setPromptText("Medicine Name");
        TextField batchField = new TextField(); batchField.setPromptText("Batch ID");
        TextField expiryField = new TextField(); expiryField.setPromptText("Expiry Date");
        TextField qtyField = new TextField(); qtyField.setPromptText("Quantity");
        TextField priceField = new TextField(); priceField.setPromptText("Price");
        TextField statusField = new TextField(); statusField.setPromptText("Status");

        Button addBtn = new Button("Add Stock");
        addBtn.setOnAction(e -> {
            Map<String,Object> productMap = new HashMap<>();
            productMap.put("S_No", snoField.getText());
            productMap.put("Medicine_Name", nameField.getText());
            productMap.put("Batch_ID", batchField.getText());
            productMap.put("Expiry_date", expiryField.getText());
            productMap.put("Quantity", qtyField.getText());
            productMap.put("Price", priceField.getText());
            productMap.put("Status", statusField.getText());

            try {
                controller.addData("Pharmaceuticals", productMap);
            } catch(Exception exp) {
                exp.printStackTrace();
            }

            MedicineItem item = new MedicineItem(
                    snoField.getText(),
                    nameField.getText(),
                    batchField.getText(),
                    expiryField.getText(),
                    qtyField.getText(),
                    priceField.getText(),
                    statusField.getText()
            );
            masterData.add(item);

            snoField.clear(); nameField.clear(); batchField.clear(); expiryField.clear();
            qtyField.clear(); priceField.clear(); statusField.clear();
        });

        VBox inputSection = new VBox(10,
                new HBox(10, snoField, nameField, batchField),
                new HBox(10, expiryField, qtyField, priceField, statusField),
                addBtn
        );
        inputSection.setPadding(new Insets(15));
        inputSection.setAlignment(Pos.CENTER_LEFT);

        VBox content = new VBox(10, topBar, table, inputSection);
        root.setCenter(content);

        // 🔹 Fetch Firestore data on view load
        fetchAndDisplayData();

        return root;
    }

    private void fetchAndDisplayData() {
        new Thread(() -> {
            List<PharmaModel> models = controller.getPharmaDataList("Pharmaceuticals");

            if (models == null) {
                System.err.println("Failed to fetch Pharma data.");
                return;
            }

            ObservableList<MedicineItem> fetchedItems = FXCollections.observableArrayList();
            for (PharmaModel model : models) {
                fetchedItems.add(new MedicineItem(
                    model.getS_No(),
                    model.getMedicine_Name(),
                    model.getBatch_ID(),
                    model.getExpiry_date(),
                    model.getQuantity(),
                    model.getPrice(),
                    model.getStatus()
                ));
            }

            Platform.runLater(() -> masterData.setAll(fetchedItems));
        }).start();
    }

    private void filterData(String keyword) {
        if (keyword == null || keyword.isEmpty()) {
            table.setItems(masterData);
            return;
        }

        ObservableList<MedicineItem> filtered = FXCollections.observableArrayList();
        String lowerKeyword = keyword.toLowerCase();

        for (MedicineItem item : masterData) {
            if (item.getSno().toLowerCase().contains(lowerKeyword) ||
                item.getName().toLowerCase().contains(lowerKeyword) ||
                item.getBatch().toLowerCase().contains(lowerKeyword) ||
                item.getExpiry().toLowerCase().contains(lowerKeyword) ||
                item.getQuantity().toLowerCase().contains(lowerKeyword) ||
                item.getPrice().toLowerCase().contains(lowerKeyword) ||
                item.getStatus().toLowerCase().contains(lowerKeyword)) {
                filtered.add(item);
            }
        }

        table.setItems(filtered);
    }
}
