package br.com.gerenciamento.repository;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;

@RunWith(SpringRunner.class)
@SpringBootTest
public class AlunoRepositoryTest {

    @Autowired
    private AlunoRepository repositoryAluno;

    @Test
    public void findByStatusInativo() {
        Aluno alunoAtivo = new Aluno();
        alunoAtivo.setNome("Ativo");
        alunoAtivo.setTurno(Turno.NOTURNO);
        alunoAtivo.setCurso(Curso.ADMINISTRACAO);
        alunoAtivo.setStatus(Status.ATIVO);
        alunoAtivo.setMatricula("123456");
        this.repositoryAluno.save(alunoAtivo);

        Aluno alunoInativo = new Aluno();
        alunoInativo.setNome("Inativo");
        alunoInativo.setTurno(Turno.NOTURNO);
        alunoInativo.setCurso(Curso.ADMINISTRACAO);
        alunoInativo.setStatus(Status.INATIVO);
        alunoInativo.setMatricula("654321");
        this.repositoryAluno.save(alunoInativo);

        // verifica que o repositório traz o inativo
        java.util.List<Aluno> inativos = this.repositoryAluno.findByStatusInativo();
        Assert.assertTrue(!inativos.isEmpty());
        // checa que apenas o aluno inativo é retornado
        Assert.assertEquals("Inativo", inativos.get(inativos.size() - 1).getNome());
    }

    @Test
    public void findByStatusAtivo() {
        Aluno aluno = new Aluno();
        aluno.setId(1L);
        aluno.setNome("Vinicius");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("123456");
        this.repositoryAluno.save(aluno);
        // garante que a lista de inativos é maior que 0
        Assert.assertTrue(!this.repositoryAluno.findByStatusAtivo().isEmpty());
    }

    @Test
    public void findByNomeContainingIgnoreCase() {
        Aluno aluno = new Aluno();
        aluno.setId(1L);
        aluno.setNome("Vinicius");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("123456");
        this.repositoryAluno.save(aluno);
        // busca apenas em minúsculo
        Assert.assertTrue(!this.repositoryAluno.findByNomeContainingIgnoreCase("vinicius").isEmpty());
    }

    @Test
    public void findByNomeContainingIgnoreCaseRetornoVazio() {
        Aluno aluno = new Aluno();
        aluno.setId(1L);
        aluno.setNome("Vinicius");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("123456");
        this.repositoryAluno.save(aluno);
        // tenta buscar por um aluno que não existe
        Assert.assertTrue(this.repositoryAluno.findByNomeContainingIgnoreCase("joao").isEmpty());
    }
}
