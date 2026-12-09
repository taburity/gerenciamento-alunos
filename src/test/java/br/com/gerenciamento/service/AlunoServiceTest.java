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

    @Before
    public void resetarTabelaAluno() {
        this.jdbcTemplate.execute("DELETE FROM ALUNO");
        this.jdbcTemplate.execute("ALTER TABLE ALUNO ALTER COLUMN ID RESTART WITH 1");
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
    public void testarGetByIdAlunoCadastrado() {
        Aluno aluno = new Aluno();
        aluno.setNome("Carlos Eduardo");
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.INFORMATICA);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("2026101");
        this.serviceAluno.save(aluno);

        Aluno alunoRetornado = this.serviceAluno.getById(aluno.getId());
        Assert.assertNotNull(alunoRetornado);
        Assert.assertEquals("Carlos Eduardo", alunoRetornado.getNome());
        Assert.assertEquals("2026101", alunoRetornado.getMatricula());
        Assert.assertEquals(Curso.INFORMATICA, alunoRetornado.getCurso());
        Assert.assertEquals(Status.ATIVO, alunoRetornado.getStatus());
        Assert.assertEquals(Turno.MATUTINO, alunoRetornado.getTurno());
    }

    @Test
    public void salvarSemMatricula() {
        Aluno aluno = new Aluno();
        aluno.setNome("Mariana Silva");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.DIREITO);
        aluno.setStatus(Status.ATIVO);
        Assert.assertThrows(ConstraintViolationException.class, () -> {
            this.serviceAluno.save(aluno);
        });
    }

    @Test
    public void deletarAlunoPorId() {
        Aluno aluno = new Aluno();
        aluno.setNome("Fernanda Lima");
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.ENFERMAGEM);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("2026102");
        this.serviceAluno.save(aluno);

        Long idSalvo = aluno.getId();
        this.serviceAluno.deleteById(idSalvo);

        Assert.assertThrows(NoSuchElementException.class, () -> {
            this.serviceAluno.getById(idSalvo);
        });
    }

    @Test
    public void buscarPorNomeContainingIgnoreCase() {
        Aluno aluno = new Aluno();
        aluno.setNome("Roberto Almeida");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.CONTABILIDADE);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("2026103");
        this.serviceAluno.save(aluno);

        List<Aluno> resultado = this.serviceAluno.findByNomeContainingIgnoreCase("roberto almeida");
        Assert.assertFalse(resultado.isEmpty());
        Assert.assertEquals("Roberto Almeida", resultado.get(0).getNome());
    }
}