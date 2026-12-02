package subte.datos.dao;

/**
 * Contrato de Abstract Factory (GoF) para crear una familia de DAO de persistencia.
 *
 * Cada fábrica concreta debe proporcionar DAO de líneas, estaciones y tramos
 * compatibles con la misma fuente de datos. El compilador exige implementar
 * los métodos, pero no comprueba la coherencia de la familia: una implementación
 * podría devolver null o combinar productos incompatibles. Esa coherencia debe
 * asegurarse mediante el diseño de las fábricas y sus pruebas.
 *
 * En el caso práctico Subte, TxtDAOFactory crea los DAO de archivos y
 * BdDAOFactory crea los DAO JDBC. MySQL reutiliza la familia SQL con
 * su URL y su driver; no requiere otra fábrica si las consultas son compatibles.
 * Una tecnología distinta, como JSON, puede requerir otra implementación y su
 * selección en DAOLoader. El cliente que usa este contrato puede
 * conservarse, pero la extensión no implica que todo el proyecto quede intacto.
 */
public interface DAOFactory {

    LineaDAO getLineaDAO();

    EstacionDAO getEstacionDAO();

    TramoDAO getTramoDAO();
}
