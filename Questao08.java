package application;
import java.util.Scanner;;

public class Program {
	public static void main(String[] args) {
		// Corrigir logica de validacao
		Scanner sc = new Scanner(System.in);
		
		String senha = sc.nextLine();
		
		boolean resp = senhaValida(senha);
		
		if(resp) {
			System.out.println("SIM");
		} else {
			System.out.println("NAO");
		}
		
		sc.close();
	}
	
	public static boolean senhaValida(String senha) {
		int letraMaiuscula = 0;
		int letraMinuscula = 0;
		int numero = 0;
		int caractereEspecial = 0;
		
		if(senha.length() < 8) {
			return false;
		}
		
		for(int i = 0; i<senha.length(); i++) {
			if(senha.charAt(i) >= 48 && senha.charAt(i) <= 57) {
				numero = 1;
			}
			
			if(senha.charAt(i) >= 65 && senha.charAt(i) <= 90) {
				letraMaiuscula = 1;
			}
			
			if(senha.charAt(i) >= 97 && senha.charAt(i) <= 11) {
				letraMinuscula = 1;
			}
			
			if(senha.charAt(i) >= 33 && senha.charAt(i) <= 47) {
				caractereEspecial = 1;
			} else if (senha.charAt(i) >= 58 && senha.charAt(i) <= 64) {
				caractereEspecial = 1;
			} else if (senha.charAt(i) >= 91 && senha.charAt(i) <= 96) {
				caractereEspecial = 1;
			} else if (senha.charAt(i) >= 123 && senha.charAt(i) <= 127) {
				caractereEspecial = 1;
			}
		}
		
		if(letraMaiuscula == 1 && letraMinuscula == 1 && numero == 1 && caractereEspecial == 1) {
			return true;
		} else {
			return false;
		}
		
	}
}
