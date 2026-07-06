package br.com.gerenciamento.repository;

import java.util.List;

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
    private AlunoRepository alunoRepository;

    @Test
    public void findByStatusInativo() {

        Aluno ativo = new Aluno();
        ativo.setNome("Carlos");
        ativo.setCurso(Curso.ADMINISTRACAO);
        ativo.setTurno(Turno.NOTURNO);
        ativo.setStatus(Status.ATIVO);
        ativo.setMatricula("10001");

        Aluno inativo = new Aluno();
        inativo.setNome("Pedro");
        inativo.setCurso(Curso.ADMINISTRACAO);
        inativo.setTurno(Turno.NOTURNO);
        inativo.setStatus(Status.INATIVO);
        inativo.setMatricula("10002");

        alunoRepository.save(ativo);
        alunoRepository.save(inativo);

        List<Aluno> resultado = alunoRepository.findByStatusInativo();

        Assert.assertEquals(1, resultado.size());
        Assert.assertEquals(Status.INATIVO, resultado.get(0).getStatus());
    }

    @Test
    public void findByStatusAtivo() {

        Aluno ativo = new Aluno();
        ativo.setNome("João");
        ativo.setCurso(Curso.ADMINISTRACAO);
        ativo.setTurno(Turno.NOTURNO);
        ativo.setStatus(Status.ATIVO);
        ativo.setMatricula("20001");

        alunoRepository.save(ativo);

        List<Aluno> resultado = alunoRepository.findByStatusAtivo();

        Assert.assertFalse(resultado.isEmpty());
    }

    @Test
    public void findByNomeContainingIgnoreCase() {

        Aluno aluno = new Aluno();
        aluno.setNome("Vinicius");
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setTurno(Turno.NOTURNO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("30001");

        alunoRepository.save(aluno);

        List<Aluno> resultado =
                alunoRepository.findByNomeContainingIgnoreCase("vini");

        Assert.assertEquals(1, resultado.size());
    }

    @Test
    public void salvarAluno() {

        Aluno aluno = new Aluno();
        aluno.setNome("Lucas");
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setTurno(Turno.NOTURNO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("40001");

        Aluno salvo = alunoRepository.save(aluno);

        Assert.assertNotNull(salvo.getId());
    }
}
