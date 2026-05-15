package br.com.escola.AlunoRepository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.escola.moldel.Aluno;

public interface AlunoRepository extends JpaRepository<Aluno, Long>{
	
}

