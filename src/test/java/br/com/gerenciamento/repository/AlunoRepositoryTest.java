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
    public void save() {
        Aluno aluno = new Aluno();
        aluno.setNome("Repository Test");
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.INFORMATICA);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("REP001");
        
        Aluno saved = alunoRepository.save(aluno);
        Assert.assertNotNull(saved.getId());
    }

    @Test
    public void findByStatusActive() {
        Aluno aluno1 = new Aluno();
        aluno1.setNome("Ativo 1");
        aluno1.setMatricula("A001");
        aluno1.setCurso(Curso.INFORMATICA);
        aluno1.setTurno(Turno.MATUTINO);
        aluno1.setStatus(Status.ATIVO);
        alunoRepository.save(aluno1);

        Aluno aluno2 = new Aluno();
        aluno2.setNome("Inativo 1");
        aluno2.setMatricula("I001");
        aluno2.setCurso(Curso.INFORMATICA);
        aluno2.setTurno(Turno.MATUTINO);
        aluno2.setStatus(Status.INATIVO);
        alunoRepository.save(aluno2);

        List<Aluno> ativos = alunoRepository.findByStatusAtivo();
        Assert.assertTrue(ativos.stream().anyMatch(a -> a.getMatricula().equals("A001")));
        Assert.assertFalse(ativos.stream().anyMatch(a -> a.getMatricula().equals("I001")));
    }

    @Test
    public void findByStatusInactive() {
        Aluno aluno1 = new Aluno();
        aluno1.setNome("Ativo 2");
        aluno1.setMatricula("A002");
        aluno1.setCurso(Curso.INFORMATICA);
        aluno1.setTurno(Turno.MATUTINO);
        aluno1.setStatus(Status.ATIVO);
        alunoRepository.save(aluno1);

        Aluno aluno2 = new Aluno();
        aluno2.setNome("Inativo 2");
        aluno2.setMatricula("I002");
        aluno2.setCurso(Curso.INFORMATICA);
        aluno2.setTurno(Turno.MATUTINO);
        aluno2.setStatus(Status.INATIVO);
        alunoRepository.save(aluno2);

        List<Aluno> inativos = alunoRepository.findByStatusInativo();
        Assert.assertTrue(inativos.stream().anyMatch(a -> a.getMatricula().equals("I002")));
        Assert.assertFalse(inativos.stream().anyMatch(a -> a.getMatricula().equals("A002")));
    }

    @Test
    public void findByNameContaining() {
        Aluno aluno = new Aluno();
        aluno.setNome("Carlos Silva");
        aluno.setMatricula("CS001");
        aluno.setCurso(Curso.BIOMEDICINA);
        aluno.setTurno(Turno.NOTURNO);
        aluno.setStatus(Status.ATIVO);
        alunoRepository.save(aluno);

        List<Aluno> result = alunoRepository.findByNomeContainingIgnoreCase("silva");
        Assert.assertFalse(result.isEmpty());
        Assert.assertTrue(result.get(0).getNome().contains("Silva"));
    }
}