package subte.ui.impl.javafx.controller;

import java.util.List;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.control.TextArea;
import subte.modelo.Estacion;
import subte.modelo.Tramo;
import subte.aplicacion.ContextoSubte;
import subte.ui.i18n.Messages;
import javafx.util.StringConverter;

/**
 * Controlador de la vista JavaFX.
 * Obtiene el contexto compartido y solicita los cálculos al modelo.
 * No crea DAO ni accede directamente al grafo; sí conoce el contexto, las entidades
 * utilizadas en la vista, la utilidad Messages y los componentes de JavaFX.
 */
public class MainWindowSubteController {

    @FXML private ComboBox<Estacion> cmbOrigen;
    @FXML private ComboBox<Estacion> cmbDestino;
    @FXML private Button btnCalcular;
    @FXML private TextArea txtResultado;
    @FXML private RadioButton rbMasRapido;
    @FXML private RadioButton rbMenosCongestion;
    @FXML private RadioButton rbMenosTransbordo;
    @FXML private ToggleGroup grupoCriterio;

    private final ContextoSubte contexto = ContextoSubte.getInstancia();

    @FXML
    private void initialize() {
        cargarEstaciones();
    }

    private void cargarEstaciones() {
        List<Estacion> estaciones = new java.util.ArrayList<>(contexto.getEstaciones().values());
        cmbOrigen.setItems(FXCollections.observableArrayList(estaciones));
        cmbDestino.setItems(FXCollections.observableArrayList(estaciones));
        // La representación visible corresponde a presentación, no a Estacion.toString().
        StringConverter<Estacion> converter = new StringConverter<>() {
            @Override public String toString(Estacion estacion) {
                if (estacion == null) return "";
                String linea = estacion.getLinea() == null
                        ? Messages.text("station.noLine") : estacion.getLinea().getNombre();
                return Messages.text("station.display", estacion.getNombre(), linea);
            }
            @Override public Estacion fromString(String value) {
                throw new UnsupportedOperationException("Non-editable station selector");
            }
        };
        cmbOrigen.setConverter(converter);
        cmbDestino.setConverter(converter);
    }

    @FXML
    private void handleCalcularRuta() {
        Estacion origen = cmbOrigen.getValue();
        Estacion destino = cmbDestino.getValue();

        if (origen == null || destino == null) {
            mostrarAlerta(Messages.text("alert.warning"), Messages.text("error.selection"), Alert.AlertType.WARNING);
            return;
        }

        try {
            List<Tramo> recorrido = contexto.getCalculador().rapido(origen, destino);
            txtResultado.setText(formatearRecorrido(recorrido, origen));

        } catch (Exception e) {
            mostrarAlerta(Messages.text("alert.error"), Messages.queryError(e), Alert.AlertType.ERROR);
            e.printStackTrace(System.err);
        }
    }

    /** Solo formato de presentación: los tiempos se solicitan al calculador del modelo. */
    private String formatearRecorrido(List<Tramo> recorrido, Estacion inicio) {
        StringBuilder texto = new StringBuilder(Messages.text("route.recommended")).append("\n\n");
        Estacion actual = inicio;
        for (int i = 0; i < recorrido.size(); i++) {
            Tramo tramo = recorrido.get(i);
            Estacion siguiente = actual.equals(tramo.getEstacion1())
                    ? tramo.getEstacion2() : tramo.getEstacion1();
            String origen = actual.getLinea().getCodigo() + "-" + actual.getNombre();
            String destino = siguiente.getLinea().getCodigo() + "-" + siguiente.getNombre();
            String clave = actual.getLinea().equals(siguiente.getLinea())
                    ? "route.step" : "route.step.walking";
            texto.append(Messages.text(clave, i + 1, origen, destino, tramo.getTiempo())).append("\n");
            actual = siguiente;
        }
        texto.append("\n").append(Messages.text("route.summary")).append("\n")
                .append(Messages.text("route.time", contexto.getCalculador().calcularTiempoTotal(recorrido))).append("\n")
                .append(Messages.text("route.wagon", contexto.getCalculador().calcularTiempoEnVagon(recorrido))).append("\n")
                .append(Messages.text("route.walking", contexto.getCalculador().calcularTiempoCaminando(recorrido)));
        return texto.toString();
    }

    private void mostrarAlerta(String titulo, String contenido, Alert.AlertType tipo) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(contenido);
        alert.showAndWait();
    }
}
