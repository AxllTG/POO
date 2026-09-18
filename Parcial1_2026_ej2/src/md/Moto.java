package md;

public class Moto extends Vehiculo {

	private static double precioPorKm = 200;

	public Moto(String patente, String modelo) {
		super(patente, modelo);
		// TODO Auto-generated constructor stub
	}

	public static double getPrecioPorKm() {
		return precioPorKm;
	}

	public static void setPrecioPorKm(double precioPorKm) {
		Moto.precioPorKm = precioPorKm;
	}

	@Override
	public double calcularCostoViaje(int distancia) {
		// TODO Auto-generated method stub
		return getPrecioPorKm() * distancia;
	}

	  @Override
	    public String toString() {
	        return "Moto [patente=" + getPatente() + ", modelo=" + getModelo()
	                + ", precioPorKm=" + precioPorKm + "]";
	    }

}
