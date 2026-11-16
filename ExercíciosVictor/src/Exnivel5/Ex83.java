package Exnivel5;

import java.util.Scanner;
import java.util.Arrays;

public class Ex83 {
	public static void main(String[] args) {
		 Scanner teclado = new Scanner(System.in);
		 
		 System.out.println("Digite a primeira palavra:");
		 String palavra1 = teclado.nextLine();

		 System.out.println("Digite a segunda palavra:");
		 String palavra2 = teclado.nextLine();
		 
		 char[] arrayPalavra1 = palavra1.toCharArray();
		 char[] arrayPalavra2 = palavra2.toCharArray();
		 
		 Arrays.sort(arrayPalavra1);
		 Arrays.sort(arrayPalavra2);
		 
		 if (Arrays.equals(arrayPalavra1, arrayPalavra2)) {
			System.out.println("São anagramas!");
		} else {
			System.out.println("Não são anagramas!");
		}
	}
}
