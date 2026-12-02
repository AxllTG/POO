package dto;

import java.util.HashMap;
import java.util.Map;

public class UsuarioRepository {

	private final Map<Integer, Usuario> usuarios = new HashMap<>();

	public UsuarioRepository() {
		usuarios.put(1, new Usuario(1, "Ana", "ana@mail.com", "clave123"));
		usuarios.put(2, new Usuario(2, "Luis", "luis@mail.com", "secreto456"));
	}

	public Usuario findById(int id) {
		return usuarios.get(id);
	}
}
