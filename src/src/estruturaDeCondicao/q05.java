package estruturaDeCondicao;

import java.util.Scanner;

public class q05 {

	public static void main(String[] args) {
		/*
		 * 5. Escreva um programa que leia a nota de um aluno e informe se ele está
		 * aprovado, em recuperação ou reprovado.
		 */
		
		double nota;

		Scanner lerDados = new Scanner(System.in);

		System.out.println("Digite um número: ");
		nota = lerDados.nextInt();

		if (nota >= 7 ) {
			System.out.println("APROVADO! ");
		} else if (nota < 7 && nota >= 5) {
			System.out.println("EM RECUPERAÇÃO! ");
		} else if (nota <=4) {
			System.out.println("REPROVADO! ");
		}

		
	}

}
