package aularandom;

import java.util.Random;

public class ALEATORIO {
	
	public static void main(String[] args) {
		Random ler = new Random();
		
		int numero = ler.nextInt(3);
		
		System.out.println(numero);
	}

}
