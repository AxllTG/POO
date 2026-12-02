package subte.modelo;

import java.util.Objects;

/**
 * Entidad pura del dominio que representa una conexión/tramo entre dos estaciones.
 */
public class Tramo {

    private Estacion estacion1;
    private Estacion estacion2;
    private int tiempo;
    private int tipo;

    public Tramo(Estacion estacion1, Estacion estacion2, int tiempo, int tipo) {
        this.estacion1 = estacion1;
        this.estacion2 = estacion2;
        this.tiempo = tiempo;
        this.tipo = tipo;
    }

    public Estacion getEstacion1() {
        return estacion1;
    }

    public void setEstacion1(Estacion estacion1) {
        this.estacion1 = estacion1;
    }

    public Estacion getEstacion2() {
        return estacion2;
    }

    public void setEstacion2(Estacion estacion2) {
        this.estacion2 = estacion2;
    }

    public int getTiempo() {
        return tiempo;
    }

    public void setTiempo(int tiempo) {
        this.tiempo = tiempo;
    }

    public int getTipo() {
        return tipo;
    }

    public void setTipo(int tipo) {
        this.tipo = tipo;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Tramo tramo = (Tramo) o;
        return tiempo == tramo.tiempo &&
                tipo == tramo.tipo &&
                ((Objects.equals(estacion1, tramo.estacion1) && Objects.equals(estacion2, tramo.estacion2)) ||
                 (Objects.equals(estacion1, tramo.estacion2) && Objects.equals(estacion2, tramo.estacion1)));
    }

    @Override
    public int hashCode() {
        return Objects.hash(estacion1, estacion2, tiempo, tipo);
    }

    @Override
    public String toString() {
        return estacion1.getNombre() + " <--> " + estacion2.getNombre() + " (" + tiempo + " min)";
    }
}
