package aularandom;

import java.util.Random;

public class PRESSÃO {
	public static void main(String[] args) {
	Random ler = new Random();
	int pressao = ler.nextInt(151);

	System.out.println("Pressão Atual: " + pressao + " PSI");
	
	if (pressao <= 60) {
	    System.out.println("Pressão Fraca");
	 } else if (pressao >= 61 && pressao <= 90) {
	    System.out.println("Pressão Ideal");
	 } else if (pressao >= 91 && pressao <= 110) {
	    System.out.println("Pressão Alta");
     }  else {
	    System.out.println("Risco de explosão");
	 }
	    
	}
	
}
