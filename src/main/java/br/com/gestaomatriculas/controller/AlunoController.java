/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.gestaomatriculas.controller;

/**
 *
 * @author lauanesouza
 */
import br.com.gestaomatriculas.model.Aluno;
import br.com.gestaomatriculas.repository.AlunoRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PathVariable;


@Controller
@RequestMapping("/alunos")
public class AlunoController {

    private final AlunoRepository alunoRepository;

    public AlunoController(AlunoRepository alunoRepository) {
        this.alunoRepository = alunoRepository;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("alunos", alunoRepository.findAll());
        return "alunos/lista";
    }

    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("aluno", new Aluno());
        return "alunos/formulario";
    }

    @PostMapping("/salvar")
    public String salvar(Aluno aluno) {
        alunoRepository.save(aluno);
        return "redirect:/alunos";
    }


@GetMapping("/editar/{id}")
public String editar(@PathVariable Long id, Model model) {

    Aluno aluno = alunoRepository.findById(id)
            .orElseThrow(() ->
                new IllegalArgumentException("Aluno não encontrado"));

    model.addAttribute("aluno", aluno);

    return "alunos/formulario";
}

    @PostMapping("/excluir/{id}")
    public String excluir(@PathVariable Long id) {
        if (alunoRepository.existsById(id)) {
            alunoRepository.deleteById(id);
        }

        return "redirect:/alunos";
    }

}


