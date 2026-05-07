import java.util.Scanner;

public class TestaProdutos {

	public static void main(String[] args) {
		ProdutosDAO prod = new ProdutosDAO();
		Scanner lerString = new Scanner(System.in);
		Scanner lerInt = new Scanner(System.in);
		Scanner lerDouble = new Scanner(System.in);

		int resultado = 1, opcao = 0, id, cod_unidade ;
		String nome_produto, cigla, unidade;
		double quantidade, preco_unitario;
		
		while (resultado == 1) {
			System.out.println("INDIQUE A OPERAÇÃO DESEJADA!");
			System.out.println("1 - INSERIR NA TABELA PRODUTOS");
			System.out.println("2 - ATUALIZAR");
			System.out.println("3 - DELETAR");
			System.out.println("4 - LISTAR");
			System.out.println("5 - INSERIR NA TABELA UNIDADES");
			opcao = lerInt.nextInt();

			switch (opcao) {
			case 1:
				System.out.println("Digite o nome do produto: ");
				nome_produto = lerString.nextLine();
				System.out.println("Digite a quantidade: ");
				quantidade = lerDouble.nextDouble();
				System.out.println("Digite o código da unidade: ");
				cod_unidade = lerInt.nextInt();
				System.out.println("Digite o preço unitário: ");
				preco_unitario = lerDouble.nextDouble();
				prod.inserirProd(nome_produto, quantidade, cod_unidade, preco_unitario);
				break;
			case 2: 
				System.out.println("Digite o id do produto que deseja atualizar: ");
				id = lerInt.nextInt();
				System.out.println("Digite o novo nome do produto: ");
				nome_produto = lerString.nextLine();
				System.out.println("Digite a nova quantidade: ");
				quantidade = lerDouble.nextDouble();
				System.out.println("Digite o novo código da unidade: ");
				cod_unidade = lerInt.nextInt();
				System.out.println("Digite o novo preço do produto: ");
				preco_unitario = lerDouble.nextDouble();
				prod.atualizarProd(id, nome_produto, quantidade, cod_unidade, preco_unitario);
				break;
			case 3: 
				System.out.println("Digite o id do produto que dejesa deletar: ");
				id = lerInt.nextInt();
				prod.deletarProd(id);
				break;
			case 4: 
				System.out.println("LISTA DE PRODUTOS CADASTRADOS: ");
				for(String gg : prod.listarProd()) {
					System.out.println(gg);	
				}
				break;
			case 5: 
				System.out.println("Digite a cigla da unidade (MáXIMO 5 LETRAS): ");
				cigla = lerString.nextLine();
				System.out.println("Digite a unidade: ");
				unidade = lerString.nextLine();
				prod.inserirUNI(cigla, unidade);
			default:
				System.out.println("Opção Inválida! ");
			break;
			}
			System.out.println("Continuar? Yes = 1 / No = 2");
			resultado = lerInt.nextInt();
		}
	
	}
	

}
