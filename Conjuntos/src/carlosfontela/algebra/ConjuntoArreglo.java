// ConjuntoArreglo.java
package carlosfontela.algebra;

public class ConjuntoArreglo extends BaseConjunto {
	
	private boolean[ ] implementacion;
	private int base;
	
	public ConjuntoArreglo (int base) {
		// BUG ORIGINAL: el "else base = 64;" modificaba solo la variable local
		// del parámetro, no el campo this.base, que quedaba en 0. Con eso,
		// getBase() devolvía 0 aunque el arreglo interno tuviera 64 posiciones,
		// y agregarElemento() (que chequea x < getBase()) nunca agregaba nada.
		if (base > 0 && base < 65)
			this.base = base;
		else
			this.base = 64;
		implementacion = new boolean[this.base];
	}

	public int getBase( ) {
		return base;
	}

	public boolean pertenece (int x) {
		if (x >= 0 && x < implementacion.length)
			return implementacion[x];
		else return false;
	}

	public boolean vacio( ) {
		boolean vacio = true;
		for (int x = 0; x < implementacion.length; x++)
			if (implementacion[x]) {
				vacio = false;
				break;
			}
		return vacio;
	}

	public void vaciar( ) {
		for (int x = 0; x < this.getBase( ); x++)
			implementacion[x] = false;
	}

	public void agregarElemento (int x) {
		if (x >= 0 && x < this.getBase( ))
			implementacion[x] = true;
	}

	public void sacarElemento (int x) {
		if (x >= 0 && x < this.getBase( ))
			implementacion[x] = false;
	}

	public int cardinalidad( ) {
		int cantidad = 0;
		for (int i = 0; i < implementacion.length; i++)
			if (implementacion[i])
				cantidad++;
		return cantidad;
	}

	// toString() ya no se redefine acá: se hereda de BaseConjunto,
	// que es el mayor nivel de jerarquía posible donde puede implementarse
	// (usa solo getBase() y pertenece(), no la representación interna).

}