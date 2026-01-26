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
import org.springframework.transaction.annotation.Transactional;

@RunWith(SpringRunner.class)
@SpringBootTest
@Transactional
public class AlunoRepositoryTest {

    @Autowired
    private AlunoRepository alunoRepository;

    @Test
    public void deveSalvarAluno() {
        Aluno aluno = new Aluno();
        aluno.setNome("Repo Teste");
        aluno.setMatricula("123");
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setTurno(Turno.NOTURNO);

        alunoRepository.save(aluno);

        Assert.assertEquals(1, alunoRepository.count());
    }

    @Test
    public void deveBuscarPorStatusAtivo() {
        Aluno aluno = new Aluno();
        aluno.setNome("Ativo Teste");
        aluno.setMatricula("321");
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setTurno(Turno.NOTURNO);

        alunoRepository.save(aluno);

        Assert.assertEquals(1, alunoRepository.findByStatusAtivo().size());
    }

    @Test
    public void deveBuscarPorNome() {
        Aluno aluno = new Aluno();
        aluno.setNome("Joao Repo");
        aluno.setMatricula("555");
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setTurno(Turno.NOTURNO);

        alunoRepository.save(aluno);

        Assert.assertEquals(1, alunoRepository.findByNomeContainingIgnoreCase("joao").size());
    }

    @Test
    public void deveDeletarAluno() {
        Aluno aluno = new Aluno();
        aluno.setNome("Delete Repo");
        aluno.setMatricula("666");
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setTurno(Turno.NOTURNO);

        alunoRepository.save(aluno);
        alunoRepository.deleteAll();

        Assert.assertEquals(0, alunoRepository.count());
    }
}
