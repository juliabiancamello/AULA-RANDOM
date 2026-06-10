package aularandom;

import java.util.Scanner;

public class DESAFIO1 {
	
	public static void main(String[] args) {
	Scanner ler = new Scanner(System.in);

	 System.out.print("Digite o nome do personagem: ");
	 int nome = ler.nextInt();
	 
	 System.out.print("Digite a força de " + nome + " (1 a 100): ");
	 int forca = ler.nextInt();
	 ler.close();

	 if (forca < 1 || forca > 100) {
	     System.out.println("O valor " + forca + " é inválido. Digite um número entre 1 e 100.");
	 } else if (forca <= 20) {
	     System.out.println("Personagem: " + nome);
	     System.out.println("Categoria: Iniciante");
	 } else if (forca <= 50) {
	     System.out.println("Personagem: " + nome);
	     System.out.println("Categoria: Guerreiro");
	 } else if (forca <= 80) {
	     System.out.println("Personagem: " + nome);
	     System.out.println("Categoria: Elite");
	 } else {
	     System.out.println("Personagem: " + nome);
	     System.out.println("Categoria: Lendário");
	 }
	 
	    }
	}
