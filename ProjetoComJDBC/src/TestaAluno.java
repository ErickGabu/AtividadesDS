
public class TestaAluno {

	public static void main(String[] args) {
		AlunoDAO dao = new AlunoDAO();
		
		//Inserir
		dao.inserir("Erick", "333333333333");
		dao.inserir("Eduardo", "33333333333333");
		
		System.out.println("Lista de alunos: ");
		for(String aluno : dao.listar()) {
			System.out.println(aluno);
		}
		dao.atualizar(6, "MAria Silva", "55555555");
		
		dao.deletar(2);
	}

}
