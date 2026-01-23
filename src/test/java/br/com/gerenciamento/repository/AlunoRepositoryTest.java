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
        aluno.setNome("Carlos");
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setTurno(Turno.NOTURNO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("111222");

        Aluno salvo = alunoRepository.save(aluno);

        Assert.assertNotNull(salvo.getId());
    }

    @Test
    public void buscarAlunoPorId() {
        Aluno aluno = new Aluno();
        aluno.setNome("Mariana");
        aluno.setCurso(Curso.DIREITO);
        aluno.setTurno(Turno.MATUTINO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("333444");

        Aluno salvo = alunoRepository.save(aluno);

        Optional<Aluno> encontrado = alunoRepository.findById(salvo.getId());

        Assert.assertTrue(encontrado.isPresent());
        Assert.assertEquals("Mariana", encontrado.get().getNome());
    }

    @Test
    public void buscarAlunosAtivos() {
        Aluno aluno = new Aluno();
        aluno.setNome("Aluno Ativo");
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setTurno(Turno.NOTURNO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("555666");

        alunoRepository.save(aluno);

        List<Aluno> ativos = alunoRepository.findByStatusAtivo();

        Assert.assertNotNull(ativos);
        Assert.assertFalse(ativos.isEmpty());
    }

    @Test
    public void buscarPorNomeIgnoreCase() {
        Aluno aluno = new Aluno();
        aluno.setNome("Fernanda Silva");
        aluno.setCurso(Curso.DIREITO);
        aluno.setTurno(Turno.MATUTINO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("777888");

        alunoRepository.save(aluno);

        List<Aluno> resultado =
                alunoRepository.findByNomeContainingIgnoreCase("fernanda");

        Assert.assertFalse(resultado.isEmpty());
        Assert.assertEquals("Fernanda Silva", resultado.get(0).getNome());
    }

}

