// Inmobiliaria.java
package inmobiliarias;

import java.util.ArrayList;
import java.util.List;

public class Inmobiliaria {
	private String nombre;
	private final int maximoInmuebles = 100;
	private List<Inmueble> inmuebles;
	private double comisionClienteCompra;
	private double comisionClienteVenta;

	public Inmobiliaria (String nombre,
 			double comisionClienteCompra, double comisionClienteVenta) {
		this.nombre = nombre;
		this.inmuebles = new ArrayList<Inmueble>( );
		this.comisionClienteCompra = comisionClienteCompra;
		this.comisionClienteVenta = comisionClienteVenta;
	}

	public String getNombre( ) {
		return nombre;
	}

	public int getCantidadInmuebles( ) {
		return inmuebles.size( );
	}

	public void agregarInmueble (Inmueble inmueble) {
		if (inmuebles.size( ) == maximoInmuebles) {
			System.out.println ("Se superó el máximo de inmuebles para esta inmobiliaria");
			return;
		}
		inmuebles.add(inmueble);
	}

	private int posicionInmueble (Inmueble x) {
		return inmuebles.indexOf(x);
	}

	public void quitarInmueble (Inmueble x) {
		int pos = posicionInmueble(x);
		if (pos > -1)	// encontró el inmueble
			inmuebles.remove(pos);
	}

	public void imprimirDatos ( ) {
		System.out.println ("Inmobiliaria: " + this.getNombre( ));
		for (Inmueble inmueble : inmuebles)
			inmueble.imprimirDatos( );
		System.out.println( );
	}

	public double getComisionClienteCompra( ) {
		return comisionClienteCompra;
	}

	public double getComisionClienteVenta( ) {
		return comisionClienteVenta;
	}

	public double beneficioEsperadoCartera( ) {
		double beneficio = 0;
		double comisionesCobradas =
 			(getComisionClienteCompra( ) + getComisionClienteVenta( )) / 100.0;
		for (Inmueble inmueble : inmuebles) {
			int precio = inmueble.getPrecio( );
			if (!inmueble.getVendido( )) {
				beneficio += precio * comisionesCobradas
 						- inmueble.comisionVendedor( );
			}
		}
		return beneficio;
	}

	public double beneficioEsperadoReservados( ) {
		double beneficio = 0;
		double comisionesCobradas =
 			(getComisionClienteCompra( ) + getComisionClienteVenta( )) / 100.0;
		for (Inmueble inmueble : inmuebles) {
			int precio = inmueble.getPrecio( );
			if (!inmueble.getVendido( ) && inmueble.getReservado( )) {
				beneficio += precio * comisionesCobradas
 						- inmueble.comisionVendedor( );
			}
		}
		return beneficio;
	}
}