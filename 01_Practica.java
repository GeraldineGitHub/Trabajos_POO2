package grafo;

public class Arista {

public final String destino;
public final double peso;

public Arista(String destino, double peso) {

	this.destino = destino;
	this.peso = peso;
}

@Override
public int hashCode() {

	final int prime = 31;
	int result = 1;
	result = prime * result + ((destino == null) ? 0 : destino.hashCode());
	return result;
}

@Override
public String toString() {

	return destino + " (" + (int) peso + ")";
}

} package grafo;

public class Distancia implements Comparable {

private String nombre;
private Double distancia;

public Distancia(String nombre, Double distancia) {

	this.nombre = nombre;
	this.distancia = distancia;
}

public String obtenerVertice() {

	return this.nombre;
}

public Double obtenerValor() {

	return this.distancia;
}

@Override
public int compareTo(Distancia otra) {

	return this.distancia.compareTo(otra.distancia);
}

} package grafo;

import java.util.HashMap; import java.util.HashSet; import java.util.LinkedList; import java.util.PriorityQueue; import java.util.Queue;

public class Grafo {

private HashMap<String, Vertice> grafo;

public Grafo() {

	this.grafo = new HashMap<String, Vertice>();
}

public LinkedList<String> ordenamientoTopologico() {

	HashMap<String, Integer> gradoDeVertices = this.obtenerGradoDeVertices();

	Queue<String> colaVertices = new LinkedList<>();

	for (String vertice : gradoDeVertices.keySet()) {

		if (gradoDeVertices.get(vertice) == 0)
			colaVertices.add(vertice);
	}

	LinkedList<String> verticesOrdenados = new LinkedList<String>();

	while (!colaVertices.isEmpty()) {

		String vertice = colaVertices.poll();

		verticesOrdenados.add(vertice);

		for (Arista arista : grafo.get(vertice).obtenerAristasAdyacentes()) {

			int nuevoGrado = gradoDeVertices.get(arista.destino) - 1;
			gradoDeVertices.put(arista.destino, nuevoGrado);

			if (nuevoGrado == 0)
				colaVertices.add(arista.destino);
		}
	}

	if (verticesOrdenados.size() != grafo.keySet().size())
		throw new GrafoExcepcion("No se puede calcular el orden "
				+ "topológico porque el grafo tiene un ciclo.");

	return verticesOrdenados;
}

private HashMap<String, Integer> obtenerGradoDeVertices() {

	HashMap<String, Integer> gradoDeVertices = new HashMap<>();

	for (String vertice : grafo.keySet()) {

		int grado = this.grafo.get(vertice).obtenerGrado();

		gradoDeVertices.put(vertice, grado);
	}

	return gradoDeVertices;
}

public void agregarArista(String verticeOrigen, String verticeDestino, double peso) {

	Arista arista = new Arista(verticeDestino, peso);

	if (!grafo.containsKey(verticeOrigen))
		grafo.put(verticeOrigen, new Vertice());

	if (!grafo.containsKey(verticeDestino))
		grafo.put(verticeDestino, new Vertice());

	grafo.get(verticeOrigen).agregarArista(arista);

	grafo.get(verticeDestino).aumentarGrado();
}

public HashMap<String, String> dijkstra(String verticeInicial) {

	PriorityQueue<Distancia> colaDePrioridad = new PriorityQueue<>();
	HashMap<String, String> predecesores = new HashMap<>();
	HashMap<String, Double> distancias = new HashMap<>();
	HashMap<String, Boolean> estaVisitado = new HashMap<>();

	for (String vertice : grafo.keySet()) {

		distancias.put(vertice, Double.MAX_VALUE);
		predecesores.put(vertice, null);
		estaVisitado.put(vertice, false);
	}

	distancias.put(verticeInicial, 0.0);

	colaDePrioridad.add(new Distancia(verticeInicial, 0.0));

	while (!colaDePrioridad.isEmpty()) {

		Distancia unaDistancia = colaDePrioridad.poll();

		if (!estaVisitado.get(unaDistancia.obtenerVertice())) {

			estaVisitado.put(unaDistancia.obtenerVertice(), true);

			HashSet<Arista> aristas = grafo.get(unaDistancia.obtenerVertice()).obtenerAristasAdyacentes();

			for (Arista aristaAdyacente : aristas) {

				String verticeAdyacente = aristaAdyacente.destino;

				double nuevaDistancia = (unaDistancia.obtenerValor() + aristaAdyacente.peso);

				if (!estaVisitado.get(verticeAdyacente)
						&& nuevaDistancia < distancias.get(verticeAdyacente)) {

					distancias.put(verticeAdyacente, nuevaDistancia);
					predecesores.put(verticeAdyacente, unaDistancia.obtenerVertice());
					colaDePrioridad.add(new Distancia(verticeAdyacente, nuevaDistancia));
				}
			}
		}
	}

	return predecesores;
}

public HashMap<String, String> bellmanFord(String verticeInicial) {

	HashMap<String, String> predecesores = new HashMap<>();
	HashMap<String, Double> distancias = new HashMap<>();

	for (String vertice : grafo.keySet()) {

		distancias.put(vertice, Double.MAX_VALUE);
		predecesores.put(vertice, null);
	}

	distancias.put(verticeInicial, 0.0);

	for (int i = 1; i < grafo.keySet().size(); i++) {

		for (String vertice : grafo.keySet()) {

			for (Arista aristaAdyacente : grafo.get(vertice).obtenerAristasAdyacentes()) {

				String verticeAdyacente = aristaAdyacente.destino;

				double nuevaDistancia = distancias.get(vertice) + aristaAdyacente.peso;

				if (nuevaDistancia < distancias.get(verticeAdyacente)) {

					distancias.put(verticeAdyacente, nuevaDistancia);
					predecesores.put(verticeAdyacente, vertice);
				}
			}
		}
	}

	for (String vertice : grafo.keySet()) {

		for (Arista aristaAdyacente : grafo.get(vertice).obtenerAristasAdyacentes()) {

			String verticeAdyacente = aristaAdyacente.destino;

			double nuevaDistancia = distancias.get(vertice) + aristaAdyacente.peso;

			if (nuevaDistancia < distancias.get(verticeAdyacente)) {

				throw new GrafoExcepcion("No se puede calcular el orden "
						+ "topológico porque el grafo tiene un ciclo.");
			}
		}
	}

	return predecesores;
}

@Override
public String toString() {

	String mensaje = grafo.keySet().toString() + "\n";

	for (String vertice : grafo.keySet())
		mensaje += vertice + ": " + grafo.get(vertice).obtenerAristasAdyacentes() + "\n";

	return mensaje;
}

public static void main(String[] args) {

	Grafo grafoConAristaPositivas = new Grafo();
	Grafo grafoConAristaNegativas = new Grafo();

	grafoConAristaPositivas.agregarArista("V0", "V1", 1);
	grafoConAristaPositivas.agregarArista("V0", "V2", 2);
	grafoConAristaPositivas.agregarArista("V1", "V3", 3);
	grafoConAristaPositivas.agregarArista("V2", "V4", 3);
	grafoConAristaPositivas.agregarArista("V3", "V5", 4);
	grafoConAristaPositivas.agregarArista("V4", "V5", 4);

	System.out.println(grafoConAristaPositivas);
	System.out.println(grafoConAristaPositivas.ordenamientoTopologico());
	System.out.println(grafoConAristaPositivas.dijkstra("V0"));

	System.out.println();

	grafoConAristaNegativas.agregarArista("VA", "VB", 1);
	grafoConAristaNegativas.agregarArista("VA", "VC", 1);
	grafoConAristaNegativas.agregarArista("VC", "VB", -2);
	grafoConAristaNegativas.agregarArista("VC", "VD", 1);
	grafoConAristaNegativas.agregarArista("VD", "VE", 1);
	grafoConAristaNegativas.agregarArista("VB", "VE", 3);

	System.out.println(grafoConAristaNegativas);
	System.out.println(grafoConAristaNegativas.ordenamientoTopologico());
	System.out.println(grafoConAristaNegativas.bellmanFord("VA"));
}

} package grafo;

