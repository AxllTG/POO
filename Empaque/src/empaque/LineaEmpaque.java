package empaque;

public class LineaEmpaque {
    static final int CAPACIDAD_CINTA = 12;
    static final int EQUIPOS = 3;
    static final int PRODUCTOS_POR_EQUIPO = 24;
    static final int PRODUCTOS_POR_CAJA = 6;
    static final long INICIO = System.currentTimeMillis();

    /** Marca de tiempo relativa al inicio de la simulación. */
    static String t() {
        return String.format("[%5.1fs] ", (System.currentTimeMillis() - INICIO) / 1000.0);
    }

    public static void main(String[] args) throws InterruptedException {
        Cinta cinta = new Cinta();

        Empacadora empacadora = new Empacadora(cinta);
        Equipo[] equipos = new Equipo[EQUIPOS];

        empacadora.start();
        for (int i = 0; i < EQUIPOS; i++) {
            equipos[i] = new Equipo(i + 1, cinta);
            equipos[i].start();
        }

        for (Equipo e : equipos) e.join();
        empacadora.join();
        System.out.println(t() + "Simulación finalizada.");
    }
}