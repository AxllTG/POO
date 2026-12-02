package read;

import java.util.Random;

public class Escritor extends Thread {
    private final int id;
    private final Recurso recurso;
    private final Random rnd = new Random();

    public Escritor(int id, Recurso recurso) {
        super("Escritor-" + id);
        this.id = id;
        this.recurso = recurso;
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < Main.ITERACIONES; i++) {
                Thread.sleep(500 + rnd.nextInt(1500));
                System.out.println(Main.t() + "Escritor " + id + " solicita escritura");
                recurso.getLock().lockWrite();
                System.out.println(Main.t() + "  ==> Escritor " + id + " COMIENZA a escribir");
                Thread.sleep(3000 + rnd.nextInt(2001)); // 3 a 5 segundos
                recurso.escribir();
                System.out.println(Main.t() + "  <== Escritor " + id + " TERMINA de escribir (dato = " + recurso.leer() + ")");
                recurso.getLock().unlockWrite();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}