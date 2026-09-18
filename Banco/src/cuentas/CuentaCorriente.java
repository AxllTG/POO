package cuentas;

public class CuentaCorriente extends CuentaBancaria {

	private double descubierto;
	private static double comisionCC;
	
	public CuentaCorriente (int numero, Cliente titular, double descubierto) {
		super (numero, titular);
		this.descubierto = descubierto;
	}

	public CuentaCorriente (int numero, Cliente titular) {
		super (numero, titular);
		this.descubierto = 0;
	}

	
	
	public static double getComisionCC() {
		return comisionCC;
	}

	public static void setComisionCC(double valor) {
		comisionCC = valor;
	}

	public double getDescubierto ( ) {
			return descubierto;
	}
	
	public void setDescubierto (double valor) {
			descubierto = valor;
	}
	@Override
	public void extraer (double monto) {
		if (monto <= 0) {
			throw new MontoInvalidoException("El monto a extraer debe ser mayor a cero.");
		}
		if (monto > getSaldo() + descubierto)
			throw new SaldoInsuficienteException("Saldo: " + getSaldo());
		else {
			setSaldo ( getSaldo() - monto );
		}
	}

	@Override
	public double saldoDisponible() {
		// TODO Auto-generated method stub
		return getSaldo() + descubierto;
	}


	@Override
	public double obtenerComision() {
		// TODO Auto-generated method stub
		return getComisionCC();
	}

}