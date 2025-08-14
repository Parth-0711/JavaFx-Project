// package com.storm.view.Auth;

// import javafx.application.Application;
// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.Scene;
// import javafx.scene.control.*;
// import javafx.scene.layout.*;
// import javafx.stage.Stage;

// public class SignUpPage extends Application {

//     private String businessType;

//     public SignUpPage() {}

//     public SignUpPage(String businessType) {
//         this.businessType = businessType;
//     }

//     public void setBusinessType(String businessType) {
//         this.businessType = businessType;
//         System.out.println("Selected Business Type (from LoginPage): " + businessType);
//     }

//     @Override
//     public void start(Stage primaryStage) {
//         primaryStage.setTitle("Sign Up");

//         StackPane root = new StackPane();
//         root.setStyle("-fx-background-color: #f0f2f5;");

//         VBox card = new VBox(15);
//         card.setAlignment(Pos.CENTER);
//         card.setPadding(new Insets(30));
//         card.setMaxWidth(350);
//         card.setStyle(
//                 "-fx-background-color: white;" +
//                         "-fx-background-radius: 12;" +
//                         "-fx-border-color: #ccc;" +
//                         "-fx-border-radius: 12;" +
//                         "-fx-border-width: 1;" +
//                         "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 4);"
//         );

//         Label titleLabel = new Label("Create Your Account");
//         titleLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

//         TextField fullNameField = createStyledTextField("Enter your full name");
//         TextField usernameField = createStyledTextField("Choose a username");
//         TextField emailField = createStyledTextField("Enter your email");
//         PasswordField passwordField = createStyledPasswordField("Enter password");
//         PasswordField confirmPasswordField = createStyledPasswordField("Re-enter password");

//         ComboBox<String> roleBox = new ComboBox<>();
//         roleBox.getItems().addAll("Customer", "Vendor");
//         roleBox.setPromptText("Select Role");
//         roleBox.setPrefWidth(300);
//         roleBox.setStyle("-fx-background-radius: 6; -fx-border-radius: 6;");

//         Button signUpButton = new Button("Sign Up");
//         signUpButton.setPrefWidth(300);
//         signUpButton.setStyle("-fx-background-color: #0078D7; -fx-text-fill: white; -fx-font-size: 14px; -fx-background-radius: 6;");

//         Label loginLabel = new Label("Already have an account? Login here.");
//         loginLabel.setStyle("-fx-text-fill: #0078D7; -fx-underline: true;");
//         loginLabel.setOnMouseClicked(e -> {
//             try {
//                 new LoginPage().start((Stage) loginLabel.getScene().getWindow());
//             } catch (Exception ex) {
//                 ex.printStackTrace();
//             }
//         });

//         signUpButton.setOnAction(e -> {
//             String fullName = fullNameField.getText();
//             String username = usernameField.getText();
//             String email = emailField.getText();
//             String password = passwordField.getText();
//             String confirmPassword = confirmPasswordField.getText();
//             String role = roleBox.getValue();

//             if (fullName.isEmpty() || username.isEmpty() || email.isEmpty() ||
//                     password.isEmpty() || confirmPassword.isEmpty() || role == null) {
//                 showAlert(Alert.AlertType.ERROR, "Error", "Please fill all the fields.");
//                 return;
//             }

//             if (!password.equals(confirmPassword)) {
//                 showAlert(Alert.AlertType.ERROR, "Error", "Passwords do not match.");
//                 return;
//             }

//             // TODO: Firebase Sign-Up logic here (based on businessType)
//             System.out.println("Signed up: " + username + " as " + role + " under " + businessType);
//             showAlert(Alert.AlertType.INFORMATION, "Success", "Account created successfully!");
//         });

//         card.getChildren().addAll(
//                 titleLabel,
//                 createLabeledField("Full Name", fullNameField),
//                 createLabeledField("Username", usernameField),
//                 createLabeledField("Email", emailField),
//                 createLabeledField("Password", passwordField),
//                 createLabeledField("Confirm Password", confirmPasswordField),
//                 createLabeledField("Role", roleBox),
//                 signUpButton,
//                 loginLabel
//         );

//         root.getChildren().add(card);
//         Scene scene = new Scene(root, 800, 600);
//         primaryStage.setScene(scene);
//         primaryStage.show();
//     }

//     private TextField createStyledTextField(String prompt) {
//         TextField tf = new TextField();
//         tf.setPromptText(prompt);
//         tf.setPrefWidth(300);
//         tf.setStyle(
//                 "-fx-background-radius: 6;" +
//                         "-fx-border-radius: 6;" +
//                         "-fx-border-color: #ccc;" +
//                         "-fx-padding: 8;"
//         );
//         return tf;
//     }

//     private PasswordField createStyledPasswordField(String prompt) {
//         PasswordField pf = new PasswordField();
//         pf.setPromptText(prompt);
//         pf.setPrefWidth(300);
//         pf.setStyle(
//                 "-fx-background-radius: 6;" +
//                         "-fx-border-radius: 6;" +
//                         "-fx-border-color: #ccc;" +
//                         "-fx-padding: 8;"
//         );
//         return pf;
//     }

