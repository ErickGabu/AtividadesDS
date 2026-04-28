package estruturaDeCondicao;

import java.util.Scanner;

public class q03 {

	public static void main(String[] args) {
		/*
		 * 3. Faça um programa que leia três números e mostre o maior deles (if else).
		 */
		int maior = 0, numero;

		Scanner lerDados = new Scanner(System.in);

		for (int i = 0; i < 3; i++) {
			System.out.println("Digite um números: ");
			numero = lerDados.nextInt();
			if (maior <= numero) {
				maior = numero;
			}
		}
		System.out.println("O maior número digitado é: " + maior);
	}

}
