package ejercicio12_bien;

import java.util.Scanner;

public class Ejercicio12 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		System.out.print("Dime tu nombre: ");
		String usuario = entrada.nextLine();
		System.out.println(usuario + ": " + Metodos.leeCaracteres(entrada));
		System.out.println(Metodos.leeCaracteres(entrada));
		System.out.print("Repetir proceso (s/n)? ");
		boolean repetir = entrada.nextLine().toLowerCase().startsWith("s");
		if (repetir) {
			System.out.println("No está implementado aún");
		}
		entrada.close();
	}

}
