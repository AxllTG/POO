package dto;

public class ControladorUsuario {

	private final UserMapper mapper = new UserMapper();
	private final UsuarioRepository repository = new UsuarioRepository();

	public UsuarioDto getUsuarioDto(int id) {
		Usuario usuario = repository.findById(id);
		return mapper.toDTO(usuario);
	}
}
