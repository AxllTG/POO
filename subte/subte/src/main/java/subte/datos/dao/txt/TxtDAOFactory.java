package subte.datos.dao.txt;

import subte.datos.dao.EstacionDAO;
import subte.datos.dao.LineaDAO;
import subte.datos.dao.DAOFactory;
import subte.datos.dao.TramoDAO;

/**
 * Fábrica concreta de la familia de persistencia en archivos de texto.
 */
public class TxtDAOFactory implements DAOFactory {

    private final String rutaLinea;
    private final String rutaEstacion;
    private final String rutaTramo;

    public TxtDAOFactory(String rutaLinea, String rutaEstacion, String rutaTramo) {
        this.rutaLinea = rutaLinea;
        this.rutaEstacion = rutaEstacion;
        this.rutaTramo = rutaTramo;
    }

    @Override
    public LineaDAO getLineaDAO() {
        return new LineaDaoTxt(rutaLinea);
    }

    @Override
    public EstacionDAO getEstacionDAO() {
        return new EstacionDaoTxt(rutaEstacion);
    }

    @Override
    public TramoDAO getTramoDAO() {
        return new TramoDaoTxt(rutaTramo);
    }
}
