
package pages;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.PasswordField;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import services.AuthService;
import models.User;
import session.Session;

public class LoginPage {

    public VBox getView(Runnable onLoginSuccess) {

        VBox page = new VBox(15);
        page.setAlignment(Pos.CENTER);
        page.getStyleClass().add("register-content");

        Label title = new Label("Welcome Back");
        title.getStyleClass().add("form-title");

        Label subtitle = new Label("Login to your PhotoClub account");
        subtitle.getStyleClass().add("form-subtitle");

        TextField usernameField = new TextField();
        usernameField.setPromptText("Username");
        usernameField.getStyleClass().add("form-field");

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");
        passwordField.getStyleClass().add("form-field");

        Button loginButton = new Button("Login");
        loginButton.getStyleClass().add("form-button");

        Label message = new Label();
        message.getStyleClass().add("form-message");

        loginButton.setOnAction(event -> {

            User user = AuthService.login(
                    usernameField.getText(),
                    passwordField.getText()
            );

            message.getStyleClass().removeAll(
                    "form-success", "form-error"
            );

            if (user != null) {

                Session.login(user);

                message.setText("Login successful!");
                message.getStyleClass().add("form-success");

                onLoginSuccess.run();

            } else {

                message.setText("Incorrect username or password.");
                message.getStyleClass().add("form-error");
            }
        });

        page.getChildren().addAll(
                title,
                subtitle,
                usernameField,
                passwordField,
                loginButton,
                message
        );

        return page;
    }
}

