package subte.ui.impl.javafx;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import subte.ui.i18n.Messages;

/** Application de JavaFX; la aplicación se inicia desde AplicacionConsultas. */
public class MainApp extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/ui/javafx/view/MainWindowSubte.fxml"), Messages.bundle());
        Parent root = loader.load();

        Scene scene = new Scene(root);
        primaryStage.setTitle(Messages.text("app.title"));
        primaryStage.setScene(scene);
        primaryStage.setMinWidth(650);
        primaryStage.setMinHeight(550);
        primaryStage.show();
    }
}
