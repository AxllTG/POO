package subte.config;

import subte.datos.dao.DAOFactory;

import subte.datos.dao.txt.TxtDAOFactory;
import subte.datos.dao.bd.BdDAOFactory;
import subte.ui.api.UIEngine;
import subte.ui.i18n.Messages;
import subte.ui.impl.cli.CommandLineInterface;

/**
 * Fábrica simple que selecciona componentes concretos según CargaParametros.
 *
 * Colabora con AplicacionConsultas en la composición de la aplicación: selecciona una fábrica
 * concreta de persistencia y una implementación de UIEngine. AplicacionConsultas inicializa
 * ContextoSubte, que solicita los DAO y conserva las entidades y el calculador compartidos.
 * Las fábricas de cada familia deciden qué implementaciones de DAO construir.
 *
 * DAOFactory y sus implementaciones constituyen Abstract Factory.
 * Los métodos static de selección de esta clase no son, por ese solo hecho,
 * Factory Method de GoF. Tampoco constituyen un contenedor IoC completo:
 * la construcción y la entrega de colaboradores se realizan manualmente.
 *
 * Un motor compatible con las consultas JDBC reutiliza la familia SQL cambiando
 * la URL y el driver. Otra tecnología puede necesitar una nueva familia y una
 * modificación del selector; no se promete extensibilidad sin cambios locales.
 */
public class DAOLoader {

    public static DAOFactory getFactory() {
        String type = CargaParametros.getPersistenceType();
        switch (type) {
            case "FILE":
                return new TxtDAOFactory(
                        CargaParametros.getArchivoLinea(),
                        CargaParametros.getArchivoEstacion(),
                        CargaParametros.getArchivoTramo());
            case "SQL":
                return new BdDAOFactory(
                        CargaParametros.getSqlUrl(),
                        CargaParametros.getSqlUser(),
                        CargaParametros.getSqlPassword());
            default:
                throw new IllegalStateException("Tipo de persistencia no soportado: " + type);
        }
    }

    public static UIEngine createUIEngine() {
        String uiType = CargaParametros.getUiType();
        if ("JAVAFX".equals(uiType)) {
            try {
                // Evita una referencia directa del selector a la clase concreta.
                // El proyecto completo sigue necesitando JavaFX para compilar su implementación.
                Class<?> clazz = Class.forName("subte.ui.impl.javafx.JavaFXUserInterface");
                return (UIEngine) clazz.getDeclaredConstructor().newInstance();
            } catch (Exception | LinkageError e) {
                System.err.println(Messages.text("ui.fallback"));
                e.printStackTrace(System.err);
            }
        }
        if (!"CLI".equals(uiType) && !"JAVAFX".equals(uiType)) {
            throw new IllegalStateException("Tipo de interfaz no soportado: " + uiType);
        }
        return new CommandLineInterface();
    }
}
