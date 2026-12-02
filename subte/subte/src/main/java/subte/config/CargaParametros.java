package subte.config;

import java.io.InputStream;
import java.util.Properties;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Locale;

/**
 * Gestor de Configuración Centralizada de la aplicación.
 * Prioridad: propiedades JVM, variables de entorno, application.properties y valores por defecto.
 */
public class CargaParametros {

    private static final Properties properties = new Properties();

    static {
        try (InputStream is = CargaParametros.class.getClassLoader().getResourceAsStream("application.properties")) {
            if (is != null) {
                properties.load(new InputStreamReader(is, StandardCharsets.UTF_8));
            }
        } catch (Exception e) {
            System.err.println("Advertencia: No se pudo cargar application.properties, usando valores por defecto.");
        }
    }

    public static String getProperty(String key, String defaultValue) {
        String valorJvm = System.getProperty(key);
        if (valorJvm != null) return valorJvm;
        // Permite configurar credenciales fuera del código y del repositorio.
        String nombreEntorno = key.toUpperCase(Locale.ROOT).replace('.', '_');
        String valorEntorno = System.getenv(nombreEntorno);
        return valorEntorno != null ? valorEntorno : properties.getProperty(key, defaultValue);
    }

    public static String getUiType() {
        return getProperty("app.ui.type", "JAVAFX").trim().toUpperCase(Locale.ROOT);
    }

    public static String getPersistenceType() {
        return getProperty("app.persistence.type", "FILE").trim().toUpperCase(Locale.ROOT);
    }

    public static String getArchivoLinea() {
        return getProperty("persistencia.file.linea", "datos/linea.txt");
    }

    public static String getArchivoEstacion() {
        return getProperty("persistencia.file.estacion", "datos/estacion.txt");
    }

    public static String getArchivoTramo() {
        return getProperty("persistencia.file.tramo", "datos/tramo.txt");
    }

    public static String getSqlUrl() {
        return getProperty("persistencia.sql.url", "jdbc:mysql://localhost:3306/subte");
    }

    public static String getSqlUser() {
        return getProperty("persistencia.sql.usuario", "subte_app");
    }

    public static String getSqlPassword() {
        return getProperty("persistencia.sql.password", "");
    }
}
