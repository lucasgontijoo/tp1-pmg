package application;
import java.util.Scanner;

public class Program {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		String mensagem = sc.nextLine();
		
		ciframento(mensagem);
		sc.close();
	}
	
	public static void ciframento(String mensagem) {
		int chaveDeCiframento = 3;
		String mensagemCifrada = "";
		
		int aux = 0;
		
		// Percorro a minha mensagem e pego letra por letra, tranformo em um int e somo com minha chave de ciframento
		for(int i = 0; i<mensagem.length();i++) {
			aux = mensagem.charAt(i) + chaveDeCiframento;
			
			// Pego o meu valor que era int, e transformo em caractere, com base na ascii e adiciono ao conteúdo da string mensagemCifrada
			mensagemCifrada += (char)aux;
		}
		
		System.out.println(mensagemCifrada);
	}
}
