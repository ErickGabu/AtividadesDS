package estruturaDeCondicao;

import java.util.Scanner;

public class q02 {

	public static void main(String[] args) {
		/*
		 * 2. Crie um programa que leia a idade de uma pessoa e informe se ela é
		 * criança, adolescente, adulto ou idoso.
		 */

		int idade;

		Scanner lerDados = new Scanner(System.in);
		System.out.println("Digite sua idade: ");
		idade = lerDados.nextInt();

		if (idade < 12) {
			System.out.println("Você é criança! ");
		} else if (idade >= 12 && idade < 18) {
			System.out.println("Você é adolescente! ");
		} else if (idade >= 18 && idade < 60) {
			System.out.println("Você é adulto! ");
		}else if(idade >= 60){
		System.out.println("Você é idoso! ");	
		}
	}
}
