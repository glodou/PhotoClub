
import config.Database;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.Node;
import javafx.scene.image.Image;
import javafx.scene.layout.BorderPane;
import javafx.scene.control.ScrollPane;
import javafx.stage.Stage;

import components.Header;
import components.Footer;

import pages.HomePage;
import pages.AboutPage;
import pages.LoginPage;
import pages.RegisterPage;
import pages.ProfilePage;
import pages.MembersPage;

import session.Session;

public class Main extends Application {

    private BorderPane root;
    private Header header;

    private void showPage(Node page) {

        ScrollPane scrollPane = new ScrollPane(page);

        scrollPane.setFitToWidth(true);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

        root.setCenter(scrollPane);
    }

    private void refreshHeader() {

        root.setTop(header.getView(

                // Home
                () -> showPage(new HomePage().getView()),

                // About
                () -> showPage(new AboutPage().getView()),

                // Login
                () -> showPage(new LoginPage().getView(() -> {
                    refreshHeader();
                    showPage(new ProfilePage().getView());
                })),

                // Register
                () -> showPage(new RegisterPage().getView()),

                // Profile
                () -> showPage(new ProfilePage().getView()),

                // Members
                () -> showPage(new MembersPage().getView()),

                // Logout
                () -> {
                    Session.logout();
                    refreshHeader();
                    showPage(new HomePage().getView());
                }
        ));
    }

    @Override
    public void start(Stage stage) {

        Database.initialize();

        Image icon = new Image(
                new java.io.File("Resources/assets/icon.png")
                        .toURI().toString()
        );

        stage.getIcons().add(icon);

        root = new BorderPane();

        Scene scene = new Scene(root, 800, 600);

        scene.getStylesheets().add(
                new java.io.File("Resources/Style.css")
                        .toURI().toString()
        );

        header = new Header();

        refreshHeader();

        Footer footer = new Footer();
        root.setBottom(footer.getView());

        showPage(new HomePage().getView());

        stage.setTitle("PhotoClub");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
