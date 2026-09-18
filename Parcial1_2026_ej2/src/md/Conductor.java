package md;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Conductor implements Contribuyente {

	private String nombre;
	private String cuit;
	private static double porcComisionAplicacion = 30;
	private List<Viaje> viajes;

	public Conductor(String nombre, String cuit) {
		super();
		this.nombre = nombre;
		this.cuit = cuit;
		this.viajes = new ArrayList<Viaje>();
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getCuit() {
		return cuit;
	}

	public void setCuit(String cuit) {
		this.cuit = cuit;
	}

	public static double getPorcComisionAplicacion() {
		return porcComisionAplicacion;
	}

	public static void setPorcComisionAplicacion(double porcComisionAplicacion) {
		Conductor.porcComisionAplicacion = porcComisionAplicacion;
	}

	public List<Viaje> getViajes() {
		return viajes;
	}

	public void setViajes(List<Viaje> viajes) {
		this.viajes = viajes;
	}

	public void agregarViaje(Vehiculo vehiculo, LocalDateTime fechaHora, int distancia) {
		this.viajes.add(new Viaje(fechaHora, distancia, vehiculo));
	}

	public double calcularSueldo() {
		double totalCosto = 0;
		for (Viaje v : viajes) {
			totalCosto += v.calcularCosto();
		}

		return totalCosto * (1 - (porcComisionAplicacion / 100));

	}
	@Override
	public int hashCode() {
		return Objects.hash(cuit);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Conductor other = (Conductor) obj;
		return Objects.equals(cuit, other.cuit);
	}

	@Override
	public String toString() {
		return "Conductor [nombre=" + nombre + ", cuit=" + cuit + ", viajes=" + viajes + "]";
	}
	

	@Override
	public double calcularRetencionIIBB() {
		// TODO Auto-generated method stub
		return calcularSueldo() * (ALICUOTA / 100);
	}

}
