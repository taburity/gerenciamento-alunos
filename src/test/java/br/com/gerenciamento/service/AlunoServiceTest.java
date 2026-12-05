package br.com.gerenciamento.service;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import jakarta.validation.ConstraintViolationException;
import org.junit.*;
import org.junit.jupiter.api.BeforeEach;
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

    private Aluno aluno;

    @Before
    public void setUp() throws Exception {
        aluno = new Aluno();
        aluno.setId(1L);
        aluno.setNome("Vinicius");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("123456");
    }

    @Test
    public void getById() {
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
    public void findByStatusAtivo() {
        this.serviceAluno.save(aluno);

        List<Aluno> alunoList = this.serviceAluno.findByStatusAtivo();

        Assert.assertEquals(alunoList.size(), 1);
        Assert.assertTrue(alunoList.get(0).getNome().equals("Vinicius"));
    }

    @Test
    public void findByStatusInativo() {
        aluno.setStatus(Status.INATIVO);
        this.serviceAluno.save(aluno);

        List<Aluno> alunoList = this.serviceAluno.findByStatusInativo();

        Assert.assertEquals(alunoList.size(), 1);
        Assert.assertTrue(alunoList.get(0).getNome().equals("Vinicius"));
    }
}