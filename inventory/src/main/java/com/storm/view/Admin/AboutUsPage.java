package com.storm.view.Admin;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;

public class AboutUsPage {

    public Node getContent() {
        VBox root = new VBox();
        root.setAlignment(Pos.TOP_CENTER);
        root.setSpacing(15);
        root.setPadding(new Insets(30));
        root.setStyle("-fx-background-color: #F0F4F8;"); // Light background

        // Image
        ImageView profileImage = new ImageView();
        try {
            Image image = new Image("icons\\shashi.jpg", true);
            profileImage.setImage(image);
            profileImage.setFitWidth(150);
            profileImage.setFitHeight(150);
            root.getChildren().add(profileImage);
        } catch (Exception e) {
            Label imageFallback = new Label("Image Not Found");
            imageFallback.setFont(Font.font("Arial", FontWeight.BOLD, 20));
            imageFallback.setTextFill(Color.RED);
            root.getChildren().add(imageFallback);
        }

        // Caption
        Text imageCaption = new Text("Their support, learning, and guidance have been invaluable.");
        imageCaption.setFont(Font.font("Arial", FontPosture.ITALIC, 14));
        imageCaption.setFill(Color.web("#555555"));
        imageCaption.setTextAlignment(TextAlignment.CENTER);
        imageCaption.setWrappingWidth(500);

        // Title
        Label title = new Label("A Heartfelt Thank You");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 32));
        title.setTextFill(Color.web("#333333"));

        // Intro
        Text introText = new Text(
            "This project is a culmination of the hard work, dedication, and invaluable knowledge we've gained. " +
            "We are immensely grateful for the guidance and support we received throughout our journey."
        );
        introText.setFont(Font.font("Arial", 16));
        introText.setFill(Color.web("#555555"));
        introText.setWrappingWidth(500);
        introText.setTextAlignment(TextAlignment.CENTER);

        // Thanks Section
        VBox thanksBox = new VBox(15);
        thanksBox.setAlignment(Pos.CENTER);

        thanksBox.getChildren().addAll(
            createThankYouText("Core2Web Institute:", "For providing a robust platform for learning and fostering a community of innovation and excellence."),
            createThankYouText("Shashi Sir:", "Whose wisdom, passion for teaching, and unwavering encouragement have been a true inspiration."),
            createThankYouText("Our Mentors:", "For their patience, expert advice, and for pushing us to achieve our best. Your support made all the difference.")
        );

        root.getChildren().addAll(imageCaption, title, introText, thanksBox);

        return root;
    }

    private Text createThankYouText(String title, String message) {
        Text text = new Text(title + "\n" + message);
        text.setFont(Font.font("Arial", 15));
        text.setFill(Color.web("#444444"));
        text.setWrappingWidth(480);
        text.setTextAlignment(TextAlignment.CENTER);
        return text;
    }
}
