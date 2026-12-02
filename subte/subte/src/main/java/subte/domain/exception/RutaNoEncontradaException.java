package subte.domain.exception;

/**
 * Excepción lanzada cuando no existe ruta válida entre las estaciones de origen y destino.
 */
public class RutaNoEncontradaException extends SubteException {

    public RutaNoEncontradaException(String origen, String destino) {
        super("No se encontró una ruta válida entre la estación '" + origen + "' y la estación '" + destino + "'.");
    }
}
