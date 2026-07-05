package br.com.gerenciamento.repository;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.List;

@RunWith(SpringRunner.class)
@SpringBootTest
public class AlunoRepositoryTest {

    @Autowired
    private AlunoRepository alunoRepository;

    @Test
    public void findByStatusInativo() {
        Aluno ativo = new Aluno();
        ativo.setNome("Aluno Ativo");
        ativo.setMatricula("111111");
        ativo.setCurso(Curso.INFORMATICA);
        ativo.setTurno(Turno.MATUTINO);
        ativo.setStatus(Status.ATIVO);
        alunoRepository.save(ativo);

        Aluno inativo = new Aluno();
        inativo.setNome("Aluno Inativo");
        inativo.setMatricula("222222");
        inativo.setCurso(Curso.ADMINISTRACAO);
        inativo.setTurno(Turno.NOTURNO);
        inativo.setStatus(Status.INATIVO);
        alunoRepository.save(inativo);

        List<Aluno> inativos = alunoRepository.findByStatusInativo();
        Assert.assertFalse(inativos.isEmpty());
        Assert.assertTrue(inativos.stream().allMatch(a -> a.getStatus() == Status.INATIVO));
        Assert.assertTrue(inativos.stream().anyMatch(a -> a.getNome().equals("Aluno Inativo")));
    }

    @Test
    public void findByStatusAtivo() {
        Aluno aluno = new Aluno();
        aluno.setNome("Joao Ativo");
        aluno.setMatricula("333333");
        aluno.setCurso(Curso.BIOMEDICINA);
        aluno.setTurno(Turno.MATUTINO);
        aluno.setStatus(Status.ATIVO);
        alunoRepository.save(aluno);

        List<Aluno> ativos = alunoRepository.findByStatusAtivo();
        Assert.assertFalse(ativos.isEmpty());
        Assert.assertTrue(ativos.stream().allMatch(a -> a.getStatus() == Status.ATIVO));
    }

    @Test
    public void findByNomeContainingIgnoreCase() {
        Aluno aluno = new Aluno();
        aluno.setNome("Pedro Augusto");
        aluno.setMatricula("444444");
        aluno.setCurso(Curso.ENFERMAGEM);
        aluno.setTurno(Turno.NOTURNO);
        aluno.setStatus(Status.ATIVO);
        alunoRepository.save(aluno);

        List<Aluno> resultado = alunoRepository.findByNomeContainingIgnoreCase("pedro");
        Assert.assertFalse(resultado.isEmpty());
        Assert.assertTrue(resultado.stream().anyMatch(a -> a.getNome().contains("Pedro")));
    }

    @Test
    public void salvarERecuperarAluno() {
        Aluno aluno = new Aluno();
        aluno.setNome("Ana Lima");
        aluno.setMatricula("555555");
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setTurno(Turno.MATUTINO);
        aluno.setStatus(Status.ATIVO);
        Aluno salvo = alunoRepository.save(aluno);

        Assert.assertNotNull(salvo.getId());
        Assert.assertEquals("Ana Lima", salvo.getNome());
    }
}