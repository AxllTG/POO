package subte;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIf;
import static org.junit.jupiter.api.Assertions.*;
import subte.config.CargaParametros;
import subte.config.DAOLoader;
import subte.aplicacion.ContextoSubte;
import subte.datos.dao.DAOFactory;
import subte.datos.dao.txt.TxtDAOFactory;
import subte.datos.dao.bd.BdDAOFactory;

/**
 * Contrato común de integración JDBC: ejecutar contra cada servidor preparado.
 * mvn -Dsubte.jdbc.test=true -Dpersistencia.sql.url=jdbc:postgresql://localhost:5432/subte test
 * MySQL usa la misma opción con su URL. subte.mysql.test se conserva como alias.
 */
@EnabledIf("habilitada")
class IntegracionJdbcTest {
    static boolean habilitada() {
        return Boolean.getBoolean("subte.jdbc.test") || Boolean.getBoolean("subte.mysql.test");
    }

    private DAOFactory sql() {
        return new BdDAOFactory(CargaParametros.getSqlUrl(), CargaParametros.getSqlUser(), CargaParametros.getSqlPassword());
    }

    @Test
    void fabricaSeleccionadaPorConfiguracionCreaLaFamiliaJdbc() throws Exception {
        String anterior = System.getProperty("app.persistence.type");
        try {
            System.setProperty("app.persistence.type", "SQL");
            var factory = DAOLoader.getFactory();
            assertInstanceOf(BdDAOFactory.class, factory);
            assertEquals(6, factory.getLineaDAO().obtenerTodas().size());
            assertEquals(90, factory.getEstacionDAO().obtenerTodas().size());
            assertEquals(98, factory.getTramoDAO().obtenerTodos().size());
        } finally {
            if (anterior == null) System.clearProperty("app.persistence.type");
            else System.setProperty("app.persistence.type", anterior);
        }
    }

    @Test
    void jdbcDevuelveLosMismosValoresQueLosArchivosIncluidoTipoDeTramo() throws Exception {
        var file = new TxtDAOFactory("datos/linea.txt", "datos/estacion.txt", "datos/tramo.txt");
        var jdbc = sql();
        assertEquals(file.getLineaDAO().obtenerTodas().stream()
                .map(x -> List.of(x.getCodigo(), x.getNombre())).sorted(ORDEN).toList(),
                jdbc.getLineaDAO().obtenerTodas().stream()
                .map(x -> List.of(x.getCodigo(), x.getNombre())).sorted(ORDEN).toList());
        assertEquals(file.getEstacionDAO().obtenerTodas().stream()
                .map(x -> List.of(x.getCodigo(), x.getNombre(), x.getCodigoLinea())).sorted(ORDEN).toList(),
                jdbc.getEstacionDAO().obtenerTodas().stream()
                .map(x -> List.of(x.getCodigo(), x.getNombre(), x.getCodigoLinea())).sorted(ORDEN).toList());
        // Conservar duplicados, tiempos y tipos, además de comprobar los conteos.
        assertEquals(file.getTramoDAO().obtenerTodos().stream()
                .map(x -> List.of(x.getCodigoEstacion1(), x.getCodigoEstacion2(),
                        String.valueOf(x.getTiempo()), String.valueOf(x.getTipo()))).sorted(ORDEN).toList(),
                jdbc.getTramoDAO().obtenerTodos().stream()
                .map(x -> List.of(x.getCodigoEstacion1(), x.getCodigoEstacion2(),
                        String.valueOf(x.getTiempo()), String.valueOf(x.getTipo()))).sorted(ORDEN).toList());
    }

    private static final java.util.Comparator<List<String>> ORDEN =
            java.util.Comparator.comparing(x -> String.join("\u0000", x));

    @Test
    void contextoReconstruyeElModeloDesdeJdbcYCalculaLaRutaDeReferencia() throws Exception {
        var factory = sql();
        var contexto = ContextoSubte.inicializar(factory);
        assertEquals(90, contexto.getEstaciones().size());
        assertEquals(13, contexto.getCalculador().calcularTiempoTotal(contexto.getCalculador().rapido(
                contexto.getEstaciones().get("a1"), contexto.getEstaciones().get("c8"))));
    }
}
