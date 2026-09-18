package colectivos;

import java.util.ArrayList;
import java.util.List;

public class Recorrido {

	private int id;
	private List<Localidad> localidades;

	public Recorrido(int id, List<Localidad> localidades) {
		if (localidades == null || localidades.size() < 2)
			throw new IllegalArgumentException("UN RECORRIDO DEBE TENER AL MENOS 2 LOCALIDADES");
		this.id = id;
		this.localidades = new ArrayList<>(localidades);
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public List<Localidad> getLocalidades() {
		return localidades;
	}

	public void setLocalidades(List<Localidad> localidades) {
		this.localidades = localidades;
	}


/**
 * Listado de todas las localidades por las que pasa el colectivo entre dos
 * localidades dadas
 * 
 * @param origen:  localidad inicial del tramo
 * @param destino: localidad final del tramo
 * @return retorna una lista con todas las localidades de un tramo dado. En la
 *         lista retornada incluye la localidad de origen y no incluye la
 *         localidad de destino
 */
	public List<Localidad> tramos(Localidad origen, Localidad destino){
		
		
		return localidades;
		
	}
	
	
}
