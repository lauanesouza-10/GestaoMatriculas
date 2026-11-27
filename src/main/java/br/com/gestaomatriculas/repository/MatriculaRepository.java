/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.com.gestaomatriculas.repository;

/**
 *
 * @author lauanesouza
 */
import br.com.gestaomatriculas.model.Matricula;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MatriculaRepository
        extends JpaRepository<Matricula, Long> {

    long countByCursoIdAndStatus(Long cursoId, String status);

    boolean existsByAlunoIdAndCursoIdAndStatus(
            Long alunoId,
            Long cursoId,
            String status
    );
}
