package empresa;

import java.util.List;

public class Empresa {
	private String nombre;
	private String direccion;
	private List<Empleado> empleados;
	private List<Departamento> departamentos;
	
	public Empresa(String nombre, String direccion, List<Empleado> empleados, List<Departamento> departamentos) {
		super();
		this.nombre = nombre;
		this.direccion = direccion;
		this.empleados = empleados;
		this.departamentos = departamentos;
	}
	
	
	
	
}
