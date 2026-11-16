package Exnivel5;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

public class Ex84Dijkstra {

	public static Map<String, Double> encontrarMenorCaminho(Ex84Grafo grafo, String origem) {

		Map<String, Double> distancias = new HashMap<>();
		Set<String> visitados = new HashSet<>();

		for (String vertice : grafo.getVertices()) {
			distancias.put(vertice, Double.POSITIVE_INFINITY);
		}

		distancias.put(origem, 0.0);

		PriorityQueue<String> fila = new PriorityQueue<>(
				(a, b) -> Double.compare(distancias.get(a), distancias.get(b)));

		fila.add(origem);

		while (!fila.isEmpty()) {

			String atual = fila.poll();

			if (visitados.contains(atual)) {
				continue;
			}

			visitados.add(atual);

			for (Ex84Aresta aresta : grafo.getArestas()) {

				if (aresta.getOrigem().equals(atual)) {

					String destino = aresta.getDestino();

					double novaDistancia = distancias.get(atual) + aresta.getPeso();

					if (novaDistancia < distancias.get(destino)) {

						distancias.put(destino, novaDistancia);
						fila.add(destino);
					}
				}
			}
		}

		return distancias;
	}
}
