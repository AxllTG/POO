package subte.domain.exception;

/**
 * Excepción base para errores del dominio de la aplicación Subte.
 */
public class SubteException extends Exception {

    public SubteException(String message) {
        super(message);
    }

    public SubteException(String message, Throwable cause) {
        super(message, cause);
    }
}
