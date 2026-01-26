package br.com.gerenciamento.service;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import jakarta.transaction.Transactional;
import jakarta.validation.ConstraintViolationException;

import java.util.List;
import org.junit.*;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest
@Transactional
public class AlunoServiceTest {

    @Autowired
    private ServiceAluno serviceAluno;

    @Test
    public void deveSalvarAluno() {
        Aluno aluno = new Aluno();
        aluno.setNome("Vinicius Lima");
        aluno.setMatricula("123456");
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setTurno(Turno.NOTURNO);

        serviceAluno.save(aluno);

        Aluno retorno = serviceAluno.findAll().get(0);
        Assert.assertEquals("Vinicius Lima", retorno.getNome());
    }

    @Test
    public void deveBuscarAlunoPorId() {
        Aluno aluno = new Aluno();
        aluno.setNome("Maria Silva");
        aluno.setMatricula("999");
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setTurno(Turno.NOTURNO);

        serviceAluno.save(aluno);
        Aluno salvo = serviceAluno.findAll().get(0);

        Aluno retorno = serviceAluno.getById(salvo.getId());
        Assert.assertEquals("Maria Silva", retorno.getNome());
    }

    @Test
    public void deveDeletarAluno() {
        Aluno aluno = new Aluno();
        aluno.setNome("Carlos Junior");
        aluno.setMatricula("777");
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setTurno(Turno.NOTURNO);

        serviceAluno.save(aluno);
        Aluno salvo = serviceAluno.findAll().get(0);

        serviceAluno.deleteById(salvo.getId());

        Assert.assertTrue(serviceAluno.findAll().isEmpty());
    }

    @Test
    public void deveBuscarPorNome() {
        Aluno aluno = new Aluno();
        aluno.setNome("Ana Paula");
        aluno.setMatricula("222");
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setTurno(Turno.NOTURNO);

        serviceAluno.save(aluno);

        List<Aluno> lista = serviceAluno.findByNomeContainingIgnoreCase("ana");
        Assert.assertEquals(1, lista.size());
    }
}
