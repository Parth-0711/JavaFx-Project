package com.storm.view.Electronic;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class UserDashboard extends Application {

    private VBox contentArea;

    @Override
    public void start(Stage stage) {
        BorderPane root = new BorderPane();

        // Top Bar
        ImageView logo = new ImageView("icons/electronics.png"); // Adjust path if needed
        logo.setFitHeight(60);
        logo.setPreserveRatio(true);

        Label title = new Label("Welcome to Electronics Shop");
        title.setStyle("-fx-font-size: 34px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        VBox topBar = new VBox(20, logo, title);
        topBar.setAlignment(Pos.CENTER);
        topBar.setPadding(new Insets(35));
        topBar.setStyle("-fx-background-color: #b9ed84;");
        root.setTop(topBar);

        // Sidebar
        VBox sidebar = new VBox(15);
        sidebar.setPadding(new Insets(30));
        sidebar.setSpacing(15);
        sidebar.setStyle("-fx-background-color: #c3f9aeff;");
        sidebar.setPrefWidth(220);
        sidebar.setAlignment(Pos.TOP_CENTER);

        // Buttons
        Button bt1 = new Button("Profile");
        Button bt2 = new Button("Inventory \nManagement");
        Button btnInvoice = new Button("Generate Invoice");
        Button btnCustomer = new Button("Customer Details");
        Button btnLogout = new Button("Logout");

        // Set Button Sizes and Styles
        Button[] buttons = {bt1, bt2, btnInvoice, btnCustomer, btnLogout};
        for (Button btn : buttons) {
            btn.setPrefSize(180, 50);
            styleSidebarButton(btn);
        }

        // Set Actions
        bt1.setOnAction(e -> contentArea.getChildren().setAll(new ElecProfile().getView()));
        bt2.setOnAction(e -> contentArea.getChildren().setAll(new Inventory().getView()));
        btnInvoice.setOnAction(e -> contentArea.getChildren().setAll(new Invoice().getView()));
        btnCustomer.setOnAction(e -> contentArea.getChildren().setAll(new Customers().getView()));
       // btnLogout.setOnAction(e -> System.out.println("User logged out"));
       btnLogout.setOnAction(e -> {
    try {
        new com.storm.view.Auth.Page1().start(stage);
    } catch (Exception ex) {
        ex.printStackTrace();
    }
});

        // Add Buttons to Sidebar
        sidebar.getChildren().addAll(bt1, bt2, btnInvoice, btnCustomer, btnLogout);

        // Content Area
        contentArea = new VBox();
        contentArea.setPadding(new Insets(20));
        contentArea.setAlignment(Pos.TOP_CENTER);
        contentArea.setStyle("-fx-background-color: #ffffff;");
        HBox.setHgrow(contentArea, Priority.ALWAYS);

        // Main Layout
        HBox mainLayout = new HBox(sidebar, contentArea);
        root.setCenter(mainLayout);

        // Scene
        Scene scene = new Scene(root, 900, 550);
        stage.setTitle("User Dashboard - Electronics");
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
