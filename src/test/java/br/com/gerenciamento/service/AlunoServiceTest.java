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
    public void salvarAlunoValido() {
        Aluno aluno = new Aluno();
        aluno.setId(2L); // ID diferente para não conflitar
        aluno.setNome("Pedro");
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.INFORMATICA);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("654321");

        this.serviceAluno.save(aluno);

        Aluno alunoSalvo = this.serviceAluno.getById(2L);
        Assert.assertEquals("Pedro", alunoSalvo.getNome());
    }

    @Test
    public void removerAluno() {
        Aluno aluno = new Aluno();
        aluno.setId(3L);
        aluno.setNome("Maria");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.BIOMEDICINA);
        aluno.setStatus(Status.INATIVO);
        aluno.setMatricula("789012");
        this.serviceAluno.save(aluno);

        this.serviceAluno.deleteById(3L);

        Assert.assertThrows(java.util.NoSuchElementException.class, () -> {
            this.serviceAluno.getById(3L);
        });
    }
}