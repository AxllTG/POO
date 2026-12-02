package subte.ui.impl.javafx;

import javafx.application.Application;
import subte.ui.api.UIEngine;

/** Adapta el arranque de la presentación al ciclo de vida de JavaFX. */
public class JavaFXUserInterface implements UIEngine {
    @Override
    public void start() {
        Application.launch(MainApp.class);
    }
}
