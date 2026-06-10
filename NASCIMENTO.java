package aularandom;

import java.util.Scanner;

public class NASCIMENTO {
	
	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

		System.out.print("Digite o ano de seu nascimento: ");
		int ano = ler.nextInt();
		ler.close();
		
		if (ano >= 1946 && ano <= 1964) {
		    System.out.println("Você pertence à geração: Baby Boomers");
		} else if (ano >= 1965 && ano <= 1980) {
		    System.out.println("Você pertence à geração: Geração X");
		} else if (ano >= 1981 && ano <= 1996) {
		    System.out.println("Você pertence à geração: Millennials - Geração Y");
		} else if (ano >= 1997 && ano <= 2010) {
		    System.out.println("Você pertence à geração: Geração Z");
	    } else if (ano > 2010) {
		    System.out.println("Você pertence à geração: Geração Alpha");
	    } else {
		    System.out.println("Ano Inválido");
		}
		
		   
	}
}
