package aularandom;

import java.util.Random;

public class LANÇAMENTO {
	public static void main(String[] args) {
	Random ler = new Random();
	double velocidadeVento = ler.nextDouble() * 40; 
	int pressaoInterna = ler.nextInt(150);         
	int anguloLancamento = ler.nextInt(90);      

	System.out.printf("Vento: %.2f km/h\n", velocidadeVento);
	System.out.println("Pressão: " + pressaoInterna + " PSI");
	System.out.println("Ângulo: " + anguloLancamento + "°");
    
	if (velocidadeVento > 20) {
	System.out.println("Lançamento cancelado. Vento muito forte!");
	} 
	else if (pressaoInterna > 100) {
	System.out.println("Lançamento cancelado. Risco de explosão - Pressão Alta!");
	} 
	else if (anguloLancamento < 30 || anguloLancamento > 60) {
	System.out.println("Lançamento adiado. Ângulo inadequado - Mantenha entre 30° e 60°.");
	} 
	else {
	System.out.println("Lançamento autorizado! Boa sorte");
		        }
		    }
	}

