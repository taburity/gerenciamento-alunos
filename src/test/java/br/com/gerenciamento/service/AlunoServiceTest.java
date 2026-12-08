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
import org.springframework.jdbc.core.JdbcTemplate;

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
        jdbcTemplate.execute("DELETE FROM aluno");
        jdbcTemplate.execute("ALTER TABLE aluno ALTER COLUMN id RESTART WITH 1");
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

    // Novos testes

    private Aluno criarAluno(String nome, String matricula, Status status) {
        Aluno aluno = new Aluno();
        aluno.setNome(nome);
        aluno.setMatricula(matricula);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setTurno(Turno.NOTURNO);
        aluno.setStatus(status);
        return aluno;
    }

    @Test
    public void getByIdRetornaAlunoCadastrado(){
        Aluno aluno = criarAluno("Maira da Silva", "304402", Status.ATIVO);
        this.serviceAluno.save(aluno);

        Aluno retorno = this.serviceAluno.getById(aluno.getId());

        Assert.assertNotNull(retorno);
        Assert.assertEquals(aluno.getId(), retorno.getId());
        Assert.assertEquals("Maira da Silva", retorno.getNome());
        Assert.assertEquals("304402", retorno.getMatricula());
        Assert.assertEquals(Status.ATIVO, retorno.getStatus());
    }

    @Test
    public void salvarAlunoValidoApareceNoFindAll(){
        Aluno aluno = criarAluno("Flavio Farias", "304702", Status.ATIVO);
        this.serviceAluno.save(aluno);

        Assert.assertNotNull(aluno.getId());
        List<Aluno> alunos = this.serviceAluno.findAll();
        boolean encontrado = alunos.stream().anyMatch(a -> a.getId().equals(aluno.getId()));
        Assert.assertTrue(encontrado);
    }

    @Test
    public void deleteByIdRemoveAluno() {
        Aluno aluno = criarAluno("Helena Barbosa", "304201", Status.ATIVO);
        this.serviceAluno.save(aluno);
        Long id = aluno.getId();

        this.serviceAluno.deleteById(id);

        Assert.assertThrows(NoSuchElementException.class, () -> {
            this.serviceAluno.getById(id);
        });
    }

    @Test
    public void findByStatusAtivoNaoRetornaInativo() {
        Aluno ativo = criarAluno("Ana Ativa", "304720", Status.ATIVO);
        Aluno inativo = criarAluno("Carlos Inativo", "304756", Status.INATIVO);
        this.serviceAluno.save(ativo);
        this.serviceAluno.save(inativo);

        List<Aluno> ativos = this.serviceAluno.findByStatusAtivo();

        Assert.assertTrue(ativos.stream().anyMatch(a -> a.getId().equals(ativo.getId())));
        Assert.assertFalse(ativos.stream().anyMatch(a -> a.getId().equals(inativo.getId())));
    }
}