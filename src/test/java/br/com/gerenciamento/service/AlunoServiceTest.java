package br.com.gerenciamento.service;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import jakarta.validation.ConstraintViolationException;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.dao.DataIntegrityViolationException;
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
        Assert.assertThrows(DataIntegrityViolationException.class, () -> {
                this.serviceAluno.save(aluno);});
    }

    @Test
    public void getByIdInexistente() {
        Assert.assertThrows(RuntimeException.class, () -> {
            this.serviceAluno.getById(999L);
        });
    }

    @Test
    public void salvarAlunoComMatriculaDuplicada() {
    Aluno aluno1 = new Aluno();
    aluno1.setNome("Vinicius");
    aluno1.setTurno(Turno.NOTURNO);
    aluno1.setCurso(Curso.ADMINISTRACAO);
    aluno1.setStatus(Status.ATIVO);
    aluno1.setMatricula("123456");
    this.serviceAluno.save(aluno1);

    Aluno aluno2 = new Aluno();
    aluno2.setNome("Carlos");
    aluno2.setTurno(Turno.MATUTINO);
    aluno2.setCurso(Curso.ADMINISTRACAO);
    aluno2.setStatus(Status.ATIVO);
    aluno2.setMatricula("123456");

    this.serviceAluno.save(aluno2);

    Assert.assertThrows(RuntimeException.class, () -> { this.serviceAluno.save(aluno2); }); }

    @Test
    public void salvarSemMatricula() {
    Aluno aluno = new Aluno();
    aluno.setNome("Vinicius");
    aluno.setTurno(Turno.NOTURNO);
    aluno.setCurso(Curso.ADMINISTRACAO);
    aluno.setStatus(Status.ATIVO);
    // matrícula NÃO definida

  Assert.assertThrows(ConstraintViolationException.class, () -> {
    this.serviceAluno.save(aluno);
});

    }

    @Test
    public void salvarAlunoInativo() {
    Aluno aluno = new Aluno();
    aluno.setNome("Carlos");
    aluno.setTurno(Turno.MATUTINO);
    aluno.setCurso(Curso.ADMINISTRACAO);
    aluno.setStatus(Status.INATIVO);
    aluno.setMatricula("654321");

    this.serviceAluno.save(aluno);
    
    Assert.assertNotNull(aluno.getId());
    Assert.assertEquals(Status.INATIVO, aluno.getStatus());
}

}
