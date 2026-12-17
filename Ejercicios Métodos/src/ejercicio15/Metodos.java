package ejercicio15;

public class Metodos {
	
	static String palabraMasLarga(String palabras) {
		String masLarga = "";
		String palabraAhora = "";
		for (int i = 0; i < palabras.length(); i++) {
			char caracter = palabras.charAt(i);
			if (caracter != ' ') {
				palabraAhora += caracter;
			} else {
				if (palabraAhora.length() > masLarga.length()) {
					masLarga = palabraAhora;
				}
				palabraAhora = "";
			}
		}
		return masLarga;
	}

}
