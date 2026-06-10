package aularandom;

import java.util.Random;

import java.util.Scanner;

public class ADIVINHAÇÃO {
	
	public static void main(String[] args) {
	Random ler = new Random();
	Scanner ver = new Scanner(System.in);
	int numeroSecreto = ler.nextInt(10) + 1;
	int sorte = ver.nextInt();

	System.out.println("Pensei em um número entre 1 e 10. Tente adivinhar!");
	System.out.print("Digite o seu palpite: ");
	ver.close();
	
	if (sorte == numeroSecreto) {
	    System.out.println("PARABÉNS! Você acertou! O número era: " + numeroSecreto);
    } else {
	    System.out.println("Você errou! O número correto era: " + numeroSecreto);
    }

 
	}
	
}
