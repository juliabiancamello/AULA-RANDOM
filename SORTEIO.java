package aularandom;

import java.util.Random;

public class SORTEIO {
	
	public static void main(String[] args) {
	Random ler = new Random();
	int numeroSorteado = ler.nextInt(30) + 1;

	System.out.println("Sorteando um número entre 1 e 30...");
	System.out.println("O aluno sorteado foi o de número: " + numeroSorteado);
	    
	}
	
}
