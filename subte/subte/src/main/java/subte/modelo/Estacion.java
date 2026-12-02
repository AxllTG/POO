package subte.modelo;

import java.util.Objects;

/**
 * Entidad pura del dominio que representa una Estación de Subte.
 */
public class Estacion {

    private final String codigo;
    private String nombre;
    private Linea linea;

    public Estacion(String codigo, String nombre, Linea linea) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.linea = linea;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Linea getLinea() {
        return linea;
    }

    public void setLinea(Linea linea) {
        this.linea = linea;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Estacion estacion = (Estacion) o;
        return Objects.equals(codigo, estacion.codigo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigo);
    }

    @Override
    public String toString() {
        String lineaNombre = (linea != null) ? linea.getNombre() : "Sin Línea";
        return nombre + " [" + lineaNombre + "]";
    }
}
