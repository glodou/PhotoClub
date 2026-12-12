package components;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;

public class Footer {

    public HBox getView(){

        HBox footer= new HBox();
        footer.setAlignment(Pos.CENTER);
        footer.setPadding(new Insets(15));
        footer.getStyleClass().add("footer");

        Label copyright = new Label("© 2026 Kadro Photography Club");

        footer.getChildren().add(copyright);

        return footer;
    }
}
