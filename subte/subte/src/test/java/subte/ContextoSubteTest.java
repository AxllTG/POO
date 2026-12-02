package subte;

import java.util.concurrent.atomic.AtomicInteger;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import subte.domain.exception.SubteException;
import subte.aplicacion.ContextoSubte;
import subte.datos.dao.EstacionDAO;
import subte.datos.dao.LineaDAO;
import subte.datos.dao.DAOFactory;
import subte.datos.dao.TramoDAO;
import subte.datos.dao.txt.TxtDAOFactory;

/** Comprueba el ciclo de vida real sin agregar un reset público al Singleton. */
class ContextoSubteTest {
    @Test
    void publicaSoloUnContextoCompletoYComparteSuModelo() throws Exception {
        assertThrows(IllegalStateException.class, ContextoSubte::getInstancia);
        var incompleta = new TxtDAOFactory("datos/no-existe.txt",
                "datos/estacion.txt", "datos/tramo.txt");
        assertThrows(SubteException.class, () -> ContextoSubte.inicializar(incompleta));
        assertThrows(IllegalStateException.class, ContextoSubte::getInstancia);

        // El arranque es secuencial y ocurre antes de iniciar las presentaciones.
        var factory = new FabricaContada();
        var contexto = ContextoSubte.inicializar(factory);
        assertEquals(3, factory.creaciones.get());
        assertSame(contexto, ContextoSubte.getInstancia());
        assertSame(contexto.getCalculador(), ContextoSubte.getInstancia().getCalculador());
        assertSame(contexto.getEstaciones().get("a1"), ContextoSubte.getInstancia().getEstaciones().get("a1"));
        assertEquals(90, contexto.getEstaciones().size());
        assertEquals(13, contexto.getCalculador().calcularTiempoTotal(contexto.getCalculador().rapido(
                contexto.getEstaciones().get("a1"), contexto.getEstaciones().get("c8"))));
        assertThrows(IllegalStateException.class, () -> ContextoSubte.inicializar(factory));
        assertEquals(3, factory.creaciones.get());
        assertSame(contexto, ContextoSubte.getInstancia());
    }

    private static final class FabricaContada implements DAOFactory {
        private final AtomicInteger creaciones = new AtomicInteger();
        private final DAOFactory delegate = new TxtDAOFactory(
                "datos/linea.txt", "datos/estacion.txt", "datos/tramo.txt");

        public LineaDAO getLineaDAO() {
            creaciones.incrementAndGet();
            return delegate.getLineaDAO();
        }

        public EstacionDAO getEstacionDAO() {
            creaciones.incrementAndGet();
            return delegate.getEstacionDAO();
        }

        public TramoDAO getTramoDAO() {
            creaciones.incrementAndGet();
            return delegate.getTramoDAO();
        }
    }
}
