package br.com.gerenciamento.repository;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.List;

@RunWith(SpringRunner.class)
@DataJpaTest
public class AlunoRepositoryTest {

    @Autowired
    private AlunoRepository alunoRepository;

    @Test
    public void findByStatusAtivo() {
        criarEpersistirAluno("Aluno Ativo", Status.ATIVO);
        criarEpersistirAluno("Aluno Inativo", Status.INATIVO);

        List<Aluno> alunosAtivos = this.alunoRepository.findByStatusAtivo();

        Assert.assertFalse(alunosAtivos.isEmpty());
        Assert.assertEquals(1, alunosAtivos.size());
        Assert.assertEquals("Aluno Ativo", alunosAtivos.get(0).getNome());
    }

    @Test
    public void findByStatusInativo() {
        criarEpersistirAluno("Aluno Ativo", Status.ATIVO);
        criarEpersistirAluno("Aluno Inativo", Status.INATIVO);

        List<Aluno> alunosInativos = this.alunoRepository.findByStatusInativo();

        Assert.assertFalse(alunosInativos.isEmpty());
        Assert.assertEquals(1, alunosInativos.size());
        Assert.assertEquals("Aluno Inativo", alunosInativos.get(0).getNome());
    }

    @Test
    public void findByNomeContainingIgnoreCase() {
        criarEpersistirAluno("Maria Silva", Status.ATIVO);
        criarEpersistirAluno("João Santos", Status.ATIVO);
        criarEpersistirAluno("Mariana Souza", Status.ATIVO);

        List<Aluno> resultado = this.alunoRepository.findByNomeContainingIgnoreCase("mar");

        Assert.assertEquals(2, resultado.size());

        boolean contemMaria = resultado.stream().anyMatch(a -> a.getNome().equals("Maria Silva"));
        boolean contemMariana = resultado.stream().anyMatch(a -> a.getNome().equals("Mariana Souza"));

        Assert.assertTrue(contemMaria);
        Assert.assertTrue(contemMariana);
    }

    @Test
    public void findByNomeContainingIgnoreCaseNaoEncontrado() {
        criarEpersistirAluno("Pedro", Status.ATIVO);

        List<Aluno> resultado = this.alunoRepository.findByNomeContainingIgnoreCase("Xavier");

        Assert.assertTrue(resultado.isEmpty());
    }

    private void criarEpersistirAluno(String nome, Status status) {
        Aluno aluno = new Aluno();
        aluno.setNome(nome);
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(status);
        aluno.setMatricula("123456");
        this.alunoRepository.save(aluno);
    }
}