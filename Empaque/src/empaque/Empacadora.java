/** Consumidor: 1 s por producto y 3 s extra al cerrar cada caja de 6. */
package empaque;

public class Empacadora extends Thread {
    private final Cinta cinta;

    public Empacadora(Cinta cinta) {
        super("Empacadora");
        this.cinta = cinta;
    }

    @Override
    public void run() {
        int total = LineaEmpaque.EQUIPOS * LineaEmpaque.PRODUCTOS_POR_EQUIPO;
        int enCaja = 0;
        int cajas = 0;
        try {
            for (int i = 1; i <= total; i++) {
                Cinta.Producto p = cinta.retirar();
                Thread.sleep(1000);
                enCaja++;
                System.out.println(LineaEmpaque.t() + "    Empacado: " + p
                        + "  (caja " + (cajas + 1) + ": " + enCaja + "/" + LineaEmpaque.PRODUCTOS_POR_CAJA + ")");

                if (enCaja == LineaEmpaque.PRODUCTOS_POR_CAJA) {
                    System.out.println(LineaEmpaque.t() + "    Cerrando caja " + (cajas + 1) + "...");
                    Thread.sleep(3000);
                    cajas++;
                    enCaja = 0;
                    System.out.println(LineaEmpaque.t() + "    *** Caja " + cajas + " cerrada ("
                            + LineaEmpaque.PRODUCTOS_POR_CAJA + " productos). Cinta: "
                            + cinta.cantidad() + "/" + LineaEmpaque.CAPACIDAD_CINTA);
                }
            }
            System.out.println(LineaEmpaque.t() + "=== La empacadora terminó de empacar los " + total
                    + " productos en " + cajas + " cajas. ===");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}