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
    public void limparBanco() {
        jdbcTemplate.execute("DELETE FROM ALUNO");
        jdbcTemplate.execute("ALTER TABLE ALUNO ALTER COLUMN ID RESTART WITH 1");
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
    public void consultarAlunoPorIdCadastrado() {
        Aluno aluno = new Aluno();
        aluno.setNome("Carlos Eduardo");
        aluno.setCurso(Curso.INFORMATICA);
        aluno.setTurno(Turno.MATUTINO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("202601");
        this.serviceAluno.save(aluno);

        Aluno retorno = this.serviceAluno.getById(aluno.getId());
        Assert.assertNotNull(retorno);
        Assert.assertEquals(aluno.getId(), retorno.getId());
        Assert.assertEquals("Carlos Eduardo", retorno.getNome());
        Assert.assertEquals(Curso.INFORMATICA, retorno.getCurso());
        Assert.assertEquals(Turno.MATUTINO, retorno.getTurno());
        Assert.assertEquals(Status.ATIVO, retorno.getStatus());
        Assert.assertEquals("202601", retorno.getMatricula());
    }

    @Test
    public void deletarAlunoPorId() {
        Aluno aluno = new Aluno();
        aluno.setNome("Juliana Ferreira");
        aluno.setCurso(Curso.DIREITO);
        aluno.setTurno(Turno.NOTURNO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("202602");
        this.serviceAluno.save(aluno);

        Long id = aluno.getId();
        this.serviceAluno.deleteById(id);

        Assert.assertThrows(NoSuchElementException.class, () -> this.serviceAluno.getById(id));
    }

    @Test
    public void buscarAlunosPorStatusAtivoEInativo() {
        Aluno ativo = new Aluno();
        ativo.setNome("Joao Ativo");
        ativo.setCurso(Curso.ENFERMAGEM);
        ativo.setTurno(Turno.MATUTINO);
        ativo.setStatus(Status.ATIVO);
        ativo.setMatricula("202603");
        this.serviceAluno.save(ativo);

        Aluno inativo = new Aluno();
        inativo.setNome("Maria Inativa");
        inativo.setCurso(Curso.CONTABILIDADE);
        inativo.setTurno(Turno.NOTURNO);
        inativo.setStatus(Status.INATIVO);
        inativo.setMatricula("202604");
        this.serviceAluno.save(inativo);

        List<Aluno> ativos = this.serviceAluno.findByStatusAtivo();
        Assert.assertEquals(1, ativos.size());
        Assert.assertEquals(Status.ATIVO, ativos.get(0).getStatus());
        Assert.assertEquals("Joao Ativo", ativos.get(0).getNome());

        List<Aluno> inativos = this.serviceAluno.findByStatusInativo();
        Assert.assertEquals(1, inativos.size());
        Assert.assertEquals(Status.INATIVO, inativos.get(0).getStatus());
        Assert.assertEquals("Maria Inativa", inativos.get(0).getNome());
    }

    @Test
    public void buscarAlunoPorNomeIgnorandoCase() {
        Aluno aluna1 = new Aluno();
        aluna1.setNome("Maria Clara");
        aluna1.setCurso(Curso.BIOMEDICINA);
        aluna1.setTurno(Turno.MATUTINO);
        aluna1.setStatus(Status.ATIVO);
        aluna1.setMatricula("202605");
        this.serviceAluno.save(aluna1);

        Aluno aluno2 = new Aluno();
        aluno2.setNome("Pedro Henrique");
        aluno2.setCurso(Curso.ADMINISTRACAO);
        aluno2.setTurno(Turno.NOTURNO);
        aluno2.setStatus(Status.ATIVO);
        aluno2.setMatricula("202606");
        this.serviceAluno.save(aluno2);

        List<Aluno> encontrados = this.serviceAluno.findByNomeContainingIgnoreCase("maria");
        Assert.assertEquals(1, encontrados.size());
        Assert.assertEquals("Maria Clara", encontrados.get(0).getNome());
    }
}