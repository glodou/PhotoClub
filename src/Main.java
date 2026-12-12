import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.image.Image;

import javafx.scene.layout.BorderPane;

import javafx.stage.Stage;
import pages.HomePage;

import javax.swing.*;
import java.awt.*;


public class Main extends Application{

    public void start(Stage stage){

        Image icon = new Image(new java.io.File("Resources/assets/icon.png").toURI().toString());
        stage.getIcons().add(icon);
        HomePage homePage= new HomePage();
        BorderPane root= homePage.getView();
        Scene scene= new Scene(root, 800,600);
        scene.getStylesheets().add(new java.io.File("Resources/Style.css").toURI().toString());

        stage.setTitle("PhotoClub");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args){
        launch(args);
    }
}
