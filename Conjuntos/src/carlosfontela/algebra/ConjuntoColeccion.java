package carlosfontela.algebra;

import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class ConjuntoColeccion extends BaseConjunto{

	private Set<Integer> implementacion;
	private	int base;
	
	public ConjuntoColeccion(int base) {
		if(base > 0 && base < 65)
			this.base = base;
		else
			this.base = base;
		implementacion = new HashSet<Integer>();
	}
	
	@Override
	public int getBase() {
		// TODO Auto-generated method stub
		
		return base;
	}		

	@Override
	public boolean pertenece(int x) {
		// TODO Auto-generated method stub
		return implementacion.contains(x);
	}

	@Override
	public boolean vacio() {
		// TODO Auto-generated method stub
		return implementacion.isEmpty();
	}

	@Override
	public void vaciar() {
		// TODO Auto-generated method stub
		implementacion.clear();
		
	}

	@Override
	public void agregarElemento(int x) {
		// TODO Auto-generated method stub
		if(x >= 0 && x < this.getBase())
			implementacion.add(x);
	}

	@Override
	public void sacarElemento(int x) {
		// TODO Auto-generated method stub
		implementacion.remove(x);
			
	}

	@Override
	public int cardinalidad() {
		// TODO Auto-generated method stub
		return implementacion.size();
	}


}
