package ejercicio04;

public class Metodos {
	
	static boolean esPrimo(int numero) {
		for (int i = 2; i * i <= numero; i++) { // ó i < a
			if (numero % i == 0) {
				return false;
			}
		}
		return true;
	}
	
	static boolean esPrimoViejo(int num) {
		boolean resultado = true;
		for (int i = 2; i < num; i++) {
			if (num % i == 0) {
				resultado = false;
				break;
			}
		}
		return resultado;
	}

}
