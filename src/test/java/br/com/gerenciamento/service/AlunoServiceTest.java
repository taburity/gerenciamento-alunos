package br.com.gerenciamento.service;

import java.util.List;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.junit4.SpringRunner;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import jakarta.validation.ConstraintViolationException;

@RunWith(SpringRunner.class)
@SpringBootTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
public class AlunoServiceTest {

    @Autowired
    private ServiceAluno serviceAluno;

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
            this.serviceAluno.save(aluno);
        });
    }

    @Test
    public void salvarSemMatricula() {
        Aluno aluno = new Aluno();
        aluno.setNome("Carlos Eduardo");
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.INFORMATICA);
        aluno.setStatus(Status.ATIVO);

        Assert.assertThrows(ConstraintViolationException.class, () -> {
            this.serviceAluno.save(aluno);
        });
    }

    @Test
    public void listarTodosAlunos() {
        Aluno aluno1 = new Aluno();
        aluno1.setNome("Maria Silva");
        aluno1.setTurno(Turno.MATUTINO);
        aluno1.setCurso(Curso.DIREITO);
        aluno1.setStatus(Status.ATIVO);
        aluno1.setMatricula("111111");
        this.serviceAluno.save(aluno1);

        Aluno aluno2 = new Aluno();
        aluno2.setNome("Joao Souza");
        aluno2.setTurno(Turno.NOTURNO);
        aluno2.setCurso(Curso.INFORMATICA);
        aluno2.setStatus(Status.INATIVO);
        aluno2.setMatricula("222222");
        this.serviceAluno.save(aluno2);

        List<Aluno> alunos = this.serviceAluno.findAll();
        Assert.assertEquals(2, alunos.size());
    }

    @Test
    public void deletarAlunoPorId() {
        Aluno aluno = new Aluno();
        aluno.setNome("Pedro Henrique");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.CONTABILIDADE);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("333333");
        this.serviceAluno.save(aluno);

        this.serviceAluno.deleteById(aluno.getId());

        List<Aluno> alunos = this.serviceAluno.findAll();
        Assert.assertTrue(alunos.isEmpty());
    }

    @Test
    public void buscarPorNomeIgnorandoMaiusculas() {
        Aluno aluno1 = new Aluno();
        aluno1.setNome("Lucas Ferreira");
        aluno1.setTurno(Turno.MATUTINO);
        aluno1.setCurso(Curso.ENFERMAGEM);
        aluno1.setStatus(Status.ATIVO);
        aluno1.setMatricula("444444");
        this.serviceAluno.save(aluno1);

        Aluno aluno2 = new Aluno();
        aluno2.setNome("Mariana Costa");
        aluno2.setTurno(Turno.NOTURNO);
        aluno2.setCurso(Curso.BIOMEDICINA);
        aluno2.setStatus(Status.ATIVO);
        aluno2.setMatricula("555555");
        this.serviceAluno.save(aluno2);

        List<Aluno> resultado = this.serviceAluno.findByNomeContainingIgnoreCase("lucas");
        Assert.assertEquals(1, resultado.size());
        Assert.assertEquals("Lucas Ferreira", resultado.get(0).getNome());
    }
}