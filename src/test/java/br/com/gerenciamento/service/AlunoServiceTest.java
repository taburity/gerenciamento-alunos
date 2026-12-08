package br.com.gerenciamento.service;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import jakarta.validation.ConstraintViolationException;
import org.junit.*;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.List;

@RunWith(SpringRunner.class)
@SpringBootTest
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
    public void getByAId() {
        Aluno aluno = new Aluno();
        aluno.setId(2L);
        aluno.setNome("Maroa");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("123456");
        this.serviceAluno.save(aluno);

        Aluno alunoRetorno = this.serviceAluno.getById(2L);
        Assert.assertTrue(alunoRetorno.getId().equals(2L));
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
    public void buscarAlunoPorIdComDadosConferindo() {
        Aluno aluno = new Aluno();
        aluno.setNome("Mariana Silva");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("654321");
        this.serviceAluno.save(aluno);

        Aluno alunoRetorno = this.serviceAluno.getById(aluno.getId());
        Assert.assertNotNull(alunoRetorno);
        Assert.assertTrue(alunoRetorno.getNome().equals("Mariana Silva"));
        Assert.assertTrue(alunoRetorno.getMatricula().equals("654321"));
    }

    @Test
    public void findAllAlunos() {
        Aluno aluno = new Aluno();
        aluno.setNome("Rafael Costa");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("789123");
        this.serviceAluno.save(aluno);

        List<Aluno> alunos = this.serviceAluno.findAll();
        Assert.assertFalse(alunos.isEmpty());
    }

    @Test
    public void deleteAlunoPorId() {
        Aluno aluno = new Aluno();
        aluno.setNome("Lucas Mendes");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.INATIVO);
        aluno.setMatricula("987654");
        this.serviceAluno.save(aluno);

        Long id = aluno.getId();
        this.serviceAluno.deleteById(id);

        List<Aluno> alunos = this.serviceAluno.findAll();
        Assert.assertFalse(alunos.stream().anyMatch(a -> a.getId().equals(id)));
    }
}