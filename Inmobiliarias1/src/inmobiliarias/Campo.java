// Campo.java
package inmobiliarias;

public class Campo extends Inmueble {

	private String ciudad;
	private double distancia;	// distancia en km hasta la ciudad

	public Campo (String domicilio, double superficie, int precio,
			String ciudad, double distancia) {
		// un campo no tiene "ambientes"; se pasa 0 a la superclase
		super (domicilio, superficie, 0, precio);
		this.ciudad = ciudad;
		this.distancia = distancia;
	}

	public String getCiudad( ) {
		return ciudad;
	}

	public double getDistancia( ) {
		return distancia;
	}

	@Override
	public void imprimirDatos( ) {
		super.imprimirDatos( );
		System.out.println ("Ciudad: " + getCiudad( ));
		System.out.println ("Distancia a la ciudad: " + getDistancia( ) + " km");
	}

	// nuevo método:
	@Override
	public double comisionVendedor( ) {
		// 10% si está a menos de 100km de la ciudad, 5% si está a 100km o más
		if (getDistancia( ) < 100)
			return 0.10 * getPrecio( );
		else
			return 0.05 * getPrecio( );
	}
}