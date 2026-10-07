package I18NFX;

import java.util.Locale;
import java.util.ResourceBundle;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class EjemploI18NFX extends Application {

	// Componentes de la interfaz
	private Label lblWelcome;
	private Label lblMessage;
	private Label lblNewMessage;
	private Button btnAction;
	private ComboBox<String> comboLanguage;

	private Stage stage;

	// Recurso de internacionalización
	private ResourceBundle bundle;

	// Opciones del selector con banderas (Emojis Unicode)
	private static final String[] LANGUAGES = { "🇪🇸 Español", "🇬🇧 English", "🇫🇷 Français", "🇷🇺 Русский",
			"🇵🇾 Avañe'ẽ (Guaraní)" };

	// Códigos de idioma en el mismo orden que LANGUAGES
	// (Ojo: ruso es "ru"; en el original estaba "rs", que no es válido)
	private static final String[] LOCALE_TAGS = { "es", "en", "fr", "ru", "gn" };

	@Override
	public void start(Stage primaryStage) {
		this.stage = primaryStage;

		// Instanciar los componentes
		lblWelcome = new Label();
		lblMessage = new Label();
		lblNewMessage = new Label();
		btnAction = new Button();

		comboLanguage = new ComboBox<>();
		comboLanguage.getItems().addAll(LANGUAGES);

		// Escuchador para detectar cuando el usuario cambia el idioma
		comboLanguage.setOnAction(e -> {
			int selectedIndex = comboLanguage.getSelectionModel().getSelectedIndex();
			if (selectedIndex >= 0) {
				actualizarIdioma(Locale.forLanguageTag(LOCALE_TAGS[selectedIndex]));
			}
		});

		// Layout (equivalente al FlowLayout centrado con separación de 15)
		VBox root = new VBox(15, comboLanguage, lblWelcome, lblMessage, lblNewMessage, btnAction);
		root.setAlignment(Pos.CENTER);
		root.setPadding(new Insets(15));

		stage.setScene(new Scene(root, 400, 260));
		stage.centerOnScreen();

		// Cargar idioma por defecto (Español)
		comboLanguage.getSelectionModel().select(0); // dispara actualizarIdioma
		stage.show();
	}

	/**
	 * Método para recargar el ResourceBundle y actualizar los textos de la GUI
	 */
	private void actualizarIdioma(Locale locale) {
		// Cargar el paquete correspondiente al nuevo Locale
		bundle = ResourceBundle.getBundle("MessagesBundle", locale);

		// Actualizar los textos de la interfaz gráfica
		stage.setTitle(bundle.getString("app.title"));
		lblWelcome.setText(bundle.getString("label.welcome"));
		lblMessage.setText(bundle.getString("label.message"));
		lblNewMessage.setText(bundle.getString("label.newMessage"));
		btnAction.setText(bundle.getString("button.action"));
	}

	public static void main(String[] args) {
		launch(args);
	}
}
