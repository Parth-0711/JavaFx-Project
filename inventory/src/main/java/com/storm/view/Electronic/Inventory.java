// package com.storm.view.Electronic;

// import java.util.HashMap;
// import java.util.Map;
// import com.storm.controller.FireStoreController;


// import javafx.collections.FXCollections;
// import javafx.collections.ObservableList;
// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.Node;
// import javafx.scene.control.*;
// import javafx.scene.layout.BorderPane;
// import javafx.scene.layout.HBox;
// import javafx.scene.layout.VBox;

// public class Inventory {

//     private FireStoreController controller = new FireStoreController();

//     private TableView<ElecItem> table;
//     private ObservableList<ElecItem> masterData;

//     public Node getView() {
//         BorderPane root = new BorderPane();
//         root.setPadding(new Insets(20));

//         // Table setup
//         table = new TableView<>();
//         TableColumn<ElecItem, String> snoCol = new TableColumn<>("S.No");
//         snoCol.setCellValueFactory(cellData -> cellData.getValue().snoProperty());

//         TableColumn<ElecItem, String> nameCol = new TableColumn<>("Electronics  shop Name");
//         nameCol.setCellValueFactory(cellData -> cellData.getValue().nameProperty());

//         TableColumn<ElecItem, String> batchCol = new TableColumn<>("Batch ID");
//         batchCol.setCellValueFactory(cellData -> cellData.getValue().batchProperty());

//         // TableColumn<ElecItem, String> expiryCol = new TableColumn<>("Expiry");
//         // expiryCol.setCellValueFactory(cellData -> cellData.getValue().expiryProperty());

//         TableColumn<ElecItem, String> quantityCol = new TableColumn<>("Quantity");
//         quantityCol.setCellValueFactory(cellData -> cellData.getValue().quantityProperty());

//         TableColumn<ElecItem, String> priceCol = new TableColumn<>("Price");
//         priceCol.setCellValueFactory(cellData -> cellData.getValue().priceProperty());

//         TableColumn<ElecItem, String> statusCol = new TableColumn<>("Status");
//         statusCol.setCellValueFactory(cellData -> cellData.getValue().statusProperty());

//         table.getColumns().addAll(snoCol, nameCol, batchCol, quantityCol, priceCol, statusCol);

//         // Sample data
//         // masterData = FXCollections.observableArrayList(
//         //         new ElecItem("1", "Television", "B101",  "50", "3000", "Available"),
//         //         new ElecItem("2", "Refrigarator", "B102",  "30", "25000", "Low Stock"),
//         //         new ElecItem("3", "Washing machine", "B103",  "20", "30000", "Available")
//         // );
//         // table.setItems(masterData);

//         // Search Field
//         TextField searchField = new TextField();
//         searchField.setPromptText("Search by any field...");
//         searchField.textProperty().addListener((obs, oldText, newText) -> {
//             filterData(newText);
//         });

//         // Add/Delete Buttons
//         Button deleteBtn = new Button("Delete Stock");

//         deleteBtn.setOnAction(e -> {
//             ElecItem selected = table.getSelectionModel().getSelectedItem();
//             if (selected != null) {
//                 masterData.remove(selected);
//             } else {
//                 new Alert(Alert.AlertType.WARNING, "No item selected to delete.", ButtonType.OK).showAndWait();
//             }
//         });

//         HBox topBar = new HBox(10, searchField, deleteBtn);
//         topBar.setPadding(new Insets(10));
//         topBar.setAlignment(Pos.CENTER_LEFT);

//         // Input fields for adding new stock
//         TextField snoField = new TextField(); snoField.setPromptText("S.No");
//         TextField nameField = new TextField(); nameField.setPromptText("Electronics Name");
//         TextField batchField = new TextField(); batchField.setPromptText("Batch ID");
//         //TextField expiryField = new TextField(); expiryField.setPromptText("Expiry Date");
//         TextField qtyField = new TextField(); qtyField.setPromptText("Quantity");
//         TextField priceField = new TextField(); priceField.setPromptText("Price");
//         TextField statusField = new TextField(); statusField.setPromptText("Status");

//         Button addBtn = new Button("Add Stock");
//         addBtn.setOnAction(e -> {
//              Map<String,Object> productMap = new HashMap<>();
//             productMap.put("S_No", snoField.getText());
//             productMap.put("ItemE_Name", nameField.getText());
//             productMap.put("Batch_ID", batchField.getText());
//             productMap.put("Quantity", qtyField.getText());
//             productMap.put("Price", priceField.getText());
//             productMap.put("Status", statusField.getText());
      
//             try {
//             controller.addData("Electronics", productMap);
//             }catch(Exception exp) {
//                 exp.printStackTrace();
//             }

//             ElecItem item = new ElecItem(
//                     snoField.getText(),
//                     nameField.getText(),
//                     batchField.getText(),
//                    // expiryField.getText(),
//                     qtyField.getText(),
//                     priceField.getText(),
//                     statusField.getText()
//             );
//            // masterData.add(item);

