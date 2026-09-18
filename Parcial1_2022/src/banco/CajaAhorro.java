package banco;

import java.util.ArrayList;
import java.util.List;

public class CajaAhorro implements OperacionBanco {
	private int nroCuenta;
	private double saldo;
	private List<Titular> titulares;
	private List<Tarjeta> tarjetas;
	
	public CajaAhorro(int nroCuenta, double saldo) {
		super();
		this.nroCuenta = nroCuenta;
		this.saldo = saldo;
		this.titulares = new ArrayList<Titular>();
		this.tarjetas = new ArrayList<Tarjeta>();
	}

	public int getNroCuenta() {
		return nroCuenta;
	}

	public void setNroCuenta(int nroCuenta) {
		this.nroCuenta = nroCuenta;
	}

	public double getSaldo() {
		return saldo;
	}

	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}

	public List<Titular> getTitulares() {
		return titulares;
	}

	public void setTitulares(List<Titular> titulares) {
		this.titulares = titulares;
	}

	public void agragarTitular(Titular titular) {
		
	}
	
	
	@Override
	public double obtenerSaldo() {
		// TODO Auto-generated method stub
		return 0;
	}

}
