package school.coda.javafx.views;

import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import school.coda.javafx.scenes.Scenes;
import school.coda.javafx.scenes.Stages;

import java.net.URL;
import java.util.ResourceBundle;

public class Page2Controller implements Initializable {

    @FXML
    private Text text;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        text.setFont(
                Font.font("Arial",
                        FontWeight.EXTRA_BOLD,
                        FontPosture.ITALIC,
                        48)
        );
    }

    public void initializeData(String text) {
        this.text.setText(text);
    }

    @FXML
    private void returnToPage1(Event e) {

        // Chargement avec les méthodes utilitaires que j'ai écrites
        // pour éviter de trop répéter le code
        Stage stage = Stages.stageFromEvent(e);
        Scene scene = Scenes.page1Scene();
        stage.setScene(scene);
    }
}