//     private VBox createLabeledField(String labelText, Control inputField) {
//         Label label = new Label(labelText);
//         label.setStyle("-fx-font-size: 13px; -fx-text-fill: #555;");
//         VBox box = new VBox(5);
//         box.getChildren().addAll(label, inputField);
//         return box;
//     }

//     private void showAlert(Alert.AlertType type, String title, String message) {
//         Alert alert = new Alert(type);
//         alert.setTitle(title);
//         alert.setContentText(message);
//         alert.showAndWait();
//     }

//     public static void main(String[] args) {
//         launch(args);
//     }
// }


























package com.storm.view.Auth;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class SignUpPage extends Application {

    private String businessType;

    public SignUpPage() {}

    public SignUpPage(String businessType) {
        this.businessType = businessType;
    }

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Sign Up");

        StackPane root = new StackPane();
        root.setStyle("-fx-background-color: #f0f2f5;");

        VBox card = new VBox(15);
        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(30));
        card.setMaxWidth(350);
        card.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 12;" +
                        "-fx-border-color: #ccc;" +
                        "-fx-border-radius: 12;" +
                        "-fx-border-width: 1;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 4);"
        );

        Label titleLabel = new Label("Create Your Account");
        titleLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        TextField fullNameField = createStyledTextField("Enter your full name");
        TextField usernameField = createStyledTextField("Choose a username");
        TextField emailField = createStyledTextField("Enter your email");
        PasswordField passwordField = createStyledPasswordField("Enter password");
        PasswordField confirmPasswordField = createStyledPasswordField("Re-enter password");

        ComboBox<String> roleBox = new ComboBox<>();
        roleBox.getItems().addAll("Pharmaceuticals", "Grocery","Clothing","Electronics");
        roleBox.setPromptText("Select Role");
        roleBox.setPrefWidth(300);
        roleBox.setStyle("-fx-background-radius: 6; -fx-border-radius: 6;");

        Button signUpButton = new Button("Sign Up");
        signUpButton.setPrefWidth(300);
        signUpButton.setStyle("-fx-background-color: #0078D7; -fx-text-fill: white; -fx-font-size: 14px; -fx-background-radius: 6;");

        Label loginLabel = new Label("Already have an account? Login here.");
        loginLabel.setStyle("-fx-text-fill: #0078D7; -fx-underline: true;");
        loginLabel.setOnMouseClicked(e -> {
            try {
                new LoginPage().start((Stage) loginLabel.getScene().getWindow());
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        signUpButton.setOnAction(e -> {
            String fullName = fullNameField.getText();
            String username = usernameField.getText();
            String email = emailField.getText();
            String password = passwordField.getText();
            String confirmPassword = confirmPasswordField.getText();
            String role = roleBox.getValue();

            if (fullName.isEmpty() || username.isEmpty() || email.isEmpty() ||
                    password.isEmpty() || confirmPassword.isEmpty() || role == null) {
                showAlert(Alert.AlertType.ERROR, "Error", "Please fill all the fields.");
                return;
            }

            if (!password.equals(confirmPassword)) {
                showAlert(Alert.AlertType.ERROR, "Error", "Passwords do not match.");
                return;
            }

            // ✅ TODO: Add Firebase sign-up logic here

            // Show success alert
            showAlert(Alert.AlertType.INFORMATION, "Success", "Account created successfully!");

            // Redirect to Login Page
            try {
                LoginPage lp = new LoginPage();
                lp.setBusinessType(role);
                lp.start((Stage) signUpButton.getScene().getWindow());
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        card.getChildren().addAll(
                titleLabel,
                createLabeledField("Full Name", fullNameField),
                createLabeledField("Username", usernameField),
                createLabeledField("Email", emailField),
                createLabeledField("Password", passwordField),
                createLabeledField("Confirm Password", confirmPasswordField),
                createLabeledField("Role", roleBox),
                signUpButton,
                loginLabel
        );

        root.getChildren().add(card);
        Scene scene = new Scene(root, 800, 600);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private TextField createStyledTextField(String prompt) {
        TextField tf = new TextField();
        tf.setPromptText(prompt);
        tf.setPrefWidth(300);
        tf.setStyle(
                "-fx-background-radius: 6;" +
                        "-fx-border-radius: 6;" +
                        "-fx-border-color: #ccc;" +
                        "-fx-padding: 8;"
        );
        return tf;
    }

    private PasswordField createStyledPasswordField(String prompt) {
        PasswordField pf = new PasswordField();
        pf.setPromptText(prompt);
        pf.setPrefWidth(300);
        pf.setStyle(
                "-fx-background-radius: 6;" +
                        "-fx-border-radius: 6;" +
                        "-fx-border-color: #ccc;" +
                        "-fx-padding: 8;"
        );
        return pf;
    }

    private VBox createLabeledField(String labelText, Control inputField) {
        Label label = new Label(labelText);
        label.setStyle("-fx-font-size: 13px; -fx-text-fill: #555;");
        VBox box = new VBox(5);
        box.getChildren().addAll(label, inputField);
        return box;
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
