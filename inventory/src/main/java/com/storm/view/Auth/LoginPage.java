

package com.storm.view.Auth;

import com.storm.controller.FirebaseAuthController;
import com.storm.view.Clothing.ClohingUserDashboard;
import com.storm.view.Electronic.UserDashboard;
import com.storm.view.Grocery.GroceryUserDashboard;
import com.storm.view.pharma.PharmaUserDashboard;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class LoginPage extends Application {
    FirebaseAuthController authController = new FirebaseAuthController();

    private String businessType; // Holds selected type from Page1
    private Stage primaryStage;

    @Override
    public void start(Stage stage) {
        this.primaryStage = stage;

        Label welcomeLabel = new Label("Welcome to " + (businessType != null ? businessType : "Business Portal"));
        welcomeLabel.setStyle("-fx-font-size: 24px; -fx-text-fill: white;");
        VBox leftPane = new VBox(welcomeLabel);
        leftPane.setAlignment(Pos.CENTER);
        leftPane.setPadding(new Insets(20));
        leftPane.setStyle("-fx-background-color: #5caaddff;");

        VBox loginForm = createLoginForm();

        HBox root = new HBox(leftPane, loginForm);
        root.setStyle("-fx-background-color: #6ce0c7ff;");
        HBox.setHgrow(leftPane, Priority.ALWAYS);
        HBox.setHgrow(loginForm, Priority.ALWAYS);

        root.widthProperty().addListener((obs, oldWidth, newWidth) -> {
            double width = newWidth.doubleValue();
            leftPane.setPrefWidth(width * 0.3);
            loginForm.setPrefWidth(width * 0.7);
        });

        Scene scene = new Scene(root, 1000, 600);
        stage.setScene(scene);
        stage.setTitle("Login Page");
        stage.show();
    }

    private VBox createLoginForm() {
        Label heading = new Label("Please Enter Your Details Here:");
        Label roleLabel = new Label("Admin or User");

        Text usernameLabel = new Text("Username");
        TextField usernameField = new TextField();
        usernameField.setMaxWidth(250);

        Text passwordLabel = new Text("Password");
        PasswordField passwordField = new PasswordField();
        passwordField.setMaxWidth(250);

        Button loginBtn = new Button("Login");
        Button signupBtn = new Button("Signup");

        loginBtn.setOnAction(e -> {
    String username = usernameField.getText().trim().toLowerCase();

    if (username.equals("admin")) {
        com.storm.view.Admin.AdminDashboard adminDashboard = new com.storm.view.Admin.AdminDashboard();
        adminDashboard.start(primaryStage);
    } else {
        System.out.println("In businessType : " + businessType);

       switch (businessType.toLowerCase()) {
    case "pharmaceuticals":
        new com.storm.view.pharma.PharmaUserDashboard().start(primaryStage);
        break;
    case "grocery":
        new com.storm.view.Grocery.GroceryUserDashboard().start(primaryStage);
        break;
    case "electronics":
        new com.storm.view.Electronic.UserDashboard().start(primaryStage);
        break;
    case "clothing":
        new com.storm.view.Clothing.ClohingUserDashboard().start(primaryStage);
        break;
    default:
        System.out.println("User login for business type '" + businessType + "' is not yet implemented.");
}

    }
});

        signupBtn.setOnAction(e -> {
            SignUpPage signupPage = new SignUpPage();
            //signupPage.setBusinessType(businessType);
            signupPage.start(primaryStage);
        });

        VBox formBox = new VBox(20, roleLabel, heading, usernameLabel, usernameField,
                passwordLabel, passwordField, loginBtn, signupBtn);
        formBox.setAlignment(Pos.CENTER);
        formBox.setPadding(new Insets(20));
        formBox.setStyle(
                "-fx-background-color: #f0f8ff;" +
                        "-fx-border-color: #4A90E2;" +
                        "-fx-border-width: 2;" +
                        "-fx-border-radius: 15;" +
                        "-fx-background-radius: 15;"
        );

        return formBox;
    }

    public void setBusinessType(String businessType) {
        this.businessType = businessType;
    }
}
