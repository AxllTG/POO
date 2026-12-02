package modelo;

import java.util.List;
 //operaiones que puedo ralizar 
public interface ProductoDAO {
    void insertar(producto producto);
    producto obtenerPorId(int id);
    List<producto> obtenerTodos();
    void actualizar(producto producto);
    void eliminar(int id);
}
 