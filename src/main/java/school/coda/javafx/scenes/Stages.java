package school.coda.javafx.scenes;

import javafx.event.Event;
import javafx.scene.Node;
import javafx.stage.Stage;

/**
 * Utilitaires pour manipuler les Stage.
 */
public class Stages {
    public static Stage stageFromEvent(Event event) {
        Node node = (Node) event.getSource();
        Stage stage = (Stage) node.getScene().getWindow();
        return stage;
    }
}
