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

@RunWith(SpringRunner.class)
@SpringBootTest
public class AlunoRepositoryTest {

    @Autowired
    private AlunoRepository alunoRepository;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private void limparTabelaAluno() {
        this.jdbcTemplate.execute("TRUNCATE TABLE aluno RESTART IDENTITY AND COMMIT NO CHECK");
    }

    @Before
    public void antesDeCadaTeste() {
        limparTabelaAluno();
    }

    @After
    public void depoisDeCadaTeste() {
        limparTabelaAluno();
    }

    private static Aluno novoAluno(String nome, String matricula, Status status) {
        Aluno aluno = new Aluno();
        aluno.setNome(nome);
        aluno.setMatricula(matricula);
        aluno.setCurso(Curso.INFORMATICA);
        aluno.setTurno(Turno.MATUTINO);
        aluno.setStatus(status);
        return aluno;
    }

    @Test
    public void findByStatusAtivoRetornaApenasAlunosAtivos() {
        Aluno ativo = this.alunoRepository.save(novoAluno("Ana Beatriz", "M001", Status.ATIVO));
        Aluno inativo = this.alunoRepository.save(novoAluno("Bruno Costa", "M002", Status.INATIVO));

        List<Aluno> resultado = this.alunoRepository.findByStatusAtivo();

        Assert.assertEquals(1, resultado.size());
        Assert.assertEquals(ativo.getId(), resultado.get(0).getId());
        Assert.assertEquals(Status.ATIVO, resultado.get(0).getStatus());
        Assert.assertFalse(resultado.stream().anyMatch(a -> a.getId().equals(inativo.getId())));
    }

    @Test
    public void findByStatusInativoRetornaApenasAlunosInativos() {
        this.alunoRepository.save(novoAluno("Carla Dias", "M003", Status.ATIVO));
        Aluno inativo1 = this.alunoRepository.save(novoAluno("Diego Alves", "M004", Status.INATIVO));
        Aluno inativo2 = this.alunoRepository.save(novoAluno("Elisa Nunes", "M005", Status.INATIVO));

        List<Aluno> resultado = this.alunoRepository.findByStatusInativo();

        Assert.assertEquals(2, resultado.size());
        Assert.assertTrue(resultado.stream().allMatch(a -> a.getStatus() == Status.INATIVO));
        Assert.assertTrue(resultado.stream().anyMatch(a -> a.getId().equals(inativo1.getId())));
        Assert.assertTrue(resultado.stream().anyMatch(a -> a.getId().equals(inativo2.getId())));
    }

    @Test
    public void findByNomeContainingIgnoreCaseRetornaApenasNomesCorrespondentes() {
        this.alunoRepository.save(novoAluno("Carlos Silva", "M006", Status.ATIVO));
        this.alunoRepository.save(novoAluno("Marina Souza", "M007", Status.ATIVO));

        List<Aluno> encontrados = this.alunoRepository.findByNomeContainingIgnoreCase("SILVA");

        Assert.assertEquals(1, encontrados.size());
        Assert.assertEquals("Carlos Silva", encontrados.get(0).getNome());
        Assert.assertTrue(this.alunoRepository.findByNomeContainingIgnoreCase("inexistente").isEmpty());
    }

    @Test
    public void saveGeraIdEPersisteTodosOsCampos() {
        Aluno aluno = novoAluno("Fernanda Lima", "M008", Status.INATIVO);
        aluno.setCurso(Curso.DIREITO);
        aluno.setTurno(Turno.NOTURNO);

        Aluno salvo = this.alunoRepository.save(aluno);

        Assert.assertNotNull(salvo.getId());
        Aluno doBanco = this.alunoRepository.findById(salvo.getId()).orElseThrow();
        Assert.assertEquals("Fernanda Lima", doBanco.getNome());
        Assert.assertEquals("M008", doBanco.getMatricula());
        Assert.assertEquals(Curso.DIREITO, doBanco.getCurso());
        Assert.assertEquals(Turno.NOTURNO, doBanco.getTurno());
        Assert.assertEquals(Status.INATIVO, doBanco.getStatus());
    }
}
