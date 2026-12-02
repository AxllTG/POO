package subte.aplicacion;

import java.util.Objects;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import subte.modelo.Linea;
import subte.modelo.Estacion;
import subte.modelo.Tramo;
import subte.negocio.Calculo;
import subte.domain.exception.SubteException;
import subte.datos.dao.DAOFactory;

/**
 * Singleton que inicializa y conserva el modelo compartido y su calculador.
 * Las presentaciones consultan las estaciones y el calculador compartidos.
 * La instancia solo se publica al completar la carga. Una segunda inicialización
 * se rechaza. Se inicializa secuencialmente antes de iniciar la presentación;
 * esta versión no contempla inicializaciones concurrentes.
 */
public final class ContextoSubte {
    private static ContextoSubte instancia;
    private final Map<String, Linea> lineas = new TreeMap<>();
    private final Map<String, Estacion> estaciones = new TreeMap<>();
    private final List<Tramo> tramos = new ArrayList<>();
    private final Calculo calculador;

    private ContextoSubte(DAOFactory persistencia) throws SubteException {
        Objects.requireNonNull(persistencia, "La fábrica de persistencia es obligatoria.");
        try {
            // Leer DTO y reconstruir referencias compartidas: líneas, estaciones, tramos.
            var lineasDto = persistencia.getLineaDAO().obtenerTodas();
            var estacionesDto = persistencia.getEstacionDAO().obtenerTodas();
            var tramosDto = persistencia.getTramoDAO().obtenerTodos();
            for (var dto : lineasDto) {
                lineas.put(dto.getCodigo(), new Linea(dto.getCodigo(), dto.getNombre()));
            }
            for (var dto : estacionesDto) {
                estaciones.put(dto.getCodigo(), new Estacion(dto.getCodigo(), dto.getNombre(),
                        lineas.get(dto.getCodigoLinea())));
            }
            for (var dto : tramosDto) {
                var origen = estaciones.get(dto.getCodigoEstacion1());
                var destino = estaciones.get(dto.getCodigoEstacion2());
                if (origen != null && destino != null) {
                    // Orden de inserción histórico: agregar al principio.
                    tramos.add(0, new Tramo(origen, destino, dto.getTiempo(), dto.getTipo()));
                }
            }
            calculador = new Calculo(estaciones, tramos);
        } catch (Exception e) {
            throw new SubteException("Error al cargar la persistencia y mapear objetos de dominio: "
                    + e.getMessage(), e);
        }
    }

    /** Inicialización explícita al arrancar; si falla, se permite reintentar. */
    public static ContextoSubte inicializar(DAOFactory persistencia)
            throws SubteException {
        if (instancia != null) {
            throw new IllegalStateException("El contexto de Subte ya fue inicializado.");
        }
        instancia = new ContextoSubte(persistencia);
        return instancia;
    }

    /** Obtiene el único contexto completo; no inicia lecturas de datos ocultas. */
    public static ContextoSubte getInstancia() {
        if (instancia == null) {
            throw new IllegalStateException("Debe inicializar el contexto de Subte antes de utilizarlo.");
        }
        return instancia;
    }

    public Map<String, Linea> getLineas() { return lineas; }

    public Map<String, Estacion> getEstaciones() { return estaciones; }

    public List<Tramo> getTramos() { return tramos; }

    public Calculo getCalculador() { return calculador; }
}
