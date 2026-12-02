package read;

public class Main {
    static final int LECTORES = 10;
    static final int ESCRITORES = 2;
    static final int ITERACIONES = 3; // veces que cada hilo accede al recurso
    static final long INICIO = System.currentTimeMillis();

    static String t() {
        return String.format("[%5.1fs] ", (System.currentTimeMillis() - INICIO) / 1000.0);
    }

    public static void main(String[] args) throws InterruptedException {
        Recurso recurso = new Recurso();
        Thread[] hilos = new Thread[LECTORES + ESCRITORES];

        for (int i = 0; i < LECTORES; i++) hilos[i] = new Lector(i + 1, recurso);
        for (int i = 0; i < ESCRITORES; i++) hilos[LECTORES + i] = new Escritor(i + 1, recurso);

        for (Thread h : hilos) h.start();
        for (Thread h : hilos) h.join();

        System.out.println(t() + "Simulación finalizada. Dato final = " + recurso.leer());
    }
}