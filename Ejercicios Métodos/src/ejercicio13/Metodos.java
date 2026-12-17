package ejercicio13;

import java.util.Scanner;

public class Metodos {
	
	public static String leerCadenas(Scanner entrada) {
		String resultado = "";
		String cadena;
		do {
			System.out.print("Dime una cadena: ");
			cadena = entrada.nextLine();
			if (!cadena.equals("fin")) {
				resultado += cadena + ":";
			}
		} while (!cadena.equals("fin"));
		return resultado.substring(0, resultado.length() - 1);
	}

}
