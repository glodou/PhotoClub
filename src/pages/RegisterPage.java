
package pages;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.PasswordField;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import services.AuthService;

public class RegisterPage {

    public VBox getView() {

        VBox page = new VBox(15);
        page.setAlignment(Pos.CENTER);
        page.getStyleClass().add("register-content");

        Label title = new Label("Join Our Community");
        title.getStyleClass().add("form-title");

        Label subtitle = new Label("Create your PhotoClub account");
        subtitle.getStyleClass().add("form-subtitle");

        TextField fullnameField = new TextField();
        fullnameField.setPromptText("Full Name");
        fullnameField.getStyleClass().add("form-field");

        TextField usernameField = new TextField();
        usernameField.setPromptText("Username");
        usernameField.getStyleClass().add("form-field");

        TextField emailField = new TextField();
        emailField.setPromptText("Email");
        emailField.getStyleClass().add("form-field");

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password (minimum 8 characters)");
        passwordField.getStyleClass().add("form-field");

        Button registerButton = new Button("Register");
        registerButton.getStyleClass().add("form-button");

        Label message = new Label();
        message.getStyleClass().add("form-message");

        registerButton.setOnAction(event -> {

            String result = AuthService.register(
                    fullnameField.getText(),
                    usernameField.getText(),
                    emailField.getText(),
                    passwordField.getText()
            );

            message.getStyleClass().removeAll(
                    "form-success", "form-error"
            );

            switch (result) {

                case "SUCCESS":
                    message.setText("Registration successful! You can now log in.");
                    message.getStyleClass().add("form-success");
                    break;

                case "EMPTY_FIELDS":
                    message.setText("Please fill in all fields.");
                    message.getStyleClass().add("form-error");
                    break;

                case "SHORT_PASSWORD":
                    message.setText("Password must contain at least 8 characters.");
                    message.getStyleClass().add("form-error");
                    break;

                case "USERNAME_EXISTS":
                    message.setText("This username already exists.");
                    message.getStyleClass().add("form-error");
                    break;

                case "EMAIL_EXISTS":
                    message.setText("This email is already registered.");
                    message.getStyleClass().add("form-error");
                    break;

                default:
                    message.setText("Something went wrong. Please try again.");
                    message.getStyleClass().add("form-error");
                    break;
            }
        });

        page.getChildren().addAll(
                title,
                subtitle,
                fullnameField,
                usernameField,
                emailField,
                passwordField,
                registerButton,
                message
        );

        return page;
    }
}

