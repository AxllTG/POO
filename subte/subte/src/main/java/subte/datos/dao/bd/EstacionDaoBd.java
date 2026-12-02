package subte.datos.dao.bd;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import subte.datos.dao.EstacionDAO;
import subte.datos.dto.EstacionDTO;

/**
 * DAO de estaciones sobre una base de datos relacional vía JDBC.
 * Tabla esperada: estacion(codigo, nombre, codigo_linea).
 */
public class EstacionDaoBd implements EstacionDAO {

    private final ConexionBD conexion;

    public EstacionDaoBd(ConexionBD conexion) {
        this.conexion = conexion;
    }

    @Override
    public List<EstacionDTO> obtenerTodas() throws Exception {
        List<EstacionDTO> lista = new ArrayList<>();
        String sql = "SELECT codigo, nombre, codigo_linea FROM estacion ORDER BY codigo";
        try (Connection c = conexion.obtenerConexion();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new EstacionDTO(rs.getString("codigo"), rs.getString("nombre"), rs.getString("codigo_linea")));
            }
        }
        return lista;
    }
}
