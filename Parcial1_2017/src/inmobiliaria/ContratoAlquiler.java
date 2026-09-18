package inmobiliaria;

import java.util.ArrayList;
import java.time.LocalDate;
import java.util.List;
import java.time.temporal.ChronoUnit;

public class ContratoAlquiler {

	private final double precioInicial;
	private double precioVigente;
	private LocalDate fechaInicio;
	private LocalDate fechaFin;
	private List<Inquilino> inquilinos;
	private static int MAX_INQUILINOS = 3;
	private CriterioActualizacion criterioActualizacion;
	private int mesesEntreActualizaciones;

	public ContratoAlquiler(double precio, LocalDate fechaInicio, LocalDate fechaFin, String nombre, String dni)
			throws Exception {
		super();
		this.precioInicial = precio;
		this.precioVigente = precio;
		this.fechaInicio = fechaInicio;
		this.fechaFin = fechaFin;
		this.inquilinos = new ArrayList<Inquilino>();
		this.criterioActualizacion = null;
		this.mesesEntreActualizaciones = 12;
		agregarInquilino(nombre, dni);
	}

	public ContratoAlquiler(double precio, LocalDate fechaInicio, LocalDate fechaFin, String nombre, String dni,
			CriterioActualizacion criterioActualizacion, int mesesEntreActualizaciones) throws Exception {

		this(precio, fechaInicio, fechaFin, nombre, dni);
		if (mesesEntreActualizaciones <= 0)
			throw new IllegalArgumentException();
		this.criterioActualizacion = criterioActualizacion;
		this.mesesEntreActualizaciones = mesesEntreActualizaciones;
	}

	public long mesesTranscurrido(LocalDate fechaLiquidacio) {
		return ChronoUnit.MONTHS.between(fechaInicio, fechaLiquidacio);
	}

	public boolean correspondienteActualizar(LocalDate fechaLiquidacion) {
		if (criterioActualizacion == null)
			return false;
		long meses = mesesTranscurrido(fechaLiquidacion);
		return meses > 0 && meses % mesesEntreActualizaciones == 0;
	}

	public void actualizarPrecioVigente(LocalDate fechaliquidacion) {
		if (criterioActualizacion == null)
			throw new IllegalArgumentException();

		if (!correspondienteActualizar(fechaliquidacion))
			throw new IllegalArgumentException();

		double coeficiente = criterioActualizacion.getValorVigente();
		this.precioVigente = this.precioVigente * coeficiente;
	}

	public boolean esUltimaLiquidacion(LocalDate fechaLiquidacion) {
		return fechaLiquidacion.isEqual(fechaFin) || fechaLiquidacion.isAfter(fechaFin);
	}

	public CriterioActualizacion getCriterioActualizacion() {
		return criterioActualizacion;
	}

	public void setCriterioActualizacion(CriterioActualizacion criterioActualizacion) {
		this.criterioActualizacion = criterioActualizacion;
	}

	public Inquilino agregarInquilino(String nombre, String dni) throws Exception {
		if (inquilinos.size() >= MAX_INQUILINOS)
			throw new Exception();
		Inquilino i = new Inquilino(nombre, dni);
		inquilinos.add(i);
		return i;
	}

	public double getPrecioInicial() {
		return precioInicial;
	}

	public double getPrecioVigente() {
		return precioVigente;
	}

	/*
	 * public double getPrecio() { return precioVigente; // Para compatibilidad con
	 * código existente }
	 */
	public LocalDate getFechaInicio() {
		return fechaInicio;
	}

	public void setFechaInicio(LocalDate fechaInicio) {
		this.fechaInicio = fechaInicio;
	}

	public LocalDate getFechaFin() {
		return fechaFin;
	}

	public void setFechaFin(LocalDate fechaFin) {
		this.fechaFin = fechaFin;
	}

	public int getMesesEntreActualizaciones() {
		return mesesEntreActualizaciones;
	}

	public void setMesesEntreActualizaciones(int mesesEntreActualizaciones) {
		if (mesesEntreActualizaciones <= 0)
			throw new IllegalArgumentException();

		this.mesesEntreActualizaciones = mesesEntreActualizaciones;
	}

	// en este caso se utiliza un clase interna ya que esta es la unica que los usa
	private class Inquilino {
		private String nombre;
		private String dni;

		public Inquilino(String nombre, String dni) {
			super();
			this.nombre = nombre;
			this.dni = dni;
		}

	}
}
