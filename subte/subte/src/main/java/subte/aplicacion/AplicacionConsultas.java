package subte.aplicacion;

import subte.config.DAOLoader;
import subte.datos.dao.DAOFactory;
import subte.ui.api.UIEngine;
import subte.ui.i18n.Messages;

/**
 * Punto de entrada y raíz de composición de la aplicación.
 * Selecciona componentes mediante DAOLoader e inicializa el Singleton
 * ContextoSubte con la fábrica de persistencia. El contexto ensambla los DAO y
 * el calculador compartido antes de iniciar la UI seleccionada.
 * Conoce el ensamblado, sin implementar la lectura de datos ni la consulta de rutas.
 */
public class AplicacionConsultas {

    public static void main(String[] args) {
        try {
            System.out.println(Messages.text("app.start"));

            // 1. Seleccionar la familia de persistencia (Archivos / SQL).
            DAOFactory persistencia = DAOLoader.getFactory();

            // 2. Preparar el contexto en este hilo antes de iniciar cualquier presentación.
            ContextoSubte.inicializar(persistencia);

            // 3. Crear e iniciar Motor de UI configurado (JavaFX / CLI)
            UIEngine uiEngine = DAOLoader.createUIEngine();
            uiEngine.start();

        } catch (Exception e) {
            System.err.println(Messages.text("app.fatal"));
            e.printStackTrace();
            System.exit(1);
        }
    }
}
