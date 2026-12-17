package ejercicio14;

import ejercicio10.Metodos10;

public class Metodos {
	
	static int deCadenaAEntero(String cadena) {
		if (!Metodos10.esEntero(cadena)) {
			return 0;
		}
		int res = 0;
		int factor = 1;
		for (int i = cadena.length() - 1; i >= 0; i--) {
			char caracter = cadena.charAt(i);
			int cifra = numeroDe(caracter);
			res += factor * cifra;
			factor *= 10;
		}
		return res;
	}
	
	static int deCadenaAEntero(String cadena, int base) {
		int res = 0;
		int factor = 1;
		for (int i = cadena.length() - 1; i >= 0; i--) {
			char caracter = cadena.charAt(i);
			int cifra = numeroDe(caracter);
			res += factor * cifra;
			factor *= base;
		}
		return res;
	}
	
	static int deCadenaAEntero2(String cadena) {
		if (!Metodos10.esEntero(cadena)) {
			return 0;
		}
		int res = 0;
		for (int i = 0; i < cadena.length(); i++) {
			int cifra = numeroDe(cadena.charAt(i));
			res = (res * 10) + cifra;
		}
		return res;
	}
	
	static int deCadenaAEntero2(String cadena, int base) {
		int res = 0;
		for (int i = 0; i < cadena.length(); i++) {
			int cifra = numeroDe(cadena.charAt(i));
			res = (res * base) + cifra;
		}
		return res;
	}

	static int numeroDe(char caracter) {
		return caracter - '0';
	}

}
