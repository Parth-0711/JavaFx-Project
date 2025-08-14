package com.storm.view.Admin;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class DashboardPage {

    public Node getContent() {
        VBox mainContainer = new VBox(20);
        mainContainer.setPadding(new Insets(30));
        mainContainer.setAlignment(Pos.TOP_CENTER);
        mainContainer.setStyle("-fx-background-color: transparent;");

        // Grid layout to cover full width/height
        GridPane grid = new GridPane();
        grid.setHgap(20);
        grid.setVgap(20);
        grid.setAlignment(Pos.CENTER);
        grid.setPadding(new Insets(10));

        ColumnConstraints col1 = new ColumnConstraints();
        col1.setPercentWidth(50);
        ColumnConstraints col2 = new ColumnConstraints();
        col2.setPercentWidth(50);
        grid.getColumnConstraints().addAll(col1, col2);

        // Create all four sections
        grid.add(createSection("📦 Total Vendors", "Pharmaceuticals-3\nGrocery-2\nClothing-2\nElectronics-3"), 0, 0);
        grid.add(createSection("📈 Recent Activity", "New User Added "), 1, 0);
        // grid.add(createSection("👤 User Roles Summary", ""), 0, 1);
        // grid.add(createSection("🧾 Access Logs / Admin Logs", "Login/Logout Data"),
        // 1, 1);
        mainContainer.getChildren().add(grid);
        return mainContainer;
    }

    private VBox createSection(String title, String placeholder) {
        VBox section = new VBox(10);
        section.setPadding(new Insets(20));
        section.setAlignment(Pos.TOP_LEFT);
        section.setPrefHeight(200);
        section.setStyle(
                "-fx-background-color: white;" +
                        "-fx-border-color: #bdc3c7;" +
                        "-fx-border-radius: 10;" +
                        "-fx-background-radius: 10;" +
                        "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 10, 0, 0, 5);");

        Label titleLabel = new Label(title);
        titleLabel.setFont(Font.font("Arial", 18));
        titleLabel.setTextFill(Color.web("#2c3e50"));

        Label contentLabel = new Label(placeholder);
        contentLabel.setFont(Font.font("Arial", 14));
        contentLabel.setTextFill(Color.web("#7f8c8d"));

        section.getChildren().addAll(titleLabel, contentLabel);
        return section;
    }

}
