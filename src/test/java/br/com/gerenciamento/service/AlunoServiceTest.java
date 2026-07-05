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
    public void findByNomeContainingIgnoreCase() {
        Aluno aluno = new Aluno();
        aluno.setNome("Laissa Gama");
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.INFORMATICA);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("654321");
        this.serviceAluno.save(aluno);

        List<Aluno> resultado = this.serviceAluno.findByNomeContainingIgnoreCase("laissa");
        Assert.assertFalse(resultado.isEmpty());
        Assert.assertTrue(resultado.stream().anyMatch(a -> a.getNome().equalsIgnoreCase("Laissa Gama")));
    }

    @Test
    public void findByNomeContainingIgnoreCaseNaoEncontrado() {
        List<Aluno> resultado = this.serviceAluno.findByNomeContainingIgnoreCase("xyzabc123");
        Assert.assertTrue(resultado.isEmpty());
    }

    @Test
    public void salvarEListarTodos() {
        Aluno aluno = new Aluno();
        aluno.setNome("Carlos Silva");
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.BIOMEDICINA);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("111222");
        this.serviceAluno.save(aluno);

        List<Aluno> lista = this.serviceAluno.findAll();
        Assert.assertFalse(lista.isEmpty());
    }

    @Test
    public void deletarAluno() {
        Aluno aluno = new Aluno();
        aluno.setNome("Maria Souza");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ENFERMAGEM);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("999888");
        this.serviceAluno.save(aluno);

        List<Aluno> antes = this.serviceAluno.findAll();
        int tamanhoAntes = antes.size();
        Long id = antes.get(antes.size() - 1).getId();
        this.serviceAluno.deleteById(id);
        int tamanhoDepois = this.serviceAluno.findAll().size();
        Assert.assertEquals(tamanhoAntes - 1, tamanhoDepois);
    }
}