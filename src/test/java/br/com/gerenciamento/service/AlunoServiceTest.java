package br.com.gerenciamento.service;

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
import org.springframework.transaction.TransactionSystemException;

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
/*
    
     * Ocorreu uma mudança no comportamento do Spring Boot/JPA nas versões mais recentes.
     * A exceção de validação (ConstraintViolationException) agora é lançada encapsulada
     * dentro de uma TransactionSystemException.
     *
     * Para manter as classes de funcionalidade inalteradas (conforme regra da atividade),
     * ajustei apenas a expectativa do teste para capturar a TransactionSystemException.
     * A regra de negócio permanece intacta.
     */
    @Test
    public void salvarSemNome() {
        Aluno aluno = new Aluno();
        aluno.setId(1L);
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("123456");
        Assert.assertThrows(TransactionSystemException.class, () -> {
                this.serviceAluno.save(aluno);});
    }

    @Test
    public void salvarNomeMuitoCurto() {
        Aluno aluno = new Aluno();
        aluno.setId(3L);
        aluno.setNome("Leo"); // nome curto proposital
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("7890");

        Assert.assertThrows(TransactionSystemException.class, () -> {
            this.serviceAluno.save(aluno);
        });
    }

    @Test
    public void salvarSemMatricula() {
        Aluno aluno = new Aluno();
        aluno.setId(4L);
        aluno.setNome("Carolina Matos");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.INATIVO);
    
        Assert.assertThrows(TransactionSystemException.class, () -> {
            this.serviceAluno.save(aluno);
        });
    }

    @Test
    public void salvarSemTurno() {
        Aluno aluno = new Aluno();
        aluno.setId(5L);
        aluno.setNome("Rafael Pereira");
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("ABC123");

        Assert.assertThrows(TransactionSystemException.class, () -> {
            this.serviceAluno.save(aluno);
        });
    }

    @Test
    public void salvarAlunoCompleto() {
        Aluno aluno = new Aluno();
        aluno.setId(2L);
        aluno.setNome("Matheus Gois");
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("MAT2026");

        this.serviceAluno.save(aluno);

        Aluno retorno = this.serviceAluno.getById(2L);
        Assert.assertNotNull(retorno);
        Assert.assertEquals("Matheus Gois", retorno.getNome());
    }
}