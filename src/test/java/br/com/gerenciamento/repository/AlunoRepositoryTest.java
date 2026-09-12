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
        Aluno aluno1 = new Aluno();
        aluno1.setNome("Aluno Ativo Teste");
        aluno1.setTurno(Turno.MATUTINO);
        aluno1.setCurso(Curso.ADMINISTRACAO);
        aluno1.setStatus(Status.ATIVO);
        aluno1.setMatricula("100001");
        alunoRepository.save(aluno1);

        Aluno aluno2 = new Aluno();
        aluno2.setNome("Aluno Inativo Teste");
        aluno2.setTurno(Turno.NOTURNO);
        aluno2.setCurso(Curso.CONTABILIDADE);
        aluno2.setStatus(Status.INATIVO);
        aluno2.setMatricula("100002");
        alunoRepository.save(aluno2);

        List<Aluno> inativos = alunoRepository.findByStatusInativo();
        Assert.assertFalse(inativos.isEmpty());
        Assert.assertTrue(inativos.stream().anyMatch(a -> a.getMatricula().equals("100002")));
        Assert.assertFalse(inativos.stream().anyMatch(a -> a.getMatricula().equals("100001")));
    }

    @Test
    public void findByStatusAtivo() {
        Aluno aluno = new Aluno();
        aluno.setNome("Aluno Ativo Repo");
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.INFORMATICA);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("100003");
        alunoRepository.save(aluno);

        List<Aluno> ativos = alunoRepository.findByStatusAtivo();
        Assert.assertFalse(ativos.isEmpty());
        Assert.assertTrue(ativos.stream().anyMatch(a -> a.getMatricula().equals("100003")));
    }

    @Test
    public void findByNomeContainingIgnoreCase() {
        Aluno aluno = new Aluno();
        aluno.setNome("Gabriel Monteiro");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.DIREITO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("100004");
        alunoRepository.save(aluno);

        List<Aluno> alunos = alunoRepository.findByNomeContainingIgnoreCase("gabriel");
        Assert.assertFalse(alunos.isEmpty());
        Assert.assertTrue(alunos.stream().anyMatch(a -> a.getNome().equals("Gabriel Monteiro")));
    }

    @Test
    public void saveAluno() {
        Aluno aluno = new Aluno();
        aluno.setNome("Camila Rocha");
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.BIOMEDICINA);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("100005");

        Aluno saved = alunoRepository.save(aluno);
        Assert.assertNotNull(saved.getId());
        Assert.assertEquals("Camila Rocha", saved.getNome());
    }
}
