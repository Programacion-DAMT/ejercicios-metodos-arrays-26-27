package ejercicio06;

public class Metodos {

	static void mostrarTablaAscii() {
		for (int i = 0; i <= 255; i++) {
			char c = (char) i;
			System.out.println(i + " => " + c);
		}
	}

}
