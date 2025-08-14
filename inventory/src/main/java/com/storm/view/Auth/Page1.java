package com.storm.view.Auth;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class Page1 extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {

        Image bgimg = new Image(getClass().getResource("/icons/bgmain.png").toExternalForm());

        ImageView imv = new ImageView(bgimg);
        imv.setFitWidth(1000);
        imv.setFitHeight(800);
        imv.setPreserveRatio(false);

        Label titleLabel = new Label("Select Your Business Type");
        titleLabel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: yellow");

        VBox medicalBox = createBusinessOption("Medical", "icons/medical.png", () -> openInventory("pharmaceuticals", primaryStage));
        VBox clothingBox = createBusinessOption("Clothing", "icons/clothing.png", () -> openInventory("clothing", primaryStage));
        VBox groceryBox = createBusinessOption("Grocery", "icons/grocery.png", () -> openInventory("grocery", primaryStage));
        VBox electronicsBox = createBusinessOption("Electronics", "icons/electronics.png", () -> openInventory("electronics", primaryStage));

        HBox hb = new HBox(30, medicalBox, clothingBox, groceryBox, electronicsBox);
        hb.setAlignment(Pos.CENTER);
        hb.setPadding(new Insets(20));

        // 🔑 Admin login button
        Button adminLoginBtn = new Button("Admin Login");
        adminLoginBtn.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");
        adminLoginBtn.setOnAction(e -> openInventory("admin", primaryStage));

        VBox vb = new VBox(40, titleLabel, hb, adminLoginBtn);
        vb.setAlignment(Pos.CENTER);
        vb.setPadding(new Insets(30));

        StackPane root = new StackPane();
        root.getChildren().addAll(imv, vb);

        Scene scene = new Scene(root, 1000, 800);
        primaryStage.setTitle("Invoice And Inventory Management System");

        primaryStage.getIcons().add(new Image(getClass().getResource("/icons/iimlogo.png").toExternalForm()));
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private VBox createBusinessOption(String label, String iconPath, Runnable onClick) {
        Image image = new Image(getClass().getResource("/" + iconPath).toExternalForm());

        ImageView imageView = new ImageView(image);
        imageView.setFitHeight(80);
        imageView.setFitWidth(80);

        Button button = new Button(label, imageView);
        button.setContentDisplay(javafx.scene.control.ContentDisplay.TOP);
        button.setPrefWidth(120);
        button.setOnAction(e -> onClick.run());

        VBox box = new VBox(button);
        box.setAlignment(Pos.CENTER);
        return box;
    }

    private void openInventory(String businessType, Stage stage) {
        LoginPage loginPage = new LoginPage();
        loginPage.setBusinessType(businessType);  // sets admin, pharmaceuticals, clothing, etc.
        try {
            loginPage.start(stage);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}