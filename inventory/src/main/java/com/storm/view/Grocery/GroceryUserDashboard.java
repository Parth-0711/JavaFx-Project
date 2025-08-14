package com.storm.view.Grocery;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class GroceryUserDashboard extends Application {

    private VBox contentArea;

    @Override
    public void start(Stage stage) {
        BorderPane root = new BorderPane();
        Label title = new Label("Welcome to Grocery Shop");
        title.setStyle("-fx-font-size: 34px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        VBox topBar = new VBox(20, title);
        topBar.setAlignment(Pos.CENTER);
        topBar.setPadding(new Insets(45));
        topBar.setStyle("-fx-background-color: #f3da91ff;");
        root.setTop(topBar);

        // ====== SIDEBAR ======
        VBox sidebar = new VBox(15);
        sidebar.setPadding(new Insets(30));
        sidebar.setSpacing(15);
        sidebar.setStyle("-fx-background-color: #dfd48dff;");
        sidebar.setPrefWidth(220);
        sidebar.setAlignment(Pos.TOP_CENTER);

        // Buttons
        Button bt1 = new Button("Profile");
        Button bt2 = new Button("Inventory \nManagement");
        Button btnInvoice = new Button("Generate Invoice");
       // Button btnRent = new Button("Rent");
        Button btnCustomer = new Button("Customer Details");
        Button btnLogout = new Button("Logout");

        // Style and Size
        Button[] buttons = {bt1, bt2, btnInvoice, btnCustomer,btnLogout};
        for (Button btn : buttons) {
            btn.setPrefSize(180, 50);
            styleSidebarButton(btn);
        }

        // Action Handlers
        bt1.setOnAction(e -> contentArea.getChildren().setAll(new GroceryDashboard().getView()));
        bt2.setOnAction(e -> contentArea.getChildren().setAll(new Inventory().getView()));  // You can customize Inventory for Electronics
        btnInvoice.setOnAction(e -> contentArea.getChildren().setAll(new InvoiceGenerator().getView())); // Or use separate Invoice view
       
        //btnRent.setOnAction(e -> contentArea.getChildren().setAll(new RentView().getView()));

        btnCustomer.setOnAction(e -> contentArea.getChildren().setAll(new Customers().getView()));
       // btnLogout.setOnAction(e -> System.out.println("User logged out"));
       btnLogout.setOnAction(e -> {
    try {
        new com.storm.view.Auth.Page1().start(stage);
    } catch (Exception ex) {
        ex.printStackTrace();
    }
});

        sidebar.getChildren().addAll(bt1, bt2, btnInvoice, btnCustomer,btnLogout);

        
        contentArea = new VBox();
        contentArea.setPadding(new Insets(20));
        contentArea.setAlignment(Pos.TOP_CENTER);
        contentArea.setStyle("-fx-background-color: #ffffff;");
        HBox.setHgrow(contentArea, Priority.ALWAYS);

        HBox mainLayout = new HBox(sidebar, contentArea);
        root.setCenter(mainLayout);

     
        Scene scene = new Scene(root, 1000, 600);
        stage.setTitle("User Dashboard -Grocery");
        stage.getIcons().add(new Image("icons/userr.png"));
        stage.setScene(scene);
        stage.show();
    }

    private void styleSidebarButton(Button btn) {
        btn.setStyle(
            "-fx-background-color: #2c3e50; " +
            "-fx-text-fill: white; " +
            "-fx-font-size: 14px; " +
            "-fx-font-weight: bold; " +
            "-fx-background-radius: 8; " +
            "-fx-cursor: hand;"
        );

        btn.setOnMouseEntered(e -> btn.setStyle(
            "-fx-background-color: #3b5360; " +
            "-fx-text-fill: white; " +
            "-fx-font-size: 14px; " +
            "-fx-font-weight: bold; " +
            "-fx-background-radius: 8; " +
            "-fx-cursor: hand;"
        ));

        btn.setOnMouseExited(e -> btn.setStyle(
            "-fx-background-color: #2c3e50; " +
            "-fx-text-fill: white; " +
            "-fx-font-size: 14px; " +
            "-fx-font-weight: bold; " +
            "-fx-background-radius: 8; " +
            "-fx-cursor: hand;"
        ));
    }

    public Node getView() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getView'");
    }
}
