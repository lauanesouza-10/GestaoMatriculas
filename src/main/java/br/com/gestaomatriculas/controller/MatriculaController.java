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
import br.com.gestaomatriculas.model.Curso;
import br.com.gestaomatriculas.model.Matricula;
import br.com.gestaomatriculas.repository.AlunoRepository;
import br.com.gestaomatriculas.repository.CursoRepository;
import br.com.gestaomatriculas.repository.MatriculaRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/matriculas")
public class MatriculaController {

    private final MatriculaRepository matriculaRepository;
    private final AlunoRepository alunoRepository;
    private final CursoRepository cursoRepository;

    public MatriculaController(
            MatriculaRepository matriculaRepository,
            AlunoRepository alunoRepository,
            CursoRepository cursoRepository) {

        this.matriculaRepository = matriculaRepository;
        this.alunoRepository = alunoRepository;
        this.cursoRepository = cursoRepository;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("matriculas", matriculaRepository.findAll());
        return "matriculas/lista";
    }

    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("alunos", alunoRepository.findAll());
        model.addAttribute("cursos", cursoRepository.findAll());
        return "matriculas/formulario";
    }

    @PostMapping("/salvar")
    public String salvar(
            @RequestParam Long alunoId,
            @RequestParam Long cursoId,
            RedirectAttributes redirectAttributes) {

        Aluno aluno = alunoRepository.findById(alunoId).orElse(null);
        Curso curso = cursoRepository.findById(cursoId).orElse(null);

        if (aluno == null || curso == null) {
            redirectAttributes.addFlashAttribute(
                    "erro", "Aluno ou curso não encontrado.");
            return "redirect:/matriculas/novo";
        }

        boolean jaMatriculado =
                matriculaRepository.existsByAlunoIdAndCursoIdAndStatus(
                        alunoId, cursoId, "ATIVA");

        if (jaMatriculado) {
            redirectAttributes.addFlashAttribute(
                    "erro", "Este aluno já possui matrícula ativa neste curso.");
            return "redirect:/matriculas/novo";
        }

        long vagasOcupadas =
                matriculaRepository.countByCursoIdAndStatus(
                        cursoId, "ATIVA");

        if (curso.getVagasTotais() == null ||
                vagasOcupadas >= curso.getVagasTotais()) {

            redirectAttributes.addFlashAttribute(
                    "erro", "Não existem vagas disponíveis neste curso.");
            return "redirect:/matriculas/novo";
        }

        Matricula matricula = new Matricula();
        matricula.setAluno(aluno);
        matricula.setCurso(curso);

        matriculaRepository.save(matricula);

        redirectAttributes.addFlashAttribute(
                "sucesso", "Matrícula realizada com sucesso!");

        return "redirect:/matriculas";
    }

    @PostMapping("/cancelar/{id}")
    public String cancelar(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        Matricula matricula =
                matriculaRepository.findById(id).orElse(null);

        if (matricula != null) {
            matricula.setStatus("CANCELADA");
            matriculaRepository.save(matricula);

            redirectAttributes.addFlashAttribute(
                    "sucesso", "Matrícula cancelada. Vaga liberada!");
        }

        return "redirect:/matriculas";
    }
}
