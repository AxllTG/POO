package md.datos.dao;

import java.io.IOException;

import md.datos.CargaParametros;
import md.datos.dao.txt.TxtDAOFactory;

public class DAOLoader {

    private static DAOFactory instanciaFabrica;

    public static synchronized DAOFactory getFactory() throws IOException {

        if (instanciaFabrica == null) {

            // Cargar las rutas desde config.properties
            CargaParametros.parametros();

            String origen = CargaParametros.origenDatos();
            if (!"TXT".equals(origen)) {
                // BdDAOFactory todavía devuelve null para servicios y vehículos
                throw new IllegalStateException(
                        "origen.datos=" + origen + " no está soportado todavía; usar TXT");
            }

            // Crear la fábrica que trabaja con archivos TXT
            instanciaFabrica = new TxtDAOFactory(
                    CargaParametros.getArchivoServicios(),
                    CargaParametros.getArchivoVehiculos(),
                    CargaParametros.getArchivoUsuarios()
            );
        }

        return instanciaFabrica;
    }
}
