// Inmueble.java
package inmobiliarias;

import java.util.ArrayList;
import java.util.List;

public abstract class Inmueble {

	private String domicilio;
	private double superficie;
	private int cantidadAmbientes;
	private int precio;
	private List<Cliente> interesados;
	private final int maximoInteresados = 1000;
	private boolean reservado;
	private boolean vendido;

	public Inmueble (String domicilio, double superficie, int cantidadAmbientes, int precio) {
		this.domicilio = domicilio;
		this.superficie = superficie;
		this.cantidadAmbientes = cantidadAmbientes;
		this.precio = precio;
		this.interesados = new ArrayList<Cliente>( );
		this.reservado = false;
		this.vendido = false;
	}

	public String getDomicilio( ) {
		return domicilio;
	}

	public double getSuperficie( ) {
		return superficie;
	}

	public int getCantidadAmbientes( ) {
		return cantidadAmbientes;
	}

	public int getPrecio( ) {
		return precio;
	}

	public void setPrecio(int nuevo) {
		precio = nuevo;
		for (Cliente c : interesados)
			c.avisarCambioPrecio(this, nuevo);
	}

	public void anotarInteresado (Cliente c) {
		if (interesados.size( ) == maximoInteresados) {
			System.out.println ("Se superó el máximo de interesados para este inmueble");
			return;
		}
		interesados.add(c);
	}

	private int posicionInteresado (Cliente cliente) {
		return interesados.indexOf(cliente);
	}

	public void eliminarInteresado (Cliente cliente) {
		int pos = posicionInteresado(cliente);
		if (pos > -1)	// encontró el cliente
			interesados.remove(pos);
	}

	public boolean getReservado( ) {
		return reservado;
	}

	public void reservar( ) {
		reservado = true;
		for (Cliente cliente : interesados)
			cliente.avisarReserva(this);
	}

	public boolean getVendido( ) {
		return vendido;
	}

	public void vender( ) {
		vendido = true;
		for (Cliente cliente : interesados)
			cliente.avisarVenta(this);
	}

	public void imprimirDatos( ) {
		System.out.println ("Domicilio: " + getDomicilio( ));
		System.out.println ("Superficie: " + getSuperficie( ));
		System.out.println ("Cantidad de ambientes: " + getCantidadAmbientes( ));
		System.out.println ("Precio: " + getPrecio( ));
		System.out.println ("Reservado: " + getReservado( ));
		System.out.println ("Vendido: " + getVendido( ));
		System.out.println ("Cantidad de interesados: " + interesados.size( ));
		for (Cliente cliente : interesados)
			System.out.println (cliente.getNombre( ));
	}

	// nuevo método:
	public abstract double comisionVendedor( );

}