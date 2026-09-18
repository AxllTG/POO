package cuentas;

public abstract class CuentaBancaria implements OperacionBanco {

	private int numero;
	private Cliente titular;
	private double saldo;

	public CuentaBancaria (int numero, Cliente titular) {
		// Ya no se realiza ninguna comprobaci�n ni se lanza ninguna excepci�n aqu�.
		// Si el cliente ya alcanz� el m�ximo de cuentas, agregarCuenta lanzar�
		// ClienteMaxCuentasException.
		titular.agregarCuenta(this);
		this.numero = numero;
		this.titular = titular;
		this.saldo = 0;
	}

	public int getNumero ( ) {
			return numero;
	}

	public Cliente getTitular ( ){
			return titular;
	}

	public double getSaldo ( ) {
			return saldo;
	}

	protected void setSaldo (double saldo) {
		this.saldo = saldo;
	}

	public void depositar (double monto) {
		if (monto <= 0) {
			throw new MontoInvalidoException("El monto a depositar debe ser mayor a cero.");
		}
		saldo += monto;
	}

	// a) M�todo abstracto, ahora sin valor de retorno (ver punto b).
	public abstract void extraer (double monto);

	// h) Saldo disponible: cu�nto se puede llegar a extraer de la cuenta.
	public abstract double saldoDisponible ( );

	// d) Implementaci\u00F3n de OperacionBanco en el mayor nivel de jerarqu\u00EDa posible
	// (CuentaBancaria). obtenerSaldoDisponible() se puede resolver ac\u00E1 mismo
	// reutilizando saldoDisponible(), que ya es polim\u00F3rfico. obtenerComision()
	// no se puede resolver en este nivel porque cada subclase usa su propia
	// comisi\u00F3n est\u00E1tica (comisionCA / comisionCC), as\u00ED que se deja abstracto.

	@Override
	public double obtenerSaldoDisponible ( ) {
		return saldoDisponible();
	}

	@Override
	public abstract double obtenerComision ( );

}