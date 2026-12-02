package md.datos;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Properties;

public class CargarParametros {

	private static String archivoUsuarios;
	private static String archivoServicios;
	private static String archivoVehiculos;

	private static double latitud1;
	private static double longitud1;
	private static double latitud2;
	private static double longitud2;
	
	public static void parametros() throws IOException {
		Properties prop = new Properties();
		URL recurso = CargarParametros.class.getResource("config.properties");
		if (recurso == null) {
			throw new FileNotFoundException("No se encontró config.properties en el paquete md.datos");
		}

		Path directorioConfiguracion;
		try {
			directorioConfiguracion = Paths.get(recurso.toURI()).getParent();
		} catch (URISyntaxException e) {
			throw new IOException("No se pudo resolver la ubicación de config.properties", e);
		}

		try (InputStream input = recurso.openStream()) {
			prop.load(input);
			archivoUsuarios = resolverArchivo(prop, "usuario", directorioConfiguracion);
			archivoServicios = resolverArchivo(prop, "servicio", directorioConfiguracion);
			archivoVehiculos = resolverArchivo(prop, "vehiculo", directorioConfiguracion);
 
			latitud1 = Double.parseDouble(prop.getProperty("latitud1"));
			longitud1 = Double.parseDouble(prop.getProperty("longitud1"));
			latitud2 = Double.parseDouble(prop.getProperty("latitud2"));
			longitud2 = Double.parseDouble(prop.getProperty("longitud2"));
			
		}
	}

	private static String resolverArchivo(Properties prop, String clave, Path directorioConfiguracion)
			throws IOException {
		String archivo = prop.getProperty(clave);
		if (archivo == null || archivo.isBlank()) {
			throw new IOException("Falta la propiedad '" + clave + "' en config.properties");
		}
		return directorioConfiguracion.resolve(archivo.trim()).normalize().toString();
	}
	
	public static String getArchivoUsuarios() {
		return archivoUsuarios;
	}
 
	public static String getArchivoServicios() {
		return archivoServicios;
	}
 
	public static String getArchivoVehiculos() {
		return archivoVehiculos;
	}
 
	public static double getLatitud1() {
		return latitud1;
	}
 
	public static double getLongitud1() {
		return longitud1;
	}
 
	public static double getLatitud2() {
		return latitud2;
	}
 
	public static double getLongitud2() {
		return longitud2;
	}
}