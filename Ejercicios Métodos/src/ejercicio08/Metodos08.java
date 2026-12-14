package ejercicio08;

public class Metodos08 {

	public static int aleatorio(int fin) {
		return aleatorio(0, fin);
	}
	
	public static int aleatorio(int inicio, int fin) {
		int aleatorio = (int) (inicio + Math.random() * (fin - inicio + 1));
		return aleatorio;
	}

}
