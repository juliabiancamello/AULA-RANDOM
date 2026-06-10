package aularandom;

import java.util.Random;

public class ALCANCE {
	
	public static void main(String[] args) {
		Random ler = new Random();
		int angulo = ler.nextInt(91);

		System.out.println("Ângulo configurado: " + angulo + "°");

		if (angulo == 45) {
		    System.out.println("Ângulo de 45°. Alcance máximo atingido!");
	    } else if (angulo >= 35 && angulo <= 55) {
		    System.out.println("O ângulo está bom.");
	    } else {
		    System.out.println("O ângulo não é eficiente. O foguete vai cair perto da base.");
		        }
		    }
		}
