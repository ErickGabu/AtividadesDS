package estruturaDeCondicao;

import java.util.Scanner;

public class q01 {

	public static void main(String[] args) {
		/*
		 * 1. Escreva um programa que leia um número e verifique se ele é positivo,
		 * negativo ou zero (if else if).
		 */
		Integer numero;

		Scanner lerDados = new Scanner(System.in);

		System.out.println("Digite um número: ");
		numero = lerDados.nextInt();

		if (numero > 0) {
			System.out.println("Seu número é positivo! ");
		} else if (numero < 0) {
			System.out.println("Seu número é negativo! ");
		} else {
			System.out.println("Seu número é zero! ");
		}

	}
}
