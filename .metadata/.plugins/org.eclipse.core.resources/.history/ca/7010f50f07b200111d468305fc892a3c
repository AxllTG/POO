package md;

public class Auto extends Vehiculo {

	private static double tarifaBase = 2000;
	private static double precioPorKm = 500;

	public Auto(String patente, String modelo) {
		super(patente, modelo);
		// TODO Auto-generated constructor stub
	}

	public static double getTarifaBase() {
		return tarifaBase;
	}

	public static void setTarifaBase(double tarifaBase) {
		Auto.tarifaBase = tarifaBase;
	}

	public static double getPrecioPorKm() {
		return precioPorKm;
	}

	public static void setPrecioPorKm(double precioPorKm) {
		Auto.precioPorKm = precioPorKm;
	}

	@Override
	public double calcularCostoViaje(int distancia) {
		// TODO Auto-generated method stub
		return tarifaBase + (precioPorKm * distancia);
	}

	
	
	@Override
	public String toString() {
		return "Auto [patente=" + getPatente() + ", modelo=" + getModelo() + ", tarifaBase=" + tarifaBase
				+ ", precioPorKm=" + precioPorKm + "]";
	}
}
