package subte.datos.dao.bd;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import subte.datos.dao.LineaDAO;
import subte.datos.dto.LineaDTO;

/**
 * DAO de líneas sobre una base de datos relacional vía JDBC.
 * Tabla esperada: linea(codigo, nombre).
 */
public class LineaDaoBd implements LineaDAO {

    private final ConexionBD conexion;

    public LineaDaoBd(ConexionBD conexion) {
        this.conexion = conexion;
    }

    @Override
    public List<LineaDTO> obtenerTodas() throws Exception {
        List<LineaDTO> lista = new ArrayList<>();
        String sql = "SELECT codigo, nombre FROM linea ORDER BY codigo";
        try (Connection c = conexion.obtenerConexion();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new LineaDTO(rs.getString("codigo"), rs.getString("nombre")));
            }
        }
        return lista;
    }
}
