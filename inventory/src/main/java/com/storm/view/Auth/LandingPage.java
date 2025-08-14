package com.storm.view.Auth;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import javafx.stage.Stage;

public class LandingPage extends Application {

    @Override
    public void start(Stage primaryStage) {
        // ======= MAIN LAYOUT =======
        VBox root = new VBox(30);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: linear-gradient(to bottom, #eef2f3, #8e9eab);");

        // ======= APP TITLE =======
        Text title = new Text("Inventory & Invoice Management System");
        title.setFont(Font.font("Verdana", FontWeight.BOLD, 26));
        title.setFill(Color.DARKSLATEGRAY);

        // ======= EXPLORE BUTTON =======
        Button exploreBtn = new Button("Explore Services");
        exploreBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-size: 16px; -fx-padding: 10 30 10 30;");
        exploreBtn.setOnAction(e -> {
            try {
                new Page1().start(primaryStage);
            } catch (Exception e1) {
                // TODO Auto-generated catch block
                e1.printStackTrace();
            }  // Navigate to Page1
        });

        root.getChildren().addAll(title, exploreBtn);

        Scene scene = new Scene(root, 900, 600);
        primaryStage.setTitle("Landing Page");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
