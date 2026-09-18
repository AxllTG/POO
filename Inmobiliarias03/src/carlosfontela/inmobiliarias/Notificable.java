// Notificable.java
package carlosfontela.inmobiliarias;

public interface Notificable {
	String getNombre( );
	void avisarCambioPrecio (Inmueble inmueble, int nuevoPrecio);
	void avisarReserva (Inmueble inmueble);
	void avisarVenta (Inmueble inmueble);
	void avisarRetiroVenta(Inmueble inmueble);
}
