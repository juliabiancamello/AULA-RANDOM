package aularandom;

import java.util.Scanner;

public class CLASSIFICACAO {
	public static void main(String[] args) {
	Scanner ler = new Scanner(System.in);
	int sexo;
	double peso = ler.nextDouble();

	System.out.print("Informe o sexo (M/F): ");
	sexo = ler.nextInt();

	System.out.print("Informe o peso (kg): ");
	ler.close();

	     if (sexo == 'M') {
	 
		 if (peso <= 56.7) {
	          System.out.println("Categoria: Peso Mosca");
	   } else if (peso <= 61.2) {
	          System.out.println("Categoria: Peso Galo");
	   } else if (peso <= 65.8) {
	          System.out.println("Categoria: Peso Pena");
	   } else if (peso <= 70.3) {
	          System.out.println("Categoria: Peso Leve");
	   } else if (peso <= 77.1) {
	          System.out.println("Categoria: Peso Meio-Médio");
	   } else if (peso <= 83.9) {
	          System.out.println("Categoria: Peso Médio");
	   } else if (peso <= 93.0) {
	          System.out.println("Categoria: Peso Meio-Pesado");
	   } else {
	          System.out.println("Categoria: Peso Pesado");
	   }
	 } else if (sexo == 'F') {
	      
		 if (peso <= 52.2) {
	          System.out.println("Categoria: Peso Palha");
	   } else {
	          System.out.println("Outras categorias femininas");
	   }
	 
	 } else {
	          System.out.println("Sexo inválido. Use M ou F.");
	        
	 }

	   
	}
	
}
