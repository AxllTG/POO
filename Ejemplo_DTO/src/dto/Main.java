package dto;

public class Main {

	public static void main(String[] args) {
		ControladorUsuario controlador = new ControladorUsuario();
		UsuarioDto dto = controlador.getUsuarioDto(1);

		System.out.println("ID: " + dto.getId());
		System.out.println("Nombre: " + dto.getNombre());
		System.out.println("Correo: " + dto.getCorreo());
		// UsuarioDto no tiene contraseña: no se expone
	}
}
	