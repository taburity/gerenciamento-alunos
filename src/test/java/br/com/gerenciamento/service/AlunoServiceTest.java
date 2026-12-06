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
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;

@RunWith(SpringRunner.class)
@SpringBootTest
@Transactional
public class AlunoServiceTest {

    @Autowired
    private ServiceAluno serviceAluno;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Before
    public void resetarSequencia() {
        this.jdbcTemplate.execute("ALTER TABLE aluno ALTER COLUMN id RESTART WITH 1");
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
    public void deleteById() {
        Aluno aluno = new Aluno();
        aluno.setNome("Carlos Eduardo");
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.INFORMATICA);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("654321");
        this.serviceAluno.save(aluno);

        Long idSalvo = aluno.getId();
        this.serviceAluno.deleteById(idSalvo);

        Assert.assertThrows(NoSuchElementException.class, () -> {
            this.serviceAluno.getById(idSalvo);
        });
    }

    @Test
    public void findByStatusAtivo() {
        Aluno alunoAtivo = new Aluno();
        alunoAtivo.setNome("Mariana Silva");
        alunoAtivo.setTurno(Turno.NOTURNO);
        alunoAtivo.setCurso(Curso.ADMINISTRACAO);
        alunoAtivo.setStatus(Status.ATIVO);
        alunoAtivo.setMatricula("111222");
        this.serviceAluno.save(alunoAtivo);

        List<Aluno> ativos = this.serviceAluno.findByStatusAtivo();
        Assert.assertTrue(ativos.stream().anyMatch(a -> a.getNome().equals("Mariana Silva")));
    }

    @Test
    public void findByStatusInativo() {
        Aluno alunoInativo = new Aluno();
        alunoInativo.setNome("Roberto Alves");
        alunoInativo.setTurno(Turno.MATUTINO);
        alunoInativo.setCurso(Curso.INFORMATICA);
        alunoInativo.setStatus(Status.INATIVO);
        alunoInativo.setMatricula("333444");
        this.serviceAluno.save(alunoInativo);

        List<Aluno> inativos = this.serviceAluno.findByStatusInativo();
        Assert.assertTrue(inativos.stream().anyMatch(a -> a.getNome().equals("Roberto Alves")));
    }

    @Test
    public void findByNomeContainingIgnoreCase() {
        Aluno aluno = new Aluno();
        aluno.setNome("Fernanda Montenegro");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("555666");
        this.serviceAluno.save(aluno);

        List<Aluno> encontrados = this.serviceAluno.findByNomeContainingIgnoreCase("montenegro");
        Assert.assertFalse(encontrados.isEmpty());
        Assert.assertTrue(encontrados.stream().anyMatch(a -> a.getNome().equals("Fernanda Montenegro")));
    }
}