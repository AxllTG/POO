package subte.datos.dao.bd;


import subte.datos.dao.EstacionDAO;
import subte.datos.dao.LineaDAO;
import subte.datos.dao.DAOFactory;
import subte.datos.dao.TramoDAO;

/**
 * Fábrica concreta de la familia de persistencia relacional (JDBC).
 * Todos los DAOs creados comparten los mismos datos de conexión.
 */
public class BdDAOFactory implements DAOFactory {

    private final ConexionBD conexion;

    public BdDAOFactory(String url, String usuario, String password) {
        this.conexion = new ConexionBD(url, usuario, password);
    }

    @Override
    public LineaDAO getLineaDAO() {
        return new LineaDaoBd(conexion);
    }

    @Override
    public EstacionDAO getEstacionDAO() {
        return new EstacionDaoBd(conexion);
    }

    @Override
    public TramoDAO getTramoDAO() {
        return new TramoDaoBd(conexion);
    }
}
