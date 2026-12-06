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
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.List;
import java.util.NoSuchElementException;

@RunWith(SpringRunner.class)
@SpringBootTest
public class AlunoServiceTest {

    @Autowired
    private ServiceAluno serviceAluno;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @After
    public void limparBanco() {
        jdbcTemplate.execute("DELETE FROM aluno");
        jdbcTemplate.execute("ALTER TABLE aluno ALTER COLUMN id RESTART WITH 1");
    }

    private Aluno novoAluno(String nome, Status status) {
        Aluno aluno = new Aluno();
        aluno.setNome(nome);
        aluno.setMatricula("ACA2026001");
        aluno.setCurso(Curso.INFORMATICA);
        aluno.setStatus(status);
        aluno.setTurno(Turno.MATUTINO);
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
    public void getByIdRetornaOAlunoCadastrado() {
        Aluno aluno = novoAluno("Mariana Souza", Status.ATIVO);
        this.serviceAluno.save(aluno);

        Aluno alunoRetorno = this.serviceAluno.getById(aluno.getId());

        Assert.assertNotNull(alunoRetorno);
        Assert.assertEquals(aluno.getId(), alunoRetorno.getId());
        Assert.assertEquals("Mariana Souza", alunoRetorno.getNome());
        Assert.assertEquals("ACA2026001", alunoRetorno.getMatricula());
        Assert.assertEquals(Curso.INFORMATICA, alunoRetorno.getCurso());
        Assert.assertEquals(Status.ATIVO, alunoRetorno.getStatus());
        Assert.assertEquals(Turno.MATUTINO, alunoRetorno.getTurno());
    }

    @Test
    public void deleteByIdRemoveOAlunoCadastrado() {
        Aluno aluno = novoAluno("Rafael Lima", Status.ATIVO);
        this.serviceAluno.save(aluno);
        Long id = aluno.getId();

        this.serviceAluno.deleteById(id);

        Assert.assertThrows(NoSuchElementException.class, () -> this.serviceAluno.getById(id));
    }

    @Test
    public void findByNomeContainingIgnoreCaseIgnoraMaiusculasEMinusculas() {
        Aluno aluno = novoAluno("Beatriz Oliveira", Status.ATIVO);
        this.serviceAluno.save(aluno);

        List<Aluno> encontrados = this.serviceAluno.findByNomeContainingIgnoreCase("OLIVEIRA");

        Assert.assertTrue(encontrados.stream().anyMatch(a -> a.getId().equals(aluno.getId())));
    }

    @Test
    public void salvarComNomeCurtoLancaConstraintViolationException() {
        Aluno aluno = novoAluno("Ana", Status.ATIVO);

        Assert.assertThrows(ConstraintViolationException.class, () -> this.serviceAluno.save(aluno));
    }
}