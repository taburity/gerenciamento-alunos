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
    public void findByStatusAtivo() {
        Aluno aluno = new Aluno();
        aluno.setNome("Aluno Ativo Repo");
        aluno.setCurso(Curso.INFORMATICA);
        aluno.setTurno(Turno.NOTURNO);
        aluno.setMatricula("AAA111");
        aluno.setStatus(Status.ATIVO);
        alunoRepository.save(aluno);

        List<Aluno> ativos = alunoRepository.findByStatusAtivo();
        Assert.assertTrue(ativos.stream().anyMatch(a -> a.getNome().equals("Aluno Ativo Repo")));
    }

    @Test
    public void findByStatusInativo() {
        Aluno aluno = new Aluno();
        aluno.setNome("Aluno Inativo Repo");
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setTurno(Turno.MATUTINO);
        aluno.setMatricula("III222");
        aluno.setStatus(Status.INATIVO);
        alunoRepository.save(aluno);

        List<Aluno> inativos = alunoRepository.findByStatusInativo();
        Assert.assertTrue(inativos.stream().anyMatch(a -> a.getNome().equals("Aluno Inativo Repo")));
    }

    @Test
    public void findByNomeContainingIgnoreCase() {
        Aluno aluno = new Aluno();
        aluno.setNome("Pedro Alvares");
        aluno.setCurso(Curso.DIREITO);
        aluno.setTurno(Turno.NOTURNO);
        aluno.setMatricula("PA500");
        aluno.setStatus(Status.ATIVO);
        alunoRepository.save(aluno);

        List<Aluno> alunos = alunoRepository.findByNomeContainingIgnoreCase("alvares");
        Assert.assertFalse(alunos.isEmpty());
    }

    @Test
    public void saveAluno() {
        Aluno aluno = new Aluno();
        aluno.setNome("Teste Save");
        aluno.setCurso(Curso.CONTABILIDADE);
        aluno.setTurno(Turno.MATUTINO);
        aluno.setMatricula("TS999");
        aluno.setStatus(Status.ATIVO);

        Aluno salvo = alunoRepository.save(aluno);
        Assert.assertNotNull(salvo.getId());
    }

}
