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
import java.util.Optional;

@RunWith(SpringRunner.class)
@SpringBootTest
public class AlunoRepositoryTest {

  @Autowired
    private AlunoRepository alunoRepository;

    @Test
    public void salvarAluno() {
        Aluno aluno = new Aluno();
        aluno.setNome("João");
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("A001");

        Aluno salvo = alunoRepository.save(aluno);

        Assert.assertNotNull(salvo.getId());
    }

    @Test
    public void buscarAlunoPorId() {
        Aluno aluno = new Aluno();
        aluno.setNome("Maria");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("A002");

        Aluno salvo = alunoRepository.save(aluno);

        Optional<Aluno> encontrado = alunoRepository.findById(salvo.getId());

        Assert.assertTrue(encontrado.isPresent());
        Assert.assertEquals("Maria", encontrado.get().getNome());
    }

    @Test
    public void buscarAlunosAtivos() {
        Aluno aluno1 = new Aluno();
        aluno1.setNome("Ativo 1");
        aluno1.setTurno(Turno.MATUTINO);
        aluno1.setCurso(Curso.ADMINISTRACAO);
        aluno1.setStatus(Status.ATIVO);
        aluno1.setMatricula("A003");

        Aluno aluno2 = new Aluno();
        aluno2.setNome("Ativo 2");
        aluno2.setTurno(Turno.NOTURNO);
        aluno2.setCurso(Curso.ADMINISTRACAO);
        aluno2.setStatus(Status.ATIVO);
        aluno2.setMatricula("A004");

        alunoRepository.save(aluno1);
        alunoRepository.save(aluno2);

        List<Aluno> ativos = alunoRepository.findByStatusAtivo();

        Assert.assertFalse(ativos.isEmpty());
        Assert.assertTrue(ativos.size() >= 2);
    }

    @Test
    public void buscarAlunosInativos() {
        Aluno aluno = new Aluno();
        aluno.setNome("Inativo");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.INATIVO);
        aluno.setMatricula("A005");

        alunoRepository.save(aluno);

        List<Aluno> inativos = alunoRepository.findByStatusInativo();

        Assert.assertFalse(inativos.isEmpty());
        Assert.assertEquals(Status.INATIVO, inativos.get(0).getStatus());
    }
}
