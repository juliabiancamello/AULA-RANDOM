package aularandom;

import java.util.Random;

public class DADO {
	
	public static void main(String[] args) {
        Random ler = new Random();
        int dado = ler.nextInt(6) + 1;
 
        System.out.println("Lançando o dado");
		System.out.println("O valor sorteado foi: " + dado);
		   
	}

}
