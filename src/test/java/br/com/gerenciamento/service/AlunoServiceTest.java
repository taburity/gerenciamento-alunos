package br.com.gerenciamento.service;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import jakarta.validation.ConstraintViolationException;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;

@RunWith(SpringRunner.class)
@SpringBootTest
@Transactional
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
public class AlunoServiceTest {

    @Autowired
    private ServiceAluno serviceAluno;

    private Aluno criarAluno(String nome, Turno turno, Curso curso, Status status, String matricula) {
        Aluno aluno = new Aluno();

        aluno.setNome(nome);
        aluno.setTurno(turno);
        aluno.setCurso(curso);
        aluno.setStatus(status);
        aluno.setMatricula(matricula);

        return aluno;
    }

    private Aluno criarAluno() {
        Aluno aluno = new Aluno();

        aluno.setNome("Ivieri");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.INFORMATICA);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("177771");

        return aluno;
    }

    @Test
    public void getById() {
        Aluno aluno = new Aluno();
        aluno.setId(1L);
        aluno.setNome("Vinicius");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("123456");
        this.serviceAluno.save(aluno);

        Aluno alunoRetorno = this.serviceAluno.getById(1L);
        Assert.assertTrue(alunoRetorno.getNome().equals("Vinicius"));
    }

    @Test
    public void salvarSemNome() {
        Aluno aluno = new Aluno();
        aluno.setId(1L);
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("123456");
        Assert.assertThrows(ConstraintViolationException.class, () -> {
                this.serviceAluno.save(aluno);});
    }

    @Test
    public void deveEncontrarAlunoPeloIdComSucesso() {
        Aluno aluno = criarAluno();

        serviceAluno.save(aluno);

        Assert.assertEquals(aluno, serviceAluno.getById(aluno.getId()));
    }

    @Test
    public void deveRemoverAlunoCadastradoComSucesso() {
        Aluno aluno = criarAluno();

        serviceAluno.save(aluno);

        Long idAluno = aluno.getId();

        serviceAluno.deleteById(idAluno);

        Assert.assertThrows(NoSuchElementException.class, () -> serviceAluno.getById(idAluno));
    }

    @Test
    public void deveListarTodosAlunosCadastrados() {
        Aluno aluno1 = criarAluno();
        Aluno aluno2 = criarAluno("Manoel Gomes", Turno.MATUTINO, Curso.DIREITO, Status.ATIVO, "102030");

        serviceAluno.save(aluno1);
        serviceAluno.save(aluno2);

        Assert.assertEquals(List.of(aluno1, aluno2), serviceAluno.findAll());
    }

    @Test
    public void naoDeveSalvarAlunoComMatriculaInvalida() {
        Aluno aluno = criarAluno("Ronaldinho", Turno.MATUTINO, Curso.CONTABILIDADE, Status.ATIVO, "01");

        Assert.assertThrows(ConstraintViolationException.class, () -> serviceAluno.save(aluno));
    }
}