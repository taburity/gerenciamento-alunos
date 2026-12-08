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
    private AlunoRepository alunoRepository;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Before
    public void limparBase() {
        this.alunoRepository.deleteAll();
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
    public void buscarAlunoPorId() {
        Aluno aluno = new Aluno();
        aluno.setNome("Fernanda Costa");
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.INFORMATICA);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("MAT202601");
        this.serviceAluno.save(aluno);

        Aluno alunoRetorno = this.serviceAluno.getById(aluno.getId());
        Assert.assertNotNull(alunoRetorno);
        Assert.assertEquals(aluno.getId(), alunoRetorno.getId());
        Assert.assertEquals("Fernanda Costa", alunoRetorno.getNome());
        Assert.assertEquals("MAT202601", alunoRetorno.getMatricula());
        Assert.assertEquals(Curso.INFORMATICA, alunoRetorno.getCurso());
        Assert.assertEquals(Status.ATIVO, alunoRetorno.getStatus());
        Assert.assertEquals(Turno.MATUTINO, alunoRetorno.getTurno());
    }

    @Test
    public void listarTodosOsAlunos() {
        Aluno aluno1 = new Aluno();
        aluno1.setNome("Carlos Eduardo");
        aluno1.setTurno(Turno.MATUTINO);
        aluno1.setCurso(Curso.DIREITO);
        aluno1.setStatus(Status.ATIVO);
        aluno1.setMatricula("DIR202601");

        Aluno aluno2 = new Aluno();
        aluno2.setNome("Beatriz Ferreira");
        aluno2.setTurno(Turno.NOTURNO);
        aluno2.setCurso(Curso.ENFERMAGEM);
        aluno2.setStatus(Status.INATIVO);
        aluno2.setMatricula("ENF202602");

        this.serviceAluno.save(aluno1);
        this.serviceAluno.save(aluno2);

        List<Aluno> alunos = this.serviceAluno.findAll();
        Assert.assertEquals(2, alunos.size());
    }

    @Test
    public void deletarAlunoPorId() {
        Aluno aluno = new Aluno();
        aluno.setNome("Ricardo Mendes");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.CONTABILIDADE);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("CON202603");
        this.serviceAluno.save(aluno);

        Long id = aluno.getId();
        this.serviceAluno.deleteById(id);

        Assert.assertTrue(this.serviceAluno.findAll().isEmpty());
        Assert.assertThrows(NoSuchElementException.class, () -> this.serviceAluno.getById(id));
    }

    @Test
    public void buscarPorNomeIgnorandoCase() {
        Aluno aluno1 = new Aluno();
        aluno1.setNome("Mariana Oliveira");
        aluno1.setTurno(Turno.MATUTINO);
        aluno1.setCurso(Curso.BIOMEDICINA);
        aluno1.setStatus(Status.ATIVO);
        aluno1.setMatricula("BIO202604");

        Aluno aluno2 = new Aluno();
        aluno2.setNome("Pedro Henrique");
        aluno2.setTurno(Turno.NOTURNO);
        aluno2.setCurso(Curso.INFORMATICA);
        aluno2.setStatus(Status.ATIVO);
        aluno2.setMatricula("INF202605");

        this.serviceAluno.save(aluno1);
        this.serviceAluno.save(aluno2);

        List<Aluno> resultado = this.serviceAluno.findByNomeContainingIgnoreCase("mariana");
        Assert.assertEquals(1, resultado.size());
        Assert.assertEquals("Mariana Oliveira", resultado.get(0).getNome());
    }
}
