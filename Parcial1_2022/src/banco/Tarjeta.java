package banco;

import java.time.LocalDate;

public class Tarjeta implements OperacionBanco {

	private int nroTarjeta;
	private LocalDate validaDesde;
	private LocalDate validaHasta;
	private boolean bloqueada;
	private CajaAhorro cajaAhorro;
	private Titular titular;

	public Tarjeta(int nroTarjeta, LocalDate validaDesde, LocalDate validaHasta, boolean bloqueada,
			CajaAhorro cajaAhorro, Titular titular) {
		super();
		this.nroTarjeta = nroTarjeta;
		this.validaDesde = validaDesde;
		this.validaHasta = validaHasta;
		this.bloqueada = bloqueada;
		this.cajaAhorro = cajaAhorro;
		this.titular = titular;
	}

	public int getNroTarjeta() {
		return nroTarjeta;
	}

	public void setNroTarjeta(int nroTarjeta) {
		this.nroTarjeta = nroTarjeta;
	}

	public LocalDate getValidaDesde() {
		return validaDesde;
	}

	public void setValidaDesde(LocalDate validaDesde) {
		this.validaDesde = validaDesde;
	}

	public LocalDate getValidaHasta() {
		return validaHasta;
	}

	public void setValidaHasta(LocalDate validaHasta) {
		this.validaHasta = validaHasta;
	}

	public boolean isBloqueada() {
		return bloqueada;
	}

	public void setBloqueada(boolean bloqueada) {
		this.bloqueada = bloqueada;
	}

	public CajaAhorro getCajaAhorro() {
		return cajaAhorro;
	}

	public void setCajaAhorro(CajaAhorro cajaAhorro) {
		this.cajaAhorro = cajaAhorro;
	}

	public Titular getTitular() {
		return titular;
	}

	public void setTitular(Titular titular) {
		this.titular = titular;
	}

	@Override
	public double obtenerSaldo() {
		// TODO Auto-generated method stub
		return 0;
	}

	public void realizarPago(LocalDate fecha, String detalle, double importe) {

	}

}
