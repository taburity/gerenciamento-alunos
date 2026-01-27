package br.com.gerenciamento.service;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import jakarta.validation.ConstraintViolationException;
import org.junit.*;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.List;

@RunWith(SpringRunner.class)
@SpringBootTest
public class AlunoServiceTest {

    @Autowired
    private ServiceAluno serviceAluno;

    @Test
    public void getById() {
        Aluno aluno = new Aluno();
        aluno.setNome("Vinicius");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("123456");
        serviceAluno.save(aluno);

        Aluno alunoRetorno = serviceAluno.getById(aluno.getId());
        Assert.assertEquals("Vinicius", alunoRetorno.getNome());
    }

    @Test
    public void salvarSemNome() {
        Aluno aluno = new Aluno();
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("123456");
        Assert.assertThrows(ConstraintViolationException.class, () -> serviceAluno.save(aluno));
    }

    @Test
    public void findAll() {
        Aluno aluno1 = new Aluno();
        aluno1.setNome("Carlos");
        aluno1.setMatricula("111");
        aluno1.setCurso(Curso.INFORMATICA);
        aluno1.setStatus(Status.ATIVO);
        aluno1.setTurno(Turno.MATUTINO);
        serviceAluno.save(aluno1);

        Aluno aluno2 = new Aluno();
        aluno2.setNome("Maria");
        aluno2.setMatricula("222");
        aluno2.setCurso(Curso.DIREITO);
        aluno2.setStatus(Status.INATIVO);
        aluno2.setTurno(Turno.NOTURNO);
        serviceAluno.save(aluno2);

        Assert.assertTrue(serviceAluno.findAll().size() >= 2);
    }

    @Test
    public void deleteById() {
        Aluno aluno = new Aluno();
        aluno.setNome("Pedro");
        aluno.setMatricula("333");
        aluno.setCurso(Curso.CONTABILIDADE);
        aluno.setStatus(Status.ATIVO);
        aluno.setTurno(Turno.NOTURNO);
        serviceAluno.save(aluno);

        Long id = aluno.getId();
        serviceAluno.deleteById(id);
        Assert.assertThrows(Exception.class, () -> serviceAluno.getById(id));
    }

    @Test
    public void findByStatusAtivo() {
        Aluno ativo = new Aluno();
        ativo.setNome("Lucas");
        ativo.setMatricula("444");
        ativo.setCurso(Curso.ENFERMAGEM);
        ativo.setStatus(Status.ATIVO);
        ativo.setTurno(Turno.MATUTINO);
        serviceAluno.save(ativo);

        Aluno inativo = new Aluno();
        inativo.setNome("Joana");
        inativo.setMatricula("555");
        inativo.setCurso(Curso.BIOMEDICINA);
        inativo.setStatus(Status.INATIVO);
        inativo.setTurno(Turno.NOTURNO);
        serviceAluno.save(inativo);

        List<Aluno> ativos = serviceAluno.findByStatusAtivo();
        Assert.assertTrue(ativos.stream().anyMatch(a -> a.getId().equals(ativo.getId())));
        Assert.assertFalse(ativos.stream().anyMatch(a -> a.getId().equals(inativo.getId())));
    }

    @Test
    public void findByNomeContainingIgnoreCase() {
        Aluno aluno = new Aluno();
        aluno.setNome("Fernanda");
        aluno.setMatricula("666");
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setTurno(Turno.NOTURNO);
        serviceAluno.save(aluno);

        List<Aluno> encontrados = serviceAluno.findByNomeContainingIgnoreCase("fer");
        Assert.assertTrue(encontrados.stream().anyMatch(a -> a.getId().equals(aluno.getId())));

        List<Aluno> naoEncontrados = serviceAluno.findByNomeContainingIgnoreCase("xyz");
        Assert.assertFalse(naoEncontrados.stream().anyMatch(a -> a.getId().equals(aluno.getId())));
    }
}
