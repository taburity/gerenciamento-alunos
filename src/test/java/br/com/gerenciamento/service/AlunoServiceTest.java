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

    // ---------------------------------------------------------------
    // NOVO: limpeza do banco (esvazia a tabela e reinicia o id em 1).
    // Os testes originais (getById / salvarSemNome) assumem uma tabela
    // "limpa", entao cada teste comeca e termina com ela vazia.
    // ---------------------------------------------------------------
    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Before
    public void limparBancoAntes() {
        limparTabelaAluno();
    }

    @After
    public void limparBancoDepois() {
        limparTabelaAluno();
    }

    private void limparTabelaAluno() {
        jdbcTemplate.execute("TRUNCATE TABLE aluno RESTART IDENTITY AND COMMIT NO CHECK");
    }

    // ---------------------------------------------------------------
    // TESTES ORIGINAIS (nao alterados)
    // ---------------------------------------------------------------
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

    // ---------------------------------------------------------------
    // NOVOS TESTES (atividade A9)
    // ---------------------------------------------------------------
    private Aluno criarAluno(String nome, Status status) {
        Aluno aluno = new Aluno();
        aluno.setNome(nome);
        aluno.setMatricula("123456");
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setTurno(Turno.NOTURNO);
        aluno.setStatus(status);
        return aluno;
    }

    // OBRIGATORIO: cadastra um aluno e consulta pelo id
    @Test
    public void getByIdRetornaAlunoCadastrado() {
        // Arrange
        Aluno aluno = criarAluno("Maria Souza", Status.ATIVO);
        this.serviceAluno.save(aluno);
        Assert.assertNotNull("O id deve ser gerado ao salvar", aluno.getId());

        // Act
        Aluno retornado = this.serviceAluno.getById(aluno.getId());

        // Assert
        Assert.assertEquals(aluno.getId(), retornado.getId());
        Assert.assertEquals("Maria Souza", retornado.getNome());
        Assert.assertEquals(Status.ATIVO, retornado.getStatus());
        Assert.assertEquals("123456", retornado.getMatricula());
    }

    @Test
    public void findAllRetornaTodosOsAlunosSalvos() {
        // Arrange
        this.serviceAluno.save(criarAluno("Ana Beatriz", Status.ATIVO));
        this.serviceAluno.save(criarAluno("Bruno Lima", Status.INATIVO));

        // Act
        List<Aluno> alunos = this.serviceAluno.findAll();

        // Assert
        Assert.assertEquals(2, alunos.size());
    }

    @Test
    public void findByNomeContainingIgnoreCaseIgnoraMaiusculas() {
        // Arrange
        this.serviceAluno.save(criarAluno("Carlos Eduardo", Status.ATIVO));
        this.serviceAluno.save(criarAluno("Fernanda Lima", Status.ATIVO));

        // Act
        List<Aluno> resultado = this.serviceAluno.findByNomeContainingIgnoreCase("EDUARDO");

        // Assert
        Assert.assertEquals(1, resultado.size());
        Assert.assertEquals("Carlos Eduardo", resultado.get(0).getNome());
    }

    @Test
    public void getByIdInexistenteLancaNoSuchElementException() {
        // Act + Assert (o service usa Optional.get(), que lanca essa excecao)
        Assert.assertThrows(NoSuchElementException.class, () -> {
            this.serviceAluno.getById(999L);
        });
    }
}