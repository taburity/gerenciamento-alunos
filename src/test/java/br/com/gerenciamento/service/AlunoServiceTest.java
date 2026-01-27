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
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@RunWith(SpringRunner.class)
@SpringBootTest
@Transactional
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
    public void salvarSucessful() {
        Aluno aluno = new Aluno();
        aluno.setNome("Vinicius");
        aluno.setId(1L);
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("123456");

        serviceAluno.save(aluno);
        List<Aluno> alunos = serviceAluno.findAll();
        Assert.assertEquals(1, alunos.size());
        Assert.assertEquals("Vinicius", alunos.get(0).getNome());
    }

    @Test
    public void deleteById() {
        Aluno aluno = new Aluno();
        aluno.setId(1L);
        aluno.setNome("Vinicius");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("123456");
        this.serviceAluno.save(aluno);

        this.serviceAluno.deleteById(1L);
        Assert.assertThrows(Exception.class, () -> {
                    this.serviceAluno.getById(1L);
                }
        );
        Assert.assertEquals(0, this.serviceAluno.findAll().size());
    }

    @Test
    public void searchActiveAlunos() {
        Aluno ativo = new Aluno();
        ativo.setNome("Ativo");
        ativo.setStatus(Status.ATIVO);
        ativo.setTurno(Turno.NOTURNO);
        ativo.setMatricula("123456");
        ativo.setCurso(Curso.ADMINISTRACAO);

        Aluno inativo = new Aluno();
        inativo.setNome("Inativo");
        inativo.setStatus(Status.INATIVO);
        inativo.setTurno(Turno.NOTURNO);
        inativo.setMatricula("123456");
        inativo.setCurso(Curso.ADMINISTRACAO);

        serviceAluno.save(ativo);
        serviceAluno.save(inativo);
        List<Aluno> ativos = serviceAluno.findByStatusAtivo();
        Assert.assertEquals(1, ativos.size());
        Assert.assertEquals(Status.ATIVO, ativos.get(0).getStatus());
    }

    @Test
    public void deveBuscarAlunoPorNomeIgnorandoCase() {
        Aluno aluno1 = new Aluno();
        aluno1.setNome("João Silva");
        aluno1.setStatus(Status.ATIVO);
        aluno1.setTurno(Turno.NOTURNO);
        aluno1.setMatricula("123456");
        aluno1.setCurso(Curso.ADMINISTRACAO);

        Aluno aluno2 = new Aluno();
        aluno2.setNome("Maria Souza");
        aluno2.setStatus(Status.ATIVO);
        aluno2.setTurno(Turno.NOTURNO);
        aluno2.setMatricula("122456");
        aluno2.setCurso(Curso.ADMINISTRACAO);

        serviceAluno.save(aluno1);
        serviceAluno.save(aluno2);

        List<Aluno> resultado = serviceAluno.findByNomeContainingIgnoreCase("joão");
        Assert.assertEquals(1, resultado.size());
        Assert.assertEquals("João Silva", resultado.get(0).getNome());

        List<Aluno> resultado_maria = serviceAluno.findByNomeContainingIgnoreCase("maria");
        Assert.assertEquals(1, resultado_maria.size());
        Assert.assertEquals("Maria Souza", resultado_maria.get(0).getNome());
    }
}
