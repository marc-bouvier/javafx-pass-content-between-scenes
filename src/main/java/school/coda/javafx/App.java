package school.coda.javafx;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {


    @Override
    public void start(Stage stage) throws IOException {

        // Chargement classique d'une page FXML
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("page1-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 320, 240);

        stage.setScene(scene);
        stage.setTitle("Hello!");
        stage.show();
    }


}
