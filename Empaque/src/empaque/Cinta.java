package empaque;

import java.util.ArrayDeque;
import java.util.Queue;

/** Cinta de empaque: monitor con capacidad acotada. */
public class Cinta {

    /** Producto que viaja por la cinta. */
    public static class Producto {
        final int equipo;
        final int numero;

        Producto(int equipo, int numero) {
            this.equipo = equipo;
            this.numero = numero;
        }

        @Override
        public String toString() {
            return "Producto " + numero + " del Equipo " + equipo;
        }
    }

    private final Queue<Producto> productos = new ArrayDeque<>();

    public synchronized void depositar(Producto p) throws InterruptedException {
        while (productos.size() == LineaEmpaque.CAPACIDAD_CINTA) {
            System.out.println(LineaEmpaque.t() + "Cinta llena (" + LineaEmpaque.CAPACIDAD_CINTA
                    + "). Equipo " + p.equipo + " espera para depositar el producto " + p.numero);
            wait();
        }
        productos.add(p);
        System.out.println(LineaEmpaque.t() + "Ingresa a la cinta: " + p
                + "  | En cinta: " + productos.size() + "/" + LineaEmpaque.CAPACIDAD_CINTA);
        notifyAll();
    }

    public synchronized Producto retirar() throws InterruptedException {
        while (productos.isEmpty()) {
            wait();
        }
        Producto p = productos.poll();
        notifyAll();
        return p;
    }

    public synchronized int cantidad() {
        return productos.size();
    }
}