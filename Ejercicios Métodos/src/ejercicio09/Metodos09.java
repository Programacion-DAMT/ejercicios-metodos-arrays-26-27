package ejercicio09;

import ejercicio08.Metodos08;

public class Metodos09 {

	static String palabraAleatoria(int longitud) {
		String resultado = "";
		for (int i = 0; i < longitud; i++) {
			char caracter = (char) Metodos08.aleatorio('A', 'Z');
			resultado += caracter;
		}
		return resultado;
	}

}
