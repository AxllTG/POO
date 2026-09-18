package colectivos;

public class Colectivos {
	private String patente;
	private int asiento;
	public Colectivos(String patente, int asiento) {
		super();
		this.patente = patente;
		this.asiento = asiento;
	}
	public String getPatente() {
		return patente;
	}
	public void setPatente(String patente) {
		this.patente = patente;
	}
	public int getAsiento() {
		return asiento;
	}
	public void setAsiento(int asiento) {
		this.asiento = asiento;
	}
	@Override
	public String toString() {
		return "Colectivos [patente=" + patente + ", asiento=" + asiento + "]";
	}
	
	
	
}
