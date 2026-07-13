package br.com.gerenciamento.repository;

import java.util.List;
import java.util.Optional;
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
    private AlunoRepository alunoRepositorio;

    @Test
    public void findByStatusInativo() {
        Aluno ativo = new Aluno();
        ativo.setNome("Ativo");
        ativo.setMatricula("1234");
        ativo.setCurso(Curso.ADMINISTRACAO);
        ativo.setTurno(Turno.NOTURNO);
        ativo.setStatus(Status.ATIVO);

        Aluno inativo = new Aluno();
        inativo.setNome("Inativo");
        inativo.setMatricula("5678");
        inativo.setCurso(Curso.ADMINISTRACAO);
        inativo.setTurno(Turno.NOTURNO);
        inativo.setStatus(Status.INATIVO);

        alunoRepositorio.save(ativo);
        alunoRepositorio.save(inativo);

        List<Aluno> result = alunoRepositorio.findByStatusInativo();

        Assert.assertEquals(1, result.size());
        Assert.assertEquals(Status.INATIVO, result.get(0).getStatus());
    }

    @Test
    public void salvarAluno() {
        Aluno aluno = new Aluno();
        aluno.setNome("vini");
        aluno.setStatus(Status.ATIVO);

        Aluno salvo = alunoRepositorio.save(aluno);

        Assert.assertNotNull(salvo.getId());
    }

    @Test
    public void buscarAluno() {
        Aluno aluno = new Aluno();
        aluno.setNome("nicius");
        aluno.setStatus(Status.ATIVO);

        aluno = alunoRepositorio.save(aluno);

        Optional<Aluno> resultado = alunoRepositorio.findById(aluno.getId());

        Assert.assertTrue(resultado.isPresent());
        Assert.assertEquals("nicius", resultado.get().getNome());
    }

    @Test
    public void excluiraluno() {
        Aluno aluno = new Aluno();
        aluno.setNome("bruno");
        aluno.setStatus(Status.ATIVO);

        aluno = alunoRepositorio.save(aluno);

        alunoRepositorio.delete(aluno);

        Optional<Aluno> resultado = alunoRepositorio.findById(aluno.getId());

        Assert.assertFalse(resultado.isPresent());
    }
}