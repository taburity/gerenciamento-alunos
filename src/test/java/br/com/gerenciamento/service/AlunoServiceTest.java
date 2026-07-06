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

@RunWith(SpringRunner.class)
@SpringBootTest
public class AlunoServiceTest {

    @Autowired
    private ServiceAluno serviceAluno;

    @Test
    public void getById() {
        Aluno aluno = new Aluno();
        aluno.setId(1L);
        aluno.setNome("Vinicius");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("123456");
        this.serviceAluno.save(aluno);

        Aluno alunoRetorno = this.serviceAluno.getById(1L);
        Assert.assertTrue(alunoRetorno.getNome().equals("Vinicius"));
    }

    @Test
    public void salvarSemNome() {
        Aluno aluno = new Aluno();
        aluno.setId(1L);
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("123456");
        Assert.assertThrows(ConstraintViolationException.class, () -> {
                this.serviceAluno.save(aluno);});
    }

    @Test
    public void findByNomeContainingIgnoreCase(){
        Aluno a1 = new Aluno();
        a1.setNome("Carlos");
        a1.setTurno(Turno.NOTURNO);
        a1.setCurso(Curso.ADMINISTRACAO);
        a1.setStatus(Status.ATIVO);
        a1.setMatricula("111");

        Aluno a2 = new Aluno();
        a2.setNome("carla");
        a2.setTurno(Turno.NOTURNO);
        a2.setCurso(Curso.ADMINISTRACAO);
        a2.setStatus(Status.ATIVO);
        a2.setMatricula("222");

        serviceAluno.save(a1);
        serviceAluno.save(a2);

        Assert.assertEquals(2, serviceAluno.findByNomeContainingIgnoreCase("car").size());
    }

    @Test
    public void deleteById(){
        Aluno aluno = new Aluno();
        aluno.setNome("Otavio");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("333");

        serviceAluno.save(aluno);
        Long id = aluno.getId();

        serviceAluno.deleteById(id);

        Assert.assertFalse(serviceAluno.findAll().stream()
                .anyMatch(a -> a.getId().equals(id)));

    }
}