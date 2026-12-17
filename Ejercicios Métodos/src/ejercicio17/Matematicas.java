package ejercicio17;

public class Matematicas {

	static int absoluto(int a) {
		return a > 0 ? a : -a;
	}

	static double absoluto(double a) {
		if (a < 0) {
			return (-1) * a;
		}
		return a;
	}
	
	static int maximo(int a, int b) {
		return a > b ? a : b;
	}
	
	static double maximo(double a, double b) {
		return a > b ? a : b;
	}
	
	static int minimo(int a, int b) {
		return a < b ? a : b;
	}
	
	static double minimo(double a, double b) {
		return a < b ? a : b;
	}
	
	static int redondearBaja(double a) {
		return (int) a;
	}
	
	static int redondearAlza(double a) {
		if (a - redondearBaja(a) == 0) {
			return redondearBaja(a);
		}
		return redondearBaja(a) + 1;
	}
	
	static int aleatorio(int fin) {
		return redondearBaja(Math.random() * (fin + 1));
	}
	
	static int aleatorio(int inicio, int fin) {
		return inicio + aleatorio(fin - inicio);
	}

}
