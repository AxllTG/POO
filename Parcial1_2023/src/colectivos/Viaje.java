package colectivos;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Viaje {

	private LocalDate fecha;
	private Colectivos colectivo;
	private List<Localidad> localidades;
	public Viaje(LocalDate fecha, Colectivos colectivo, List<Localidad> localidades) {
		super();
		this.fecha = fecha;
		this.colectivo = colectivo;
		this.localidades = new ArrayList<>(localidades);
	}
	public LocalDate getFecha() {
		return fecha;
	}
	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}
	public Colectivos getColectivo() {
		return colectivo;
	}
	public void setColectivo(Colectivos colectivo) {
		this.colectivo = colectivo;
	}
	public List<Localidad> getLocalidades() {
		return localidades;
	}
	public void setLocalidades(List<Localidad> localidades) {
		this.localidades = localidades;
	}
	
	
	
}
