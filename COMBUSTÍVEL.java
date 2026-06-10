package aularandom;

import java.util.Random;

public class COMBUSTÍVEL {
	public static void main(String[] args) {
		Random ver = new Random();

		int porcentagemAgua = ver.nextInt(101);

		System.out.println("Volume de água detectado: " + porcentagemAgua + "%");

		if (porcentagemAgua < 20) {
		    System.out.println("Volume insuficiente! Risco de explosão.");
        } 
		else if (porcentagemAgua > 60) {
		    System.out.println("Volume excessivo! O foguete não vai ter força para subir.");
	    } 
		else if (porcentagemAgua >= 30 && porcentagemAgua <= 50) {
		    System.out.println("Mistura ideal!");
		} 
		else {
		    System.out.println("O lançamento é seguro, mas a força será menor.");
		      
		}
		   
	}

}
