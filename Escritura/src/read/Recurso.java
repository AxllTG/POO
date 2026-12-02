package read;

public class Recurso {

	private int dato = 0;
	private final ReadWriteLock lock = new ReadWriteLock();
	
	public ReadWriteLock getLock() {
		return lock;
	}
	public int leer() {
		return dato;
	}
	public void escribir() {
		dato++;
	}
	
}	
