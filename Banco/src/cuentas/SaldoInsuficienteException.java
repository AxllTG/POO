package cuentas;

public class SaldoInsuficienteException extends RuntimeException{
	public SaldoInsuficienteException(String msj) {
		super(msj);
	}
	
}