public class GrafoExcepcion extends RuntimeException {

private static final long serialVersionUID = 1L;

public GrafoExcepcion(String mensaje) {

	super(mensaje);
}

} Grafo grafo = new Grafo(); grafo.agregarArista("1", "2", 6); grafo.agregarArista("2", "1", 6);

	grafo.agregarArista("1", "3", 1);
	grafo.agregarArista("3", "1", 1);

	grafo.agregarArista("1", "4", 5);
	grafo.agregarArista("4", "1", 5);

	grafo.agregarArista("2", "5", 3);
	grafo.agregarArista("5", "2", 3);

	grafo.agregarArista("2", "3", 5);
	grafo.agregarArista("3", "2", 5);

	grafo.agregarArista("5", "3", 6);
	grafo.agregarArista("3", "5", 6);

	grafo.agregarArista("5", "6", 6);
	grafo.agregarArista("6", "5", 6);

	grafo.agregarArista("3", "6", 4);
	grafo.agregarArista("3", "6", 4);

	grafo.agregarArista("3", "4", 5);
	grafo.agregarArista("4", "3", 5);

	grafo.agregarArista("4", "6", 2);
	grafo.agregarArista("6", "4", 2);

	System.out.println(grafo.kruskal());                                                         package grafo;

import java.util.HashSet;

public class Vertice {

private HashSet<Arista> aristasAdyacentes;
private int grado;

public Vertice() {

	this.aristasAdyacentes = new HashSet<>();
	this.grado = 0;
}

public HashSet<Arista> obtenerAristasAdyacentes() {

	return this.aristasAdyacentes;
}

public void agregarArista(Arista arista) {

	this.aristasAdyacentes.add(arista);
}

public void aumentarGrado() {

	this.grado += 1;
}

public int obtenerGrado() {

	return this.grado;
}

@Override
public String toString() {

	return this.aristasAdyacentes.toString();
}

}
