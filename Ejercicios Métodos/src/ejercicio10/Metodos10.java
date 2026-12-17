package ejercicio10;

import ejercicio03.Metodos03;

public class Metodos10 {

	public static boolean esEntero(String numero) {
		if (!numero.startsWith("+") && !numero.startsWith("-") 
				&& !Metodos03.esDigito(numero.charAt(0))
				|| (numero.equals("+") || numero.equals("-"))) {
			return false;
		}
		for (int i = 1; i < numero.length(); i++) {
			char carI = numero.charAt(i);
			if (!Metodos03.esDigito(carI)) {
				return false;
			}
		}
		return true;
	}
	
	static boolean esEntero2(String numero) {
		if (numero.startsWith("+") || numero.startsWith("-")) {
			numero = numero.substring(1);
		}
		for (int i = 0; i < numero.length(); i++) {
			char carI = numero.charAt(i);
			if (!Metodos03.esDigito(carI)) {
				return false;
			}
		}
		return numero.length() > 0;
	}
	
	static boolean esEntero3(String numero) {
		boolean prefijo = numero.startsWith("+") || numero.startsWith("-");
		for (int i = prefijo ? 1 : 0; i < numero.length(); i++) {
			char carI = numero.charAt(i);
			if (!Metodos03.esDigito(carI)) {
				return false;
			}
		}
		return prefijo ? numero.length() > 1 : true;
	}

}
