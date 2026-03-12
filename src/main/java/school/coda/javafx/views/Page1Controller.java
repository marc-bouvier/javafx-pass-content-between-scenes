package school.coda.javafx.views;

import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import school.coda.javafx.App;
import school.coda.javafx.scenes.Scenes;
import school.coda.javafx.scenes.Stages;

import java.io.IOException;

public class Page1Controller {

    @FXML
    private TextField text;

    @FXML
    protected void onNextPage(Event event) throws IOException {

        // Récupération du stage
        Node node = (Node) event.getSource();
        Stage stage = (Stage) node.getScene().getWindow();

        // Chargement de la nouvelle page
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("page2-view.fxml"));
        Parent fxmlPage = fxmlLoader.load();

        // Initialiser les informations
        // qu'on veut transmettre au controller de la page
        Page2Controller controller = fxmlLoader.getController();
        controller.initializeData(text.getText());

        // Créer une scène avec la page fxml configurée
        Scene scene = new Scene(fxmlPage, 320, 240);
        stage.setScene(scene);

        // On pourrait aussi utiliser les méthodes utilitaires
        // que j'ai créées pour éviter de trop répéter le code
//        Stage stage = Stages.stageFromEvent(event);
//        Scene scene = Scenes.page2Scene(text.getText());
//        stage.setScene(scene);
    }

}
