module benjaddi.ayoub.iniciosesion {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.base;

    opens benjaddi.ayoub.iniciosesion to javafx.fxml;
    exports benjaddi.ayoub.iniciosesion;
}
