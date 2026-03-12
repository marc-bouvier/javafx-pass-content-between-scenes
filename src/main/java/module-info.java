module school.coda.javafx {
    requires javafx.controls;
    requires javafx.fxml;


    opens school.coda.javafx to javafx.fxml;
    exports school.coda.javafx;
    opens school.coda.javafx.views to javafx.fxml;
    exports school.coda.javafx.views;
    exports school.coda.javafx.scenes;
    opens school.coda.javafx.scenes to javafx.fxml;
}