package estruturaDeCondicao;

import java.util.Scanner;

public class q04 {

	public static void main(String[] args) {
		/*
		 * 4. Crie um programa que leia um número inteiro e use switch case para exibir
		 * o dia da semana correspondente (1 = Domingo, 2 = Segunda...)
		 */
		int dia;

		Scanner lerDados = new Scanner(System.in);

		

		do {
			System.out.println("DIAS DA SEMANA: \n1 \n2 \n3 \n4 \n5 \n6 \n7 \n8 para sair");
		dia = lerDados.nextInt();
			switch (dia) {
			case 1: {
				System.out.println("Domingo");
				break;
			}
			case 2: {
				System.out.println("Segunda - feira");
				break;
			}
			case 3: {
				System.out.println("Terça - feira");
				break;
			}
			case 4: {
				System.out.println("Quarta - feira");
				break;
			}
			case 5: {
				System.out.println("Quinta - feira");
				break;
			}
			case 6: {
				System.out.println("Sexta - feira");
				break;
			}
			case 7: {
				System.out.println("Sábado");
				break;
			}
		
			  case 8:
		            System.out.println("Saindo...");
		            break;
		        default:
		            System.out.println("Opção inválida");
			}

		} while (dia != 8);
	}
}