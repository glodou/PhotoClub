package components;

import javafx.geometry.Pos;
import javafx.geometry.Insets;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.control.Button;
import java.io.FileInputStream;
import session.Session;

public class Header {

    public HBox getView(
            Runnable homeAction,
            Runnable aboutAction,
            Runnable loginAction,
            Runnable registerAction,
            Runnable profileAction,
            Runnable membersAction,
            Runnable logoutAction) {

        HBox header = new HBox();
        header.setAlignment(Pos.CENTER_LEFT);
        header.setPadding(new Insets(15, 30, 15, 30));

        try {
            Image logoImage = new Image(
                    new FileInputStream("Resources/assets/logo.png"));

            ImageView logo = new ImageView(logoImage);
            logo.setPreserveRatio(true);
            logo.setFitWidth(250);

            Region spacer = new Region();
            HBox.setHgrow(spacer, Priority.ALWAYS);

            Button homeButton = createButton("Home", homeAction);
            Button aboutButton = createButton("About", aboutAction);

            HBox menu = new HBox(15);
            menu.setAlignment(Pos.CENTER_RIGHT);

            menu.getChildren().addAll(homeButton, aboutButton);

            if (!Session.isLoggedIn()) {

                Button loginButton =
                        createButton("Login", loginAction);

                Button registerButton =
                        createButton("Register", registerAction);

                menu.getChildren().addAll(
                        loginButton, registerButton);

            } else {

                Button profileButton =
                        createButton("Profile", profileAction);

                menu.getChildren().add(profileButton);

                if (Session.isAdmin()) {

                    Button membersButton =
                            createButton("Members", membersAction);

                    menu.getChildren().add(membersButton);
                }

                Button logoutButton =
                        createButton("Logout", logoutAction);

                menu.getChildren().add(logoutButton);
            }

            header.getChildren().addAll(logo, spacer, menu);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return header;
    }

    private Button createButton(String text, Runnable action) {

        Button button = new Button(text);
        button.getStyleClass().add("menu-button");
        button.setOnAction(event -> action.run());

        return button;
    }
}