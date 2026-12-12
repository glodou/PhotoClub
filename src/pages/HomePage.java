package pages;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import javafx.geometry.Pos;
import javafx.scene.layout.VBox;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import components.Header;
import components.Footer;


import java.awt.*;
import java.io.FileReader;
import java.io.IOException;
import java.sql.Struct;


public class HomePage {

    public BorderPane getView() {
        BorderPane root= new BorderPane();

        Header header= new Header();
        root.setTop(header.getView());

        Footer footer= new Footer();
        root.setBottom(footer.getView());


        try (FileReader reader = new FileReader("Resources/data/home.json")) {

            JsonObject data = JsonParser.parseReader(reader).getAsJsonObject();

            String titleText = data.get("title").getAsString();
            String paragraphText = data.get("paragraph").getAsString();
            String imagePath = data.get("image").getAsString();

            Image image = new Image(new java.io.File(imagePath).toURI().toString());

            ImageView heroImage= new ImageView(image);
            heroImage.setFitWidth(650);
            heroImage.setFitHeight(220);
            heroImage.setPreserveRatio(true);


            Label title = new Label(titleText);
            title.setId("home-title");

            Label paragraph = new Label(paragraphText);
            paragraph.setWrapText(true);
            paragraph.setMaxWidth(600);
            paragraph.setStyle("-fx-font-size: 16px;");

            VBox content = new VBox(20);
            content.setAlignment(Pos.CENTER);
            content.getChildren().addAll(title,heroImage,paragraph);

            root.setCenter(content);
        } catch (IOException e) {
            Label error = new Label("Could not load Homepage");
            root.getChildren().add(error);


        }
        return root;
    }
}
