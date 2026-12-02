
package modelo;

public class Main {
    public static void main(String[] args) {
        ProductoDAO dao = new ProductoDAOImpl();

        // Crea
        dao.insertar(new producto(1, "Teclado", 25000.0));
        dao.insertar(new producto(2, "Mouse", 12000.5));
        dao.insertar(new producto(3, "Monitor", 180000.0));

        // Lee
        System.out.println("Todos los productos:");
        dao.obtenerTodos().forEach(System.out::println);

        System.out.println("\nProducto con ID 2:");
        System.out.println(dao.obtenerPorId(2));

        // Actualiza
        dao.actualizar(new producto(2, "Mouse inal\u00e1mbrico", 15000.0));
        System.out.println("\nDespu\u00e9s de actualizar el ID 2:");
        System.out.println(dao.obtenerPorId(2));

        // Elimina
        dao.eliminar(1);
        System.out.println("\nDespu\u00e9s de eliminar el ID 1:");
        dao.obtenerTodos().forEach(System.out::println);
    }
}

