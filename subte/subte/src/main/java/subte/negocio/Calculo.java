package subte.negocio;

import java.util.ArrayList;
import java.util.List;
import net.datastructures.AdjacencyMapGraph;
import net.datastructures.Edge;
import net.datastructures.Graph;
import net.datastructures.GraphAlgorithms;
import net.datastructures.Map;
import net.datastructures.Position;
import net.datastructures.PositionalList;
import net.datastructures.ProbeHashMap;
import net.datastructures.TreeMap;
import net.datastructures.Vertex;
import subte.domain.exception.RutaNoEncontradaException;
import subte.modelo.Estacion;
import subte.modelo.Tramo;

/**
 * Modelo de cálculo que construye el grafo, consulta recorridos y calcula sus tiempos.
 */
public class Calculo {

    private Graph<Estacion, Tramo> grafoSubte;
    private TreeMap<String, Vertex<Estacion>> vertices;

    public Calculo(java.util.Map<String, Estacion> estacionesMap, List<Tramo> tramos) {
        this.grafoSubte = new AdjacencyMapGraph<>(false);
        this.vertices = new TreeMap<>();

        for (java.util.Map.Entry<String, Estacion> entry : estacionesMap.entrySet()) {
            vertices.put(entry.getKey(), grafoSubte.insertVertex(entry.getValue()));
        }

        for (Tramo tramo : tramos) {
            Vertex<Estacion> v1 = vertices.get(tramo.getEstacion1().getCodigo());
            Vertex<Estacion> v2 = vertices.get(tramo.getEstacion2().getCodigo());
            if (v1 != null && v2 != null) {
                grafoSubte.insertEdge(v1, v2, tramo);
            }
        }
    }

    /**
     * Calcula la ruta más rápida entre la estación de origen y la de destino utilizando Dijkstra.
     */
    public List<Tramo> rapido(Estacion origen, Estacion destino) throws RutaNoEncontradaException {
        if (origen == null || destino == null) {
            throw new IllegalArgumentException("Las estaciones de origen y destino no pueden ser nulas.");
        }

        Graph<Estacion, Integer> grafoTiempo = new AdjacencyMapGraph<>(false);
        Map<Estacion, Vertex<Estacion>> mapVertices = new ProbeHashMap<>();

        for (Vertex<Estacion> v : grafoSubte.vertices()) {
            mapVertices.put(v.getElement(), grafoTiempo.insertVertex(v.getElement()));
        }

        for (Edge<Tramo> edge : grafoSubte.edges()) {
            Vertex<Estacion>[] endVerts = grafoSubte.endVertices(edge);
            grafoTiempo.insertEdge(
                mapVertices.get(endVerts[0].getElement()),
                mapVertices.get(endVerts[1].getElement()),
                edge.getElement().getTiempo()
            );
        }

        Vertex<Estacion> vOrigen = mapVertices.get(origen);
        Vertex<Estacion> vDestino = mapVertices.get(destino);

        if (vOrigen == null || vDestino == null) {
            throw new RutaNoEncontradaException(origen.getNombre(), destino.getNombre());
        }

        PositionalList<Vertex<Estacion>> listaCamino = GraphAlgorithms.shortestPathList(grafoTiempo, vOrigen, vDestino);

        if (listaCamino == null || listaCamino.isEmpty()) {
            throw new RutaNoEncontradaException(origen.getNombre(), destino.getNombre());
        }

        List<Tramo> recorrido = new ArrayList<>();
        Position<Vertex<Estacion>> curr = listaCamino.first();

        while (curr != null && listaCamino.after(curr) != null) {
            Vertex<Estacion> v1 = curr.getElement();
            curr = listaCamino.after(curr);
            Vertex<Estacion> v2 = curr.getElement();

            Vertex<Estacion> gV1 = vertices.get(v1.getElement().getCodigo());
            Vertex<Estacion> gV2 = vertices.get(v2.getElement().getCodigo());

            Edge<Tramo> edge = null;
            if (gV1 != null && gV2 != null) {
                edge = grafoSubte.getEdge(gV1, gV2);
                if (edge == null) {
                    edge = grafoSubte.getEdge(gV2, gV1);
                }
            }

            if (edge != null) {
                recorrido.add(edge.getElement());
            }
        }

        return recorrido;
    }

    /** Tiempo total del recorrido; una lista vacía no requiere desplazamiento. */
    public int calcularTiempoTotal(List<Tramo> recorrido) {
        if (recorrido == null) return 0;
        return recorrido.stream().mapToInt(Tramo::getTiempo).sum();
    }

    /** Criterio histórico: misma línea implica viaje en vagón. No reinterpreta tipo. */
    public int calcularTiempoEnVagon(List<Tramo> recorrido) {
        if (recorrido == null) return 0;
        return recorrido.stream().filter(t -> t.getEstacion1().getLinea()
                .equals(t.getEstacion2().getLinea())).mapToInt(Tramo::getTiempo).sum();
    }

    /** Criterio histórico: líneas diferentes implican transbordo a pie. */
    public int calcularTiempoCaminando(List<Tramo> recorrido) {
        if (recorrido == null) return 0;
        return recorrido.stream().filter(t -> !t.getEstacion1().getLinea()
                .equals(t.getEstacion2().getLinea())).mapToInt(Tramo::getTiempo).sum();
    }
}
