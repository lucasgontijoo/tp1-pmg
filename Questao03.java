package trabalhoPratico01_q3;
import java.util.Scanner;

public class Program {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		String texto = sc.nextLine();
		
		/*System.out.println(vogais(texto.toLowerCase()));*/
		/*System.out.println(consoantes(texto.toLowerCase()));*/
		/*System.out.println(ehInteiro(texto));*/	
		System.out.println(ehReal(texto));

		
		sc.close();
	}
	
	public static boolean vogais(String texto) {
		for(int i = 0; i<texto.length(); i++) {
			if(!(texto.charAt(i) == 'a' || texto.charAt(i) == 'e' || texto.charAt(i) == 'i' || texto.charAt(i) == 'o' || texto.charAt(i) == 'u')) {
				return false;
			}
		}

		return true;
	}
	
	public static boolean consoantes(String texto) {
		for(int i = 0; i<texto.length(); i++) {
			if(texto.charAt(i) == 'a' || texto.charAt(i) == 'e' || texto.charAt(i) == 'i' || texto.charAt(i) == 'o' || texto.charAt(i) == 'u') {
				return false;
			}
		}

		return true;
	}
	
	public static boolean ehInteiro(String texto) {
		try {
			int num = Integer.parseInt(texto);
		} catch (NumberFormatException err) {
			return false;
		}
		
		return true;
	}
	
	public static boolean ehReal(String texto) {
		try {
			double num = Double.parseDouble(texto);
		} catch (NumberFormatException err) {
			return false;
		}
		
		return true;
	}
}
