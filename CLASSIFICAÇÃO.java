package aularandom;

import java.util.Random;

public class CLASSIFICAÇÃO {
	public static void main(String[] args) {
	Random ler = new Random();
	int distancia = ler.nextInt(201);
		
	System.out.println("Distância alcançada: " + distancia + " metros");

	if (distancia < 50) {
	    System.out.println("Sem medalha. Continue treinando!");
	} else if (distancia >= 50 && distancia <= 99) {
	    System.out.println("Medalha de Bronze!! ");
	} else if (distancia >= 100 && distancia <= 149) {
	    System.out.println("Medalha de Prata!! ");
	} else {
		System.out.println("Medalha de Ouro!! ");
		        }
	
	}

}
