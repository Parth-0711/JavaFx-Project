package com.storm.view.Admin;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class AdminDashboard extends Application {

    private BorderPane rootLayout;
    private VBox contentArea;
    private Scene scene;
    private boolean isDarkMode = false;

    private VBox centerLayout;
    private VBox rightHeaderBox;
    private Label themeIcon;

    @Override
    public void start(Stage primaryStage) {
        rootLayout = new BorderPane();

        VBox sidebar = createSidebar();
        contentArea = createContentArea("Welcome to Admin Dashboard");

        centerLayout = new VBox();
        centerLayout.getChildren().addAll(createHeaderBar(), contentArea);

        HBox mainLayout = new HBox(sidebar, centerLayout);
        rootLayout.setCenter(mainLayout);

        scene = new Scene(rootLayout, 1200, 700);
        applyLightMode(); // Start in light mode

        primaryStage.setTitle("Admin Dashboard");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private HBox createHeaderBar() {
        HBox header = new HBox();
        header.setPadding(new Insets(10));
        header.setSpacing(20);
        header.setAlignment(Pos.CENTER_RIGHT);
        header.setStyle("-fx-background-color: #34495e;"); // Fixed header color

        rightHeaderBox = new VBox(5);
        rightHeaderBox.setAlignment(Pos.CENTER_RIGHT);
        rightHeaderBox.setPadding(new Insets(0, 10, 0, 0));

        HBox buttonRow = new HBox(10);
        buttonRow.setAlignment(Pos.CENTER_RIGHT);

        Button notificationBtn = new Button("🔔");
        themeIcon = new Label("🌙"); // Moon icon for dark mode toggle

        styleHeaderButton(notificationBtn);
        styleIcon(themeIcon);

        // Notification action (placeholder)
        notificationBtn.setOnAction(e -> showTemporaryMessage("No new notifications."));
        // notificationBtn.setOnAction(e -> switchContent(createNotificationContent()));

        // Theme toggle
        themeIcon.setOnMouseClicked(e -> {
            isDarkMode = !isDarkMode;
            if (isDarkMode) {
                applyDarkMode();
                themeIcon.setText("☀️");
            } else {
                applyLightMode();
                themeIcon.setText("🌙");
            }
        });

        buttonRow.getChildren().addAll(notificationBtn, themeIcon);
        rightHeaderBox.getChildren().add(buttonRow);
        header.getChildren().add(rightHeaderBox);
        HBox.setHgrow(rightHeaderBox, Priority.ALWAYS);

        return header;
    }

    private void styleHeaderButton(Button button) {
        button.setStyle("-fx-background-color: #2c3e50; -fx-text-fill: white; -fx-font-weight: bold;");
        button.setPrefHeight(35);
        button.setPrefWidth(40);
    }

    private void styleIcon(Label icon) {
        icon.setStyle("-fx-font-size: 20px; -fx-cursor: hand;");
    }

    private VBox createSidebar() {
        VBox sidebar = new VBox(20);
        sidebar.setPadding(new Insets(30));
        sidebar.setPrefWidth(220);
        sidebar.setStyle("-fx-background-color: #34495e;");
        sidebar.setAlignment(Pos.TOP_CENTER);

        Label title = new Label("📚 Admin \nDashboard");
        title.setFont(Font.font(20));
        title.setStyle("-fx-text-fill: white;");
        VBox.setMargin(title, new Insets(0, 0, 20, 0));

        Button btnDashboard = createSidebarButton("Dashboard");
        Button btnPharma = createSidebarButton("Pharmaceutical");
        Button btnGrocery = createSidebarButton("Grocery");
        Button btnElec = createSidebarButton("Electronics");
        Button btnBook = createSidebarButton("Clothing");
        Button btnLogout = createSidebarButton("Logout");
        Button btnAboutUs = createSidebarButton("AboutUs");
        // Button btnAboutUs = createSidebarButton("About Us");

        btnDashboard.setOnAction(e -> switchContent(new DashboardPage().getContent()));
        btnPharma.setOnAction(e -> switchContent(new PharmaceuticalServicesAdminPage().getContent()));
        btnGrocery.setOnAction(e -> switchContent(new GroceryServicesPage().getContent()));
        btnElec.setOnAction(e -> switchContent(new ElectronicsServicesPage().getContent()));
        btnBook.setOnAction(e -> switchContent(new ClothingServicePage().getContent()));
        // btnAboutUs.setOnAction(e -> switchContent(new AboutUsPage().getContent()));
        btnAboutUs.setOnAction(e -> switchContent(new AboutUsPage().getContent()));

        // btnLogout.setOnAction(e -> updateContent("Logging out..."));
        btnLogout.setOnAction(e -> {
            try {
                Stage stage = (Stage) btnLogout.getScene().getWindow(); // Get current window
                new com.storm.view.Auth.Page1().start(stage);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        sidebar.getChildren().addAll(title, btnDashboard, btnPharma, btnGrocery, btnElec, btnBook, btnLogout,
                btnAboutUs);
        return sidebar;
    }

    private Button createSidebarButton(String text) {
        Button button = new Button(text);
        button.setPrefWidth(200);
        button.setPrefHeight(70);
        button.setStyle(
                "-fx-background-color: #2c3e50; " +
                        "-fx-text-fill: white; " +
                        "-fx-font-size: 16px; " +
                        "-fx-font-weight: bold;");
        button.setOnMouseEntered(e -> button.setStyle(
                "-fx-background-color: #1abc9c; " +
                        "-fx-text-fill: white; " +
                        "-fx-font-size: 16px; " +
                        "-fx-font-weight: bold;"));
        button.setOnMouseExited(e -> button.setStyle(
                "-fx-background-color: #2c3e50; " +
                        "-fx-text-fill: white; " +
                        "-fx-font-size: 16px; " +
                        "-fx-font-weight: bold;"));
        VBox.setMargin(button, new Insets(5, 0, 5, 0));
        return button;
    }

    private VBox createContentArea(String message) {
        VBox content = new VBox();
        content.setPadding(new Insets(40));
        content.setAlignment(Pos.TOP_LEFT);
        content.setSpacing(10);
        content.setPrefWidth(1300);
        content.setStyle("-fx-background-color: #ecf0f1;");

        Label label = new Label(message);
        label.setFont(Font.font(18));
        content.getChildren().add(label);

        return content;
    }

    private void updateContent(String message) {
        contentArea.getChildren().clear();
        Label label = new Label(message);
        label.setFont(Font.font(18));
        contentArea.getChildren().add(label);
    }

    private void switchContent(Node newContent) {
        contentArea.getChildren().clear();
        contentArea.getChildren().add(newContent);
    }

    private void showTemporaryMessage(String message) {
        updateContent(message);
    }

    private void applyDarkMode() {
        rootLayout.setStyle("-fx-background-color: #2c3e50;");
        contentArea.setStyle("-fx-background-color: #2c3e50;");
        centerLayout.setStyle("-fx-background-color: #2c3e50;");
        // Header bar stays same
    }

    private void applyLightMode() {
        rootLayout.setStyle("-fx-background-color: #ecf0f1;");
        contentArea.setStyle("-fx-background-color: #ecf0f1;");
        centerLayout.setStyle("-fx-background-color: #ecf0f1;");
        // Header bar stays same
    }

}
