package ejercicio01;

import java.util.Scanner;

public class Ejercicio01 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		System.out.print("Dime tu edad: ");
		int edad = entrada.nextInt();
		
		if (Metodos.esMayorDeEdad(edad)) { // edad >= 18
			System.out.println("Eres mayor de edad");
		} else {
			System.out.println("No eres mayor de edad");
		}
		
		entrada.close();
	}

}
