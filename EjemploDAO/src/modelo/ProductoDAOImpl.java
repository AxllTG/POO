package modelo;
import java.util.ArrayList;
import java.util.List;

//guarda los productos en una lista y realiza operaciones CRUD   
public class ProductoDAOImpl implements ProductoDAO {
    private final List<producto> productos = new ArrayList<>();

    @Override
    public void insertar(producto producto) {
        productos.add(producto);
    }

    @Override
    public producto obtenerPorId(int id) {
        for (producto producto : productos) {
            if (producto.getId() == id) {
                return producto;
            }
        }
        return null;
    }

    @Override
    public List<producto> obtenerTodos() {
        return new ArrayList<>(productos);
    }

    @Override
    public void actualizar(producto producto) {
        for (int i = 0; i < productos.size(); i++) {
            if (productos.get(i).getId() == producto.getId()) {
                productos.set(i, producto);
                return;
            }
        }
    }

    @Override
    public void eliminar(int id) {
        productos.removeIf(p -> p.getId() == id);
    }
}