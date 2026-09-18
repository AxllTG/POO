package cuentas;

public class CajaAhorro extends CuentaBancaria {
	
	private double interesesGanados;

	// a) Comision por mantenimiento de cuenta, com\u00FAn a todas las cajas de ahorro.
	private static double comisionCA;

	public CajaAhorro (int numero, Cliente titular) {
		super (numero, titular);
		this.interesesGanados = 0;
	}

	public static double getComisionCA ( ) {
			return comisionCA;
	}

	public static void setComisionCA (double valor) {
			comisionCA = valor;
	}

	public double getInteresesGanados ( ) {
			return interesesGanados;
	}
	
	public void setInteresesGanados (double valor) {
			interesesGanados = valor;
		}

	public void pagarIntereses( ) {
		setSaldo ( getSaldo() + interesesGanados );
		interesesGanados = 0;
	}

	@Override
	public void extraer(double monto) {
		if (monto <= 0) {
			throw new MontoInvalidoException("El monto a extraer debe ser mayor a cero.");
		}
		if (monto > getSaldo()) {
			throw new SaldoInsuficienteException("Saldo: " + getSaldo());
		} else {
			setSaldo(getSaldo() - monto);
		}
	}

	// h) En una caja de ahorro el saldo disponible es directamente el saldo.
	@Override
	public double saldoDisponible ( ) {
		return getSaldo();
	}

	// d) Comisi\u00F3n de este tipo de cuenta (reutiliza el getter ya existente).
	@Override
	public double obtenerComision ( ) {
		return getComisionCA();
	}
}