package ejercicio07;

public class Metodos {

	public static void abecedario() {
		for (int i = 0; i <= 'Z' - 'A'; i++) {
			for (int j = 0; j <= 'Z' - 'A'; j++) {
				for (int k = 0; k <= 'Z' - 'A'; k++) {
					System.out.print((char) ('A' + i));
					System.out.print((char) ('A' + j));
					System.out.println((char) ('A' + k));
				}
			}
		}
	}
	
	public static void laCerdada() {
		for (char i = 'A'; i <= 'Z'; i++) {
			System.out.println(i);
		}
	}
	
	public static void contador() {
		for (int i = 0; i < 10; i++) {
			for (int j = 0; j < 10; j++) {
				for (int k = 0; k < 10; k++) {
					System.out.println("" + i + j + k);
				}
			}
		}
	}

}
