package Exnivel5;

import java.util.ArrayList;

public class Ex84Grafo {

	private ArrayList<String> vertices;
	private ArrayList<Ex84Aresta> arestas;

	public Ex84Grafo() {
		this.vertices = new ArrayList<>();
		this.arestas = new ArrayList<>();
	}

	public Ex84Grafo(ArrayList<String> vertices, ArrayList<Ex84Aresta> arestas) {
		this.vertices = vertices;
		this.arestas = arestas;
	}

	public ArrayList<String> getVertices() {
		return vertices;
	}

	public void setVertices(ArrayList<String> vertices) {
		this.vertices = vertices;
	}

	public ArrayList<Ex84Aresta> getArestas() {
		return arestas;
	}

	public void setArestas(ArrayList<Ex84Aresta> arestas) {
		this.arestas = arestas;
	}

	public void adicionarVertice(String vertice) {
		if (!vertices.contains(vertice)) {
			vertices.add(vertice);
		}
	}

	public void adicionarAresta(Ex84Aresta aresta) {
		arestas.add(aresta);
	}
}
