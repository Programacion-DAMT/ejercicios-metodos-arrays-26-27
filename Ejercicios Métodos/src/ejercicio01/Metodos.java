package ejercicio01;

public class Metodos {

	static boolean esMayorDeEdad(int edad) {
		if (edad >= 18) {
			return true;
		} else {
			return false;
		}
	}

	static boolean esMayorDeEdad2(int edad) {
		if (edad >= 18) {
			return true;
		}
		return false;
	}
	
	static boolean esMayorDeEdad3(int edad) {
		return edad >= 18;
	}

}
