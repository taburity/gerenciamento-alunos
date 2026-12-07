package br.com.gerenciamento.repository;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.List;
import java.util.Optional;

@RunWith(SpringRunner.class)
@SpringBootTest
public class AlunoRepositoryTest {

    @Autowired
    private AlunoRepository alunoRepository;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // Cada teste comeca e termina com a tabela vazia e o id reiniciado em 1.
    // Isso evita interferencia entre testes e protege os testes originais do
    // AlunoServiceTest, que assumem uma tabela limpa.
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

    private Aluno criarAluno(String nome, Status status) {
        Aluno aluno = new Aluno();
        aluno.setNome(nome);
        aluno.setMatricula("123456");
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setTurno(Turno.NOTURNO);
        aluno.setStatus(status);
        return aluno;
    }

    // OBRIGATORIO: um aluno ATIVO e um INATIVO; so o ativo deve ser retornado
    @Test
    public void findByStatusAtivoRetornaApenasAlunosAtivos() {
        // Arrange
        Aluno ativo = alunoRepository.save(criarAluno("Ana Ativa", Status.ATIVO));
        Aluno inativo = alunoRepository.save(criarAluno("Bruno Inativo", Status.INATIVO));

        // Act
        List<Aluno> resultado = alunoRepository.findByStatusAtivo();

        // Assert
        Assert.assertEquals(1, resultado.size());
        Assert.assertEquals(ativo.getId(), resultado.get(0).getId());
        Assert.assertEquals(Status.ATIVO, resultado.get(0).getStatus());
        Assert.assertFalse(resultado.stream()
                .anyMatch(a -> a.getId().equals(inativo.getId())));
    }

    @Test
    public void findByStatusInativoRetornaApenasAlunosInativos() {
        // Arrange
        Aluno ativo = alunoRepository.save(criarAluno("Ana Ativa", Status.ATIVO));
        Aluno inativo = alunoRepository.save(criarAluno("Bruno Inativo", Status.INATIVO));

        // Act
        List<Aluno> resultado = alunoRepository.findByStatusInativo();

        // Assert
        Assert.assertEquals(1, resultado.size());
        Assert.assertEquals(inativo.getId(), resultado.get(0).getId());
        Assert.assertEquals(Status.INATIVO, resultado.get(0).getStatus());
        Assert.assertFalse(resultado.stream()
                .anyMatch(a -> a.getId().equals(ativo.getId())));
    }

    @Test
    public void findByNomeContainingIgnoreCaseEncontraNomeParcialSemDistinguirCaixa() {
        // Arrange
        Aluno carlos = alunoRepository.save(criarAluno("Carlos Eduardo", Status.ATIVO));
        alunoRepository.save(criarAluno("Fernanda Lima", Status.ATIVO));

        // Act
        List<Aluno> resultado = alunoRepository.findByNomeContainingIgnoreCase("eDuArDo");

        // Assert
        Assert.assertEquals(1, resultado.size());
        Assert.assertEquals(carlos.getId(), resultado.get(0).getId());
    }

    @Test
    public void saveGeraIdEFindByIdRetornaOAlunoSalvo() {
        // Arrange
        Aluno aluno = criarAluno("Diego Santos", Status.ATIVO);

        // Act
        Aluno salvo = alunoRepository.save(aluno);
        Optional<Aluno> encontrado = alunoRepository.findById(salvo.getId());

        // Assert
        Assert.assertNotNull(salvo.getId());
        Assert.assertTrue(encontrado.isPresent());
        Assert.assertEquals("Diego Santos", encontrado.get().getNome());
        Assert.assertEquals(Status.ATIVO, encontrado.get().getStatus());
    }
}