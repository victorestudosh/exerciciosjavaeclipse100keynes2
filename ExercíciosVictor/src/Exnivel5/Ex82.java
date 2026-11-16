package Exnivel5;

import java.util.HashMap;

public class Ex82 {
	public static void main(String[] args) {
		HashMap<Integer, String> pessoas = new HashMap<Integer, String>();
		
		pessoas.put(1, " Miguel");
		pessoas.put(2, " Mayara");
		pessoas.put(3, " Victor");
		
		System.out.println(pessoas);
		
		System.out.println("\n Pessoa buscada na lista:" + pessoas.get(3) + "\n");
		
		pessoas.remove(2);
		
		System.out.println(pessoas);
		
		System.out.println("\nQuantidade de pessoas na lista: " + pessoas.size());
	}
 }
