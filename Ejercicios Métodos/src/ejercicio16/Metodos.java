package ejercicio16;

public class Metodos {
	
	public static String invertirCadena(String cadena) {
		String invertida = "";
		for (int i = 0; i < cadena.length(); i++) {
			char caracter = cadena.charAt(i);
			invertida = caracter + invertida;
		}
		return invertida;
	}
	
	public static String invertirCadena2(String cadena) {
		String invertida = "";
		for (int i = cadena.length() - 1; i >= 0; i--) {
			invertida += cadena.charAt(i);
		}
		return invertida;
	}

	public static String invertirCadenaRecur(String cadena) {
		if (cadena.isEmpty()) {
			return "";
		}
		
		return invertirCadenaRecur(cadena.substring(1)) + cadena.charAt(0);
	}
	
	public static void causaStackOverflow(int a) {
		System.out.println(a);
		causaStackOverflow(a + 1);
	}
}
