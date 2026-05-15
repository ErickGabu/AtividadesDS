package br.com.escola.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import br.com.escola.AlunoRepository.AlunoRepository;
import br.com.escola.moldel.Aluno;

@Controller
public class AlunoController {
@Autowired
private AlunoRepository repository;

@GetMapping("/")
private String inicio() {
	return "redirect:/alunos";
}
@GetMapping("/alunos")
public String listar(Model model) {
	List<Aluno> lista = repository.findAll();
	model.addAttribute("alunos", lista);
	return "lista";
}
@GetMapping("/novo")
public String novo(Model model) {
	model.addAttribute("aluno", new Aluno());
	return "formulario";
}
@PostMapping("/salvar")
public String salvar (@ModelAttribute Aluno aluno) {
	repository.save(aluno);
	return "redirect:/alunos";
}
@GetMapping("/editar/{id}")
public String editar (@PathVariable Long id, Model model) {
	Aluno aluno = repository.findById(id)
			.orElseThrow(() -> new IllegalArgumentException("Aluno inválido: " + id));
	model.addAttribute("aluno",aluno);
	return "formulario";
}
@GetMapping("/deletar/{id}")
public String deletar(@PathVariable Long id) {
	repository.deleteById(id);
	return "redirect:/alunos";
}
}