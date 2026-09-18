package colectivos;

import java.util.ArrayList;
import java.util.List;

public class Empresa {

	private String nombre;
	private String cuit;
	private List<Tramo>tramos;
	private List<Viaje> viajes;
	public Empresa(String nombre, String cuit, List<Tramo> tramos, List<Viaje> viajes) {
		super();
		this.nombre = nombre;
		this.cuit = cuit;
		this.tramos = new ArrayList<>(tramos);
		this.viajes = new ArrayList<>(viajes);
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
	public List<Tramo> getTramos() {
		return tramos;
	}
	public void setTramos(List<Tramo> tramos) {
		this.tramos = tramos;
	}
	public List<Viaje> getViajes() {
		return viajes;
	}
	public void setViajes(List<Viaje> viajes) {
		this.viajes = viajes;
	}
	
	
	
	
}
