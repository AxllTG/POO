package pruebas;

import junit.framework.TestCase;
import inmobiliarias.*;

public class PruebaInmobiliariasJUnit extends TestCase {

	private Inmueble membrillar, boyaca, artigas, neuquen;
	// nuevos inmuebles de tipo Campo:
	private Inmueble campoCercano, campoLejano;
	private Inmobiliaria sucasa, flores;
	
	protected void setUp( ) throws Exception {
		// creaci�n de objetos de prueba
		membrillar = new Terreno ("Membrillar 255", 85.3, 4, 82000, true);
		boyaca = new Casa ("Boyac� 1244", 144.3, 5, 124300, true, true, false, 253);
		artigas = new Departamento ("Artigas 1366", 95.2, 3, 93700, false, true);
		neuquen = new Departamento ("Neuqu�n 3455", 129.4, 5, 128400, true, true);
		// campos de prueba: uno a menos de 100km y otro a 100km o mas de la ciudad
		campoCercano = new Campo ("Ruta 3 Km 40", 500000, 90000, "Trelew", 40);
		campoLejano = new Campo ("Ruta 25 Km 300", 800000, 150000, "Rawson", 180);
		sucasa = new Inmobiliaria ("Su casa", 3, 3);
		flores = new Inmobiliaria ("Flores", 3, 1.5);
		// carga de inmobiliarias
		sucasa.agregarInmueble(membrillar);
		sucasa.agregarInmueble(neuquen);
		flores.agregarInmueble(boyaca);
		flores.agregarInmueble(artigas);
}

	public void testComisionVendedor( ) {
		// en terrenos la comisi�n es del 1%
		assertEquals (82000*0.01, membrillar.comisionVendedor( ), 1E-4);
		// en casas con jard�n y sin pileta la comisi�n es del 1%
		assertEquals (124300*0.01, boyaca.comisionVendedor( ), 1E-4);
		// en departamentos sin cochera la comisi�n es del 1,1%
		assertEquals (93700*0.011, artigas.comisionVendedor( ), 1E-4);
		// en departamentos con cochera la comisi�n es del 0,9%
		assertEquals (128400*0.009, neuquen.comisionVendedor( ), 1E-4);
	}
	
	public void testBeneficioCartera( ) {
		final double beneficiosMembrillar = 82000 * (0.06-0.01);
		final double beneficiosNeuquen = 128400 * (0.06-0.009);
		assertEquals (beneficiosMembrillar + beneficiosNeuquen,
 					sucasa.beneficioEsperadoCartera( ), 1E-4);
		final double beneficiosBoyaca = 124300 * (0.045-0.01);
		final double beneficiosArtigas = 93700 * (0.045-0.011);
		assertEquals (beneficiosBoyaca + beneficiosArtigas,
 					flores.beneficioEsperadoCartera( ), 1E-4);
		// no hae inmuebles reservados:
		assertEquals (0, sucasa.beneficioEsperadoReservados( ), 1E-4);
		assertEquals (0, flores.beneficioEsperadoReservados( ), 1E-4);
		// reservamos dos inmuebles y vemos qu� pasa:
		membrillar.reservar( );
		artigas.reservar( );
		assertEquals (beneficiosMembrillar, sucasa.beneficioEsperadoReservados( ), 1E-4);
		assertEquals (beneficiosArtigas, flores.beneficioEsperadoReservados( ), 1E-4);
	}

	public void testComisionVendedorCampo( ) {
		// campo a menos de 100km: comision del 10%
		assertEquals (90000*0.10, campoCercano.comisionVendedor( ), 1E-4);
		// campo a 100km o mas: comision del 5%
		assertEquals (150000*0.05, campoLejano.comisionVendedor( ), 1E-4);
	}

	public void testBeneficioCarteraConCampo( ) {
		// se arma una inmobiliaria nueva para no afectar sucasa ni flores
		Inmobiliaria rural = new Inmobiliaria ("Rural", 3, 3);
		rural.agregarInmueble(campoCercano);
		rural.agregarInmueble(campoLejano);

		final double beneficiosCampoCercano = 90000 * (0.06-0.10);
		final double beneficiosCampoLejano = 150000 * (0.06-0.05);
		assertEquals (beneficiosCampoCercano + beneficiosCampoLejano,
				rural.beneficioEsperadoCartera( ), 1E-4);

		// sin reservas todavia
		assertEquals (0, rural.beneficioEsperadoReservados( ), 1E-4);

		// reservamos el campo lejano y verificamos
		campoLejano.reservar( );
		assertEquals (beneficiosCampoLejano, rural.beneficioEsperadoReservados( ), 1E-4);

		// si se vende, deja de contar en el beneficio esperado de la cartera
		campoCercano.vender( );
		assertEquals (beneficiosCampoLejano, rural.beneficioEsperadoCartera( ), 1E-4);
	}
	

	
}