//             // Clear fields after adding
//             snoField.clear();
//             nameField.clear();
//             batchField.clear();
//            // expiryField.clear();
//             qtyField.clear();
//             priceField.clear();
//             statusField.clear();
//         });

//         VBox inputSection = new VBox(10,
//                 new HBox(10, snoField, nameField, batchField),
//                 new HBox(10, qtyField, priceField, statusField),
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

//         ObservableList<ElecItem> filtered = FXCollections.observableArrayList();
//         String lowerKeyword = keyword.toLowerCase();

//         for (ElecItem item : masterData) {
//             if (item.getSno().toLowerCase().contains(lowerKeyword) ||
//                 item.getName().toLowerCase().contains(lowerKeyword) ||
//                 item.getBatch().toLowerCase().contains(lowerKeyword) ||
//                // item.getExpiry().toLowerCase().contains(lowerKeyword) ||
//                 item.getQuantity().toLowerCase().contains(lowerKeyword) ||
//                 item.getPrice().toLowerCase().contains(lowerKeyword) ||
//                 item.getStatus().toLowerCase().contains(lowerKeyword)) {
//                 filtered.add(item);
//             }
//         }

//         table.setItems(filtered);
//     }
// }



















package com.storm.view.Electronic;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.storm.controller.FireStoreController;
import com.storm.model.ClothingModel;
import com.storm.model.ElectronicsModel;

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
    private TableView<ElecItem> table;
    private ObservableList<ElecItem> masterData = FXCollections.observableArrayList();

    public Node getView() {
        BorderPane root = new BorderPane();
        root.setPadding(new Insets(20));

        // Table setup
        table = new TableView<>();
        TableColumn<ElecItem, String> snoCol = new TableColumn<>("S.No");
        snoCol.setCellValueFactory(cellData -> cellData.getValue().snoProperty());

        TableColumn<ElecItem, String> nameCol = new TableColumn<>("Clothing shop Name");
        nameCol.setCellValueFactory(cellData -> cellData.getValue().itemIdProperty());

        TableColumn<ElecItem, String> batchCol = new TableColumn<>("Batch ID");
        batchCol.setCellValueFactory(cellData -> cellData.getValue().itemNameProperty());

        TableColumn<ElecItem, String> quantityCol = new TableColumn<>("Quantity");
        quantityCol.setCellValueFactory(cellData -> cellData.getValue().quantityProperty());

        TableColumn<ElecItem, String> priceCol = new TableColumn<>("Price");
        priceCol.setCellValueFactory(cellData -> cellData.getValue().priceProperty());

        TableColumn<ElecItem, String> statusCol = new TableColumn<>("Status");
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
            ElecItem selected = table.getSelectionModel().getSelectedItem();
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
        TextField nameField = new TextField(); nameField.setPromptText("Elec Name");
        TextField batchField = new TextField(); batchField.setPromptText("Batch ID");
        TextField qtyField = new TextField(); qtyField.setPromptText("Quantity");
        TextField priceField = new TextField(); priceField.setPromptText("Price");
        TextField statusField = new TextField(); statusField.setPromptText("Status");

        Button addBtn = new Button("Add Stock");
        addBtn.setOnAction(e -> {
            Map<String, Object> productMap = new HashMap<>();
            productMap.put("S_No", snoField.getText());
            productMap.put("ItemE_Name", nameField.getText());
            productMap.put("Batch_ID", batchField.getText());
            productMap.put("Quantity", qtyField.getText());
            productMap.put("Price", priceField.getText());
            productMap.put("Status", statusField.getText());

            try {
                controller.addData("Electronics", productMap);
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
            List<ElectronicsModel> electronicsModels = controller.getElectronicsDataList("Electronics");

            if (electronicsModels == null) {
                System.err.println("Failed to fetch data from Firestore.");
                return;
            }

            List<ElecItem> updatedList = new ArrayList<>();
            for (ElectronicsModel elecModel : electronicsModels) {
                if (elecModel != null) {
                    updatedList.add(new ElecItem(
                        String.valueOf(elecModel.getS_No()),
                        String.valueOf(elecModel.getBatch_ID()),
                        String.valueOf(elecModel.getItemE_Name()),
                        String.valueOf(elecModel.getQuantity()),
                        String.valueOf(elecModel.getPrice())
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

        ObservableList<ElecItem> filtered = FXCollections.observableArrayList();
        String lowerKeyword = keyword.toLowerCase();

        for (ElecItem item : masterData) {
            if (item.getSno().toLowerCase().contains(lowerKeyword) ||
                item.getItemId().toLowerCase().contains(lowerKeyword) ||
                item.getBatch().toLowerCase().contains(lowerKeyword) ||
                item.getQuantity().toLowerCase().contains(lowerKeyword) ||
                item.getPrice().toLowerCase().contains(lowerKeyword)) {
                filtered.add(item);
            }
        }

        table.setItems(filtered);
    }
}
