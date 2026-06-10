package aularandom;

import java.util.Random;
import java.util.Scanner;

public class PENALTI {
	public static void main(String[] args) {
	Scanner ler = new Scanner(System.in);
	Random ver = new Random();
	
	System.out.println("Escolha onde chutar:");
	System.out.println("1 - Esquerda");
	System.out.println("2 - Meio");
	System.out.println("3 - Direita");
	System.out.print("Sua escolha: ");
	        
	int chuteJogador = ler.nextInt();

	int escolhaGoleiro = ver.nextInt(3) + 1;
	ler.close();

	System.out.println("Goleiro pulou para o lado: " + escolhaGoleiro);

	if (chuteJogador < 1 || chuteJogador > 3) {
	    System.out.println("Chutou para fora! Escolha apenas 1, 2 ou 3.");
	} else if (chuteJogador != escolhaGoleiro) {
	    System.out.println("GOOOOOL!!!!!!");
	} else {
	    System.out.println("Defesa do goleiro - Você chutou em cima dele.");
	}
	
	    }
	}
