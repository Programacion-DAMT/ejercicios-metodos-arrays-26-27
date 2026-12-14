package ejercicio04;

public class Ejercicio04 {

	public static void main(String[] args) {
		System.out.println(Metodos.esPrimo(121));
		System.out.println(Metodos.esPrimo(127));
		
		for (int i = 2; i < 5000; i++) {
			if (Metodos.esPrimo(i)) {
				System.out.println(i);
			}
		}
	}

}
