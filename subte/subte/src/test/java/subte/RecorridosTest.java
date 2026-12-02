package subte;

import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import subte.domain.exception.RutaNoEncontradaException;
import subte.modelo.Estacion;
import subte.modelo.Linea;
import subte.modelo.Tramo;
import subte.negocio.Calculo;
import subte.ui.i18n.Messages;
import subte.ui.impl.javafx.controller.MainWindowSubteController;

/** Casos acordados: diagnosticar fallos sin cambiar la biblioteca histórica. */
class RecorridosTest {
    private record Modelo(Map<String, Estacion> estaciones, Calculo calculador, Linea linea) { }

    private Modelo modelo() {
        var linea = new Linea("L", "Línea de prueba");
        var a = new Estacion("a", "Origen", linea);
        var b = new Estacion("b", "Destino", linea);
        var c = new Estacion("c", "Aislada", linea);
        Map<String, Estacion> estaciones = new TreeMap<>(Map.of("a", a, "b", b, "c", c));
        var calculador = new Calculo(estaciones, List.of(new Tramo(a, b, 3, 1)));
        return new Modelo(estaciones, calculador, linea);
    }

    @Test
    void origenIgualADestinoDevuelveCeroSinTramos() throws Exception {
        var modelo = modelo();
        var calculador = modelo.calculador();
        var recorrido = calculador.rapido(modelo.estaciones().get("a"), modelo.estaciones().get("a"));
        assertTrue(recorrido.isEmpty());
        assertEquals(0, calculador.calcularTiempoTotal(recorrido));
    }

    @Test
    void estacionesDesconectadasInformanQueNoHayRecorrido() {
        var modelo = modelo();
        var calculador = modelo.calculador();
        assertThrows(RutaNoEncontradaException.class,
                () -> calculador.rapido(modelo.estaciones().get("a"), modelo.estaciones().get("c")));
    }

    @Test
    void recorridoInversoConservaConexionYTiempo() throws Exception {
        var modelo = modelo();
        var calculador = modelo.calculador();
        var ida = calculador.rapido(modelo.estaciones().get("a"), modelo.estaciones().get("b"));
        var vuelta = calculador.rapido(modelo.estaciones().get("b"), modelo.estaciones().get("a"));
        assertEquals(1, vuelta.size());
        assertSame(ida.get(0), vuelta.get(0)); // La arista no dirigida se reutiliza.
        assertEquals(3, calculador.calcularTiempoTotal(vuelta));
    }

    @Test
    void presentacionDelRecorridoInversoRespetaOrigenYDestino() throws Exception {
        var modelo = modelo();
        var calculador = modelo.calculador();
        var contexto = subte.aplicacion.ContextoSubte.inicializar(new subte.datos.dao.txt.TxtDAOFactory(
                "datos/linea.txt", "datos/estacion.txt", "datos/tramo.txt"));
        var controlador = new MainWindowSubteController();
        var formato = MainWindowSubteController.class.getDeclaredMethod(
                "formatearRecorrido", List.class, Estacion.class);
        formato.setAccessible(true);
        String texto = (String) formato.invoke(controlador,
                calculador.rapido(modelo.estaciones().get("b"), modelo.estaciones().get("a")),
                modelo.estaciones().get("b"));
        assertTrue(texto.contains(Messages.text("route.step", 1, "L-Destino", "L-Origen", 3)), texto);
    }

    @Test
    void codigosEstablesPermitenConsultarConEstacionesEquivalentes() throws Exception {
        var modelo = modelo();
        var origen = new Estacion("a", "Otra representación del origen", modelo.linea());
        var destino = new Estacion("b", "Otra representación del destino", modelo.linea());
        var recorrido = modelo.calculador().rapido(origen, destino);
        assertEquals(1, recorrido.size());
        assertEquals(3, modelo.calculador().calcularTiempoTotal(recorrido));
        var claves = new java.util.HashSet<Estacion>();
        claves.add(origen);
        origen.setNombre("Nombre actualizado");
        assertTrue(claves.contains(new Estacion("a", "Nombre distinto", modelo.linea())));
    }

    @Test
    void desgloseConservaElCriterioHistoricoDeLineas() {
        var l1 = new Linea("A", "A");
        var l2 = new Linea("B", "B");
        var a = new Estacion("a", "A", l1);
        var b = new Estacion("b", "B", l1);
        var c = new Estacion("c", "C", l2);
        var recorrido = List.of(new Tramo(a, b, 3, 2), new Tramo(b, c, 4, 1));
        Map<String, Estacion> estaciones = Map.of("a", a, "b", b, "c", c);
        var calculador = new Calculo(estaciones, recorrido);
        assertEquals(7, calculador.calcularTiempoTotal(recorrido));
        assertEquals(3, calculador.calcularTiempoEnVagon(recorrido));
        assertEquals(4, calculador.calcularTiempoCaminando(recorrido));
    }
}
