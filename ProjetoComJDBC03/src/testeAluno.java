import java.util.Scanner;

public class testeAluno {
	public static void main(String[] args) {

		AlunoDao03 dao03 = new AlunoDao03();
		Scanner lerString = new Scanner(System.in);
		Scanner lerInt = new Scanner(System.in);

		int resultado = 1, opcao = 0, id;
		String nome, cpf;
		/*
		 * dao03.inserir("ed", "5151");
		 * 
		 * dao03.delete(7);
		 * 
		 * dao03.atualizar("Alice", "67845", 8);
		 * 
		 * for(String gg : dao03.lista()) { System.out.println(gg); }
		 */

		while (resultado == 1) {
			System.out.println("INDIQUE A OPERAÇÃO DESEJADA!");
			System.out.println("1 - INSERIR");
			System.out.println("2 - ATUALIZAR");
			System.out.println("3 - DELETAR");
			System.out.println("4 - LISTAR");
			opcao = lerInt.nextInt();

			switch (opcao) {
			case 1:
				System.out.println("Digite o nome: ");
				nome = lerString.nextLine();
				System.out.println("Digite o cpf: ");
				cpf = lerString.nextLine();
				dao03.inserir(nome, cpf);
				break;
			case 2: 
				System.out.println("Digite o id do aluno que deseja atualizar: ");
				id = lerInt.nextInt();
				System.out.println("Digite o novo nome: ");
				nome = lerString.nextLine();
				System.out.println("Digite o novo cpf: ");
				cpf = lerString.nextLine();
				dao03.atualizar(nome, cpf, id);
				break;
			case 3: 
				System.out.println("Digite o id do aluno que dejesa deletar: ");
				id = lerInt.nextInt();
				dao03.delete(id);
				break;
			case 4: 
				System.out.println("LISTA DE ALUNOS CADASTRADOS: ");
				for(String gg : dao03.lista()) {
					System.out.println(gg);	
				}
				break;
			default:
				System.out.println("Opção Inválida! ");
			break;
			}
			System.out.println("Continuar? Yes = 1 / No = 2");
			resultado = lerInt.nextInt();
		}
	}
}