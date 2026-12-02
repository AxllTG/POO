package md.ui.impl.cli;

import md.aplicacion.AplicacionConsulta;
import md.ui.api.UIEngine;

/** Presentación de consola: delega en el menú existente, sin abrir ventanas ni cargar FXML. */
public class CommandLineInterface implements UIEngine {

	@Override
	public void start() {
		AplicacionConsulta.ejecutarMenu();
	}
}
