package subte.datos.dao.bd;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import subte.datos.dao.TramoDAO;
import subte.datos.dto.TramoDTO;

/**
 * DAO de tramos sobre una base de datos relacional vía JDBC.
 * Tabla esperada: tramo(id, codigo_estacion1, codigo_estacion2, tiempo, tipo).
 * id mantiene el orden de carga en el almacenamiento y no forma parte del DTO.
 */
public class TramoDaoBd implements TramoDAO {

    private final ConexionBD conexion;

    public TramoDaoBd(ConexionBD conexion) {
        this.conexion = conexion;
    }

    @Override
    public List<TramoDTO> obtenerTodos() throws Exception {
        List<TramoDTO> lista = new ArrayList<>();
        String sql = "SELECT codigo_estacion1, codigo_estacion2, tiempo, tipo FROM tramo ORDER BY id";
        try (Connection c = conexion.obtenerConexion();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new TramoDTO(rs.getString("codigo_estacion1"), rs.getString("codigo_estacion2"),
                        rs.getInt("tiempo"), rs.getInt("tipo")));
            }
        }
        return lista;
    }
}
