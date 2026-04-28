package src;

public class Aluno {
	String nome;
	double nota;

	public void exibirNota(String nome, double nota) {
		
		if(nota >=7 ) {
			System.out.println("O aluno " + nome + " está aprovado(a)!");
		}else {
			System.out.println("O aluno " + nome + " está reprovado(a)!");
		}
	}
	
}
