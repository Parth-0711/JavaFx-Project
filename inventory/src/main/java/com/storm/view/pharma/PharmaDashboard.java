package com.storm.view.pharma;

import javafx.application.Application;
import javafx.geometry.*;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class PharmaDashboard extends Application {

    public Node getView() {
        BorderPane root = new BorderPane();

        HBox profileLayout = new HBox(30);
        profileLayout.setPadding(new Insets(40));
        profileLayout.setStyle("-fx-background-color: #f8fef9; -fx-background-radius: 10px;");
        profileLayout.setAlignment(Pos.TOP_LEFT);

        ImageView profileImage = new ImageView("https://img.icons8.com/ios-filled/100/000000/user-male-circle.png");
        profileImage.setFitWidth(120);
        profileImage.setFitHeight(120);

        VBox imageBox = new VBox(profileImage);
        imageBox.setAlignment(Pos.TOP_CENTER);
        imageBox.setPadding(new Insets(30));
        imageBox.setStyle("-fx-background-color: #f2f7f5; -fx-background-radius: 10px;");
        imageBox.setPrefWidth(200);
        HBox.setHgrow(imageBox, Priority.NEVER);

        VBox infoBox = new VBox(15);
        infoBox.setPadding(new Insets(30));
        infoBox.setStyle("-fx-background-color: #ffffffcc; " +
                "-fx-border-color: #cccccc; " +
                "-fx-border-width: 1px; " +
                "-fx-border-radius: 10px; " +
                "-fx-background-radius: 10px;");
        infoBox.setAlignment(Pos.TOP_LEFT);
        HBox.setHgrow(infoBox, Priority.ALWAYS);

        Label title = new Label("User Profile");
        title.setFont(Font.font("Arial", 22));
        title.setTextFill(Color.web("#2d4739"));
        infoBox.getChildren().add(title);

        infoBox.getChildren().addAll(
                createProfileLine("Full Name:", "Sai Gholap"),
                createProfileLine("Mobile Number:", "9876543210"),
                createProfileLine("Email:", "sai@pharma.com"),
                createProfileLine("Medical Shop Name:", "HealthPlus Pharmacy"),
                createProfileLine("Shop Address:", "123 Wellness Street, Mumbai"),
                createProfileLine("License Number:", "MH/PHARMA/5678"),
                createProfileLine("Registered On:", "2023-04-15"),
                createProfileLine("Last Login:", "2025-07-19 09:45 AM"));

        profileLayout.getChildren().addAll(imageBox, infoBox);
        root.setCenter(profileLayout);

        return root;
    }

    private HBox createProfileLine(String label, String value) {
        Label labelNode = new Label(label);
        labelNode.setFont(Font.font("Arial", 14));
        labelNode.setPrefWidth(170); // fixed width to align columns
        labelNode.setStyle("-fx-font-weight: bold;");

        Label valueNode = new Label(value);
        valueNode.setFont(Font.font("Arial", 14));

        HBox line = new HBox(10, labelNode, valueNode);
        line.setAlignment(Pos.CENTER_LEFT);
        return line;
    }

    @Override
    public void start(Stage arg0) throws Exception {

    }
}
