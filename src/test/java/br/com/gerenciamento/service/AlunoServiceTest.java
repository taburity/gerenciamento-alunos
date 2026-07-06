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
}

    @Test
    public void findByNomeContainingIgnoreCase() {
     Aluno aluno1 = new Aluno();
        aluno1.setId(10L);
        aluno1.setNome("João");
        aluno1.setTurno(Turno.NOTURNO);
        aluno1.setCurso(Curso.ADMINISTRACAO);
        aluno1.setStatus(Status.ATIVO);
        aluno1.setMatricula("1001");

        Aluno aluno2 = new Aluno();
        aluno2.setId(11L);
        aluno2.setNome("Maria");
        aluno2.setTurno(Turno.NOTURNO);
        aluno2.setCurso(Curso.ADMINISTRACAO);
        aluno2.setStatus(Status.ATIVO);
        aluno2.setMatricula("1002");

        Aluno aluno3 = new Aluno();
        aluno3.setId(12L);
        aluno3.setNome("JOANA");
        aluno3.setTurno(Turno.NOTURNO);
        aluno3.setCurso(Curso.ADMINISTRACAO);
        aluno3.setStatus(Status.ATIVO);
        aluno3.setMatricula("1003");

        serviceAluno.save(aluno1);
        serviceAluno.save(aluno2);
        serviceAluno.save(aluno3);

        Assert.assertEquals(2,
                serviceAluno.findByNomeContainingIgnoreCase("jo").size());
}

    @Test
    public void deleteById() {
        Aluno aluno = new Aluno();
        aluno.setId(20L);
        aluno.setNome("Carlos");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("2001");

        serviceAluno.save(aluno);

        serviceAluno.deleteById(20L);

        Assert.assertFalse(serviceAluno.findAll()
                .stream()
                .anyMatch(a -> a.getId().equals(20L)));
}
    @Test
    public void findByStatusAtivo() {
        Aluno aluno1 = new Aluno();
        aluno1.setId(21L);
        aluno1.setNome("Carlos");
        aluno1.setTurno(Turno.NOTURNO);
        aluno1.setCurso(Curso.ADMINISTRACAO);
        aluno1.setStatus(Status.ATIVO);
        aluno1.setMatricula("21001");

        Aluno aluno2 = new Aluno();
        aluno2.setId(22L);
        aluno2.setNome("Maria");
        aluno2.setTurno(Turno.NOTURNO);
        aluno2.setCurso(Curso.ADMINISTRACAO);
        aluno2.setStatus(Status.INATIVO);
        aluno2.setMatricula("22001");

        serviceAluno.save(aluno1);
        serviceAluno.save(aluno2);

        Assert.assertEquals(1, serviceAluno.findByStatusAtivo().size());
}   

    @Test
    public void findByStatusInativo() {
        Aluno aluno1 = new Aluno();
        aluno1.setId(31L);
        aluno1.setNome("João");
        aluno1.setTurno(Turno.NOTURNO);
        aluno1.setCurso(Curso.ADMINISTRACAO);
        aluno1.setStatus(Status.ATIVO);
        aluno1.setMatricula("31001");

        Aluno aluno2 = new Aluno();
        aluno2.setId(32L);
        aluno2.setNome("Pedro");
        aluno2.setTurno(Turno.NOTURNO);
        aluno2.setCurso(Curso.ADMINISTRACAO);
        aluno2.setStatus(Status.INATIVO);
        aluno2.setMatricula("32001");

        serviceAluno.save(aluno1);
        serviceAluno.save(aluno2);

        Assert.assertEquals(1, serviceAluno.findByStatusInativo().size());
}