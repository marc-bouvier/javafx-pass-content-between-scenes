package school.coda.javafx.scenes;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import school.coda.javafx.App;
import school.coda.javafx.views.Page2Controller;

import java.io.IOException;

/**
 * Utilitaires pour charger des scènes correspondant à des pages FXML.
 */
public class Scenes {
    private static final String PAGE_1_VIEW_FXML = "page1-view.fxml";
    protected static final String PAGE_2_VIEW_FXML = "page2-view.fxml";


    public static Scene page1Scene() {
        try {

            FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(PAGE_1_VIEW_FXML));
            return new Scene(fxmlLoader.load(), 320, 240);

        } catch (IOException e) {
            throw new CannotLoadFxmlFile(e);
        }
    }


    /**
     * Crée la scène de la page 2
     *
     * @param text texte à initialiser dans la page 2
     * @return scène
     */
    public static Scene page2Scene(String text) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(PAGE_2_VIEW_FXML));
            Parent load = fxmlLoader.load();

            // Initialiser les informations
            // qu'on veut transmettre à la vue suivante
            Page2Controller controller = fxmlLoader.getController();
            controller.initializeData(text);

            Scene scene = new Scene(load, 320, 240);
            return scene;

        } catch (IOException e) {
            throw new CannotLoadFxmlFile(e);
        }
    }

}
