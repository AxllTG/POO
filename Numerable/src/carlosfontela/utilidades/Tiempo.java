package carlosfontela.utilidades;

public class Tiempo implements Numerable {
	private int hora;
	private int minuto;
	private int segundo;

	public Tiempo(int hora, int minuto, int segundo) {
		if (!valido(hora, minuto, segundo))
			throw new IllegalArgumentException();
		this.hora = hora;
		this.minuto = minuto;
		this.segundo = segundo;
	}

	private boolean valido(int hora, int minuto, int segundo) {
		if (hora < 0 || hora > 23)
			return false;
		if (minuto < 0 || minuto > 59)
			return false;
		if (segundo < 0 || segundo > 59)
			return false;
		return true;
	}

	@Override
	public int toInt() {
		// TODO Auto-generated method stub
		return hora * 3600 + minuto * 60 + segundo;
	}

	@Override
	public String toString() {
		return String.format("%02d:%02d:%02d", hora, minuto, segundo);
	}

	@Override
	public String mostrar() {
		// TODO Auto-generated method stub
		return toString() + "->" + toInt();
	}

}
