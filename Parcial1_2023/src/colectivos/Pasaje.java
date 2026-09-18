package colectivos;

public class Pasaje {

	private String nombre;
	private String dni;
	private int asiento;
	private Pasaje tramo;
	public Pasaje(String nombre, String dni, int asiento, Pasaje tramo) {
		super();
		this.nombre = nombre;
		this.dni = dni;
		this.asiento = asiento;
		this.tramo = tramo;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getDni() {
		return dni;
	}
	public void setDni(String dni) {
		this.dni = dni;
	}
	public int getAsiento() {
		return asiento;
	}
	public void setAsiento(int asiento) {
		this.asiento = asiento;
	}
	public Pasaje getTramo() {
		return tramo;
	}
	public void setTramo(Pasaje tramo) {
		this.tramo = tramo;
	}
	
	
	
	
}
