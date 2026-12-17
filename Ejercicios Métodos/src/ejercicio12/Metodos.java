package ejercicio12;

import java.util.Scanner;

public class Metodos {
	
	static String leeCaracteres() {
		Scanner entrada = new Scanner(System.in);
		String cadenaFinal = "";
		char caracter;
		do {
			System.out.print("Dime un caracter: ");
			caracter = entrada.nextLine().charAt(0);
			if (caracter != '0') {
				cadenaFinal += caracter + " ";
			}
		} while (caracter != '0');
		entrada.close();
		return cadenaFinal;
	}

}
