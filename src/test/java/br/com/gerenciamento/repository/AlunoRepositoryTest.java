package br.com.gerenciamento.repository;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import static org.junit.Assert.*;

import java.util.List;

@RunWith(SpringRunner.class)
@SpringBootTest
public class AlunoRepositoryTest {

    @Autowired
    private AlunoRepository alunoRepository;

    @Before
    public void setup() {
        alunoRepository.deleteAll();
    }

    private Aluno criarAluno(String nome, Status status) { //para não repetir codigo
        Aluno aluno = new Aluno();
        aluno.setNome(nome);
        aluno.setMatricula("MAT123");
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setTurno(Turno.NOTURNO);
        aluno.setStatus(status);
        return aluno;
    }

    @Test
    public void buscaEmRepoVazio() {
        List<Aluno> alunos = alunoRepository.findAll();

        assertNotNull(alunos);
        assertTrue(alunos.isEmpty());
    }



    @Test
    public void findByNomeContainingIgnoreCase() {
        alunoRepository.save(criarAluno("Carlos Alberto", Status.ATIVO));

        List<Aluno> resultado =
                alunoRepository.findByNomeContainingIgnoreCase("carlos");

        Assert.assertFalse(resultado.isEmpty());
        Assert.assertTrue(resultado.get(0).getNome().toLowerCase().contains("carlos"));
    }

    @Test
    public void findByNomeContainingIgnoreCaseParcial() {//esse retorna em quantidade e em "objetos" de teste diferentes
        alunoRepository.save(criarAluno("Carlos Eduardo", Status.ATIVO));
        alunoRepository.save(criarAluno("Eduarda Lima", Status.ATIVO));

        List<Aluno> resultado =
                alunoRepository.findByNomeContainingIgnoreCase("edu");

        Assert.assertEquals(2, resultado.size());
    }
    @Test
    public void findByNomeVazio() {
        List<Aluno> retorno =
                alunoRepository.findByNomeContainingIgnoreCase("");

        Assert.assertNotNull(retorno);
    }



}
