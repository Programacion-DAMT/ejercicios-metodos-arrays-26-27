package ejercicio11;

public class Metodos {

	public static String cifrar(String cadena, int desfase) {
		cadena = cadena.toLowerCase();
		String cifrada = "";
		for (int i = 0; i < cadena.length(); i++) {
			char caracter = cadena.charAt(i);
			if (caracter + desfase > 'z') {
				int saltos = caracter - 'z';
				int saltosRestantes = desfase - saltos;
				caracter = (char) ('a' + saltosRestantes - 1);
			} else {
				caracter += desfase;
			}
			cifrada += caracter;
		}
		return cifrada;
	}
	
	public static String cifrar2(String cadena, int desfase) {
		cadena = cadena.toLowerCase();
		String cifrada = "";
		for (int i = 0; i < cadena.length(); i++) {
			char caracter = cadena.charAt(i);
			int numCar = caracter - 'a';
			int numCifrado = (numCar + desfase) % 26;
			cifrada += (char) ('a' + numCifrado);
		}
		return cifrada;
	}
	
}
