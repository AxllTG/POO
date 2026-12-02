package md.ui.impl.javafx;

import javafx.application.Application;
import md.ui.api.UIEngine;

public class JavaFXUserInterface implements UIEngine {

	@Override
	public void start() {
		// launch se ejecuta una sola vez por proceso; MainApp.start(Stage) arma la ventana
		Application.launch(MainApp.class);
	}
}
