package pruebas;

import carlosfontela.utilidades.DiaSemana;
import carlosfontela.utilidades.FechaDC;
import carlosfontela.utilidades.Numerable;
import carlosfontela.utilidades.Tiempo;
import carlosfontela.utilidades.UtilidadesNumerables;

public class PruebaNumerables {

	public static void main(String[] p) {
		Numerable dm1 = new FechaDC(11, 12, 2009);
		Numerable dm2 = new FechaDC(24, 5, 2009);
		Numerable ds1 = new DiaSemana(2);
		Numerable ds2 = new DiaSemana(5);
		Numerable t1 = new Tiempo(15, 38, 45);
		Numerable t2 = new Tiempo(6, 5, 0);

		System.out.println(UtilidadesNumerables.mayor(dm1, ds1));

		System.out.println(UtilidadesNumerables.suma(dm1, ds1));

		// e) prueba del método mostrar():
		System.out.println(dm1.mostrar());
		System.out.println(dm2.mostrar());
		System.out.println(ds1.mostrar());
		System.out.println(ds2.mostrar());
		System.out.println(t1.mostrar());
		System.out.println(t2.mostrar());

		// f) se agregan los objetos Tiempo al arreglo:
		Numerable[] v = new Numerable[6];
		v[0] = dm1;
		v[1] = dm2;
		v[2] = ds1;
		v[3] = ds2;
		v[4] = t1;
		v[5] = t2;

		System.out.println("Vector ordenado?: " + UtilidadesNumerables.ordenardo(v));

		UtilidadesNumerables.ordenar(v);

		for (int i = 0; i < v.length; i++) {
			System.out.println(v[i].mostrar());
		}

		System.out.println("Vector ordenado?: " + UtilidadesNumerables.ordenardo(v));

	}
}