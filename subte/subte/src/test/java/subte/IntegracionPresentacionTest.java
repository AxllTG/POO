package subte;

import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;
import java.util.Properties;
import javax.xml.parsers.DocumentBuilderFactory;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import subte.aplicacion.ContextoSubte;
import subte.datos.dao.txt.TxtDAOFactory;

/** Regresión del ensamblado y los recursos, sin modificar algoritmo ni datos. */
class IntegracionPresentacionTest {
    @Test
    void familiaFileCargaElDatasetCompletoYLaRutaDeReferencia() throws Exception {
        var factory = new TxtDAOFactory("datos/linea.txt", "datos/estacion.txt", "datos/tramo.txt");
        assertEquals(6, factory.getLineaDAO().obtenerTodas().size());
        assertEquals(90, factory.getEstacionDAO().obtenerTodas().size());
        assertEquals(98, factory.getTramoDAO().obtenerTodos().size());
        var contexto = ContextoSubte.inicializar(factory);
        assertEquals(90, contexto.getEstaciones().size());
        assertEquals(13, contexto.getCalculador().calcularTiempoTotal(contexto.getCalculador().rapido(
                contexto.getEstaciones().get("a1"), contexto.getEstaciones().get("c8"))));
    }

    @Test
    void idiomasTienenLasMismasClavesYDistintoTexto() throws Exception {
        Properties es = leer("ui/i18n/labels_es_ES.properties");
        Properties en = leer("ui/i18n/labels_en_US.properties");
        Properties base = leer("ui/i18n/labels.properties");
        assertEquals(es.keySet(), en.keySet());
        assertEquals(base.keySet(), en.keySet());
        assertEquals("Estación de origen:", es.getProperty("route.origin"));
        assertEquals("Origin station:", en.getProperty("route.origin"));
        for (Object key : es.keySet()) {
            var pattern = java.util.regex.Pattern.compile("\\{\\d+\\}");
            assertEquals(pattern.matcher(es.getProperty(key.toString())).results().map(x -> x.group()).toList(),
                    pattern.matcher(en.getProperty(key.toString())).results().map(x -> x.group()).toList(), key.toString());
        }
    }

    @Test
    void fxmlTieneRecursosControladorYCadaReferenciaInyectada() throws Exception {
        var parser = DocumentBuilderFactory.newInstance();
        parser.setNamespaceAware(true);
        var input = getClass().getClassLoader().getResourceAsStream("ui/javafx/view/MainWindowSubte.fxml");
        assertNotNull(input);
        try (input) {
            var document = parser.newDocumentBuilder().parse(input);
            assertEquals("subte.ui.impl.javafx.controller.MainWindowSubteController",
                    document.getDocumentElement().getAttributeNS("http://javafx.com/fxml/1", "controller"));
            Properties labels = leer("ui/i18n/labels.properties");
            var nodes = document.getElementsByTagName("*");
            var ids = new java.util.HashSet<String>();
            for (int i = 0; i < nodes.getLength(); i++) {
                var attrs = nodes.item(i).getAttributes();
                for (int j = 0; j < attrs.getLength(); j++) {
                    var attr = attrs.item(j);
                    if (attr.getNodeValue().startsWith("%")) assertTrue(labels.containsKey(attr.getNodeValue().substring(1)));
                    if (attr.getNodeName().equals("fx:id")) ids.add(attr.getNodeValue());
                }
            }
            assertTrue(ids.containsAll(List.of("cmbOrigen", "cmbDestino", "btnCalcular", "txtResultado", "rbMasRapido", "rbMenosCongestion", "rbMenosTransbordo", "grupoCriterio")));
            var controller = Class.forName("subte.ui.impl.javafx.controller.MainWindowSubteController");
            for (String id : ids) assertNotNull(controller.getDeclaredField(id));
            assertNotNull(controller.getDeclaredMethod("handleCalcularRuta"));
        }
    }

    private Properties leer(String path) throws Exception {
        Properties result = new Properties();
        try (var stream = getClass().getClassLoader().getResourceAsStream(path)) {
            assertNotNull(stream);
            result.load(new InputStreamReader(stream, StandardCharsets.UTF_8));
        }
        return result;
    }
}
