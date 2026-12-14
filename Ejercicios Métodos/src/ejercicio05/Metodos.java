package ejercicio05;

public class Metodos {

	static int aleatorio(int fin) {
		int aleatorio = (int) (Math.random() * (fin + 1));
		return aleatorio;
	}
	
	static int aleatorio(int inicio, int fin) {
		int aleatorio = (int) (inicio + aleatorio(fin - inicio));
		return aleatorio;
	}

}
