import java.util.Scanner;

public class TestaProdutos {

	public static void main(String[] args) {
		ProdutosDAO prod = new ProdutosDAO();
		int opcao = 0, resp = 1, quantidade, cod_unidade, unidade, idProd, idUni;
		double preco_unitario;
		String nome_produto,cigla;
		
		Scanner lerInt = new Scanner(System.in);
		Scanner lerString = new Scanner(System.in);
		Scanner lerDouble = new Scanner(System.in);
		
		while(resp == 1) {
			System.out.println("INDIQUE A OPERAÇÃO DESEJEDA");
			System.out.println("TABELA PRODUTOS");
			System.out.println("1 - INSERIR PRODUTO");
			System.out.println("2 - LISTAR PRODUTOS");
			System.out.println("3 - ATUALIZAR PRODUTOS");
			System.out.println("4 - DELETAR PRODUTOS");
			System.out.println(" ");
			System.out.println("TABELA UNIDADES");
			System.out.println("5 - INSERIR UNIDADES");
			System.out.println("6 - LISTAR UNIDADES");
			System.out.println("7 - ATUALIZAR UNIDADES");
			System.out.println("8 - DELETAR UNIDADES");
			System.out.println("OBS: se não tiver unidade cadastrada, insira primerio! ");
			opcao = lerInt.nextInt();
			
			switch(opcao) {
			case 1:
				//inserir produtos
				System.out.println("nome do produto: ");
				nome_produto = lerString.nextLine();
				System.out.println("Quantidade: ");
				quantidade = lerInt.nextInt();
				System.out.println("Código da unidade: ");
				cod_unidade = lerInt.nextInt();
				System.out.println("Preço unitário");
				preco_unitario = lerDouble.nextDouble();
				
				prod.inserirProd(nome_produto, quantidade, cod_unidade, preco_unitario);
				break;
			case 2: 
				//listar produtos
				System.out.println("Lista de Produtos: ");
				for(String gg : prod.listarProd()) {
					System.out.println(gg);
				}
				break;
			case 3:
				//Atualizar produtos
				System.out.println("Digite o id do produto que deseja atualizar: ");
				idProd = lerInt.nextInt();
				System.out.println("Novo nome do produto: ");
				nome_produto = lerString.nextLine();
				System.out.println("Nova Quantidade: ");
				quantidade = lerInt.nextInt();
				System.out.println("Novo Código da unidade: ");
				cod_unidade = lerInt.nextInt();
				System.out.println("Novo preço unitário");
				preco_unitario = lerDouble.nextDouble();
			prod.atualizarProd(idProd, nome_produto, quantidade, cod_unidade, preco_unitario);
				break;
			case 4:
				//Deletar produtos
				System.out.println("Digite o id do Produto que deseja deletar: ");
				idProd = lerInt.nextInt();
				prod.deletarProd(idProd); 
				break;
			case 5: 
				//inserir produtos
				System.out.println("Cigla do produto(MÁXIMO 5): ");
				cigla = lerString.nextLine();
				System.out.println("Unidade: ");
				unidade = lerInt.nextInt();
			
				prod.inserirUNI(cigla, unidade);
				break;
			case 6: 
				//listar Unidades
				System.out.println("Lista de Produtos: ");
				for(String gg : prod.listarUni()) {
					System.out.println(gg);
				}
				break;
			case 7:
				//atualizar unidades
				System.out.println("Digite o id do produto que deseja atualizar: ");
				idUni = lerInt.nextInt();
				System.out.println("Nova cigla: ");
				cigla = lerString.nextLine();
				System.out.println("Nova unidade: ");
				unidade = lerInt.nextInt();
				
			prod.atualizarUni(idUni, cigla, unidade);
			break;
			case 8:
				//deletar unidades
				System.out.println("Digite o id do Produto que deseja deletar: ");
				idUni = lerInt.nextInt();
				prod.deletarProd(idUni); 
				break;
				default:
					System.out.println("opção inválida!");
			}
			System.out.println("\nContinuar? 1 = sim / 2 = não");
			resp = lerInt.nextInt();
		}
	/*	prod.inserirUNI("games", 5);
		prod.inserirProd("borracha", 6,9, 5.00);
		for(String gg : prod.listarProd()) {
			System.out.println(gg);
		}
		for(String gg : prod.listarUni()) {
			System.out.println(gg);
		}
		prod.atualizarProd(8, "CANETA",5 , 6, 90.00);
		prod.atualizarUni(2, "skol", 7);
		prod.deletarProd(4);
		prod.deletarUni(1);
	}
	*/
	}

}
