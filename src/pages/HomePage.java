package pages;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import javafx.geometry.Pos;
import javafx.scene.layout.VBox;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import java.io.FileReader;
import java.io.IOException;



public class HomePage {

    public VBox getView() {

        VBox content = new VBox(20);
        content.getStyleClass().add("home-content");
        content.setAlignment(Pos.CENTER);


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


            content.getChildren().addAll(title,heroImage,paragraph);


        } catch (IOException e) {
            Label error = new Label("Could not load Homepage");
            content.getChildren().add(error);


        }
        return content;
    }
}
