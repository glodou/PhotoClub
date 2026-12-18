package pages;

import javafx.geometry.Pos;
import javafx.geometry.Insets;
import javafx.scene.layout.VBox;
import javafx.scene.control.Label;
import session.Session;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.collections.FXCollections;
import java.sql.SQLException;
import models.User;
import services.MemberService;

public class MembersPage {

    public VBox getView() {

        VBox page = new VBox(20);
        page.setAlignment(Pos.CENTER);
        page.setPadding(new Insets(40));
        page.getStyleClass().add("profile-content");

        Label title = new Label("Registered Members");
        title.getStyleClass().add("form-title");

        Label subtitle = new Label("Manage the PhotoClub community");
        subtitle.getStyleClass().add("form-subtitle");

        if (!Session.isAdmin()) {
            Label message = new Label("Access denied.");
            message.getStyleClass().add("profile-label");

            page.getChildren().addAll(title, message);
            return page;
        }

        TableView<User> table = new TableView<>();

        TableColumn<User, Integer> idColumn =
                new TableColumn<>("ID");
        idColumn.setCellValueFactory(
                new PropertyValueFactory<>("id"));

        TableColumn<User, String> nameColumn =
                new TableColumn<>("Full Name");
        nameColumn.setCellValueFactory(
                new PropertyValueFactory<>("fullname"));

        TableColumn<User, String> usernameColumn =
                new TableColumn<>("Username");
        usernameColumn.setCellValueFactory(
                new PropertyValueFactory<>("username"));

        TableColumn<User, String> emailColumn =
                new TableColumn<>("Email");
        emailColumn.setCellValueFactory(
                new PropertyValueFactory<>("email"));

        TableColumn<User, String> roleColumn =
                new TableColumn<>("Role");
        roleColumn.setCellValueFactory(
                new PropertyValueFactory<>("role"));

        table.getColumns().addAll(
                idColumn,
                nameColumn,
                usernameColumn,
                emailColumn,
                roleColumn
        );

        try {
            table.setItems(
                    FXCollections.observableArrayList(
                            MemberService.getAllMembers()
                    )
            );

        } catch (SQLException e) {
            e.printStackTrace();

            Label error = new Label("Could not load members.");
            page.getChildren().add(error);
        }

        page.getChildren().addAll(title, subtitle, table);

        return page;
    }
}