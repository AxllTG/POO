// BaseConjunto.java
package carlosfontela.algebra;

public abstract class BaseConjunto implements Conjunto {

	public Conjunto union (Conjunto b) {
		int baseNuevo = Math.max (this.getBase( ), b.getBase( ));
		Conjunto c = new ConjuntoArreglo (baseNuevo);
		if (this.getBase( ) > b.getBase( )) {
			int x = 0;
			// recorremos ambos conjuntos hasta que termine el más corto (b)
			while (x < b.getBase( )) {
				if (this.pertenece(x) || b.pertenece(x)) 
					c.agregarElemento(x);
				x++;
			}
			// recorremos el más largo (a) hasta que termine
			while (x < this.getBase( )) {
				if (this.pertenece(x))
					c.agregarElemento(x);
				x++;
			}
		}
		else {	// el b es más largo que el a
			int x = 0;
			// recorremos ambos conjuntos hasta que termine el más corto (a)
			while (x < this.getBase( )) {
				if (this.pertenece(x) || b.pertenece(x))
					c.agregarElemento(x);
				x++;
			}
			// recorremos el más largo (b) hasta que termine
			while (x < b.getBase( )) {
				if (b.pertenece(x))
					c.agregarElemento(x);
				x++;
			}
		}
		return c;
	}

	public Conjunto interseccion (Conjunto b) {
		int baseNuevo = Math.max (this.getBase( ), b.getBase( ));
		Conjunto c = new ConjuntoArreglo (baseNuevo);
		int x = 0;
		// recorremos ambos conjuntos hasta que termine el más corto
		while (x < Math.min(this.getBase( ),b.getBase( ))) {
			if (this.pertenece(x) && b.pertenece(x)) 
				c.agregarElemento(x);
			x++;
		}
		return c;
	}

	public Conjunto diferencia (Conjunto b) {
		int baseNuevo = Math.max (this.getBase( ), b.getBase( ));
		Conjunto c = new ConjuntoArreglo (baseNuevo);
		int limite = Math.min (this.getBase( ), b.getBase( ));
		int x = 0;
		// recorremos ambos conjuntos hasta que termine el más corto
		while (x < limite) {
			if (this.pertenece(x) && !b.pertenece(x))
				c.agregarElemento(x);
			x++;
		}
		// si "this" es más largo que b, agregamos el resto de this tal cual:
		// b no tiene elementos ahí (fuera de su base), así que el resultado
		// no cambia por su ausencia.
		while (x < this.getBase( )) {
			if (this.pertenece(x))
				c.agregarElemento(x);
			x++;
		}
		// BUG ORIGINAL (ya corregido): si b es más largo que "this", el código
		// anterior agregaba acá los elementos de b más allá de la base de
		// "this" (copiado por error de la lógica de union()). Pero en una
		// diferencia this-b, "this" no puede tener elementos fuera de su
		// propia base, así que no corresponde agregar nada más: no hace
		// falta ningún bucle adicional.
		return c;
	}

	// A Δ B = (A - B) ∪ (B - A)   [equivalente a (A ∪ B) - (A ∩ B)]
	public Conjunto diferenciaSimetrica (Conjunto b) {
		Conjunto difAB = this.diferencia(b);
		Conjunto difBA = b.diferencia(this);
		return difAB.union(difBA);
	}

	public boolean incluido (Conjunto b) {
		boolean incluido = true;
		for (int x = 0; x < this.getBase( ); x++)
			if (this.pertenece(x) && !b.pertenece(x))
				incluido = false;
		return incluido;
	}

	// BUG ORIGINAL: comparaba this.getBase()==b.getBase() y, si diferían,
	// devolvía false directamente. Eso es incorrecto: dos conjuntos son
	// iguales si tienen los mismos elementos, más allá de la "capacidad"
	// (base) con la que cada uno fue creado. Ej.: ConjuntoArreglo(5) con
	// {0,2,4} y ConjuntoArreglo(10) con {0,2,4} son el mismo conjunto,
	// aunque sus bases (5 y 10) no coincidan.
	public boolean igual (Conjunto b) {
		boolean iguales = true;
		int maxBase = Math.max (this.getBase( ), b.getBase( ));
		for (int x = 0; x < maxBase; x++)
			if (this.pertenece(x) != b.pertenece(x)) {
				iguales = false;
				break;
			}
		return iguales;
	}

	// toString() implementado en el nivel más alto de la jerarquía: sirve
	// para CUALQUIER subclase (ConjuntoArreglo, ConjuntoBits, ConjuntoColeccion, etc.)
	// porque solo depende de las operaciones abstractas getBase() y pertenece().
	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("{");
		boolean primero = true;
		for (int x = 0; x < this.getBase( ); x++) {
			if (this.pertenece(x)) {
				if (!primero)
					sb.append(", ");
				sb.append(x);
				primero = false;
			}
		}
		sb.append("}");
		return sb.toString();
	}

}