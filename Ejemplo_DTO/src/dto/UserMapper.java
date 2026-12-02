package dto;

public class UserMapper {

	public UsuarioDto toDTO(Usuario usuario) {
		return new UsuarioDto(usuario.getId(), usuario.getNombre(), usuario.getCorreo());
	}

	public Usuario toEntity(UsuarioDto dto) {
		Usuario usuario = new Usuario();
		usuario.setId(dto.getId());
		usuario.setNombre(dto.getNombre());
		usuario.setCorreo(dto.getCorreo());
		return usuario;
	}
}
