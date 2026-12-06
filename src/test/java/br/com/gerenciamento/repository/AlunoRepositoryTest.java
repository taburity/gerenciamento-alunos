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

    @Before
    public void prepararBanco() {
        limparTabela();
    }

    @After
    public void limparBanco() {
        limparTabela();
    }

    private void limparTabela() {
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
    public void findByStatusAtivoRetornaApenasOAlunoAtivo() {
        Aluno ativo = this.alunoRepository.save(novoAluno("Carlos Ativo", Status.ATIVO));
        Aluno inativo = this.alunoRepository.save(novoAluno("Paulo Inativo", Status.INATIVO));

        List<Aluno> ativos = this.alunoRepository.findByStatusAtivo();

        Assert.assertEquals(1, ativos.size());
        Assert.assertEquals(ativo.getId(), ativos.get(0).getId());
        Assert.assertEquals(Status.ATIVO, ativos.get(0).getStatus());
        Assert.assertFalse(ativos.stream().anyMatch(a -> a.getId().equals(inativo.getId())));
    }

    @Test
    public void findByStatusInativoRetornaApenasOAlunoInativo() {
        Aluno ativo = this.alunoRepository.save(novoAluno("Carlos Ativo", Status.ATIVO));
        Aluno inativo = this.alunoRepository.save(novoAluno("Paulo Inativo", Status.INATIVO));

        List<Aluno> inativos = this.alunoRepository.findByStatusInativo();

        Assert.assertEquals(1, inativos.size());
        Assert.assertEquals(inativo.getId(), inativos.get(0).getId());
        Assert.assertEquals(Status.INATIVO, inativos.get(0).getStatus());
        Assert.assertFalse(inativos.stream().anyMatch(a -> a.getId().equals(ativo.getId())));
    }

    @Test
    public void findByNomeContainingIgnoreCaseIgnoraMaiusculasEMinusculas() {
        Aluno beatriz = this.alunoRepository.save(novoAluno("Beatriz Lima", Status.ATIVO));
        this.alunoRepository.save(novoAluno("Carlos Souza", Status.ATIVO));

        List<Aluno> encontrados = this.alunoRepository.findByNomeContainingIgnoreCase("lIMa");

        Assert.assertEquals(1, encontrados.size());
        Assert.assertEquals(beatriz.getId(), encontrados.get(0).getId());
        Assert.assertEquals("Beatriz Lima", encontrados.get(0).getNome());
    }

    @Test
    public void findByNomeContainingIgnoreCaseSemCorrespondenciaRetornaListaVazia() {
        this.alunoRepository.save(novoAluno("Beatriz Lima", Status.ATIVO));

        List<Aluno> encontrados = this.alunoRepository.findByNomeContainingIgnoreCase("xyz");

        Assert.assertTrue(encontrados.isEmpty());
    }
}
