package pages;

import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.geometry.Pos;
import javafx.geometry.Insets;

public class AboutPage {

    public VBox getView(){

        VBox content= new VBox();

        content.setSpacing(20);
        content.setPadding(new Insets(30));
        content.setAlignment(Pos.TOP_CENTER);

        Label title= new Label("About Us");
        title.getStyleClass().add("about-title");

        Label subtitle= new Label("A place where photography brings us together");
        subtitle.getStyleClass().add("about-subtitle");

        Label storyTitle= new Label("Our Story");
        storyTitle.getStyleClass().add("story-title");

        Label storyText = new Label(
                "Photography is more than capturing a moment." +
                        "It is a way of seeing the world, sharing experiences" +
                        "and connecting with people through images."
        );

        storyText.getStyleClass().add("story-text");

        storyText.setWrapText(true);
        storyText.setMaxWidth(650);

        Label communityTitle= new Label("Our Community");
        communityTitle.getStyleClass().add("community-title");

        Label communityText = new Label(
                "We bring together people who share a passion for photography." +
                        "Through workshops, photo walks and creative projects,"+
                        "we learn, explore and grow together."
        );

        communityText.getStyleClass().add("community-text");
        communityText.setWrapText(true);
        communityText.setMaxWidth(650);

        Label activitiesTitle= new Label("Our Activities");
        activitiesTitle.getStyleClass().add("activities-title");

        Label activitiesText = new Label(
                "From photography exhibitions and workshops to outdoor photo walks," +
                        "we create opportunities to discover new perspectives and express creativity."
        );

        activitiesText.getStyleClass().add("activities-text");
        activitiesText.setWrapText(true);
        activitiesText.setMaxWidth(650);





        content.getChildren().addAll(title,subtitle,storyTitle,storyText,communityTitle,communityText,activitiesTitle,activitiesText);

        return content;
    }

}
