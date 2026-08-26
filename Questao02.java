package trabalhoPratico01_q2;
import java.util.Random;
import java.util.Scanner;

public class Program {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String texto = sc.nextLine();
		
		alteracao(texto);
		
		sc.close();
	}
	
	public static void alteracao(String texto) {
		String novoTexto = "";
		
		Random gerador = new Random();
		gerador.setSeed(4);
		char letra1 = (char)('a'+(Math.abs(gerador.nextInt())%26));
		char letra2 = (char)('a'+(Math.abs(gerador.nextInt())%26));
		
		System.out.println(letra1);
		System.out.println(letra2);
		
		for(int i = 0; i<texto.length();i++) {
			if(texto.charAt(i) == letra1) {
				novoTexto+= letra2;
			} else {
				novoTexto += texto.charAt(i);
			}
		}
		
		System.out.println(novoTexto);
		
	}
}