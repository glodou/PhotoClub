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

public class Header {

    public HBox getView(){
        HBox header = new HBox();
        header.setAlignment(Pos.CENTER_LEFT);
        header.setPadding(new Insets(15, 30, 15, 30));


        try {
        Image logoImage= new Image(
                new FileInputStream("Resources/assets/logo.png")
        );
        ImageView logo= new ImageView(logoImage);
        logo.setPreserveRatio(true);
        logo.setFitWidth(250);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button homeButton = new Button("Home");
        homeButton.getStyleClass().add("menu-button");
        Button aboutButton = new Button("About");
        aboutButton.getStyleClass().add("menu-button");
        Button loginButton = new Button("Login");
        loginButton.getStyleClass().add("menu-button");
        Button registerButton = new Button("Register");
        registerButton.getStyleClass().add("menu-button");

        HBox menu = new HBox(15);
        menu.setAlignment(Pos.CENTER_RIGHT);
        menu.getChildren().addAll(homeButton,aboutButton,loginButton,registerButton);


        header.getChildren().addAll(logo,spacer,menu);

        } catch (Exception e){
            e.printStackTrace();
        }

        return header;
    }
}
