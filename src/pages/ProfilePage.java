package pages;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import models.User;
import session.Session;

public class ProfilePage {

    public VBox getView(){
        VBox page = new VBox(20);
        page.setAlignment(Pos.CENTER);
        page.setPadding(new Insets(40));
        page.getStyleClass().add("profile-content");

        User user = Session.getCurrentUser();

        if (user == null){
            Label message = new Label("Please log in to view your profile.");
            page.getChildren().add(message);
            return page;
        }

        Label title= new Label("Welcome to your Profile");
        title.getStyleClass().add("form-title");

        Label subtitle= new Label("Your PhotoClub account information");
        subtitle.getStyleClass().add("form-subtitle");

        Label fullname = new Label("Full Name: " + user.getFullname());
        Label username = new Label("Username: " + user.getUsername());
        Label email= new Label("Email: " + user.getEmail());
        Label role = new Label("Role: " + user.getRole());

        fullname.getStyleClass().add("profile-label");
        username.getStyleClass().add("profile-label");
        email.getStyleClass().add("profile-label");
        role.getStyleClass().add("profile-label");

        page.getChildren().addAll(title,subtitle,fullname,username,email,role);

        return page;

    }
}
