package br.com.gerenciamento.service;

import java.util.List;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.transaction.annotation.Transactional;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import jakarta.validation.ConstraintViolationException;

@RunWith(SpringRunner.class)
@SpringBootTest
@Transactional
public class AlunoServiceTest {

    @Autowired
    private ServiceAluno serviceAluno;

    @Test
    public void getById() {
        Aluno aluno = new Aluno();
        aluno.setNome("Vinicius");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("123456_" + System.currentTimeMillis());
        Aluno salvo = this.serviceAluno.save(aluno);

        Aluno alunoRetorno = this.serviceAluno.getById(salvo.getId());
        Assert.assertTrue(alunoRetorno.getNome().equals("Vinicius"));
    }

    @Test
    public void salvarSemNome() {
        Aluno aluno = new Aluno();
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("123456");
        Assert.assertThrows(ConstraintViolationException.class, () -> {
            this.serviceAluno.save(aluno);
        });
    }

    @Test
    public void deveListarTodosOsAlunos() {
        Aluno aluno = new Aluno();
        aluno.setNome("Maria Silva");
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.INFORMATICA);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("789101_" + System.currentTimeMillis());
        this.serviceAluno.save(aluno);

        List<Aluno> alunos = this.serviceAluno.findAll();
        Assert.assertFalse(alunos.isEmpty());
    }

    @Test
    public void deveDeletarAlunoComSucesso() {
        Aluno aluno = new Aluno();
        aluno.setNome("Jose Carlos"); 
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.DIREITO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("111222_" + System.currentTimeMillis());
        Aluno salvo = this.serviceAluno.save(aluno);

        this.serviceAluno.deleteById(salvo.getId());
        Assert.assertThrows(Exception.class, () -> {
            this.serviceAluno.getById(salvo.getId());
        });
    }
}