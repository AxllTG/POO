package empaque;
import java.util.Random;

/** Productor: deposita un producto en la cinta cada 2 a 3 segundos. */
public class Equipo extends Thread {
    private final int id;
    private final Cinta cinta;
    private final Random rnd = new Random();

    public Equipo(int id, Cinta cinta) {
        super("Equipo-" + id);
        this.id = id;
        this.cinta = cinta;
    }

    @Override
    public void run() {
        try {
            for (int i = 1; i <= LineaEmpaque.PRODUCTOS_POR_EQUIPO; i++) {
                Thread.sleep(2000 + rnd.nextInt(1001));
                cinta.depositar(new Cinta.Producto(id, i));
            }
            System.out.println(LineaEmpaque.t() + ">>> Equipo " + id + " terminó de producir sus "
                    + LineaEmpaque.PRODUCTOS_POR_EQUIPO + " productos.");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}