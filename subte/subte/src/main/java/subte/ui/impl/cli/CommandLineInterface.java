package subte.ui.impl.cli;

import java.util.List;
import java.util.Scanner;
import subte.modelo.Estacion;
import subte.modelo.Tramo;
import subte.aplicacion.ContextoSubte;
import subte.ui.api.UIEngine;
import subte.ui.i18n.Messages;

/** Presentación por consola: textos externos y consultas al modelo compartido. */
public class CommandLineInterface implements UIEngine {
    @Override
    public void start() {
        ContextoSubte contexto = ContextoSubte.getInstancia();
        var calculador = contexto.getCalculador();
        System.out.println(Messages.text("cli.title"));
        List<Estacion> estaciones = new java.util.ArrayList<>(contexto.getEstaciones().values());
        if (estaciones.isEmpty()) {
            System.err.println(Messages.text("cli.empty"));
            return;
        }
        System.out.println(Messages.text("cli.stations"));
        for (int i = 0; i < estaciones.size(); i++) {
            Estacion e = estaciones.get(i);
            String linea = e.getLinea() == null ? Messages.text("station.noLine") : e.getLinea().getNombre();
            System.out.println(Messages.text("cli.station", i + 1, e.getCodigo(), e.getNombre(), linea));
        }
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.print(Messages.text("cli.origin"));
            String origen = scanner.nextLine().trim();
            System.out.print(Messages.text("cli.destination"));
            String destino = scanner.nextLine().trim();
            if (contexto.getEstaciones().get(origen) == null || contexto.getEstaciones().get(destino) == null) {
                System.err.println(Messages.text("error.station"));
                return;
            }
            List<Tramo> resultado = calculador.rapido(contexto.getEstaciones().get(origen), contexto.getEstaciones().get(destino));
            System.out.println(Messages.text("cli.result"));
            System.out.println(Messages.text("cli.route", origen, destino));
            Estacion actual = contexto.getEstaciones().get(origen);
            for (int i = 0; i < resultado.size(); i++) {
                Tramo t = resultado.get(i);
                Estacion siguiente = actual.equals(t.getEstacion1()) ? t.getEstacion2() : t.getEstacion1();
                String clave = actual.getLinea().equals(siguiente.getLinea()) ? "route.step" : "route.step.walking";
                System.out.println(Messages.text(clave, i + 1,
                        actual.getNombre(), siguiente.getNombre(), t.getTiempo()));
                actual = siguiente;
            }
            System.out.println(Messages.text("route.time", calculador.calcularTiempoTotal(resultado)));
        } catch (Exception error) {
            System.err.println(Messages.queryError(error));
            error.printStackTrace(System.err);
        }
    }
}
