package br.com.gerenciamento.repository;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@RunWith(SpringRunner.class)
@SpringBootTest
@Transactional
public class AlunoRepositoryTest {

    @Autowired
    private AlunoRepository alunoRepository;

    private Aluno criarAluno(String nome, Turno turno, Curso curso, Status status, String matricula) {
        Aluno aluno = new Aluno();

        aluno.setNome(nome);
        aluno.setTurno(turno);
        aluno.setCurso(curso);
        aluno.setStatus(status);
        aluno.setMatricula(matricula);

        return aluno;
    }

    @Test
    public void deveRetornarAlunosAtivos() {
        Aluno alunoAtivo = criarAluno("Manoel Gomes", Turno.NOTURNO, Curso.BIOMEDICINA, Status.ATIVO, "102030");
        Aluno alunoInativo = criarAluno("Ronaldinho", Turno.MATUTINO, Curso.ENFERMAGEM, Status.INATIVO, "405060");

        alunoRepository.save(alunoAtivo);
        alunoRepository.save(alunoInativo);

        Assert.assertEquals(List.of(alunoAtivo), alunoRepository.findByStatusAtivo());
    }

    @Test
    public void deveRetornarAlunosInativos() {
        Aluno alunoAtivo = criarAluno("Manoel Gomes", Turno.NOTURNO, Curso.BIOMEDICINA, Status.ATIVO, "102030");
        Aluno alunoInativo = criarAluno("Ronaldinho", Turno.MATUTINO, Curso.ENFERMAGEM, Status.INATIVO, "405060");

        alunoRepository.save(alunoAtivo);
        alunoRepository.save(alunoInativo);

        Assert.assertEquals(List.of(alunoInativo), alunoRepository.findByStatusInativo());
    }

    @Test
    public void deveRetornarAlunoUsandoSeuNomeIgnorandoCaixaAlta() {
        Aluno alunoManoel = criarAluno("Manoel Gomes", Turno.NOTURNO, Curso.BIOMEDICINA, Status.ATIVO, "102030");
        Aluno alunoRonaldinho = criarAluno("Ronaldinho", Turno.MATUTINO, Curso.ENFERMAGEM, Status.INATIVO, "405060");

        alunoRepository.save(alunoManoel);
        alunoRepository.save(alunoRonaldinho);

        Assert.assertEquals(List.of(alunoManoel), alunoRepository.findByNomeContainingIgnoreCase("MANOEL"));
    }

    @Test
    public void deveRetornarListaVaziaSeNomeCorrespondenteNaoExiste() {
        Aluno aluno = criarAluno("Manoel Gomes", Turno.NOTURNO, Curso.BIOMEDICINA, Status.ATIVO, "102030");

        alunoRepository.save(aluno);

        Assert.assertTrue(alunoRepository.findByNomeContainingIgnoreCase("RONALDINHO").isEmpty());
    }
}
