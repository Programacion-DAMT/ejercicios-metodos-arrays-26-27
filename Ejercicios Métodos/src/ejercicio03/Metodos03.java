package ejercicio03;

public class Metodos03 {
	
	public static boolean esDigito(char c) {
		if ("1234567890".contains(String.valueOf(c))) {
			return true;
		}
		return false;
	}
	
	public static boolean esDigito2(char c) {
		if ("1234567890".indexOf(c) >= 0) {
			return true;
		}
		return false;
	}
	
	public static boolean esDigito3(char c) {
		if (c >= '0' && c <= '9') {
			return true;
		}
		return false;
	}
	
	public static boolean esDigito4(char c) {
		return c >= '0' && c <= '9';
	}

}
