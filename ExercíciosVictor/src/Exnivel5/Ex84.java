
package Exnivel5;

import java.util.Map;

public class Ex84 {

	public static void main(String[] args) {

		Ex84Grafo grafo = new Ex84Grafo();

		grafo.adicionarVertice("A");
		grafo.adicionarVertice("B");
		grafo.adicionarVertice("C");
		grafo.adicionarVertice("D");

		grafo.adicionarAresta(new Ex84Aresta("A", "B", 2));
		grafo.adicionarAresta(new Ex84Aresta("A", "C", 5));
		grafo.adicionarAresta(new Ex84Aresta("B", "C", 1));
		grafo.adicionarAresta(new Ex84Aresta("B", "D", 4));
		grafo.adicionarAresta(new Ex84Aresta("C", "D", 2));

		Map<String, Double> resultado = Ex84Dijkstra.encontrarMenorCaminho(grafo, "A");

		System.out.println("ALGORITMO DE DIJKSTRA");
		System.out.println("Ponto inicial: A");
		System.out.println("__________________________");

		for (Map.Entry<String, Double> entrada : resultado.entrySet()) {
			System.out.println("Menor distância até " + entrada.getKey() + ": " + entrada.getValue());
		}
	}
}
