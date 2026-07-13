package br.com.gerenciamento.service;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import br.com.gerenciamento.repository.AlunoRepository;
import jakarta.validation.ConstraintViolationException;
import org.junit.*;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import java.util.List;
import org.junit.Before;

@RunWith(SpringRunner.class)
@SpringBootTest
public class AlunoServiceTest {

    @Autowired
    private ServiceAluno serviceAluno;

    @Autowired
    private AlunoRepository alunoRepository;

    @Before
    public void limparBanco() {
        alunoRepository.deleteAll();
    }

    @Test
    public void getById() {
        Aluno aluno = new Aluno();
        aluno.setNome("Vinicius");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("123456");

        Aluno alunoSalvo = this.serviceAluno.save(aluno);

        Aluno alunoRetorno = this.serviceAluno.getById(alunoSalvo.getId());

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
    public void findAll() {
        Aluno aluno = new Aluno();
        aluno.setNome("Carlos Silva");
        aluno.setMatricula("123456");
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setTurno(Turno.NOTURNO);

        this.serviceAluno.save(aluno);

        Assert.assertFalse(this.serviceAluno.findAll().isEmpty());
    }


    @Test
    public void deleteById() {
        Aluno aluno = new Aluno();
        aluno.setNome("Pedro Souza");
        aluno.setMatricula("654321");
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setTurno(Turno.NOTURNO);

        this.serviceAluno.save(aluno);

        Long id = aluno.getId();

        this.serviceAluno.deleteById(id);

        Assert.assertFalse(
                this.serviceAluno.findAll()
                        .stream()
                        .anyMatch(a -> a.getId().equals(id))
        );
    }


    @Test
    public void findByStatusAtivo() {
        Aluno aluno = new Aluno();
        aluno.setNome("Maria Santos");
        aluno.setMatricula("111222");
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setTurno(Turno.NOTURNO);

        this.serviceAluno.save(aluno);

        Assert.assertTrue(
                this.serviceAluno.findByStatusAtivo()
                        .stream()
                        .anyMatch(a -> a.getNome().equals("Maria Santos"))
        );
    }

    @Test
    public void findByNomeContainingIgnoreCase() {
        Aluno aluno = new Aluno();
        aluno.setNome("Vinicius Oliveira");
        aluno.setMatricula("999888");
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setTurno(Turno.NOTURNO);

        this.serviceAluno.save(aluno);

        List<Aluno> resultado =
                this.serviceAluno.findByNomeContainingIgnoreCase("Oliveira");

        Assert.assertFalse(resultado.isEmpty());

        Assert.assertTrue(
                resultado.stream()
                        .anyMatch(a -> a.getNome().equals("Vinicius Oliveira"))
        );
    }
}