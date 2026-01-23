package br.com.gerenciamento.repository;

import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;

@SpringBootTest
public class AlunoRepositoryTest {

    @Autowired
    private AlunoRepository alunoRepository;

    @Test
    public void findByStatusAtivo() {
        Aluno aluno = new Aluno();
        aluno.setNome("Maria Luiza");
        aluno.setMatricula("11111");
        aluno.setCurso(Curso.INFORMATICA);
        aluno.setTurno(Turno.MATUTINO);
        aluno.setStatus(Status.ATIVO);
        this.alunoRepository.save(aluno);

        List<Aluno> ativos = this.alunoRepository.findByStatusAtivo();
        Assertions.assertFalse(ativos.isEmpty());
    }

    @Test
    public void findByStatusInactive() {
        Aluno aluno = new Aluno();
        aluno.setNome("Maria Eduarda");
        aluno.setMatricula("22222");
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setTurno(Turno.NOTURNO);
        aluno.setStatus(Status.INATIVO);
        this.alunoRepository.save(aluno);

        List<Aluno> inativos = this.alunoRepository.findByStatusInativo();
        Assertions.assertFalse(inativos.isEmpty());
    }

    @Test
    public void findByNomeContainingIgnoreCase() {
        Aluno aluno = new Aluno();
        aluno.setNome("Maria Isabel");
        aluno.setMatricula("33333");
        aluno.setCurso(Curso.DIREITO);
        aluno.setTurno(Turno.NOTURNO);
        aluno.setStatus(Status.ATIVO);
        this.alunoRepository.save(aluno);

        List<Aluno> resultado = this.alunoRepository.findByNomeContainingIgnoreCase("isabel");
        Assertions.assertFalse(resultado.isEmpty());
    }

    @Test
    public void deletarAluno() {
        Aluno aluno = new Aluno();
        aluno.setNome("Maria Mariana");
        aluno.setMatricula("44444");
        aluno.setCurso(Curso.BIOMEDICINA);
        aluno.setTurno(Turno.MATUTINO);
        aluno.setStatus(Status.ATIVO);
        this.alunoRepository.save(aluno);

        this.alunoRepository.delete(aluno);
        Assertions.assertFalse(this.alunoRepository.findById(aluno.getId()).isPresent());
    }
}